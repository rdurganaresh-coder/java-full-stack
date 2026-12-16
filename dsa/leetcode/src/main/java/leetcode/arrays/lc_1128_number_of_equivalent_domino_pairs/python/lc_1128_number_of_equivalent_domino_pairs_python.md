[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1128 — Number of Equivalent Domino Pairs (Python)

## 📖 Problem Statement

Given a list of `dominoes`, `dominoes[i] = [a, b]` is **equivalent to** `dominoes[j] = [c, d]` if and only if either (`a == c` and `b == d`), or (`a == d` and `b == c`) - that is, one domino can be rotated to be equal to another domino.

Return _the number of pairs_`(i, j)`_for which_`0 <= i < j < dominoes.length` _, and_`dominoes[i]`_is**equivalent to** _`dominoes[j]`.

**Example 1:**
    
    
    **Input:** dominoes = [[1,2],[2,1],[3,4],[5,6]]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** dominoes = [[1,2],[1,2],[1,1],[1,2],[2,2]]
    **Output:** 3
    

**Constraints:**

  * `1 <= dominoes.length <= 4 * 10^4`
  * `dominoes[i].length == 2`
  * `1 <= dominoes[i][j] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1128_NumberOfEquivalentDominoPairs_Approach1_test.py`](../../../../../../test/python/arrays/lc_1128_number_of_equivalent_domino_pairs/Solution1128_NumberOfEquivalentDominoPairs_Approach1_test.py) · [`Solution1128_NumberOfEquivalentDominoPairs_Approach2_test.py`](../../../../../../test/python/arrays/lc_1128_number_of_equivalent_domino_pairs/Solution1128_NumberOfEquivalentDominoPairs_Approach2_test.py) · [`Solution1128_NumberOfEquivalentDominoPairs_Approach3_test.py`](../../../../../../test/python/arrays/lc_1128_number_of_equivalent_domino_pairs/Solution1128_NumberOfEquivalentDominoPairs_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1128_NumberOfEquivalentDominoPairs_Approach1.py`](./Solution1128_NumberOfEquivalentDominoPairs_Approach1.py)

```python
class Solution1128_NumberOfEquivalentDominoPairs_Approach1:
    def numEquivDominoPairs(self, dominoes: List[List[int]]) -> int:
        num = [0] * 100
        ret = 0
        for x, y in dominoes:
            val = x * 10 + y if x <= y else y * 10 + x
            ret += num[val]
            num[val] += 1
        return ret
```

### 🐍 Python 2: ☢️📌✅ CANTOR PAIRING 🧩⭕HASHING⚡ || DEEP INSIGHT💸 n EXPLANATION 💟|| BEATS 💯【C++/Py3/Java/JS】 — [`Solution1128_NumberOfEquivalentDominoPairs_Approach2.py`](./Solution1128_NumberOfEquivalentDominoPairs_Approach2.py)

#### 📝 Explanation

**📘 Problem Summary and Core Logic**

We are tasked with finding the number of pairs of equivalent dominoes in a list, where each domino is represented as `dominoes[i] = [a, b]`. Two dominoes are **equivalent** if one can be rotated to match the other: `[a, b]` is equivalent to `[c, d]` if either `[a, b] == [c, d]` or `[a, b] == [d, c]` (i.e., `[a, b]` matches `[c, d]` or `[d, c]` after rotation). We need to count pairs `(i, j)` where `0 <= i < j < dominoes.length` and `dominoes[i]` is equivalent to `dominoes[j]`.

**Core Logic We Will Operate On**

Since we need to find pairs of dominoes that are the same (considering rotation), the key challenge is to **identify when two dominoes are equivalent** and count how many such pairs exist. For example:
- `[1,2]` and `[2,1]` are equivalent because rotating `[1,2]` gives `[2,1]`.
- `[1,2]` and `[1,2]` are equivalent because they are identical.
- `[1,2]` and `[3,4]` are not equivalent.

To solve this, we need a way to **normalize** each domino so that equivalent dominoes (like `[a, b]` and `[b, a]`) produce the same unique identifier. Once we have this identifier, we can group equivalent dominoes together and count pairs efficiently.

**Why We Need a Unique Identifier**

- If we can map `[a, b]` and `[b, a]` to the same value, we can use a hash map to count how many times each "type" of domino appears.
- For each domino, the number of pairs it forms with previously seen equivalent dominoes is equal to the frequency of that domino type so far.
- This allows us to count pairs in a single pass without comparing every domino with every other domino.

**Introducing Cantor Pairing as the Main Technique**

To create a unique identifier for each domino, we’ll use the **Cantor Pairing Function**, a mathematical technique that maps two integers `(x, y)` to a single unique integer. Here’s how we’ll apply it:
- For a domino `[a, b]`, compute `x = min(a, b)` and `y = max(a, b)` to normalize it (so `[a, b]` and `[b, a]` map to the same `(x, y)`).
- Use the Cantor Pairing formula to map `(x, y)` to a unique integer, which we’ll use as a key in a hash map.
- This ensures that equivalent dominoes are grouped together, regardless of rotation.

**Why Cantor Pairing?**

- **Uniqueness**: The Cantor Pairing function guarantees that each pair `(x, y)` maps to a unique integer, avoiding collisions between different domino types.
- **Simplicity**: It’s a lightweight mathematical operation that doesn’t require storing arrays or complex data structures as keys.
- **Efficiency**: It allows us to use a hash map with integer keys, which is fast and memory-efficient.

**Cantor Pairing Formula**

For two integers `x` and `y`, the Cantor Pairing function is:

- First, compute `sum = x + y`.
- Then, compute `(sum * (sum + 1)) / 2`, which represents the number of pairs whose sum is less than `x + y` (a triangular number).
- Add `y` as an offset to distinguish pairs with the same sum but different values.
This formula ensures that each `(x, y)` pair maps to a unique integer.

**Example of Cantor Pairing**

- For `[1,2]`:
  - `x = min(1, 2) = 1`, `y = max(1, 2) = 2`.
  - `sum = 1 + 2 = 3`.
  - `(sum * (sum + 1)) / 2 + y = (3 * 4) / 2 + 2 = 6 + 2 = 8`.
- For `[2,1]`:
  - `x = min(2, 1) = 1`, `y = max(2, 1) = 2`.
  - Same as above, Cantor value = `8`.
- For `[1,1]`:
  - `x = min(1, 1) = 1`, `y = max(1, 1) = 1`.
  - `sum = 1 + 1 = 2`.
  - `(2 * (2 + 1)) / 2 + 1 = (2 * 3) / 2 + 1 = 3 + 1 = 4`.

Since `1 <= a, b <= 9`, the Cantor values are small and safe to compute, even with `long long` in languages like C++.

**How We’ll Use Cantor Pairing**

- Compute the Cantor value for each domino to normalize it.
- Use a hash map to store the frequency of each Cantor value (i.e., each domino type).
- For each domino, add the current frequency of its Cantor value to the total count (representing pairs with previous equivalent dominoes), then increment the frequency.

This approach simplifies the problem into a **frequency counting** task, making it both intuitive and efficient.

---

**🧩 Approach**

We’ll use a hash map to group equivalent dominoes by their Cantor Pairing value and count pairs incrementally.

**Step 1: Define the Cantor Pairing Function**

- For a domino `[a, b]`, compute `x = min(a, b)` and `y = max(a, b)`.
- Apply the Cantor Pairing formula to get a unique integer.

**Step 2: Initialize Variables**

- `count`: Total number of equivalent pairs (starts at `0`).
- `freq`: A hash map where the key is the Cantor Pairing value and the value is the frequency of that domino type.

**Step 3: Process Each Domino**

- For each domino `[a, b]`:
  - Compute its Cantor Pairing value.
  - Add `freq[pairValue]` to `count` (number of pairs with previous equivalent dominoes).
  - Increment `freq[pairValue]`.

**Step 4: Return the Result**

- Return `count`.

**Edge Cases**

- **Single Domino**: If `dominoes.length == 1`, `count = 0` (no pairs).
- **All Same Dominoes**: If all dominoes are `[1,1]`, we correctly count `k * (k-1) / 2` pairs incrementally.
- **Small Range**: Since `a, b <= 9`, Cantor values are small and safe.

---

**🖼️ Canvas Visualization**

**⏱️ Complexity**

**Time Complexity: O(n)**

- Computing the Cantor Pairing value is O(1)
 We process n dominoes, and each hash map operation is O(1) on average.

**Space Complexity: O(1)**

The hash map stores at most 9 * (9+1) / 2 = 45 unique domino types (since a, b <= 9), making it effectively constant space.

**💻 Code Implementation**

**✅ Example Walkthrough**

**🛠️ Deep Workaround Thinking Process**

**Initial Thought Process**

**Brute Force:** Compare each pair of dominoes (O(n^2)), checking if they are equivalent. Too slow for n <= 4 * 10^4.

**Normalization:** Realize that [a, b] and [b, a] should be treated as the same. Sorting the numbers ([min, max]) can normalize them.

**Hash Map:** Use a hash map to count frequencies of normalized dominoes. The challenge is creating a key for [min, max].
Cantor Pairing: Discover Cantor Pairing as an elegant way to map (min, max) to a unique integer, simplifying the hash map key.

**Refining the Logic**

**Why Incremental Counting?** Adding freq[pairValue] to count for each domino efficiently counts pairs without needing a final k * (k-1) / 2 computation.

**Why Cantor Pairing Over Other Methods?** It’s more efficient than using an array [min, max] as a key, especially in languages where array keys are slow (e.g., JavaScript).

**Edge Cases:**
Single domino → no pairs.
All dominoes same → correctly counts pairs.
Small range of a, b ensures Cantor values are safe.

_Explanation source: [original post](https://leetcode.com/problems/number-of-equivalent-domino-pairs/solutions/6712386/)_

```python
class Solution1128_NumberOfEquivalentDominoPairs_Approach2:
    def cantor_pair(self, a: int, b: int) -> int:
        x, y = min(a, b), max(a, b)
        sum_xy = x + y
        return (sum_xy * (sum_xy + 1)) // 2 + y

    def numEquivDominoPairs(self, dominoes: List[List[int]]) -> int:
        count = 0
        freq = {}
        for a, b in dominoes:
            pair_value = self.cantor_pair(a, b)
            count += freq.get(pair_value, 0)
            freq[pair_value] = freq.get(pair_value, 0) + 1
        return count
```

### 🐍 Python 3: 🎯 Count Equivalent Domino Pairs — Efficient Pair Grouping! — [`Solution1128_NumberOfEquivalentDominoPairs_Approach3.py`](./Solution1128_NumberOfEquivalentDominoPairs_Approach3.py)

#### 📝 Explanation

**💡 Intuition**

Two dominoes are considered equivalent if they have the same values regardless of the order, i.e., `[a, b]` is equivalent to `[b, a]`. So, we normalize each domino by sorting the two values and use a map to count how many times each normalized domino appears.

---

**⚙️ Approach**

1. For each domino, we normalize it such that the smaller value comes first (i.e., `(min(a,b), max(a,b))`).
2. Use a map to count the frequency of each normalized pair.
3. For each frequency count `f`, the number of equivalent pairs is `f * (f - 1) / 2` (combinatorics: choosing 2 out of `f`).
4. Sum all such values and return the total.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n)$$ — We traverse the list once and compute pairwise frequencies.
- **Space complexity:** $$O(n)$$ — Hash map stores up to `n` unique domino types.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/number-of-equivalent-domino-pairs/solutions/6712534/)_

```python
class Solution1128_NumberOfEquivalentDominoPairs_Approach3:
    def numEquivDominoPairs(self, dominoes):
        from collections import defaultdict
        count_map = defaultdict(int)
        count = 0
        for a, b in dominoes:
            key = tuple(sorted((a, b)))
            count_map[key] += 1
        for freq in count_map.values():
            count += freq * (freq - 1) // 2
        return count
```
