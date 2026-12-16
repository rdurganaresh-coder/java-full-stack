[← Back to Dynamic Programming](../../README.md)

# 🧩 #3335 — Total Characters in String After Transformations I (Python)

## 📖 Problem Statement

You are given a string `s` and an integer `t`, representing the number of **transformations** to perform. In one **transformation** , every character in `s` is replaced according to the following rules:

  * If the character is `'z'`, replace it with the string `"ab"`.
  * Otherwise, replace it with the **next** character in the alphabet. For example, `'a'` is replaced with `'b'`, `'b'` is replaced with `'c'`, and so on.



Return the **length** of the resulting string after **exactly** `t` transformations.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "abcyy", t = 2

**Output:** 7

**Explanation:**

  * **First Transformation (t = 1)** : 
    * `'a'` becomes `'b'`
    * `'b'` becomes `'c'`
    * `'c'` becomes `'d'`
    * `'y'` becomes `'z'`
    * `'y'` becomes `'z'`
    * String after the first transformation: `"bcdzz"`
  * **Second Transformation (t = 2)** : 
    * `'b'` becomes `'c'`
    * `'c'` becomes `'d'`
    * `'d'` becomes `'e'`
    * `'z'` becomes `"ab"`
    * `'z'` becomes `"ab"`
    * String after the second transformation: `"cdeabab"`
  * **Final Length of the string** : The string is `"cdeabab"`, which has 7 characters.



**Example 2:**

**Input:** s = "azbk", t = 1

**Output:** 5

**Explanation:**

  * **First Transformation (t = 1)** : 
    * `'a'` becomes `'b'`
    * `'z'` becomes `"ab"`
    * `'b'` becomes `'c'`
    * `'k'` becomes `'l'`
    * String after the first transformation: `"babcl"`
  * **Final Length of the string** : The string is `"babcl"`, which has 5 characters.



**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.
  * `1 <= t <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1_test.py`](../../../../../../test/python/dp/lc_3335_total_characters_in_string_after_transformations_i/Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1_test.py) · [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2_test.py`](../../../../../../test/python/dp/lc_3335_total_characters_in_string_after_transformations_i/Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2_test.py) · [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3_test.py`](../../../../../../test/python/dp/lc_3335_total_characters_in_string_after_transformations_i/Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1.py`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1.py)

```python
class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach1:
    def lengthAfterTransformations(self, s: str, t: int) -> int:
        mod = 10**9 + 7
        cnt = [0] * 26
        for ch in s:
            cnt[ord(ch) - ord("a")] += 1
        for round in range(t):
            nxt = [0] * 26
            nxt[0] = cnt[25]
            nxt[1] = (cnt[25] + cnt[0]) % mod
            for i in range(2, 26):
                nxt[i] = cnt[i - 1]
            cnt = nxt
        ans = sum(cnt) % mod
        return ans
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2.py`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2.py)

#### 📝 Explanation

----
----

---

**🔍 **Intuition**

Each character in the string can transform over `t` steps:

* Characters `'a'` to `'y'` move to the next character in the alphabet.
* `'z'` splits into both `'a'` and `'b'`.

We aim to compute the **total length of the resulting string** after applying these transformation rules `t` times.

---

**🧭 **Approach**

1. **Count Characters:**
   Initialize an array `cnt` to hold counts of each character (from `'a'` to `'z'`) in the input string.

2. **Apply Transformations `t` Times:**
   For each transformation:

   * Create a temporary array `tmp` to hold updated counts.
   * For every character:

     * If it’s `'z'` (i = 25), it becomes both `'a'` (i = 0) and `'b'` (i = 1).
     * Otherwise, the character shifts forward (i → i+1).
   * Update `cnt` to the transformed counts.

3. **Calculate Final Length:**
   Sum all values in `cnt` modulo `1e9+7` to get the length of the final string.

**Dry Run Example:**
For `s = "az"` and `t = 1`:

* Initial counts: `'a'`: 1, `'z'`: 1
* After 1 transformation:

  * `'a'` → `'b'`
  * `'z'` → `'a'` and `'b'`
* Final string: `'b'`, `'a'`, `'b'` → length = 3

---

**⏱️ **Complexity**

* **Time complexity:** `O(t * 26)`
  Each transformation step processes 26 characters, repeated `t` times.

* **Space complexity:** `O(26)`
  Constant space for character counts and temporary array.

---

---

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-i/solutions/6739739/)_

```python
class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach2:
    def lengthAfterTransformations(self, s: str, t: int) -> int:
        MOD = 1000000007
        cnt = [0] * 26

        for char in s:
            cnt[ord(char) - ord('a')] += 1

        for _ in range(t):
            tmp = [0] * 26
            for i in range(26):
                if i == 25:
                    tmp[0] = (tmp[0] + cnt[i]) % MOD
                    tmp[1] = (tmp[1] + cnt[i]) % MOD
                else:
                    tmp[i + 1] = (tmp[i + 1] + cnt[i]) % MOD
            cnt = tmp

        return sum(cnt) % MOD
```

### 🐍 Python 3: ✅ Five Simple Lines of Code — [`Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3.py`](./Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3.py)

#### 📝 Explanation

**Code #1 - Five Lines**

Time complexity: $$O(n+t)$$. Space complexity: $$O(26)$$.

**Code #2 - Two Lines**

Time complexity: $$O(n+26*t)$$. Space complexity: $$O(26)$$.

_Explanation source: [original post](https://leetcode.com/problems/total-characters-in-string-after-transformations-i/solutions/6737303/)_

```python
class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3:
    def lengthAfterTransformations(self, s: str, t: int) -> int:
        q = deque(itemgetter(*ascii_lowercase)(Counter(s)))
        for _ in range(t):
            q.appendleft(q.pop())
            q[1] += q[0]

        return sum(q)%(10**9+7)
```
