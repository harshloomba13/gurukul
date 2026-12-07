# Building LLMs for Production — core concepts

Source: Towards AI, *Building LLMs for Production* (Bouchard, Peters, and the Towards AI team), `Documents/de-prep/Building LLMs for Production.pdf`.

Principal interview notes. Har topic mein chaar cheezein: **Mechanism** (kaise kaam karta hai), **Decision** (principal ko kya choose karna hai), **What breaks** (kaunsa number ya failure mode trade-off ko real banata hai), **Interview** (whiteboard pe bolna kya hai). Questions nahi. Tutorials aur marketing skip. Book sirf wahan hai jahan kernel proof, paper-level derivation, ya runnable notebook flags notes mein fit nahi hote.

## Chapter I — Introduction to LLMs

**Mechanism.** Production stack teen levers hai. Prompt weights nahi chhedta, sirf next-token distribution ko context se shift karta hai. RAG pehle external chunks laata hai, phir generate karta hai. Fine-tuning weights badalta hai. Under the hood training objective next token hai: BPE text ko subword ids mein kaat-ta hai, har id ek embedding leti hai, aur model ek fixed context window ke andar probability nikalta hai. Bill words pe nahi, tokens pe lagti hai. Scaling laws loss ko parameters, training tokens, aur FLOPs se jodte hain. Chinchilla-style balance roughly 20 training tokens per parameter tha. Baad ke models inference cost ke liye us ratio se kaafi zyada tokens pe train hote hain, taaki chhota model serve karna sasta pade. Emergent abilities scale ke saath aati hain, aur emergent risks bhi: bias, toxicity, memorization.

**Decision.** Gap facts ka hai, behavior ka, ya sirf instruction-following ka? Facts pehle RAG. Format, style, tool use pe fine-tune. Dono se pehle prompt, kyunki woh reversible hai. Model size serving bill hai, demo score nahi.

**What breaks.** Context overflow pe model truncate ya ignore karta hai, aur aapko galat answer milta hai bina error ke. Few-shot jaldi hai, context khaata hai, aur naye facts reliably insert nahi karta. Public benchmarks (MMLU, TruthfulQA, BIG-bench) aapka traffic nahi hain.

**Interview.** "Teen levers hain, ek dusre ka replacement nahi. Main pehle gap classify karta hoon: missing knowledge, missing format, ya missing instruction. Tokenizer aur context window meri unit economics hain, parameter count akela nahi."

## Chapter II — LLM architectures and landscape

**Mechanism.** Decoder-only GPT causal mask ke saath next token predict karta hai. Encoder poora sequence dekh ke ek representation banata hai, isliye similarity aur classifiers aksar encoder pe saste rehte hain. Attention har token ko baaki tokens se compare karta hai, isliye time aur memory context length ke saath quadratic grow karte hain. Bina optimization 1k–10k tokens pe per-token latency seconds mein ja sakti hai. KV cache woh K aur V vectors hain jo pichhle tokens ke liye har layer pe store rehte hain, taaki decode unhe dubara na compute kare. Multi-query aur grouped-query attention KV heads kam karte hain, isliye cache shrink hoti hai. FlashAttention wahi exact attention hai, par N×N score matrix HBM mein materialize nahi hoti: blocks SRAM mein rehte hain. Sparse ya dilated attention lambi context ko feasible banati hai aur door ke tokens pe detail chhod sakti hai. ALiBi chhote context pe train karke lambe context pe adapt karne ka positional trick hai. Models teen class: proprietary API, open weights, fully open (weights plus data, training code, eval code).

**Decision.** API pe product prove karo jab quality aur ops simplicity jeet rahe hon. Self-host tab jab privacy, fine-tune control, ya sustained throughput GPU on-call justify kare. Long context chahiye to pehle KV-cache size aur attention kernel choose karo, model card ka "128k" baad mein.

**What breaks.** KV cache aur attention kernel long-context serving ka bottleneck hain. Native multimodal ek model mein audio ya image leta hai, cascaded speech-to-text plus text-to-speech se tez ho sakta hai, aur eval surface bhi bada karta hai. Frozen vision encoder plus chhota projection sasta train hota hai. Zyada trainable cross-attention layers richer fusion deti hain aur zyada compute khaati hain.

**Interview.** "Main context window ko feature nahi, memory budget maanta hoon. Har extra token KV cache mein rehta hai, aur attention ka naive cost quadratic hai. MQA/GQA cache kaat-te hain. FlashAttention math nahi badalta, HBM traffic badalta hai."

**Book.** Kernel-level FlashAttention proof aur SRAM tiling ka IO analysis is file mein nahi hai. Towards AI, *Building LLMs for Production*, Chapter II, section "Transformer Architecture Optimization Techniques": FlashAttention aur FlashAttention-2 wala hissa.

## Chapter III — LLMs in practice

**Mechanism.** Model next token ki probability nikalta hai. "Most probable" aur "true" alag hain, aur default model uncertainty admit nahi karta, isliye confident hallucination normal hai. Temperature logits ko softmax se pehle scale karti hai: low pe distribution sharp, high pe flat. Top-k sirf k sabse bade tokens rakhta hai. Top-p (nucleus) chhoti se chhoti set rakhta hai jiska cumulative probability p cross kare. Frequency penalty repeat tokens ko saza deti hai. Presence penalty koi bhi token jo pehle aa chuka hai use discourage karti hai. Greedy har step pe argmax leta hai, sasta aur repetitive. Beam search kuch hypotheses ko zinda rakhta hai taaki joint probability better ho, aur slow hai. Sampling diversity deta hai. Eval do layer: perplexity intrinsic hai, next-token fit. GLUE, SuperGLUE, BIG-bench, HELM, FLASK extrinsic hain, downstream tasks. Instruction tuning "text continue karo" ko "instruction follow karo" mein badalta hai.

**Decision.** Grounding decoding se nahi aati. Temperature aur top-p product variance control karte hain. Factual bar retrieval, tools, ya abstain se aata hai. Har prompt, decoding, ya model change pe wahi private eval set dubara chalao.

**What breaks.** Leaderboards contamination, galat labels, aur ambiguous items se inflate hote hain. MMLU iska known case hai. Perplexity training health batati hai, product correctness nahi. Low temperature stable aur generic ho sakta hai. High temperature galat answers ko bhi fluent bana deta hai. Beam search high-probability path phir bhi miss kar sakta hai. Constitutional AI / RLAIF human loop kam karti hai aur constitution khud ek policy ban jaati hai.

**Interview.** "Hallucination bug nahi, objective ka consequence hai. Main decoding ko reproducibility ke liye lock karta hoon aur truth ko alag system se laata hoon. Eval set mera traffic represent kare, public benchmark mera launch gate nahi."

## Chapter IV — Prompting

**Mechanism.** Zero-shot sirf instruction hai. Role ek perspective add karta hai. Few-shot examples distribution shift karte hain. Chain prompting ek call ka output agle call ka input bana deti hai. Chain-of-thought answer se pehle steps likhwata hai, aur yeh tab reliable hota hai jab model kaafi bada ho. Injection untrusted text hai jo system instruction ko override kare. Direct injection user turn mein hoti hai. Indirect injection retrieved page ya document mein chhupi hoti hai, kyunki model us text ko bhi context maanta hai. Leakage system prompt ya training secrets bahar nikalna hai. Guardrail proactive hai: model woh bol hi nahi sakta. Safeguard reactive hai: output review, filter, red team.

**Decision.** System text, retrieved text, aur user text ko alag channels mein rakho, taaki untrusted span instruction ki tarah parse na ho. Kitni tightness chahiye, yeh harm cost se aata hai. Healthcare, education, legal pe false reject sasta hai harm se. General assistant pe ulta ho sakta hai.

**What breaks.** Lambi chains latency, cost, aur format breakage badhate hain. Tight guardrails benign requests block karte hain. Input filters legitimate edge phrasing reject karte hain. Differential privacy leakage kam karti hai aur data utility bhi. OWASP-style context-aware filtering aur continuous red teaming isi surface ke liye hain.

**Interview.** "RAG aur tools injection surface badhate hain, kyunki retrieved bytes bhi prompt hain. Main system policy ko user aur document text se structurally alag rakhta hoon, aur output ko user tak bhejne se pehle ek alag check se guzaarta hoon."

## Chapter V — Retrieval-augmented generation

**Mechanism.** Pipeline teen stage hai, aur teen alag fail karti hai. Ingest: documents chunks mein, chunks embeddings mein, index mein. Retrieve: query embedding, top-k nearest chunks. Generate: woh chunks prompt mein, phir next-token. Streaming pehla token tab dikhata hai jab answer abhi baaki ho. Dense search paraphrase pakadti hai. Exact IDs, SKUs, aur rare terms keyword side pe zinda rehte hain. Poora corpus context window mein daalna tab fit hai jab corpus chhota ho, jaise ek PDF, aur extra latency acceptable ho.

**Decision.** RAG tab jab corpus ek window mein na aaye, citations chahiye, ya source badalne pe weights nahi chhedne. Long-context stuffing tab jab retrieval miss ka cost generation latency se bada ho.

**What breaks.** Achha index, bura prompt, phir bhi bakwas answer. Retrieval miss pe model parametric memory se bhar deta hai. Zyada chunks recall badhate hain aur irrelevant tokens, quadratic attention, aur bill badhate hain.

**Interview.** "Index, retrieve, generate alag SLOs hain. Main answer ko blame karne se pehle yeh dekhta hoon ki sahi span retrieve hua ya nahi. Woh split Chapter IX mein hai."

## Chapter VI — LangChain and LlamaIndex

**Mechanism.** LangChain model call, prompt, retriever, aur tool ko chain ya agent graph mein jodta hai. LlamaIndex documents ko nodes banata hai, index rakhta hai, aur retriever choose karta hai. Hosted assistant API yeh glue apne paas rakhti hai. LangSmith har call ka prompt, retrieved nodes, model version, aur latency ek trace mein rakhta hai.

**Decision.** Framework tab jab tracing aur component swap aapko weeks bachayein. Thin wrapper tab jab aapka SLO itna tight ho ki hidden retries aur default chunkers budget kha jaayein. API tab jab lock-in acceptable ho aur aapko kernel visibility na chahiye.

**What breaks.** Bina trace ke "model kharab hai" aur "galat chunk aaya" ek hi symptom hain. Do frameworks ek saath do abstraction layers debug karwati hain. Version pin na ho to unka default chunker aapka latency regression hai.

**Interview.** "Main framework ko product nahi maanta. Mujhe har request pe prompt, node ids, model version, aur latency chahiye. Woh logs na hon to main RAG debug nahi kar sakta."

## Chapter VII — Prompting with LangChain

**Mechanism.** System message policy hai. Human message user turn hai. AI message pichhli model turns hain. Roles mix ho gaye to model user text ko policy samajh leta hai. Output parser list, JSON, ya CSV pe force karta hai. Fail hone pe retry ya repair. Silent parse data corruption hai. Example selector query ke hisaab se few-shot choose karta hai. Prompt-prefix cache tab hit hoti hai jab system prompt ke token bytes, aur unke KV cache, agle request se match karein. Dynamic examples prefix badal dete hain, cache miss.

**Decision.** Schema downstream code ka contract hai, to strict parser plus bounded retries. Relevance few-shot se aati hai aur prefix stable nahi rehta, to cache hit-rate ko metric banao, feel se decide mat karo.

**What breaks.** Retry p95 latency ko double kar sakta hai. Static few-shot cache-friendly hai aur off-distribution queries pe kamzor. End-to-end SLO steps ka sum hai, chahe har step alag trace ho.

**Interview.** "Parser mera contract hai. Example selector mera cache breaker hai. Main prefix bytes hash karta hoon aur hit-rate dekhta hoon, warna main sochta hoon cache hai aur bill full pad rahi hoti hai."

## Chapter VIII — Indexes, retrievers, and data preparation

**Mechanism.** Metadata ingest pe likhni padti hai, query time pe invent nahi hoti. Chunk document structure se kaato: headings, tables, paragraphs. Fixed token count akela boundary facts kaat deta hai. Overlap boundary bachata hai aur index mein duplicate tokens daalta hai. Retriever query ke liye subset choose karta hai. Filter metadata pe precision badhata hai. Self-critique ek draft generation ke baad chalti hai, user se pehle: principle ke against review, fail pe rewrite. Yeh extra model call hai.

**Decision.** Chunk size us span se aati hai jisme fact poora reh sake, tokenizer ke round number se nahi. Filters tab jab tenant, date, ya ACL galat chunk ko illegal banaye. Critique tab jab harm ka cost extra latency se bada ho.

**What breaks.** Bahut bada chunk irrelevant text le aata hai. Bahut chhota chunk fact kaat deta hai. Galat filter recall gira deta hai. Critique model khud biased ho to guardrail false confidence deta hai. Har doc edit pe stale vectors compliance break karte hain. Poori corpus re-embed karna ingest ka asli load hai.

**Interview.** "Retrieval quality chunk boundary pe decide hoti hai, retriever class pe nahi. Main edit ko re-embed event maanta hoon. Critique ko main tab lagata hoon jab galat jawab user ko dikhe, uska cost do calls se bada ho."

**Book.** Customer-support aur YouTube wale runnable ingest notebooks Chapter VIII ke tutorials mein hain. Notes un CLI aur loader flags ko replace nahi karti.

## Chapter IX — Advanced RAG

**Mechanism.** Rerank pehli list ko dusre model se reorder karta hai. Woh search ka replacement nahi. Hybrid keyword score aur vector score ko merge karta hai. Query expansion related terms jodti hai. Query construction natural language ko metadata filter ya SQL/Cypher mein todti hai. Recursive retrieval PDF ke tables aur figures jaise child nodes tak graph chalta hai. Small-to-big chhote chunk se match karta hai aur synthesis ko parent chunk deta hai. Sub-question ek sawal ko fan-out karta hai. Eval alag axes: correctness ko reference answer chahiye. Faithfulness: answer retrieved context se entailed hai ya nahi. Context relevancy: woh context sawal ke kaam ka hai ya nahi. Guideline adherence style aur policy hai. Embedding similarity reference se distance hai. High faithfulness low relevancy ke saath chal sakta hai: model galat context ka vafadar hai.

**Decision.** Retrieval miss aur generation miss alag fix hain. Diagnose teen logs se: retrieved ids, kya gold span unmein hai (labeled set), kya answer un chunks se entailed hai.

Gold span absent: retrieval miss. Model "pata nahi" bole to faithfulness high reh sakti hai aur correctness fail. Model weights se bhar de to faithfulness bhi fail. Fix chunking, hybrid, filters, k, rerank. Fine-tune pehle mat karo.

Gold span present, faithfulness fail: generation miss. Context relevancy pass hai, model ne use ignore kiya ya ulta bol diya. Fix prompt, cite-or-abstain, temperature, kabhi format SFT. Re-embed pehle mat karo.

Dono fail: pehle retrieval theek karo, phir generation. LLM-as-judge sasta scorer hai aur judge ka bias inherit karta hai, isliye weekly set pe human slice rakho.

**What breaks.** Text-to-SQL mein galat column name seedha hallucinated query hai. Schema aur few-shot isko bound karte hain. Rerank documents ko batches mein score karta hai, precision ke liye latency leta hai. Query expansion off-topic chunks laati hai. Hybrid do stacks operate karwati hai. Fan-out cost aur non-determinism badhata hai. Parent chunk small-to-big mein noise wapas le aata hai. Stale vectors confidently purana jawab dete hain. Embedding fine-tune retrieval metrics kuch percent hila sakta hai, generation ko knowledge nahi deta.

**Interview.** "Main faithfulness aur relevancy ko alag plot karta hoon. Sahi span prompt mein nahi hai to yeh retrieval bug hai. Sahi span prompt mein hai aur jawab usse agree nahi karta to yeh generation bug hai. Pehle wale pe main index badalta hoon. Dusre pe main prompt ya abstain badalta hoon."

**Book.** Metric definitions aur LlamaIndex evaluator classes Chapter IX, section "RAG - Metrics & Evaluation" mein hain. Notebook flags wahi section ke tutorial mein hain. Notes woh class names aur dataset plumbing replace nahi karti.

## Chapter X — Agents

**Mechanism.** Agent ek RAG call nahi hai. Woh plan likhta hai, tool call karta hai, observation padhta hai, aur loop karta hai. AutoGPT aur BabyAGI style loops goal ko subtasks mein todte hain. Tool access capability badhata hai aur blast radius bhi: browse, code, write. Fixed graph tab kaafi hai jab steps pehle se pata hon. Har iteration ek model call hai. Cap iterations, timeout, aur allowed tools SLO ka hissa hain.

**Decision.** Open loop tab jab steps data pe depend karein aur aap max-iteration aur tool ACL likh sako. Fixed graph tab jab path known ho. Zyada tools routing errors badhate hain. Kam tools surface chhota karte hain.

**What breaks.** Open loop minutes kha sakta hai jab user ek answer expect kare. Plugins aur browsing indirect injection ko tool arguments tak le jaate hain. Early broad agents mehnge aur brittle the. Multimodal document agents coverage badhate hain aur failure modes bhi.

**Interview.** "Agent ko main tab ship karta hoon jab loop bounded ho: max steps, per-tool timeout, aur ek allow-list. Unbounded 'jab tak ho na jaaye' mera cost aur safety dono toda hai."

## Chapter XI — Fine-tuning

**Mechanism.** SFT base model ko input-output pairs pe train karta hai. Woh missing knowledge insert nahi karta. Instruction SFT "continue the text" ko "answer the question" banati hai. Full fine-tune saare weights update karta hai. LoRA pretrained weights freeze rakhta hai aur attention projections pe chhoti low-rank matrices train karta hai: update ΔW ≈ BA, jahan B aur A ka rank bahut chhota hai, trainable share aksar ek percent se bahut kam. Baad mein BA base mein merge ho sakti hai, tab ek hi dense artifact rehta hai. QLoRA base ko frozen 4-bit NF4 mein rakhta hai, kyunki pretrained weights roughly normal distributed hote hain, aur gradients adapters mein jaate hain. Double quantization un scale constants ko bhi quantize karti hai. Paged optimizers training ke memory spikes ko GPU se hata kar page karte hain. Yeh serving wala PagedAttention nahi hai. RLHF ek reward model se preference optimize karta hai. DPO reward model ke bina preference pairs pe seedha policy update karta hai. RLAIF human ki jagah AI feedback use karti hai. Experiment tracking: data version, hyperparams, eval, warna run reproduce nahi hota.

**Decision.** Fine-tune tab jab format, style, ya tool use the gap ho. Facts corpus se aate hain to RAG. Adapter alag rakho jab tenants alag hon aur aap base share karna chahte ho. Merge tab jab serving kernel ek dense weight chahta ho aur aap rollback ke liye purana artifact disk pe rakh sako. QLoRA tab jab GPU memory full 16-bit fine-tune na utha sake. Book ka claim: 65B-class ek 48GB GPU pe, 16-bit full fine-tune ke comparable behavior, memory ke hisaab se. Apne data pe dubara measure karo.

**What breaks.** Narrow SFT brittle, verbose, ya factually galat rehti hai jab base knowledge missing ho. Full fine-tune mehnga hai aur hallucination ka alag metric nahi deta. LoRA full rank jitna expressive nahi. RLHF preference data, reward model, aur training instability maangta hai. Merged artifact sticky hai: agla section rollback ka farq batata hai. CPU fine-tune (AMX jaisi extensions) tab option hai jab GPU na ho. Idle VM ka bill alag se control karna padta hai.

**Interview.** "Main fine-tune se facts nahi daalta. Main LoRA ko tab merge karta hoon jab serving simple chahiye, aur tab tak purana checkpoint loaded rakhta hoon jab tak eval gate pass na ho. NF4 base training memory kaafi hai. Serving latency ka jawab quantization chapter mein hai."

**Book.** NF4 codebook ka quantile construction, double-quant ka exact memory math, aur paper ki error tables is file mein nahi hain. Towards AI, *Building LLMs for Production*, Chapter XI, section "Low-Rank Adaptation (LoRA)", QLoRA / NF4 wala hissa.

## Chapter XII — Deployment and optimization

**Mechanism.** Do phases alag hain. Prefill poora prompt ek saath chalta hai. Wahi weight matrix kai prompt tokens pe reuse hoti hai, isliye prefill aksar compute-bound hota hai. Decode ek naya token hai, phir agla, kyunki token t tab tak pata nahi jab tak token t−1 sample na ho.

Decode memory-bandwidth bound isliye hai: har layer ki weight matrix us step ke liye HBM se on-chip cache mein aani padti hai, chahe aap ek hi token bana rahe hon. 7B fp16 ≈ 7e9 × 2 bytes ≈ 14 GB. A100-class HBM ~2 TB/s ho to sirf weights padhne ki floor ~14/2000 seconds ≈ 7 ms per step, ~140 tokens/s, KV reads aur overhead se pehle. FLOPs us ek token ke liye chhote hain. GPU compute khali baithe, bus busy hai. Isliye ek token aur ek chhota batch aksar similar time lete hain: weights ek baar aate hain, phir unhe kai rows pe apply karna sasta hai.

Continuous batching wahi fact use karti hai. Har step pe scheduler active sequences ki list leta hai. Matmul Y = XW mein W ek baar padha jaata hai aur X ki har row, yaani har in-flight request, ek token aage badhti hai. Jo sequence khatam hui, uska slot agle step se pehle khali ho jaata hai aur nayi request usme aa sakti hai. Static batch sabko sabse lambi sequence tak rok ke rakhta hai. Prefill 4k tokens ka ho to woh decode steps ko stall kar sakta hai. Chunked prefill prompt ko tukdon mein chalaata hai taaki beech mein in-flight decode aur time-to-first-token zinda rahein. KV cache variable length pe fragment hoti hai. PagedAttention use fixed-size blocks mein rakhta hai, virtual memory ki tarah. Yeh QLoRA ke paged optimizers se alag cheez hai.

Quantization weight bytes kaat-ti hai, jo isi bandwidth story ko dheeli karti hai. Teen recipes matmul ko alag tarah chhedti hain.

LLM.int8() activation outliers ko fp16 mein chhodta hai. Matmul do hisson mein tut-ta hai: bulk channels int8 GEMM, outlier channels chhota fp16 GEMM. Outlier columns warna poori row ki quantization error dominate kar dete.

GPTQ weight-only, post-training hai. Har layer pe woh INT4 weights choose karta hai jo calibration batch pe layer output ||WX − ŴX|| ko chhota rakhein. Group size, jaise 128, ek scale share karti hai. Activations fp16 rehti hain. Inference pe weights dequantize hoke fp16 matmul mein jaati hain, ya fused dequant kernel mein. Jeet memory traffic ki hai: 4-bit versus 16-bit, chaar guna kam weight bytes per step. Compute ab bhi aksar fp16 hai.

AWQ pehle activation magnitude se salient channels scale karta hai, phir saari weights uniformly quantize karta hai. Mixed-precision outlier path nahi rakhta, isliye kernel ek dum uniform rehta hai. GPTQ reconstruction error minimize karta hai. AWQ scale choose karta hai taaki bade activations wale weights kam error lein. Dono ko apne calibration ya activation stats chahiye. Scalar quantization har dimension ko bins mein kaat-ti hai aur skewed dimensions pe information khaati hai. Product quantization subvectors ko codebook ids mein badalti hai, nearest-neighbor index ke liye zyada, LLM weight matmul ke liye kam.

Pruning weights hataati hai. Wanda magnitude × activation se choose karta hai, bina retrain. Unstructured zeros general hardware ko speed nahi dete, kyunki dense kernel ab bhi poori matrix padhta hai. Structured pruning poori channels hataati hai, asli speed de sakti hai, compression kam hoti hai.

Speculative decoding bandwidth trick ko reuse karti hai. Chhota draft K tokens propose karta hai. Bada target unhe ek forward mein verify karta hai, kyunki K tokens ka batch bhi weights ko lagbhag ek baar padhta hai. Constant accept probability α aur draft length γ pe expected tokens per target forward ≈ (1 − α^(γ+1)) / (1 − α). Yeh accepted draft tokens plus target ka bonus token hai. Whiteboard sketch, position-independent α assume karke. Asli TAR position pe badalti hai, aur draft ki normal LM accuracy se strongly correlate nahi karti. Draft latency serial hai. Depth us latency ko set karti hai, width kam. Wide shallow draft gehre draft se better ho sakta hai.

Distillation student ko teacher ke outputs ya logits se train karti hai. API pe aksar sirf final token dikhta hai, internals nahi, aur terms competitive training rok sakti hain. On-policy distillation student ke apne samples pe teacher se KL kam karti hai, taaki train aur inference distribution alag na ho jaayein. Static quantization deploy se pehle fix hoti hai. Dynamic runtime pe. Quantization-aware training training ke dauran quantize karti hai.

**Decision.** Per-stream tokens/s = (tokens per step) / (draft time + target step time). Batching aggregate throughput badhati hai kyunki ek weight-read kai requests ko aage dhakeleta hai. Per-stream rate tab girti hai jab step time KV reads se badhe. SLO per stream hai, GPU utilization nahi. INT8/INT4 tab jab weight traffic step time ko dominate kare, aur weekly set plus numeric/ID slice pass ho. Speculative tab jab α itna ho ki expected tokens step time ko 80 tokens/s ke neeche le aayein. Dedicated GPU sustained traffic pe. On-demand token price unpredictable traffic pe. Break-even tokens-per-minute se nikalta hai, list price se nahi.

**What breaks.** Reading-speed target 100–200 ms/token (~5 tokens/s) ek interactive SLO nahi hai. Woh human reading ka reference hai. 40 in-flight streams bina continuous batching ke ek dusre ke peeche lagte hain. α gir jaaye to aap rejected draft pe latency budget kha jaate ho aur per-stream rate SLO ke neeche chali jaati hai. Same open weights, alag provider ya quantization recipe, alag quality aur speed. Llama-2-70B fp16 akele ~130 GB maangta hai. Ek percent accuracy budget assume mat karo.

**Interview.** "Decode pe main weights ko har token pe HBM se padhta hoon, isliye 7B fp16 ~14 GB aur ~2 TB/s pe floor ~7 ms hai. Continuous batching us padhai ko saari in-flight requests pe share karti hai. GPTQ output error fit karke INT4 store karta hai aur fp16 matmul se pehle dequant karta hai. AWQ activation scale karke uniform quantize karta hai. LLM.int8() outlier columns ko alag fp16 GEMM mein rakhta hai. Speculative speedup α aur γ se aata hai, draft ke benchmark score se nahi."

**Book.** Optimum / Intel Neural Compressor ke runnable flags, `optimum-cli` aur GCP pe quantized OPT ka notebook, Chapter XII, tutorial "Deploying a Quantized LLM on a CPU on Google Cloud Platform (GCP)". Notes woh commands replace nahi karti. Distillation ka Gemma walk-through usi chapter ke "Model Distillation and Teacher-Student Models" mein hai. Woh case study hai, mechanism upar kaafi hai.

## Principal system design — internal knowledge assistant

Yeh ek system hai jise upar wale mechanisms pe number chadhane hain. Internal docs, citations ke saath.

**Mechanism.** 2,000 daily active users × 20 queries = 40,000 queries/day. Peak hour din ka ~20% hai: 8,000 queries/hour ≈ 2.2 QPS average us hour mein. Spike plan 8 QPS. Request ~4,000 input tokens (≈3,000 retrieved plus prompt) aur 400 output tokens. SLO: p95 time to first token under 1.0 s, p95 full answer under 5 s, availability 99.9% (~43 minutes/month). Weekly eval: faithfulness failures under 2%. 5 s minus ~1 s TTFT ≈ 4 s decode window, so 400 tokens ≈ 100 tokens/s, floor 80+ tokens/s per stream. 5 tokens/s wala reading-speed target isi answer ko 40–80 s bana deta hai.

KV shape sketch, Mistral-class 7B GQA: 2 (K aur V) × 32 layers × 8 KV heads × 128 dim × 2 bytes ≈ 0.125 MB per token. 4,000 tokens ≈ 0.5 GB per request. 8 QPS × 5 s ≈ 40 in flight → ~20 GB cache. Weights 7B × 2 bytes ≈ 14 GB fp16. 20 + 14 = 34 GB, ek 80 GB GPU pe headroom ke saath, jab tak fragmentation aur activations alag se na khaayein. Paged KV us 20 GB ko variable lengths ke bawajood contiguous waste se bachata hai.

Prefill spike 8 × 4,000 = 32,000 tokens/s. Ek GPU 7B prefill mein roughly 20k–40k tokens/s band mein hota hai. Yeh law nahi, planning band hai, apne kernel pe remeasure karo. 2 GPUs: headroom aur failover. Ek GPU pe prefill spike TTFT ko 1 s ke paar le jaati hai, aur uski maut pe availability 99.9% toot-ti hai.

40 streams ek GPU pe share karti hain to step time sirf 7 ms weight-floor nahi rehta. KV reads batch × context se badhte hain. Whiteboard: target step ~25 ms, shallow draft ~5 ms. Bina speculation ke 1/0.025 = 40 tokens/s per stream, SLO miss. α = 0.75, γ = 4: expected tokens per target forward (1 − 0.75^5) / 0.25 ≈ 3.05. Time per cycle 30 ms. 3.05/0.030 ≈ 100 tokens/s, floor 80 clear. α = 0.4 pe expected ≈ 1.65, 1.65/0.030 ≈ 55 tokens/s, miss, aur rejected tail wahi budget kha jaata hai. Continuous batching yeh 40 steps ko ek weight-read pe rakhti hai. Bina uske 40 serial decodes SLO ko 40 se multiply kar dete hain.

INT8/INT4 weight footprint ~14 GB se ~7 GB ya ~3.5 GB ki taraf le jaate hain, step ka weight-read chhota hota hai. Quality weekly faithfulness set pe aur ek numeric/ID slice pe dubara measure karo. Average accuracy pass ho sakti hai jab serial numbers aur document ids fail hon.

**Decision.** Token volume ≈ 40,000 × 30 × 4,400 ≈ 5.3B tokens/month. 2 dedicated GPUs ≈ $3/hour × ~730 h ≈ $4,400/month. Blended API $0.50 / 1M tokens: 5.3B / 1M × 0.50 ≈ $2,650, planning figure ~$2,600/month. Break-even jab GPU bill API bill se milta hai: $4,400 / $0.50 per 1M ≈ 8.8B tokens/month. Aaj 5.3B uske neeche hai, isliye API sasta hai. Self-host tab jeetta hai jab privacy API ko mana kare, ya volume ~8.8B ke upar chala jaaye. Quantization aur speculative decoding teesri GPU ke bina 80 tokens/s pe jaane ki koshish hain. Woh dono fail hon to agla lever teesri GPU hai, prompt magic nahi.

Rollout: shadow (user ko purana jawab, naya sirf log), phir canary 5% / 25% / 100%. Gate wahi eval set, quantization ke baad 1% quality budget measured. Prompt rollback config hai: agla request purana string padhta hai, VRAM nahi hilti, seconds mein. Merged LoRA ya quantized pack sticky hai: kernel wahi bytes padhta hai jo load hain. Rollback ka matlab purana artifact wapas memory mein. 14 GB reload TTFT ko SLO se bahar le jaata hai aur 99.9% ka budget kha sakta hai. Canary tab tak purana artifact loaded rakhe jab tak gate pass na ho. Uske baad hi unload.

**What breaks.** Retrieval miss: gold span retrieved ids mein nahi, model parametric memory se bhar deta hai. Generation miss: gold span prompt mein hai, faithfulness fail. Stale vectors doc edit ke baad. Quantized model average pe theek, numeric ya ID answers pe toot-a hua. Draft α drop jo 100 tokens/s ko ~55 pe le aaye. Silent provider ya kernel change jo TTFT ko 1 s ke paar le jaaye. Dono GPUs ek saath reload hon to failover khatam.

**Interview.** "40k queries/day, peak ~2.2 QPS, main 8 QPS design karta hoon. 4k in, 400 out, p95 TTFT 1 s, p95 end 5 s, matlab ~80–100 tokens/s per stream. KV 0.125 MB/token se 40 in-flight ≈ 20 GB, weights ≈ 14 GB, 2 GPUs kyunki prefill 32k tokens/s ek GPU ke band ke kinare pe hai. API $2,600, GPUs $4,400, break-even ~8.8B tokens/month, aaj main API pe hoon jab tak privacy na kahe. Speculative tabhi SLO bachati hai jab α × γ step time ko 80 ke upar le jaaye. Prompt ek config flip hai. Weights tab tak do copy rehti hain jab tak faithfulness gate pass na ho."
