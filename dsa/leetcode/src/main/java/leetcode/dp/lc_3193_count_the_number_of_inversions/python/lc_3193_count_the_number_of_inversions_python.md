[← Back to Dynamic Programming](../../README.md)

# 🧩 #3193 — Count the Number of Inversions (Python)

## 📖 Problem Statement

You are given an integer `n` and a 2D array `requirements`, where `requirements[i] = [end_i, cnt_i]` represents the end index and the **inversion** count of each requirement.

A pair of indices `(i, j)` from an integer array `nums` is called an **inversion** if:

  * `i < j` and `nums[i] > nums[j]`



Return the number of permutations `perm` of `[0, 1, 2, ..., n - 1]` such that for **all** `requirements[i]`, `perm[0..end_i]` has exactly `cnt_i` inversions.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** n = 3, requirements = [[2,2],[0,0]]

**Output:** 2

**Explanation:**

The two permutations are:

  * `[2, 0, 1]`
    * Prefix `[2, 0, 1]` has inversions `(0, 1)` and `(0, 2)`.
    * Prefix `[2]` has 0 inversions.
  * `[1, 2, 0]`
    * Prefix `[1, 2, 0]` has inversions `(0, 2)` and `(1, 2)`.
    * Prefix `[1]` has 0 inversions.



**Example 2:**

**Input:** n = 3, requirements = [[2,2],[1,1],[0,0]]

**Output:** 1

**Explanation:**

The only satisfying permutation is `[2, 0, 1]`:

  * Prefix `[2, 0, 1]` has inversions `(0, 1)` and `(0, 2)`.
  * Prefix `[2, 0]` has an inversion `(0, 1)`.
  * Prefix `[2]` has 0 inversions.



**Example 3:**

**Input:** n = 2, requirements = [[0,0],[1,0]]

**Output:** 1

**Explanation:**

The only satisfying permutation is `[0, 1]`:

  * Prefix `[0]` has 0 inversions.
  * Prefix `[0, 1]` has no inversions.



**Constraints:**

  * `2 <= n <= 300`
  * `1 <= requirements.length <= n`
  * `requirements[i] = [end_i, cnt_i]`
  * `0 <= end_i <= n - 1`
  * `0 <= cnt_i <= 400`
  * The input is generated such that there is at least one `i` such that `end_i == n - 1`.
  * The input is generated such that all `end_i` are unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3193_CountTheNumberOfInversions_test.py`](../../../../../../test/python/dp/lc_3193_count_the_number_of_inversions/Solution3193_CountTheNumberOfInversions_test.py)

### 🐍 Python 1: DP + Prefix Sum Trick | O(N×M) Time · O(M) Space | Beginner Friendly — [`Solution3193_CountTheNumberOfInversions.py`](./Solution3193_CountTheNumberOfInversions.py)

#### 📝 Explanation

**🎯 Count Inversions with DP + Prefix Sum Trick | Beginner Friendly**

---

**Intuition**

Imagine you are **building a tower floor by floor**. Each time you add a new floor, you decide how many floors below it are "taller" than it — those become your inversions. Instead of building every possible tower and checking at the end, you keep a **running count of how many ways** you can reach exactly `j` inversions after placing `i` floors.

At certain floors (checkpoints), the problem says: *"you must have exactly this many inversions here."* So at those floors, you erase every count except the one you need — forcing all future floors to build only on valid towers.

- **floors** → elements of the permutation
- **inversions at each floor** → `j` in our DP
- **checkpoint floors** → `req_map`
- **running ways** → `prev` and `curr` arrays

---

**Approach**

**🧰 Quick Concepts for Beginners (read this first!)**

**What is a DP array?**
A list where each index stores an answer to a subproblem. Instead of recomputing from scratch, you build on what you already know.
Think of it like a scoreboard — `dp[j]` tracks how many ways you can reach exactly `j` inversions.

**What is the Prefix Sum Trick?**
When you need a sliding window sum, instead of re-adding everything in the window each time, you just add the new element coming in and subtract the old element falling off.
Like a conveyor belt — one item enters, one item leaves, you never recount everything.
Formula: `curr[j] = curr[j-1] + prev[j] - prev[fell_off]`

**What is a req_map?**
A dictionary built from `requirements` so you can check in O(1) whether a given index is a checkpoint.
Example: `[[2,2],[0,0]]` becomes `{2: 2, 0: 0}` meaning index 2 must have exactly 2 inversions.

---

**Step 1 — Build req_map and Handle Edge Case**

    req_map = {end: cnt for end, cnt in requirements}
    if req_map.get(0, 0) != 0:
        return 0

Convert requirements into a dictionary for fast lookup. Index 0 has only 1 element — it can **never** have any inversions. If a requirement says otherwise, the answer is immediately 0.
💡 `req_map.get(0, 0)` means: "give me the value at key 0, or return 0 if the key doesn't exist."

---

**Step 2 — Find Maximum Inversions to Track**

    max_inv = max(req_map.values())

We never need to track more inversions than the maximum required. This keeps our arrays small and fast.

---

**Step 3 — Set Up the Base Case**

    prev = [0] * (max_inv + 1)
    prev[0] = 1

With just 1 element, there are 0 inversions and exactly 1 way to arrange it.
    prev = [1, 0, 0]   for max_inv = 2
            j=0 j=1 j=2

---

**Step 4 — Fill the DP Row by Row**

    for i in range(1, n):
        curr = [0] * (max_inv + 1)

For each new element `i` we place, we create a fresh `curr` row. The new element can add 0, 1, 2, ..., i inversions depending on where we insert it among the existing elements.

---

**Step 5 — Apply the Prefix Sum Trick**

    for j in range(max_inv + 1):
        if j > 0:
            curr[j] = curr[j - 1]
        curr[j] = (curr[j] + prev[j]) % MOD
        fell_off = j - i - 1
        if fell_off >= 0:
            curr[j] = (curr[j] - prev[fell_off] + MOD) % MOD

This is the heart of the solution. Instead of summing i+1 values for every j (slow!), we:
- Start from `curr[j-1]` — the running total so far
- Add `prev[j]` — the new term entering the window on the right
- Subtract `prev[fell_off]` — the old term falling off the left

⚠️ We add `MOD` before taking `% MOD` on the subtraction line to avoid negative numbers.

---

**Step 6 — Enforce Checkpoints**

    if i in req_map:
        required = req_map[i]
        keep = curr[required]
        curr = [0] * (max_inv + 1)
        curr[required] = keep

If index `i` is a checkpoint, the prefix must have exactly `required` inversions.
We save that one value and zero out everything else.

    Before: curr = [1, 2, 2]   required = 2
    After:  curr = [0, 0, 2]   only the valid count survives

---

**Step 7 — Slide Forward and Return**

    prev = curr

    return prev[req_map[n - 1]]

`curr` becomes `prev` for the next iteration — we only keep one row in memory at a time.
Finally we return the count at the last required inversion index.

---

**🛣️ Visual: Tower Building**

    n = 3, requirements = [[2,2],[0,0]]
    req_map = {2: 2, 0: 0},  max_inv = 2

    Initial (i=0):
    prev = [1, 0, 0]
            j=0 j=1 j=2

    i=1 (place 2nd element, window size=2):
    j=0: curr[0] = 0 + prev[0]                  = 1
    j=1: curr[1] = curr[0] + prev[1] - 0        = 1
    j=2: curr[2] = curr[1] + prev[2] - prev[0]  = 1 + 0 - 1 = 0
    curr = [1, 1, 0]   i=1 not in req_map, no zeroing

    i=2 (place 3rd element, window size=3):
    j=0: curr[0] = 0 + prev[0]                  = 1
    j=1: curr[1] = curr[0] + prev[1] - 0        = 1 + 1 = 2
    j=2: curr[2] = curr[1] + prev[2] - prev[-1] = 2 + 0 - 0 = 2
    curr = [1, 2, 2]

    i=2 is in req_map, required = 2
    keep = curr[2] = 2
    curr = [0, 0, 2]   zeroed out!

    Answer = prev[req_map[2]] = prev[2] = 2 ✅

---

**🔁 Approach Comparison Table**

| Approach | Time | Space | Notes |
|---|---|---|---|
| Brute Force | O(n! x n²) | O(n) | Generate all permutations, check each |
| Basic DP | O(n x M x n) | O(n x M) | DP with inner sum loop |
| DP + Prefix Sum (ours) | O(n x M) | O(M) | Sliding window collapses inner loop to O(1) |

---

**Complexity**

- **Time complexity: O(N x M)** — outer loop runs N times, inner loop runs M times, each cell is O(1) thanks to the prefix sum trick
- **Space complexity: O(M)** — we only keep two arrays (`prev` and `curr`) of size M at any time, never the full N x M table

---

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-inversions/solutions/7674397/)_

```python
from typing import List

class Solution3193_CountTheNumberOfInversions:
    def numberOfPermutations(self, n: int, requirements: List[List[int]]) -> int:
        MOD = 10**9 + 7  # take modulo every step to avoid overflow

        req_map = {end: cnt for end, cnt in requirements}  # O(1) lookup for requirements

        if req_map.get(0, 0) != 0:  # index 0 can never have inversions
            return 0

        max_inv = max(req_map.values())  # no need to track beyond max required inversions

        prev = [0] * (max_inv + 1)
        prev[0] = 1  # base case: 1 element, 0 inversions, 1 way

        for i in range(1, n):  # place elements one by one
            curr = [0] * (max_inv + 1)  # fresh row for current prefix

            for j in range(max_inv + 1):
                if j > 0:
                    curr[j] = curr[j - 1]               # carry forward running window total
                curr[j] = (curr[j] + prev[j]) % MOD     # add new term entering the window
                fell_off = j - i - 1
                if fell_off >= 0:
                    curr[j] = (curr[j] - prev[fell_off] + MOD) % MOD  # subtract term leaving the window

            if i in req_map:  # checkpoint: enforce exact inversion count
                required = req_map[i]
                keep = curr[required]
                curr = [0] * (max_inv + 1)
                curr[required] = keep  # zero out everything except required count

            prev = curr  # slide forward, discard old row

        return prev[req_map[n - 1]]  # answer is at the last required inversion count


# Time Complexity: O(N x M)
# Space Complexity: O(M)
# by ar-sayeem [March 20, 2026]
```
