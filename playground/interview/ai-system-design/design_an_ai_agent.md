# AI system design — design an AI agent

Source: [Design an AI Agent: The System Design Interview Question Everyone Fails](https://www.youtube.com/watch?v=U1JkxHBxqbY) — Cloud With Raj (@cloudwithraj), 2 Dec 2026, 38 minutes. Notion copy: [AI System Design: Design an AI Agent](https://app.notion.com/p/436e0d7e39fb8136b8edfe8aed1827cb).

The worked example is a stock research agent. The same boxes cover a travel agent, a telecom agent, or a customer-support agent.

The interview fails in the first two minutes when the design starts with boxes. An architect asked to add an AI agent first defines what the agent does, then the design factors it must demonstrate. The hour tests fundamentals, what can be swapped, the trade-off of each component, and whether you can say why each box is there.

## What to lock before drawing

**Functional requirements** are the behaviors. For this board:

1. Recommend an action on a named stock: buy, hold, pass, or sell, after research.
2. Search the internet for current facts: price, reports, and what people are saying.
3. Remember the conversation so the user can leave and resume.

**Non-functional requirements** on this board are security and cost. Observability is the check that a later change actually did what you claimed.

Say the scope out loud: one agent, one use case. Multi-agent is a different whiteboard. A second agent copies the model, the context, the cost, and the overhead.

## Component map

| Piece | Role on this board | AWS shape from the talk |
| --- | --- | --- |
| Agent harness | Owns the turn. Defines the agent, system prompt, and model. Talks to the model and to tools. | Strands, LangChain, or LangGraph on AgentCore Runtime |
| LLM | Reasoning only. No live data of its own. | Amazon Bedrock. He named Claude Sonnet and Claude Opus as the large, expensive option |
| Gateway | One front door for tools. Speaks MCP, including to systems that do not. | AgentCore Gateway |
| Tools | Existing code or an HTTP API, chosen by description. | Web search, internal Lambda, Step Functions, RAG Lambda |
| Hooks | Deterministic steps the harness runs on a lifecycle event. | Memory load and save, optional RAG before the model |
| Memory | Short-term raw turns, then extracted long-term facts. | AgentCore Memory |
| Identity and policy | Who may call the runtime, and what a tool may do. | Cognito, IAM, KMS, Bedrock Guardrails, Cedar |

## 1. The model is not the API you call

A chat box is application code in front of a model. That code is the harness. On AWS it is deployed to AgentCore Runtime, which returns a URL. The user prompt, such as "Is NVIDIA a buy?", hits that URL. The runtime then calls Bedrock.

Inside the harness you declare the agent: system prompt, model, and the tools it may use. The model and the harness go back and forth. The model does the thinking. The harness does the calling.

## 2. Tools are how the agent leaves its training data

The model only knows what it was trained on. Current price, social sentiment, and this firm's positions have to come from tools.

A tool is code you already have, or an API. A travel agent's weather tool takes a place and a date and returns a forecast. For the stock agent:

- **Web search.** Current reports and price. Brave or Exa are the examples. Input is the stock name.
- **Allocated capital.** Internal system: how much of the book is already in that name. Drawn as an existing Lambda over RDS. If that Lambda sits behind API Gateway, or the system is an EC2 fleet behind a load balancer, the gateway can call that too.
- **Tax calculation.** Tax for the relevant state.
- **Human approval.** A Step Functions workflow whose description says it obtains approval before a buy or a sell.
- **Trade execution.** A later tool that buys or sells once approval returns.
- **Internal research lookup.** Optional RAG tool over a vector store.

Companies adopt agents on top of systems they already run. The design has to show internal tools, not only public APIs.

## 3. MCP without rewriting every API

MCP is how the harness and the tools agree on commands. Rewriting every existing API so it speaks MCP is the move to avoid.

AgentCore Gateway is the translation layer, the tool equivalent of an API gateway. It hosts native MCP tools and non-MCP tools, and it presents the non-MCP ones as MCP. The runtime connects to the gateway. The gateway connects to the tools.

For allocated capital: the gateway invokes the existing Lambda, the Lambda reads RDS, and the gateway turns that exchange into MCP for the agent.

## 4. The turn, in order

1. On return, a hook loads this user's long-term memory.
2. A hook can embed the prompt and pull matches from the vector store before any tool runs.
3. The runtime collects the tools it will expose, with name, description, and input fields.
4. Prompt, retrieved context, and tool list go to the model together.
5. The model returns which tools to call and in what order. For "Is NVIDIA a buy?" that is web search, then allocated capital, then internal research if that tool is present. It wants PE, price, and existing exposure.
6. The runtime calls the gateway, the gateway calls the tools, and results go back to the model. This repeats.
7. The model recommends buy, hold, pass, or sell.
8. If the action is a buy or a sell, stop for a human. Then a trade tool executes.
9. A hook writes the user message and the reply to short-term memory.

## 5. Human approval is a tool or an interrupt

When the intent is buy or sell, wait for a person. Two shapes, both inside this one agent:

- **Harness interrupt.** Strands, LangChain, and LangGraph can pause for human input. The condition lives in the agent code: if the intent is buy or sell, wait.
- **Approval tool.** Step Functions already has a human-approval state. The model sees a tool whose description is "get approval before buying or selling," calls it through the gateway, and continues when the workflow returns. A separate tool then places the order.

The interview question underneath is whether this needs another agent, or whether it is a tool or a runtime feature.

## 6. The model picks a tool from its description

The model never sees tool code. It semantically matches the user prompt to the description you wrote.

A web-search tool described as a weather report gets skipped for a stock question. Two tools with nearly the same description make the choice non-deterministic: sometimes A, sometimes B. One tool, one job, one description that says when to use it.

## 7. RAG as a tool or as a hook

Internal research may already sit in a vector database. He drew S3 Vectors, with the same embedding model on the way in and the way out.

**Tool.** The model decides whether retrieval is needed. A Lambda looks up S3 Vectors. Its description says it fetches existing research. The model asks for it alongside web search and allocated capital, and passes the prompt as the query.

**Hook.** The harness decides. On every prompt, before any tool call, the code embeds the prompt, queries the vector store, and attaches matches to what the model sees.

Use a tool when retrieval should be a choice. Use a hook when retrieval should happen on a fixed event. Memory uses the hook, for the reason in the next section.

## 8. Memory is a hook, and it has two layers

Saving memory through a tool is unsafe: the model might skip the call, and a user who closes the window loses the turn. The harness saves after every user message and reply.

**Short-term memory** stores the raw exchange. On AgentCore, his claim is that short-term memory now lasts seven days because the store moved from GPU-backed storage to S3.

**Long-term memory** is an extract, not a copy of every sentence. A batch every couple of minutes sends recent short-term turns to another model and asks it to pull out:

- **Preferences.** Stocks this user wants, a PE ceiling, a risk posture such as only conservative names for older clients.
- **Summary.** A compression of each conversation.
- **Semantic.** Facts pulled out of the dialogue. He named this and did not expand it on the board.
- **Episodic.** The trace of the whole interaction. He named it, said to look up the four types, and moved on. Preferences, summary, and semantic are the ones to defend in the interview.

AgentCore Memory is the managed store. The runtime does not operate the batch or the scaling.

**Read path.** When the user returns, a hook loads that user's preferences, summaries, and semantic memory into the harness before the model call. That is how the conversation survives a break.

## 9. Security is defense in depth

Treat the agent as a cloud application. A control on the model does not replace a control on who can invoke the runtime. Each layer still holds if the one in front of it fails.

1. **Cognito on the runtime.** Only registered, authenticated users can call the runtime URL.
2. **IAM on the runtime, least privilege.** The role allows only the gateway, S3, and memory this agent needs.
3. **The same Cognito user pool on the gateway.** A caller who cannot enter the runtime cannot invoke its tools.
4. **TLS.** The runtime URL is HTTPS. He said ACM cannot be attached to that URL directly. A custom name would put CloudFront in front, then Route 53 and ACM. Most agents are called by an existing application, so a public vanity URL is often unnecessary.
5. **KMS at rest** on the vector store, short-term memory, and long-term memory.

**Bedrock Guardrails** sit on the model. They block explicit or dangerous prompts, and prompt injection such as SQL injection. Constrain the task in the guardrail: this agent only does stock research, and other requests are rejected. The example he used is a public chatbot that answered coding questions and burned money.

**Cedar on the gateway** limits what a tool may do. Example from the board: a purchase at or under USD 1,000 is allowed; above that, only a director or admin. An analyst cannot. The role comes from a Cognito mapping, or from a tool that returns the caller's role for the policy.

## 10. Cost, from the most expensive part down

The model dominates cost because every token runs on GPU.

1. **Right-size the model.** Use a smaller model when the task does not need the largest one. More parameters means more infrastructure. Prove the cheaper model with an eval before committing to it.
2. **Prompt cache, from the model provider.** Claude's price table has a cache column. Similar follow-up prompts are served from cache. His description: the cache compares the first 80 percent of the query, so wording that diverges early misses.
3. **Semantic cache, in your code, in front of the runtime.** "Is NVIDIA a buy?" and "Should I buy NVIDIA?" mean the same thing and miss a string cache. A semantic cache answers from the previous result and never enters the agent.
4. **Send fewer tools.** Every exposed tool adds its name, description, and input schema to the prompt, so a short question still fills the context window. The gateway can search tools for this prompt and load only those. It can also vary the set by role: an admin might see web search, tax, and approval; a non-admin might see allocated capital and tax.
5. **Cheaper retrieval when latency allows.** OpenSearch is fast and expensive. S3 Vectors is the choice when a bit more latency is acceptable.
6. **Shorter prompts.** He pointed at [Anthropic's prompting best practices](https://platform.claude.com/docs/en/build-with-claude/prompt-engineering/claude-prompting-best-practices). Keep two or three techniques you can say out loud.

## 11. Observability closes the loop

AgentCore records, per call, which tools ran, how long they took, what was spent, and how many tokens were used. After a cache, a smaller model, or a tool filter, read this before claiming the change saved money.

## How to finish the board

Check off each functional requirement as it lands: recommendation, internet search, memory. Then security, then cost. The interviewer should be able to point at a box for each one.

Swap test, which he said the interviewer is listening for: replace the stock tools with weather plus flights, or with a ticket API, and the harness, gateway, hooks, memory, guardrails, and Cedar stay.

## What this whiteboard left open

- Multi-agent topology. He offered it as a separate session.
- A full definition of episodic memory. He named the four extraction types and stopped at preferences, summary, and semantic.
- Offline versus online agent evals, model fallback, pgvector for session logs, and memory outside AWS. Those came up in comments and are not in this talk.
- A longer cost breakdown. He referred to another video and did not walk the numbers here.
