# Context — next session

## Nutanix coding

`playground/interview/nutanix` mein 20 coding problem files hain. High priority tag sirf do pe hai: LRU Cache, aur Group Anagrams (arrays / hash tables).

Verbal walkthrough All Nodes Distance K in Binary Tree se start karna hai. Uspe abhi solution nahi likha.

Alien Dictionary pe kaam ho chuka notes tak: example `["wrt","wrf","er","ett","rftt"]` → `"wertf"`, aur Kahn's steps comment mein hain. Cycle / invalid order wala edge case: result ki length unique letters ke count ke barabar honi chahiye, warna empty string return karo. `alienOrder` abhi implement nahi hai.

## Book question files

Dono scaffolds yahin hain. PDF se koi question extract nahi hua. Harsh baad mein PDFs verbally padhega aur questions ek-ek karke in files mein daalega.

- `building_llms_for_production_questions.md` — Towards AI, *Building LLMs for Production* (Bouchard and Peters), 531 pages. PDF: `Documents/de-prep/Building LLMs for Production.pdf`
- `ai_engineering_questions.md` — Chip Huyen, *AI Engineering: Building Applications with Foundation Models*, O’Reilly, 991 pages. PDF: `Documents/de-prep/AI Engineering by Chip Huyen.pdf`

## Nearby, not this folder

- `playground/RAG/eval_questions.txt` — 10 career-in-AI questions.
- `playground/RAG/generated_questions.text` — ek project-selection question: Ready, Aim, Fire vs Ready, Fire, Aim.

## Progress

Abhi Clone Graph se start. `cloneGraph` abhi TODO hai.

- All Nodes Distance K in Binary Tree — done. Solution usi file mein likha hai.
- Binary Tree Zigzag Level Order — discussed, code nahi. `zigzagLevelOrder` abhi TODO.
- Alien Dictionary — notes tak (`wertf`, Kahn, cycle pe empty string). `alienOrder` implement nahi.
- Clone Graph — current. Abhi start kar rahe hain.

Baaki 15 touch nahi hue: Add Two Numbers, Circular Game Winner, Course Schedule, Decode String, Group Anagrams, Longest Increasing Path in a Matrix, LRU Cache, Merge Intervals, Number of Islands, Reverse Nodes in k-Group, Search in Rotated Sorted Array, Spiral Matrix, Top K Frequent Elements, Trapping Rain Water, Word Break.

## 3Sum

Is session mein discuss hua. `three_sum.java` mein solution abhi nahi hai. `main` pe sirf `// TODO: implement threeSum` hai. Signature file mein likhi nahi.

Problem: integer array `nums` mein saare unique triplets jo zero sum karein. Indexes alag hone chahiye. Duplicate triplets nahi.

Approach: pehle array sort karo. Phir har fixed element ke liye do pointers — left fixed ke turant baad, right end pe. Teenon ka sum zero hai to triplet lo. Sum chhota hai to left aage badhao. Sum bada hai to right peeche lao. Dono pointers pe duplicate values skip karo.

Key insight: same value multiple valid triplets mein aa sakti hai, kyunki woh alag indexes se aati hai. Example `[-1,0,1,2,-1,-4]` mein `-1` do triplets mein hai: `[-1,-1,2]` aur `[-1,0,1]`. Output `[[-1,-1,2],[-1,0,1]]`.
