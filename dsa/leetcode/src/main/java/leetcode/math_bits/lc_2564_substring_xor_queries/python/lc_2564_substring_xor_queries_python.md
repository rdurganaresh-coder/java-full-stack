[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2564 — Substring XOR Queries (Python)

## 📖 Problem Statement

You are given a **binary string** `s`, and a **2D** integer array `queries` where `queries[i] = [first_i, second_i]`.

For the `i^th` query, find the **shortest substring** of `s` whose **decimal value** , `val`, yields `second_i` when **bitwise XORed** with `first_i`. In other words, `val ^ first_i == second_i`.

The answer to the `i^th` query is the endpoints (**0-indexed**) of the substring `[left_i, right_i]` or `[-1, -1]` if no such substring exists. If there are multiple answers, choose the one with the **minimum** `left_i`.

_Return an array_ `ans` _where_ `ans[i] = [left_i, right_i]` _is the answer to the_ `i^th` _query._

A **substring** is a contiguous non-empty sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "101101", queries = [[0,5],[1,2]]
    **Output:** [[0,2],[2,3]]
    **Explanation:** For the first query the substring in range [0,2] is **"101"** which has a decimal value of **5** , and **5 ^ 0 = 5** , hence the answer to the first query is [0,2]. In the second query, the substring in range [2,3] is **"11",** and has a decimal value of **3** , and **3 ^ 1 = 2**. So, [2,3] is returned for the second query. 
    
    

**Example 2:**
    
    
    **Input:** s = "0101", queries = [[12,8]]
    **Output:** [[-1,-1]]
    **Explanation:** In this example there is no substring that answers the query, hence [-1,-1] is returned.
    

**Example 3:**
    
    
    **Input:** s = "1", queries = [[4,5]]
    **Output:** [[0,0]]
    **Explanation:** For this example, the substring in range [0,0] has a decimal value of **1** , and **1 ^ 4 = 5**. So, the answer is [0,0].
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= queries.length <= 10^5`
  * `0 <= first_i, second_i <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2564_SubstringXorQueries_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2564_substring_xor_queries/Solution2564_SubstringXorQueries_Approach1_test.py) · [`Solution2564_SubstringXorQueries_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2564_substring_xor_queries/Solution2564_SubstringXorQueries_Approach2_test.py)

### 🐍 Python 1: The Algebraic Re-framing: Fixed-Target Signal Search — [`Solution2564_SubstringXorQueries_Approach1.py`](./Solution2564_SubstringXorQueries_Approach1.py)

#### 📝 Explanation

**Intuition**

The condition val ^ firsti == secondi can be algebraically rearranged. By the self-inverse property of XOR in $GF(2)$:

$$val = first_i \oplus second_i$$

This transforms every query from a dynamic XOR search into a static **Signal Value Recovery** problem. We just need to find the first and shortest occurrence of a specific integer $V$ in the binary string $s$.

**Approach**

**1. The "Bandwidth" Constraint**

A key insight from communication theory is the limit of the "channel." Since the queries involve integers (typically 32-bit), the substring we are looking for can have a maximum length of **30 to 32 characters**. Any substring longer than 30 bits would represent a value greater than $10^9$, which exceeds the standard integer range for these types of problems.

This effectively turns a potentially $O(N^2)$ problem into a **Windowed Scan**.

**2. The Index Mapping**

In Blunk's paper, a variety is understood by looking at the action of the Galois group on specific coordinates. Here, we can pre-calculate the "coordinates" (start and end indices) of every possible signal value $V$ that appears in the string $s$.

Instead of searching for each query, we perform a single **Linear Sweep** of the string with a sliding window, mapping each unique decimal value to its shortest and leftmost occurrence.

**Code: Windowed Pre-computation**

By scanning the string once and storing the results in a hash map, we achieve $O(N \cdot 30)$ pre-computation and $O(1)$ query response.

**What are the Academic Pivots here**

1. **Algebraic Substitution**: We immediately simplified the problem by transforming the XOR equation into a direct search target ($V = f_i \oplus s_i$).
2. **Complexity Compression**: By recognizing the 30-bit "Bandwidth" limit, we avoided a naive $O(Q \cdot N)$ or $O(N^2)$ approach, arriving at $O(N \cdot 30 + Q)$.
3. **Signal vs. Noise**: In Couch's terms, we are "filtering" the string $s$ into a lookup table of significant pulses (decimal values). Once the spectrum is mapped, looking up a frequency (query) is trivial.

_Explanation source: [original post](https://leetcode.com/problems/substring-xor-queries/solutions/7850376/)_

```python
class Solution2564_SubstringXorQueries_Approach1:
    def substringXorQueries(self, s: str, queries: List[List[int]]) -> List[List[int]]:
        # Map to store the best [left, right] for each decimal value
        # This is our "Algebraic Look-up Table"
        signal_map = {}
        n = len(s)

        # We only need to check windows up to 30 bits (max integer range)
        # This is our "Bandwidth" limit
        for length in range(1, 31):
            for left in range(n - length + 1):
                right = left + length - 1
                substring = s[left : right + 1]

                # Convert signal to decimal
                val = int(substring, 2)

                # We want the shortest (length-based loop handles this) 
                # and the leftmost (the if-not-in handles this)
                if val not in signal_map:
                    signal_map[val] = [left, right]

            # Optimization: If the string is all '0' and '1', we don't need 
            # to re-scan long windows if they've all been filled.

        # Step 2: Solve queries in O(1) by recovering the pre-mapped signal
        results = []
        for first, second in queries:
            target = first ^ second
            results.append(signal_map.get(target, [-1, -1]))

        return results
```

### 🐍 Python 2: 🔥 Bitwise Brilliance: XOR + Substrings = Magic! 🧠⚡ — [`Solution2564_SubstringXorQueries_Approach2.py`](./Solution2564_SubstringXorQueries_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

We need to quickly answer multiple XOR queries on a binary string. Observing that the maximum value of XOR for integers ≤ $10^9$ can be represented in 30 bits, we can **precompute all substrings up to 30 bits** and store the **first occurrence** of each number in a map.

---

**🔍 Approach**

* Iterate through the string and for every position `l`, try to create numbers from substrings ending at most 30 positions away.
* Skip substrings starting with `'0'` after the first occurrence of 0.
* Store the value and its `[start, end]` index in a hashmap if not already present.
* For each query `[a, b]`, compute `target = a ^ b`.

  * If `target` is found in the hashmap, return its corresponding index range.
  * Else return `[-1, -1]`.

---

**⏱️ Complexity**

* **Time complexity:** $O(n ⋅ 30 + q)$
  For every index in the string, we consider only up to 30 characters, and each query is answered in $O(1)$.

* **Space complexity:** $O(n)$
  A map is used to store substrings and their corresponding positions.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/substring-xor-queries/solutions/6985981/)_

```python
class Solution2564_SubstringXorQueries_Approach2:
    def substringXorQueries(self, s: str, queries: List[List[int]]) -> List[List[int]]:
        hmap = {}
        n = len(s)

        for l in range(n):
            if s[l] == '0':
                if 0 not in hmap:
                    hmap[0] = [l, l]
                continue

            num = 0
            for r in range(l, min(n, l + 30)):
                num = (num << 1) | int(s[r])
                if num not in hmap:
                    hmap[num] = [l, r]

        res = []
        for a, b in queries:
            target = a ^ b
            res.append(hmap.get(target, [-1, -1]))
        return res
```
