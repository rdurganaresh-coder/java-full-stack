[← Back to Dynamic Programming](../../README.md)

# 🧩 #474 — Ones and Zeroes (Python)

## 📖 Problem Statement

You are given an array of binary strings `strs` and two integers `m` and `n`.

Return _the size of the largest subset of`strs` such that there are **at most** _`m` __`0` _'s and_`n` __`1` _'s in the subset_.

A set `x` is a **subset** of a set `y` if all elements of `x` are also elements of `y`.

**Example 1:**
    
    
    **Input:** strs = ["10","0001","111001","1","0"], m = 5, n = 3
    **Output:** 4
    **Explanation:** The largest subset with at most 5 0's and 3 1's is {"10", "0001", "1", "0"}, so the answer is 4.
    Other valid but smaller subsets include {"0001", "1"} and {"10", "1", "0"}.
    {"111001"} is an invalid subset because it contains 4 1's, greater than the maximum of 3.
    

**Example 2:**
    
    
    **Input:** strs = ["10","0","1"], m = 1, n = 1
    **Output:** 2
    **Explanation:** The largest subset is {"0", "1"}, so the answer is 2.
    

**Constraints:**

  * `1 <= strs.length <= 600`
  * `1 <= strs[i].length <= 100`
  * `strs[i]` consists only of digits `'0'` and `'1'`.
  * `1 <= m, n <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0474_OnesAndZeroes_Approach1_test.py`](../../../../../../test/python/dp/lc_0474_ones_and_zeroes/Solution0474_OnesAndZeroes_Approach1_test.py) · [`Solution0474_OnesAndZeroes_Approach2_test.py`](../../../../../../test/python/dp/lc_0474_ones_and_zeroes/Solution0474_OnesAndZeroes_Approach2_test.py) · [`Solution0474_OnesAndZeroes_Approach3_test.py`](../../../../../../test/python/dp/lc_0474_ones_and_zeroes/Solution0474_OnesAndZeroes_Approach3_test.py)

### 🐍 Python 1: ⚡️Solution of the Day || 🎯99.67% Beats || ✅0/1 Knapsack ||💤All in One Solution — [`Solution0474_OnesAndZeroes_Approach1.py`](./Solution0474_OnesAndZeroes_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem is a 0/1 Knapsack variant:

1. Each string s is like an item.

1. It has a cost:

    - zeros = s.count('0')

    - ones = s.count('1')

1. It has a value = 1 (since choosing this string increases the count of strings by 1).

1. You have a two-dimensional capacity constraint:

    - Total zeros ≤ m

    - Total ones ≤ n

1. The goal is to maximize the number of strings you can include.

So, we need to find the largest subset of strs such that the total zeros ≤ m and total ones ≤ n.

**Approach**

There are two versions:

1. # Python Version (Dictionary-based DP)

- It uses a dictionary `(dp)` where keys are `(zeros_used, ones_used)` pairs.

- `dp[(z, o)]` = maximum number of strings that can be formed using exactly z zeros and o ones.

**Algorithm steps**

1. Initialize `dp = {(0, 0): 0}` (0 strings with 0 zeros and 0 ones).

1. For each string:

    - Count `zeros` and `ones`.

    - For every state `(z, o)` already in `dp`, try adding this string (if within limits).

    - Update `new_dp[(z + zeros, o + ones)] = max(existing, dp[(z, o)] + 1)`.

1. After processing all strings, the answer is `max(dp.values())`.

This approach explores all valid combinations of (`zeros, ones) up to (m, n)`.

2. ## JavaScript Version (2D DP array)

This is a more traditional **2D bottom-up DP approach**.

1. `dp[j][k] `= max number of strings that can be formed with j zeros and k ones.

1. For each string:

    - Count its `zeros` and `ones`.

    - Iterate **backward** through `j = M → zeros` and `k = N → ones` (to avoid overwriting results from the same iteration).

    - Update:

    - Finally, `dp[M][N]` contains the answer.

Backward iteration ensures that each string is used at most once **(0/1 knapsack rule)**.

**Complexity**

- Time complexity:
O(L×m×n)

- Space complexity:
O(m×n)

_Explanation source: [original post](https://leetcode.com/problems/ones-and-zeroes/solutions/7340411/)_

```python
class Solution0474_OnesAndZeroes_Approach1:
    def findMaxForm(self, strs: List[str], m: int, n: int) -> int:
        dp = {(0, 0): 0}

        for s in strs:
            ones = 0
            zeroes = 0
            for ch in s:
                if ch == "0":
                    zeroes += 1
                else:
                    ones += 1
            newdp = {}

            for k, v in dp.items():
                prevzeroes, prevones = k
                newzeroes, newones = prevzeroes + zeroes, prevones + ones
                if newzeroes <= m and newones <= n:
                    if (newzeroes, newones) not in dp:
                        newdp[(newzeroes, newones)] = v + 1

                    elif dp[(newzeroes, newones)] < v + 1:
                        newdp[(newzeroes, newones)] = v + 1
            dp.update(newdp)
        return max(dp.values())
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0474_OnesAndZeroes_Approach2.py`](./Solution0474_OnesAndZeroes_Approach2.py)

#### 📝 Explanation

`Code submissinon: Dart lang`

---

**Intuition**

We want to form the largest subset of binary strings such that the total number of zeros and ones in the subset does not exceed given limits `m` and `n`.
This is a **0/1 Knapsack problem**, where each string is an item with:

* “weight” = (number of zeros, number of ones)
* “value” = 1 (because selecting a string counts as one subset element)

We aim to maximize the number of selected strings without exceeding `m` zeros and `n` ones.

---

**Approach**

1. Use **Dynamic Programming (DP)**.
   Create a 2D array `dp[i][j]` that stores the maximum subset size using **at most `i` zeros** and **`j` ones**.
2. For each string:

   * Count zeros and ones.
   * Iterate `i` from `m` down to `zeros` and `j` from `n` down to `ones` in reverse (to prevent reuse of the same string multiple times).
   * Update:
     [
     dp[i][j] = \max(dp[i][j], dp[i - zeros][j - ones] + 1)
     ]
3. Finally, return `dp[m][n]`, which gives the maximum subset size achievable.

---

**Complexity**

* **Time Complexity:** (O(L + M \times N \times K))
  Where:

  * (L) = total characters across all strings (for counting zeros/ones)
  * (M) = `m`, number of zeros allowed
  * (N) = `n`, number of ones allowed
  * (K) = number of strings
    Simplified → (O(K \times M \times N))
* **Space Complexity:** (O(M \times N))

---
Top-down (recursion)

-------
------
Bottom - up

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/ones-and-zeroes/solutions/7340846/)_

```python
class Solution0474_OnesAndZeroes_Approach2:
    def findMaxForm(self, strs, m, n):
        dp = [[0] * (n + 1) for _ in range(m + 1)]

        for s in strs:
            zeros = s.count('0')
            ones = s.count('1')
            for i in range(m, zeros - 1, -1):
                for j in range(n, ones - 1, -1):
                    dp[i][j] = max(dp[i][j], dp[i - zeros][j - ones] + 1)
        return dp[m][n]
```

### 🐍 Python 3: 0/1 Knapsack + HashMap DP | [Python / C++]  — [`Solution0474_OnesAndZeroes_Approach3.py`](./Solution0474_OnesAndZeroes_Approach3.py)

#### 📝 Explanation

**Problem Recap**

You’re given:

* An array of binary strings `strs`
* Two integers `m` and `n`

You need to find the **maximum size of a subset** of `strs` such that:

* The total number of `'0'`s used ≤ `m`
* The total number of `'1'`s used ≤ `n`

Each string can either be **chosen** or **not chosen**, and each choice consumes a certain count of `0`s and `1`s.

In short you’re filling a limited “bag” (of `m` zeros and `n` ones) with as many strings as possible.

**Example 1**

**Input:**

**Output:**

`
4
`

**Explanation:**

The largest subset is:

`
{"10", "0001", "1", "0"}
`

This subset uses `5 zeros` and `3 ones`  exactly within the limits.
Total strings chosen = **4 ✅**

**Example 2**

**Input:**

**Output:**

`
2
`

**Explanation:**

Subset `{ "0", "1" }` uses one zero and one one → total **2 strings**.

**Constraints**

**Naive Thinking (Before the Real Insight)**

At first glance, we might think:

> “Just try all possible subsets and check which one fits within `m` zeros and `n` ones.”

But there’s a catch, the number of subsets grows **exponentially** (`2^len(strs)`),
and with 600 strings, that’s far beyond feasible.

We need something smarter, something that **remembers** previous combinations efficiently.

**Optimized Solution**

> ### **Key Idea**

Each string can be thought of as an *item* with:

* `cost_0 = number of '0's`
* `cost_1 = number of '1's`
* `value = 1` (since adding it increases subset size by 1)

We must choose a subset that **maximizes total value** without exceeding `m` or `n`.

That’s a **2D 0/1 Knapsack Problem**.

But instead of using a full 2D array `dp[m+1][n+1]`,
we use a **hashmap** to store only *reachable states* making it cleaner and memory efficient.

**Algorithm Walkthrough**

We maintain a dictionary `dp`:

Start with:

Then, for every string `s`:

1. Count its `zeroes` and `ones`.
2. For every existing `(used_zeros, used_ones)` in `dp`,
   try adding this string to form a new state `(used_zeros + zeroes, used_ones + ones)`.
3. If it stays within limits, record the new subset size.
4. Merge these new states into `dp`.

---

**How It Works**

Let’s trace the first example:

**Start**

**Process "10"**

* 1 zero, 1 one → fits easily.

**Process "0001"**

* 3 zeros, 1 one
* Try to add it to existing states:

Now `dp` expands to include:

**Continue this for all strings…**

Eventually, the best we can form uses **5 zeros and 3 ones** for a total of **4 strings**.

**Complexity Analysis**

| Step                          | Time                      | Space    |
| ----------------------------- | ------------------------- | -------- |
| Iterating through all strings | O(len(strs) × m × n)      | O(m × n) |
| Sparse storage via dict       | ~Much smaller in practice | —        |

Even for the max constraints (`m = 100, n = 100, strs = 600`),
this runs comfortably.

**Why This Works**

* The hashmap keeps track only of **valid reachable combinations** not the whole grid.
* For each string, we consider adding it **once** (0/1 constraint).
* We iterate backwards implicitly through the state-space, ensuring no string is reused.
* This turns a huge DP table into a compact and efficient state tracker.

**Takeaways**

* This problem is a **beautiful 2D Knapsack** in disguise.
* You don’t always need a giant matrix  a dictionary can encode state transitions neatly.
* “Knapsack” doesn’t always mean “weights”  sometimes it’s just *limits on features*.

---

**In One Line**

> “We pack zeros and ones like weights in a two-dimensional knapsack  but only the clever ones fit.”

_Explanation source: [original post](https://leetcode.com/problems/ones-and-zeroes/solutions/7340403/)_

```python
class Solution0474_OnesAndZeroes_Approach3:
    def findMaxForm(self, strs: List[str], m: int, n: int) -> int:
        dp = {(0, 0): 0}

        for s in strs:
            ones = s.count('1')
            zeroes = s.count('0')
            newdp = {}

            for (prevZeroes, prevOnes), val in dp.items():
                newZeroes, newOnes = prevZeroes + zeroes, prevOnes + ones
                if newZeroes <= m and newOnes <= n:
                    if (newZeroes, newOnes) not in dp or dp[(newZeroes, newOnes)] < val + 1:
                        newdp[(newZeroes, newOnes)] = val + 1

            dp.update(newdp)

        return max(dp.values())
```
