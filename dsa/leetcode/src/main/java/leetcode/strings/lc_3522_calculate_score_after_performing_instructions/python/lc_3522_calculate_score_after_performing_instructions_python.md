[← Back to Strings](../../README.md)

# 🧩 #3522 — Calculate Score After Performing Instructions (Python)

## 📖 Problem Statement

You are given two arrays, `instructions` and `values`, both of size `n`.

You need to simulate a process based on the following rules:

  * You start at the first instruction at index `i = 0` with an initial score of 0.
  * If `instructions[i]` is `"add"`: 
    * Add `values[i]` to your score.
    * Move to the next instruction `(i + 1)`.
  * If `instructions[i]` is `"jump"`: 
    * Move to the instruction at index `(i + values[i])` without modifying your score.



The process ends when you either:

  * Go out of bounds (i.e., `i < 0 or i >= n`), or
  * Attempt to revisit an instruction that has been previously executed. The revisited instruction is not executed.



Return your score at the end of the process.

**Example 1:**

**Input:** instructions = ["jump","add","add","jump","add","jump"], values = [2,1,3,1,-2,-3]

**Output:** 1

**Explanation:**

Simulate the process starting at instruction 0:

  * At index 0: Instruction is `"jump"`, move to index `0 + 2 = 2`.
  * At index 2: Instruction is `"add"`, add `values[2] = 3` to your score and move to index 3. Your score becomes 3.
  * At index 3: Instruction is `"jump"`, move to index `3 + 1 = 4`.
  * At index 4: Instruction is `"add"`, add `values[4] = -2` to your score and move to index 5. Your score becomes 1.
  * At index 5: Instruction is `"jump"`, move to index `5 + (-3) = 2`.
  * At index 2: Already visited. The process ends.



**Example 2:**

**Input:** instructions = ["jump","add","add"], values = [3,1,1]

**Output:** 0

**Explanation:**

Simulate the process starting at instruction 0:

  * At index 0: Instruction is `"jump"`, move to index `0 + 3 = 3`.
  * At index 3: Out of bounds. The process ends.



**Example 3:**

**Input:** instructions = ["jump"], values = [0]

**Output:** 0

**Explanation:**

Simulate the process starting at instruction 0:

  * At index 0: Instruction is `"jump"`, move to index `0 + 0 = 0`.
  * At index 0: Already visited. The process ends.



**Constraints:**

  * `n == instructions.length == values.length`
  * `1 <= n <= 10^5`
  * `instructions[i]` is either `"add"` or `"jump"`.
  * `-10^5 <= values[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3522_CalculateScoreAfterPerformingInstructions_Approach1_test.py`](../../../../../../test/python/strings/lc_3522_calculate_score_after_performing_instructions/Solution3522_CalculateScoreAfterPerformingInstructions_Approach1_test.py) · [`Solution3522_CalculateScoreAfterPerformingInstructions_Approach2_test.py`](../../../../../../test/python/strings/lc_3522_calculate_score_after_performing_instructions/Solution3522_CalculateScoreAfterPerformingInstructions_Approach2_test.py) · [`Solution3522_CalculateScoreAfterPerformingInstructions_Approach3_test.py`](../../../../../../test/python/strings/lc_3522_calculate_score_after_performing_instructions/Solution3522_CalculateScoreAfterPerformingInstructions_Approach3_test.py)

### 🐍 Python 1: 📌✅🥽BEATS💯⚡【C++/Java/Py3/JS】🚀 EASY n CLEAN EXPLANATION⭕💌 — [`Solution3522_CalculateScoreAfterPerformingInstructions_Approach1.py`](./Solution3522_CalculateScoreAfterPerformingInstructions_Approach1.py)

#### 📝 Explanation

**📘 Problem Summary**

You are given two arrays:

- `instructions[]`: array of `"add"` or `"jump"` strings.
- `values[]`: array of integers.

Start from index `0`, and perform operations based on `instructions[i]`:

- If `instructions[i] == "add"`, add `values[i]` to score and move to next index (`i++`).
- If `instructions[i] == "jump"`, move to index `i + values[i]` without adding to score.

Stop if:

- You go out of bounds.
- You revisit an index.

Return the total score.

---

**🧠 Intuition**

We simulate execution of the instruction set using a loop. To avoid infinite loops due to cycles, we keep an `indices[]` array to track whether a particular index has already been executed.

---

**🧩 Approach**

1. Initialize `score = 0` and `i = 0`.
2. Use a boolean array `indices[]` of size `values.size()` to mark visited indices.
3. Loop until:
   - `i` is out of bounds.
   - `indices[i]` is true.
4. If instruction is `"add"`:
   - Add `values[i]` to `score`.
   - Increment `i` by 1.
5. If instruction is `"jump"`:
   - Move `i` to `i + values[i]`.
6. Return final `score`.

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)` — each index is visited at most once.
- **Space Complexity:** `O(n)` — for the `indices` array.

---

**💻 Code Implementations**

---

**✅ Example**

---

---

_Explanation source: [original post](https://leetcode.com/problems/calculate-score-after-performing-instructions/solutions/6669009/)_

```python
class Solution3522_CalculateScoreAfterPerformingInstructions_Approach1:
    def calculateScore(self, instructions: list[str], values: list[int]) -> int:
        score = 0
        indices = [False] * len(values)
        i = 0
        while 0 <= i < len(values) and not indices[i]:
            indices[i] = True
            score += values[i] if instructions[i] == "add" else 0
            i += 1 if instructions[i] == "add" else values[i]
        return score
```

### 🐍 Python 2:  Python3 || simulation || T/S: 98% / 80% — [`Solution3522_CalculateScoreAfterPerformingInstructions_Approach2.py`](./Solution3522_CalculateScoreAfterPerformingInstructions_Approach2.py)

#### 📝 Explanation

Like most other solutions, this solution simulates the process. However, instead of a accumulating visited indices in a set, we overwrite *instructions* to keep track of the indices we have previously visited.

[https://leetcode.com/problems/calculate-score-after-performing-instructions/submissions/1612171357/](https://leetcode.com/problems/calculate-score-after-performing-instructions/submissions/1612171357/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(values)`.

_Explanation source: [original post](https://leetcode.com/problems/calculate-score-after-performing-instructions/solutions/6669031/)_

```python
class Solution3522_CalculateScoreAfterPerformingInstructions_Approach2:
    def calculateScore(self, instructions: List[str], values: List[int]) -> int:

        n, idx, val = len(values), 0, 0

        while 0 <= idx < n and instructions[idx]:
            instr, instructions[idx] = instructions[idx], None

            if instr == 'add':
                val+= values[idx]
                idx+= 1

            else:
                idx+= values[idx]

        return val
```

### 🐍 Python 3: Easy to understand solution with explanation✅✅🔥 — [`Solution3522_CalculateScoreAfterPerformingInstructions_Approach3.py`](./Solution3522_CalculateScoreAfterPerformingInstructions_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are asked to follow a sequence of instructions that either:

- Add a value to the score and move to the next index, or

- Jump to a different index without adding to the score.

To avoid infinite loops, we stop if:

- We go out of bounds

- We revisit an instruction we've already executed

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Start at index i = 0 with score = 0.

2. Use a boolean array visited of size n to remember which instructions we've executed.

3. While i is within bounds and not visited:

    - Mark i as visited.

    - If instructions[i] == "add":

        -  Add values[i] to score

        - Move to the next instruction: i++

    - If instructions[i] == "jump":

      - Move to index i + values[i] (no score update)

4. Stop when we go out of bounds or try to visit an instruction again.

5.  Return the final score.

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/calculate-score-after-performing-instructions/solutions/6668664/)_

```python
class Solution3522_CalculateScoreAfterPerformingInstructions_Approach3:
    def calculateScore(self, instructions: List[str], values: List[int]) -> int:
        n = len(instructions)
        visited = [False] * n
        score = 0
        i = 0

        while 0 <= i < n and not visited[i]:
            visited[i] = True

            if instructions[i] == "jump":
                i += values[i]
            else:
                score += values[i]
                i += 1

        return score
```
