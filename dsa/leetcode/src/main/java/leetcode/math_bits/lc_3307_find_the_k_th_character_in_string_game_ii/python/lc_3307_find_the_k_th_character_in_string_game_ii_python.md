[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3307 — Find the K-th Character in String Game II (Python)

## 📖 Problem Statement

Alice and Bob are playing a game. Initially, Alice has a string `word = "a"`.

You are given a **positive** integer `k`. You are also given an integer array `operations`, where `operations[i]` represents the **type** of the `i^th` operation.

Now Bob will ask Alice to perform **all** operations in sequence:

  * If `operations[i] == 0`, **append** a copy of `word` to itself.
  * If `operations[i] == 1`, generate a new string by **changing** each character in `word` to its **next** character in the English alphabet, and **append** it to the _original_ `word`. For example, performing the operation on `"c"` generates `"cd"` and performing the operation on `"zb"` generates `"zbac"`.



Return the value of the `k^th` character in `word` after performing all the operations.

**Note** that the character `'z'` can be changed to `'a'` in the second type of operation.

**Example 1:**

**Input:** k = 5, operations = [0,0,0]

**Output:** "a"

**Explanation:**

Initially, `word == "a"`. Alice performs the three operations as follows:

  * Appends `"a"` to `"a"`, `word` becomes `"aa"`.
  * Appends `"aa"` to `"aa"`, `word` becomes `"aaaa"`.
  * Appends `"aaaa"` to `"aaaa"`, `word` becomes `"aaaaaaaa"`.



**Example 2:**

**Input:** k = 10, operations = [0,1,0,1]

**Output:** "b"

**Explanation:**

Initially, `word == "a"`. Alice performs the four operations as follows:

  * Appends `"a"` to `"a"`, `word` becomes `"aa"`.
  * Appends `"bb"` to `"aa"`, `word` becomes `"aabb"`.
  * Appends `"aabb"` to `"aabb"`, `word` becomes `"aabbaabb"`.
  * Appends `"bbccbbcc"` to `"aabbaabb"`, `word` becomes `"aabbaabbbbccbbcc"`.



**Constraints:**

  * `1 <= k <= 10^14`
  * `1 <= operations.length <= 100`
  * `operations[i]` is either 0 or 1.
  * The input is generated such that `word` has **at least** `k` characters after all operations.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3307_FindTheKThCharacterInStringGameIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3307_find_the_k_th_character_in_string_game_ii/Solution3307_FindTheKThCharacterInStringGameIi_Approach1_test.py) · [`Solution3307_FindTheKThCharacterInStringGameIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3307_find_the_k_th_character_in_string_game_ii/Solution3307_FindTheKThCharacterInStringGameIi_Approach2_test.py) · [`Solution3307_FindTheKThCharacterInStringGameIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3307_find_the_k_th_character_in_string_game_ii/Solution3307_FindTheKThCharacterInStringGameIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3307_FindTheKThCharacterInStringGameIi_Approach1.py`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach1.py)

```python
class Solution3307_FindTheKThCharacterInStringGameIi_Approach1:
    def kthCharacter(self, k: int, operations: List[int]) -> str:
        ans = 0
        while k != 1:
            t = k.bit_length() - 1
            if (1 << t) == k:
                t -= 1
            k -= 1 << t
            if operations[t]:
                ans += 1
        return chr(ord("a") + (ans % 26))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3307_FindTheKThCharacterInStringGameIi_Approach2.py`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach2.py)

```python
class Solution3307_FindTheKThCharacterInStringGameIi_Approach2:
    def kthCharacter(self, k: int, operations: List[int]) -> str:
        ans = 0
        k -= 1
        for i in range(k.bit_length() - 1, -1, -1):
            if (k >> i) & 1:
                ans += operations[i]
        return chr(ord("a") + (ans % 26))
```

### 🐍 Python 3: O(n) Time, O(1) Space — No String Build! 🚀 || Python 100% beat — [`Solution3307_FindTheKThCharacterInStringGameIi_Approach3.py`](./Solution3307_FindTheKThCharacterInStringGameIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We start with a string `word = "a"`, and for each operation, we:

- Generate a new string by shifting every character in word to the next letter (with `'z' → 'a'`)

- Append that new string to the end of word

After repeating this process multiple times, the string becomes very large — it doubles in size with each operation.

Instead of building the full string (which is inefficient), we want to trace back how many times the `k-th` character has been shifted from `'a'`.

---

**Approach**

<!-- Describe your approach to solving the problem. -->
Each operation either applies a shift or not:

- If `operations[i] == 1`, it means that characters in the right half are shifted by +1

- If `operations[i] == 0`, no change

At each level:

- If `k` is in the ***left half***, we move to the previous level without any change

- If `k` is in the ***right half***, we subtract the left half size and count a shift if `operations[i] == 1`

We continue this until we reach the original `'a'`, and apply all the counted shifts to it.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We loop through the operations once from end to start.
- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
We use only a few integer variables for counting.

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/solutions/6914906/)_

```python
class Solution3307_FindTheKThCharacterInStringGameIi_Approach3:
    def kthCharacter(self, k: int, operations: List[int]) -> str:
        cnt = 0
        n = len(operations)
        length = pow(2, n-1)
        for i in range(n-1, -1, -1):
            if k > length:
                k -= length
                if operations[i] == 1:
                    cnt += 1
            length //= 2
        return chr(ord('a') + (cnt % 26))
```
