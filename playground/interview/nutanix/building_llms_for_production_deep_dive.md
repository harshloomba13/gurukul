# Building LLMs for Production — chapter summaries

Source: Towards AI, *Building LLMs for Production* (Bouchard, Peters, and the Towards AI team). Core ideas, numbers, tradeoffs, and rules of thumb only. Tutorials and marketing are left out.

## Chapter I — Introduction to LLMs

The production stack is three levers, and none replaces the others. A prompt shifts the next-token distribution and does not touch weights. RAG brings external chunks, then generates. Fine-tuning changes weights. Use the prompt first because it is reversible, RAG for missing or changing facts, fine-tuning for format, style, or tool use.

The training objective is next token. BPE cuts text into subword ids. Each id has an embedding. The model scores tokens inside a fixed context window. The bill is tokens, not words, so the tokenizer and the window set cost and latency. On overflow the model truncates or ignores, and you get a wrong answer with no error.

Scaling laws tie loss to parameters, training tokens, and FLOPs. The Chinchilla-style balance was about 20 training tokens per parameter. Later models train on far more tokens than that so a smaller model is cheaper to serve. Scale brings abilities and also bias, toxicity, and memorization. Public benchmarks (MMLU, TruthfulQA, BIG-bench) are a capability signal, not your traffic.

## Chapter II — LLM architectures and landscape

A decoder-only model predicts the next token under a causal mask. An encoder reads the whole sequence into a representation, which is why similarity and classifiers often stay cheaper on an encoder. Attention compares every token with every other token, so time and memory grow quadratically with context length. Without a better kernel, per-token latency can reach seconds in the 1k–10k token range.

The KV cache stores each layer's K and V so decode does not recompute them. Multi-query and grouped-query attention cut KV heads and shrink that cache. FlashAttention computes the same attention without writing the full score matrix to HBM. Blocks stay in SRAM. Sparse or dilated attention makes long context feasible and can drop distant detail. ALiBi is a positional trick for training short and running longer.

Three model classes: proprietary API, open weights, and fully open (weights plus data, training code, and eval code). Prove the product on an API while quality and ops simplicity win. Self-host when privacy, fine-tune control, or sustained throughput pays for GPU on-call. Choose the KV-cache size and the attention kernel before you trust a "128k" model card. Native multimodal can beat a cascaded speech pipeline and enlarges the eval surface. A frozen backbone plus a small projection is cheap to train. More trainable cross-attention fuses better and costs more compute.

## Chapter III — LLMs in practice

"Most probable" is not "true." The default model does not admit uncertainty, so a confident hallucination is normal. Temperature scales logits before the softmax: low is sharp and can be generic, high is flat and makes wrong answers fluent. Top-k keeps the k largest tokens. Top-p keeps the smallest set whose cumulative probability crosses p. Frequency penalty punishes repeats. Presence penalty discourages any token already used. Greedy is argmax, cheap and repetitive. Beam search keeps hypotheses for a better joint probability and is slow, and it can still miss the high-probability path. Sampling buys diversity.

Grounding does not come from decoding. The factual bar comes from retrieval, tools, or abstain. Lock decoding for reproducibility and rerun the same private eval on every prompt, decoding, or model change. Perplexity is training health, not product correctness. Leaderboards inflate from contamination, bad labels, and ambiguous items. MMLU is a known case. Constitutional AI / RLAIF cuts the human loop, and the constitution itself becomes a policy you have to maintain.

## Chapter IV — Prompting

Zero-shot is the instruction alone. A role adds a perspective with no guarantee. Few-shot shifts the distribution and spends context. Chain prompting feeds one call's output into the next and adds latency, cost, and format breakage. Chain-of-thought writes steps before the answer and is reliable only when the model is large enough.

Injection is untrusted text overriding the system instruction. Direct injection is in the user turn. Indirect injection is hidden in a retrieved page, because the model treats that text as context. Leakage is extracting the system prompt or training secrets. A guardrail is proactive: the model is not allowed to say it. A safeguard is reactive: review, filter, red team. Keep system, retrieved, and user text in separate channels. Tight guardrails and input filters also block benign requests. How tight to be follows harm cost. Differential privacy cuts leakage and data utility.

## Chapter V — Retrieval-augmented generation

Three stages fail separately. Ingest: documents to chunks to embeddings to an index. Retrieve: query embedding, top-k nearest chunks. Generate: those chunks in the prompt, then next-token. Streaming shows the first token while the rest is still being written.

Dense search catches paraphrase and misses exact IDs, SKUs, and rare terms. Those live on the keyword side. Use RAG when the corpus does not fit one window, you need citations, or the source changes and you do not want to touch weights. Stuff the whole corpus into the window only when it is small, such as one PDF, and the extra latency is acceptable. A good index with a bad prompt still produces a bad answer. On a retrieval miss the model fills from parametric memory. More chunks raise recall, irrelevant tokens, attention cost, and the bill.

## Chapter VI — LangChain and LlamaIndex

LangChain wires a model call, prompt, retriever, and tool into a chain or an agent graph. LlamaIndex turns documents into nodes, stores an index, and picks a retriever. A hosted assistant API keeps that glue and takes visibility with it. LangSmith stores prompt, retrieved nodes, model version, and latency as a trace.

Use a framework when tracing and swapping components saves weeks. Use a thin wrapper when the SLO is tight enough that hidden retries and default chunkers spend the budget. Use a hosted API when lock-in is acceptable and you do not need kernel visibility. Without a trace, "the model is bad" and "the wrong chunk arrived" are one symptom. Two frameworks are two abstraction layers to debug. An unpinned default chunker is a latency regression.

## Chapter VII — Prompting with LangChain

The system message is policy. The human message is the user turn. The AI message is prior model turns. If roles mix, the model treats user text as policy. An output parser forces a list, JSON, or CSV, and retries or repairs on failure. A silent parse is data corruption. An example selector picks few-shot examples per query.

A prompt-prefix cache hits when the system-prompt token bytes, and their KV cache, match the next request. Dynamic examples change the prefix and miss the cache. Static few-shot is cache-friendly and weak on off-distribution queries. If a schema is the downstream contract, use a strict parser and bounded retries. A retry can double p95 latency. The end-to-end SLO is the sum of the steps even when each step has its own trace. Hash the prefix and watch hit rate.

## Chapter VIII — Indexes, retrievers, and data preparation

Write metadata at ingest. You cannot invent it at query time. Split on document structure (headings, tables, paragraphs), not on a fixed token count. A fixed count cuts facts at the boundary. Overlap saves boundary facts and stores duplicate tokens. A filter on metadata raises precision and, when the filter is wrong, drops recall.

A self-critique pass reviews a draft against principles and rewrites on failure, before the user sees it. It is an extra model call. Use it when the cost of a wrong answer shown to the user is larger than the extra latency. A biased critique model gives false confidence. A chunk that is too large drags in irrelevant text. A chunk that is too small cuts the fact. Treat every document edit as a re-embed event. Stale vectors are a compliance break. Re-embedding the corpus is the real ingest load.

## Chapter IX — Advanced RAG

Rerank reorders the first list with a second model. It is not a replacement for search. Hybrid search merges a keyword score and a vector score and means operating two stacks. Query expansion adds related terms and also off-topic chunks. Query construction turns natural language into a metadata filter or into SQL or Cypher. Recursive retrieval walks child nodes such as tables and figures. Small-to-big matches a small chunk and synthesizes from the parent, which can bring the noise back. Sub-questions fan out and raise cost and non-determinism.

Keep eval axes separate. Correctness needs a reference answer. Faithfulness is whether the answer is entailed by the retrieved context. Context relevancy is whether that context is about the question. Guideline adherence is style and policy. Embedding similarity is distance to a reference. High faithfulness can sit next to low relevancy: the model is loyal to the wrong context.

Diagnose from three logs: retrieved ids, whether the gold span is among them, and whether the answer is entailed by those chunks. Gold span absent is a retrieval miss. Fix chunking, hybrid, filters, k, and rerank. Do not fine-tune first. Gold span present and faithfulness failing is a generation miss. Fix the prompt, cite-or-abstain, or temperature. Do not re-embed first. If both fail, fix retrieval, then generation. A text-to-SQL miss on a column name is a hallucinated query. Bound it with the schema and few-shot. An embedding fine-tune can move retrieval metrics by a few points. It does not give the generator knowledge. Stale vectors answer confidently from the old corpus.

## Chapter X — Agents

An agent is not one RAG call. It writes a plan, calls a tool, reads the observation, and loops. AutoGPT and BabyAGI-style loops split a goal into subtasks and run tools such as browse, code, and write. Tool access raises capability and blast radius. A fixed graph is enough when the steps are known ahead of time. An open loop is for steps that depend on data, and only if you can write a max iteration count and a tool ACL.

Each iteration is a model call. Caps, timeouts, and an allow-list are part of the SLO. An open loop can spend minutes when the user expected one answer. Plugins and browsing carry indirect injection into tool arguments. More tools mean more routing errors. Fewer tools mean a smaller product surface. Early broad agents were expensive and brittle. Short horizon and tight tools are the reliable shape.

## Chapter XI — Fine-tuning

Supervised fine-tuning trains on input-output pairs. It does not insert missing knowledge. Instruction tuning turns "continue the text" into "answer the question." A full fine-tune updates every weight, is expensive, and does not add a separate grounding metric.

LoRA freezes the pretrained weights and trains small low-rank matrices on attention projections. The update is about ΔW ≈ BA, with rank far below the full matrix. The trainable share is often well under one percent. Merging BA into the base leaves one dense artifact. QLoRA keeps the base in frozen 4-bit NF4, because pretrained weights are roughly normal, and sends gradients into the adapters. Double quantization also quantizes the scale constants. Paged optimizers page training memory spikes off the GPU. That is not the serving PagedAttention. The book claims a 65B-class model can be fine-tuned on one 48 GB GPU with behavior comparable to 16-bit full fine-tuning, on memory. Measure that again on your data.

RLHF optimizes a preference through a reward model and needs preference data plus tolerance for unstable training. DPO updates the policy directly on preference pairs, with no reward model. RLAIF uses AI feedback instead of a human. Track data version, hyperparameters, and eval or the run does not reproduce.

Fine-tune when the gap is format, style, or tool use. If facts come from a corpus, use RAG first. Keep adapters separate for multi-tenant serving on a shared base. Merge when the serving kernel wants one dense weight and you can keep the old artifact on disk for rollback. A merged artifact is sticky. CPU fine-tuning is an option without a GPU. Control the idle VM bill separately.

## Chapter XII — Deployment and optimization

Prefill runs the whole prompt at once, reuses the weight matrix across prompt tokens, and is usually compute-bound. Decode emits one new token, then the next, because token t is unknown until token t−1 is sampled. Decode is memory-bandwidth bound because every layer's weight matrix has to move from HBM to on-chip cache for that step, even for a single token. A 7B model in fp16 is about 7e9 × 2 bytes ≈ 14 GB. On about 2 TB/s of HBM, reading the weights alone is about 14/2000 s ≈ 7 ms per step, about 140 tokens/s, before KV reads and overhead. The FLOPs for one token are small. Compute sits idle. The bus is busy. One token and a small batch often take similar time, because the weights arrive once and applying them to several rows is cheap.

Continuous batching uses that fact. Each step, one read of W advances every in-flight row. A finished sequence frees its slot before the next step. A static batch waits for the longest sequence. A 4k-token prefill can stall decode. Chunked prefill runs the prompt in pieces so in-flight decode and time to first token stay alive. The KV cache fragments at variable lengths. PagedAttention stores it in fixed-size blocks, like virtual memory. That is separate from QLoRA's paged optimizers.

Quantization cuts weight bytes and loosens the bandwidth story. LLM.int8() leaves activation outliers in fp16 and splits the matmul into a bulk int8 GEMM and a small fp16 GEMM. Outlier columns would otherwise dominate the quantization error of the row. GPTQ is weight-only and post-training. Per layer it picks INT4 weights that keep the layer output close to the original on a calibration batch, often with a group size such as 128 sharing a scale. Activations stay fp16. At inference the weights are dequantized into an fp16 matmul, or a fused kernel. The win is traffic: 4-bit versus 16-bit is about four times fewer weight bytes per step. Compute is often still fp16. AWQ scales salient channels by activation magnitude, then quantizes all weights uniformly, so the kernel stays uniform. GPTQ minimizes reconstruction error. AWQ chooses the scale so large-activation weights take less error. Both need calibration or activation stats. Scalar quantization bins each dimension and loses information on skewed dimensions. Product quantization maps subvectors to codebook ids. It is more useful for a nearest-neighbor index than for an LLM weight matmul.

Pruning removes weights. Wanda scores magnitude times activation and does not retrain. Unstructured zeros do not speed general hardware, because the dense kernel still reads the whole matrix. Structured pruning removes whole channels, can give real speed, and compresses less.

Speculative decoding reuses the bandwidth trick. A small draft proposes K tokens. The large target verifies them in one forward pass, because a batch of K tokens still reads the weights about once. With a constant accept probability α and draft length γ, expected tokens per target forward is about (1 − α^(γ+1)) / (1 − α). That sketch assumes α does not depend on position. Real acceptance varies by position and does not track the draft's ordinary LM score strongly. Draft latency is serial. Depth sets it. Width matters less. A wide shallow draft can beat a deep one. A rejected draft is wasted compute.

Per-stream tokens/s is tokens per step divided by draft time plus target step time. Batching raises aggregate throughput because one weight read moves many requests. The per-stream rate falls when KV reads stretch the step. The SLO is per stream, not GPU utilization. Use INT8 or INT4 when weight traffic dominates the step and the weekly set plus a numeric or ID slice still pass. Use speculation when α is high enough that expected tokens clear the tokens-per-second floor. A reading-speed target of 100–200 ms per token is about 5 tokens/s. That is a human-reading reference, not an interactive SLO. A 70B model in fp16 is on the order of 130 GB by itself. Do not assume a one-percent accuracy budget. Show it on the eval.

Distillation trains a student on the teacher's outputs or logits. An API often exposes only the final token, and the terms may forbid competitive training. On-policy distillation reduces KL on the student's own samples so train and inference distributions do not split. Static quantization is fixed before deploy. Dynamic quantization happens at runtime. Quantization-aware training quantizes during training. Dedicated GPUs fit sustained traffic. On-demand token pricing fits unpredictable traffic. Break-even comes from tokens per minute, not from the list price.

## System Design

The book's design material is the inference path and the RAG path, not a sized multi-service deployment.

Inference path: prefill the prompt (compute-bound, sets time to first token), then decode (bandwidth-bound, one new token per step, sets inter-token latency). Share one weight read across in-flight requests with continuous batching. Free a finished sequence's slot on the next step. Chunk a long prefill so it does not stall decode. Store the KV cache in fixed pages so variable lengths do not waste the concurrency budget. Cut weight bytes with a quantization recipe only after the same eval, including a numeric and ID slice, still passes. Add a draft model only when its accept rate lifts tokens per stream above the SLO. A rejected draft spends the latency budget.

RAG path: ingest writes chunks, embeddings, and metadata. Retrieve returns ids. Generate is allowed to use only those chunks. Keep retrieval miss and generation miss as separate failures with separate fixes. Re-embed on edit. Do not let a stale vector keep serving. An agent, if used, is a bounded loop: max steps, per-tool timeout, allow-list. An unbounded loop is a cost and safety failure, not a design.

A prompt change is a config flip and does not move VRAM. A merged adapter or a quantized pack is sticky until the previous artifact is loaded again. Keep the old artifact resident through a canary. Reloading tens of gigabytes is a latency and availability event, not a flag flip.
