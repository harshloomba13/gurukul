# AI Engineering — chapter summaries

Source: Chip Huyen, *AI Engineering: Building Applications with Foundation Models*. Core ideas, numbers, tradeoffs, and rules of thumb only.

## Chapter 1 — Introduction to building AI applications with foundation models

AI engineering ships a product on a foundation model. It is not training from scratch. Three layers, three owners: application (prompt, context, UX, eval), model (finetune, data, inference), infrastructure (compute, serving, logs).

Use a foundation model only when the task is frequent, errors are tolerable, and the output is cheap to check. Otherwise use deterministic code or a human. An API ships faster and leaves ops, data boundary, and unit economics with the provider. Self-hosting buys control and a version pin, and you own GPUs, failover, and drift.

The base model is a ceiling. The product is the gap between that ceiling and the reliability you need. The moat is corpus, workflow, and distribution, not weights everyone can rent. Human review raises quality and caps throughput at review capacity. Prompts and evals are living artifacts because providers change models underneath you.

## Chapter 2 — Understanding foundation models

Behavior is four choices: training-data recipe (language, domain, cutoff), architecture and scale (capacity and inference cost), post-training, and sampling. Generation is next-token sampling, not fact lookup.

Post-training splits in two. Supervised finetuning teaches instruction and format. Preference finetuning (RLHF, DPO) teaches human preference, not truth, and can buy sycophancy or over-refusal. Sampling (temperature, top-k, top-p, constrained decoding) shapes the distribution. Constrained decoding makes format reliable and narrows open reasoning. Test-time compute (extra samples, longer reasoning, a verifier) buys quality without a weight change, and it raises tail latency, token cost, and verifier-error risk.

Grouped-query attention shares KV heads, so cache per token stays smaller. Logprobs are a confidence hint, not a truth score. Change decoding before you change weights.

## Chapter 3 — Evaluation methodology

Language-model metrics and task metrics are different families. Cross-entropy, perplexity, and bits-per-byte measure surprise against a reference. Perplexity is the exponential of average cross-entropy. It guides training. It is not a ship gate. Do not compare perplexity across tokenizers. Bits-per-byte normalizes by bytes, so use it for that comparison.

Task metrics: functional correctness where you can execute, reference similarity where one short answer exists, AI-as-judge where you have a rubric, pairwise rank where absolute scores are noisy. N-gram and embedding overlap miss negation, numbers, and fine factual differences.

A judge is its own product. Position bias favors the first answer. Verbosity bias favors a long wrong answer over a short correct one. Self-preference favors the judge's own model family. Calibrate the judge on humans before it is a gate. Pairwise comparison is more stable than absolute scores and gives no absolute bar, so do not write a percentage SLO from pairwise alone.

## Chapter 4 — Evaluate AI systems

Selecting a model and evaluating a system are different jobs. Keep three scores separate: retrieval (right chunk in the top-k), faithfulness (claims follow the context you supplied, not the outside world), task success (the user got the right action). Grounded and true-in-the-world are not the same. A claim that contradicts the given context fails even if it is true outside. A true fact missing from the context is a retrieval or corpus miss, not a generator win.

Public benchmarks do not represent your users, docs, or failure slices. Contamination and saturation pull the leaderboard away from the product. An average score hides the slice that fails.

Rules: freeze a regression set from production slices and keep it out of train, few-shot, and prompt tuning. Near-duplicates are leakage. Grade components and the end-to-end path. See the ceiling on the strongest model, then step down for cost. Starting on the cheap model never shows the ceiling. Compare API and self-host on the same private rubric or the build-versus-buy call is unfinished. Do not fold retrieval-miss rate into faithfulness. A fluent parametric answer fools a lazy judge.

## Chapter 5 — Prompt engineering

A prompt is the instruction plus the evidence the model may use. In-context learning conditions the model. It does not change weights. System text, user text, retrieved text, and tool output are one string. There is no privilege bit. The context window is a budget of length, relevance, and position. Stuffing the middle loses the relevant span and spends prefill on time to first token. Few-shot locks format on some tasks and biases others toward the example.

Treat the prompt as versioned code: hash, trace, flag rollback. Delimiters are a hint, not a control. Retrieved text is data, not instructions. Do not put secrets in the prompt. The tool gateway is the boundary: authorize on user identity, drop calls outside the allowlist, and do not let document text become tool arguments. A read path should not run side effects. Output checks discard leaked prompts, secrets, and out-of-policy calls. Defensive prompting adds latency and false refusals. Role prompts move quality with no guarantee.

## Chapter 6 — RAG and agents

If the knowledge is not in this call's context, the model will not use it and will often invent it. RAG is retrieve, then generate. Lexical search catches exact tokens, IDs, and rare terms, and misses paraphrase. Dense search does the opposite. Hybrid covers both and costs an extra index and extra latency. Chunk boundaries decide retrieval quality. More chunks raise recall and also distraction, contradiction, and prefill cost.

Diagnose a bad answer in order: chunk missing from the top-k (retrieval), chunk retrieved but dropped from the prompt (rerank or budget), chunk in the prompt but contradicted (faithfulness), chunks that disagree (need a date or authority filter), answer not in the corpus (abstain). Do not finetune a retrieval miss.

An agent is a model that chooses the next step and calls tools. Evaluate the trajectory (tool, arguments, loops, false "done"), not the final string. Do not build an agent when one retrieval or one call is enough. A weak tool schema fails before planning does. Memory writes are as dangerous as reads: a stored wrong fact poisons the next session.

## Chapter 7 — Finetuning

Finetune to change behavior, format, tone, or a narrow skill. Do not finetune to insert facts that retrieval can supply. Full finetune updates every weight, uses the most memory, and risks catastrophic forgetting. LoRA freezes the base and trains low-rank adapters. Rank is the capacity: too small underfits, too large approaches full-finetune cost. QLoRA keeps the frozen base in low bits and the adapters in higher precision. It saves memory and can destabilize training. Merging task vectors is cheap multi-task and interferes when tasks conflict.

Training memory is dominated by gradients, Adam's two extra copies, and activations, not by the weights alone. In fp16, 7B weights are about 14 GB (2 bytes per parameter). On a full finetune, gradients plus Adam take trainable tensors to roughly four times that, with activations on top, growing with batch and sequence. LoRA's optimizer state is only the small A and B matrices.

Facts that change stay in RAG. Finetune the answer shape on examples that contain no facts that will change. Afterward, rerun the faithfulness eval. An adapter can learn "always answer" and hallucinate on a retrieval miss. Weights are sticky, so keep the previous adapter loaded.

## Chapter 8 — Dataset engineering

More rows is not quality. Quality is on-task, covered, duplicate-free, and not a copy of the teacher's mistakes. Quantity helps only after coverage and cleanliness. Sources are separate: proprietary data, human annotation, synthesis, distillation. Process in order: inspect, deduplicate (exact and near), filter, then format for the objective. A wrong chat template teaches the wrong objective no matter how many rows you have.

Eval rows and their near-duplicates never enter train. Annotator agreement is the ceiling of the metric. Guideline drift lowers agreement. Synthetic data scales and copies the teacher's bias, gaps, and style. Distillation cuts cost and bakes teacher errors into the student. Aggressive filters drop noise and rare-but-real cases. Retraining on your own unfiltered outputs reduces diversity. Proprietary data is the moat. Public dumps carry contamination and other models' outputs. Do not put changing facts into a format-finetune set. That quietly replaces RAG.

## Chapter 9 — Inference optimization

Two phases. Prefill processes the input in parallel and is usually compute-bound. Time to first token shows prefill. Decode writes one token at a time, reads the KV cache, and is usually memory-bandwidth-bound. Inter-token latency shows decode. Autoregressive decode does not get faster from extra FLOPs once it is bandwidth-bound.

Throughput is tokens or requests per second. Goodput is requests inside the SLO. Tokens that miss the SLO can raise throughput and still lose goodput. GPU utilization hides that. MFU signals compute-bound. Achieved memory bandwidth signals decode-bound.

Split the SLO. Do not report one latency number. Continuous batching raises throughput and tail latency. KV cache, not parameter count alone, caps concurrency. A long context eats slots. A planning figure used with 7B grouped-query attention is about 0.125 MB of KV per token. Quantization and distillation are cheap only if you remeasure quality on the same eval. Speculative decoding proposes with a draft and verifies with the target. Strict verify keeps quality. A draft mismatch spends the speedup. Prefill and decode want different schedules. One queue compromises both.

## Chapter 10 — AI engineering architecture and user feedback

Add machinery only when a metric asks for it. Order: context construction, input and output guardrails, router and gateway, cache, agent last. The gateway is one place for auth, version pin, rate limits, logs, and fallback. A router that falls back to a weak model without measurement is a silent quality regression.

Exact cache is safe and low hit-rate. Semantic cache is high hit-rate and can return the wrong neighbor. Invalidate it when the prompt, model, or corpus changes. Put the corpus version in the cache key.

Observability is a precondition for eval: prompt hash, retrieved ids, tool trace, token counts, guardrail decisions. Three feedback loops, three risks. A prompt change is reversible. A retrieval change is factual. A weight change is sticky. Thumbs are sparse and biased to extremes. Edits, retries, copies, and abandons are denser and ambiguous. Do not finetune on raw feedback. That amplifies the loudest users. Every guardrail adds latency and can reject valid requests. Count that false-positive rate in the SLO.

## System Design

The book’s design material is the production path in chapters 9 and 10, not a sized reference deployment.

Request path, in the order to add boxes: build context, run input guardrails, route through a gateway (auth, pinned model version, rate limit, logs, fallback), apply cache, call the model, run output guardrails. Add an agent only after the single-shot path is measured, because an agent multiplies every upstream bug.

Split latency into prefill (time to first token, compute-bound) and decode (inter-token, bandwidth-bound, KV-cache limited). Do not capacity-plan on GPU utilization. Plan on goodput. Give prefill and decode different schedules if one queue misses the tail SLO.

Cache and rollout are design choices with different blast radii. Exact cache is safe. Semantic cache needs a corpus and model version in the key. Roll a prompt or retriever back with a flag. Keep the previous weights loaded, because a weight rollback is a reload, not a config flip. Pin the provider model version. An unpinned provider update is an unreviewed full rollout.

Three scores stay on separate alerts: retrieval miss, faithfulness to the supplied context, and task success. A single average is not a design gate.
