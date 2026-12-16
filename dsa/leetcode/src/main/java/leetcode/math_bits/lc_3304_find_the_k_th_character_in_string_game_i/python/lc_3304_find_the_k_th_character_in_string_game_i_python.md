[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3304 — Find the K-th Character in String Game I (Python)

## 📖 Problem Statement

Alice and Bob are playing a game. Initially, Alice has a string `word = "a"`.

You are given a **positive** integer `k`.

Now Bob will ask Alice to perform the following operation **forever** :

  * Generate a new string by **changing** each character in `word` to its **next** character in the English alphabet, and **append** it to the _original_ `word`.



For example, performing the operation on `"c"` generates `"cd"` and performing the operation on `"zb"` generates `"zbac"`.

Return the value of the `k^th` character in `word`, after enough operations have been done for `word` to have **at least** `k` characters.

**Example 1:**

**Input:** k = 5

**Output:** "b"

**Explanation:**

Initially, `word = "a"`. We need to do the operation three times:

  * Generated string is `"b"`, `word` becomes `"ab"`.
  * Generated string is `"bc"`, `word` becomes `"abbc"`.
  * Generated string is `"bccd"`, `word` becomes `"abbcbccd"`.



**Example 2:**

**Input:** k = 10

**Output:** "c"

**Constraints:**

  * `1 <= k <= 500`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3304_FindTheKThCharacterInStringGameI_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3304_find_the_k_th_character_in_string_game_i/Solution3304_FindTheKThCharacterInStringGameI_Approach1_test.py) · [`Solution3304_FindTheKThCharacterInStringGameI_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3304_find_the_k_th_character_in_string_game_i/Solution3304_FindTheKThCharacterInStringGameI_Approach2_test.py) · [`Solution3304_FindTheKThCharacterInStringGameI_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3304_find_the_k_th_character_in_string_game_i/Solution3304_FindTheKThCharacterInStringGameI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3304_FindTheKThCharacterInStringGameI_Approach1.py`](./Solution3304_FindTheKThCharacterInStringGameI_Approach1.py)

```python
class Solution3304_FindTheKThCharacterInStringGameI_Approach1:
    def kthCharacter(self, k: int) -> str:
        ans = 0
        while k != 1:
            t = k.bit_length() - 1
            if (1 << t) == k:
                t -= 1
            k -= 1 << t
            ans += 1
        return chr(ord("a") + ans)
```

### 🐍 Python 2: bit_ceil -> popcount 1-liner|C++ Py3 beats 100% — [`Solution3304_FindTheKThCharacterInStringGameI_Approach2.py`](./Solution3304_FindTheKThCharacterInStringGameI_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
find b=the least power of 2 such that `k<=b`; `std::bit_ceil` can do the job.
For each operation,  the 1st half is copying chars, the second part is to shift.
It's to find how many times of shifts for k.
In fact counting bits in k-1
C++ & Py3 1-line codes are made.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. if `k==1` return 'a'
2. Initialize `shift=0`
3. Proceed the loop as follows

4. return `'a'+(shift%26)`; in fact `k<=500`, the operation `%26` can be saved.
5. Recursive version is simple.
6. But when shift increases is just some bit of (k-1) is set. why not just count 1s in the binary expression of (k-1) . 1-liner is made.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\log k)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|0ms**

**Recursive version||C++ 0ms**

**1-liner|C++ Python 0ms**

**Solution to [LC 3307. Find the K-th Character in String Game II](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/solutions/6917196/bits-count-for-k-1-operations-1-line-rec-mdud/)**

[Please turn on the English subtiles]

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/solutions/6913038/)_

```python
class Solution3304_FindTheKThCharacterInStringGameI_Approach2:
    def kthCharacter(self, k: int) -> str:
        return chr(97+(k-1).bit_count())
```

### 🐍 Python 3: Python3 || 1 line, bit_count  || 99% / 97% — [`Solution3304_FindTheKThCharacterInStringGameI_Approach3.py`](./Solution3304_FindTheKThCharacterInStringGameI_Approach3.py)

#### 📝 Explanation

Here's the intuition:
- The integer *k* is the number of times an individual character is transformed in the string generation, which corresponds directly to the number of set bits in the binary representation of *k* - 1. (The interested reader will observe this  with few moments of scratch-paper work.)

[https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/submissions/1684426056/](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/submissions/1684426056/)

I could be wrong, but I think that time complexity is *O*(log *N*) and space complexity is *O*(1), in which *N* ~ `k`.

_Explanation source: [original post](https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/solutions/5846352/)_

```python
class Solution3304_FindTheKThCharacterInStringGameI_Approach3:
    def kthCharacter(self, k: int) -> str:

       return ascii_lowercase[(k-1).bit_count()]
```
