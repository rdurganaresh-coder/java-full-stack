[← Back to Strings](../../README.md)

# 🧩 #686 — Repeated String Match (Python)

## 📖 Problem Statement

You are given two strings `a` and `b`​​​​​​​ consisting of lowercase English letters​​​​​​​.

Return the **minimum** number of times you should repeat string `a` so that string `b` is a **substring** of it. If it is **impossible** for `b`​​​​​​ to be a substring of `a` after repeating it, return -1.

**Note:** string `"abc"` repeated 0 times is `""`, repeated 1 time is `"abc"` and repeated 2 times is `"abcabc"`.

A **subarray** is a contiguous sequence of elements within an array. 

**Example 1:**
    
    
    **Input:** a = "abcd", b = "cdabcdab"
    **Output:** 3
    **Explanation:** We return 3 because by repeating a three times "ab**cdabcdab** cd", b is a substring of it.
    

**Example 2:**
    
    
    **Input:** a = "a", b = "aa"
    **Output:** 2
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^4`
  * `a` and `b` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0686_RepeatedStringMatch_Approach1_test.py`](../../../../../../test/python/strings/lc_0686_repeated_string_match/Solution0686_RepeatedStringMatch_Approach1_test.py) · [`Solution0686_RepeatedStringMatch_Approach2_test.py`](../../../../../../test/python/strings/lc_0686_repeated_string_match/Solution0686_RepeatedStringMatch_Approach2_test.py) · [`Solution0686_RepeatedStringMatch_Approach3_test.py`](../../../../../../test/python/strings/lc_0686_repeated_string_match/Solution0686_RepeatedStringMatch_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0686_RepeatedStringMatch_Approach1.py`](./Solution0686_RepeatedStringMatch_Approach1.py)

```python
class Solution0686_RepeatedStringMatch_Approach1(object):
    def repeatedStringMatch(self, A, B):
        q = (len(B) - 1) // len(A) + 1
        for i in range(2):
            if B in A * (q+i): return q+i
        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0686_RepeatedStringMatch_Approach2.py`](./Solution0686_RepeatedStringMatch_Approach2.py)

```python
class Solution0686_RepeatedStringMatch_Approach2(object):
    def repeatedStringMatch(self, A, B):
        def check(index):
            return all(A[(i + index) % len(A)] == x
                       for i, x in enumerate(B))

        q = (len(B) - 1) // len(A) + 1

        p, MOD = 113, 10**9 + 7
        p_inv = pow(p, MOD-2, MOD)
        power = 1

        b_hash = 0
        for x in map(ord, B):
            b_hash += power * x
            b_hash %= MOD
            power = (power * p) % MOD

        a_hash = 0
        power = 1
        for i in xrange(len(B)):
            a_hash += power * ord(A[i % len(A)])
            a_hash %= MOD
            power = (power * p) % MOD

        if a_hash == b_hash and check(0): return q

        power = (power * p_inv) % MOD
        for i in xrange(len(B), (q+1) * len(A)):
            a_hash = (a_hash - ord(A[(i - len(B)) % len(A)])) * p_inv
            a_hash += power * ord(A[i % len(A)])
            a_hash %= MOD
            if a_hash == b_hash and check(i - len(B) + 1):
                return q if i < q * len(A) else q+1

        return -1
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0686_RepeatedStringMatch_Approach3.py`](./Solution0686_RepeatedStringMatch_Approach3.py)

#### 📝 Explanation

----
**Intuition**

The problem requires determining how many times `a` should be repeated to contain `b` as a substring. If it's impossible, return `-1`.

**Key Observations**

- The minimum number of times `a` must be repeated is **at least `ceil(b.length / a.length)`**, since `b` needs at least that much space.
- In some cases, **one more repetition** might be necessary to fully cover `b`.
- If `b` is not a substring even after a few more repetitions, then it's impossible.

---

**Approach**

1. **Start with `a` and keep appending itself**
   - Initially, `repeatA = a` and `count = 1`.
   - If `repeatA` already contains `b`, return `count`.
2. **Keep repeating `a`**
   - Repeat `a` until its length is at least `b.length`.
   - If `b` is found in `repeatA`, return the count of repetitions.
   - Otherwise, repeat one more time (as `b` might be spanning across two repetitions of `a`).
3. **If `b` is still not a substring, return `-1`**

---

**Complexity Analysis**

- **Time Complexity:**
  - **O(N * M)** in the worst case, where `N` is the length of `a` and `M` is the length of `b`.
  - Checking substring containment (`contains`) takes **O(N * M)** in the worst case (e.g., in cases where `b` is almost fully contained in `a` but missing the last character).
- **Space Complexity:**
  - **O(N + M)** since we store a repeated version of `a` in memory.

---

---

**Summary**

| Language  | Time Complexity | Space Complexity |
|-----------|----------------|----------------|
| **Dart**  | **O(N * M)** | **O(N + M)** |
| **Java**  | **O(N * M)** | **O(N + M)** |
| **Python** | **O(N * M)** | **O(N + M)** |
| **C++**   | **O(N * M)** | **O(N + M)** |
| **JavaScript** | **O(N * M)** | **O(N + M)** |

---

**Final Thoughts**

- This solution works well within reasonable constraints but has a worst-case complexity of **O(N * M)**.
- If `b` is **not contained** even after `ceil(b.length / a.length) + 1` repetitions, then it's **impossible** to form `b`.
- **Alternative Optimization**: Using **Rabin-Karp** or **KMP (Knuth-Morris-Pratt) algorithm** for substring search could optimize checking `contains()` to **O(N + M)**. 🚀

---

Using the **KMP (Knuth-Morris-Pratt) algorithm** will optimize substring searching from **O(NM)** to **O(N + M)**, making it more efficient for large cases. Instead of repeatedly checking `contains()`, we leverage **KMP pattern matching**.

---

**Optimized KMP Approach**

- Instead of using `contains()`, we apply **KMP pattern matching** to efficiently search `b` in `repeatedA`.
- The **longest prefix-suffix (LPS) array** helps us avoid redundant comparisons.
- We concatenate `a` multiple times to ensure `b` can fit within it.

---

**KMP Implementation**

---

**Time Complexity Analysis**

1. **Constructing `repeatedA`**
   - Worst case requires repeating `a` up to **O(b.length / a.length + 2)** times.
   - This results in **O(N + M)** total string construction time.

2. **KMP Substring Search**
   - Preprocessing `b` takes **O(M)**.
   - Searching `b` in `repeatedA` takes **O(N)** in the worst case.

3. **Overall Complexity:**
   - **O(N + M)**, which is much faster than the naive **O(NM)** approach.

---

This implementation ensures **optimal substring matching** using **KMP**, making it highly efficient for larger cases. 🚀

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/repeated-string-match/solutions/6433773/)_

```python
class Solution0686_RepeatedStringMatch_Approach3:
    def repeatedStringMatch(self, a: str, b: str) -> int:
        repeatA = a
        count = 1

        while len(repeatA) < len(b):
            repeatA += a
            count += 1
            if b in repeatA:
                return count

        # One more repetition to check if b is fully contained
        repeatA += a
        count += 1
        if b in repeatA:
            return count

        return -1
```
