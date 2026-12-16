[← Back to Strings](../../README.md)

# 🧩 #3303 — Find the Occurrence of First Almost Equal Substring (Python)

## 📖 Problem Statement

You are given two strings `s` and `pattern`.

A string `x` is called **almost equal** to `y` if you can change **at most** one character in `x` to make it _identical_ to `y`.

Return the **smallest** _starting index_ of a substring in `s` that is **almost equal** to `pattern`. If no such index exists, return `-1`.

A **substring** is a contiguous **non-empty** sequence of characters within a string. 

**Example 1:**

**Input:** s = "abcdefg", pattern = "bcdffg"

**Output:** 1

**Explanation:**

The substring `s[1..6] == "bcdefg"` can be converted to `"bcdffg"` by changing `s[4]` to `"f"`.

**Example 2:**

**Input:** s = "ababbababa", pattern = "bacaba"

**Output:** 4

**Explanation:**

The substring `s[4..9] == "bababa"` can be converted to `"bacaba"` by changing `s[6]` to `"c"`.

**Example 3:**

**Input:** s = "abcd", pattern = "dba"

**Output:** -1

**Example 4:**

**Input:** s = "dde", pattern = "d"

**Output:** 0

**Constraints:**

  * `1 <= pattern.length < s.length <= 10^5`
  * `s` and `pattern` consist only of lowercase English letters.



**Follow-up:** Could you solve the problem if **at most** `k` **consecutive** characters can be changed?

---

## 🐍 Python Solutions

**Python tests:** [`Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach1_test.py`](../../../../../../test/python/strings/lc_3303_find_the_occurrence_of_first_almost_equal_substring/Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach1_test.py) · [`Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2_test.py`](../../../../../../test/python/strings/lc_3303_find_the_occurrence_of_first_almost_equal_substring/Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2_test.py)

### 🐍 Python 1: visualisation | prefix and suffix substrings | z-func — [`Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach1.py`](./Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach1.py)

#### 📝 Explanation

This is how i understood and visualised the problem: (Dark Mode 😅)

I've used `pattern`+ $$'\$'$$ + `string` for computing `z-array`

**Complexity**

- Time complexity: $$O(n+k)$$
- Space complexity: $$O(n+k)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-occurrence-of-first-almost-equal-substring/solutions/6291274/)_

```python
class Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach1:
    def minStartingIndex(self, s: str, p: str) -> int:
        k=len(p)
        def z_func(s): # O(n+k)
            n=len(s)
            z=[0]*n
            l=r=0
            for i in range(1,n):
                if i<r:z[i]=min(r-i,z[i-l])
                while z[i]+i<n and s[z[i]]==s[z[i]+i]:z[i]+=1
                if z[i]+i>r:l,r=i,z[i]+i
            return z[k+1:]

        n=len(s)
        z=z_func(p+'$'+s)
        rz=z_func(p[::-1]+'$'+s[::-1])[::-1] # O(n)
        for i in range(n-k+1): # O(n-k+1)
            if z[i]+rz[i+k-1]>=k-1:return i
        return -1
```

### 🐍 Python 2: 🚀 [C++/Python/Java] Clean O(N + M) Bidirectional Z-Algorithm | 100% Deterministic ⚡ — [`Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2.py`](./Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

An "almost equal substring" differs from `pattern` by **at most 1 character**.
For any substring `s[i .. i + m - 1]`:
- Let $L$ be the Longest Common Prefix (LCP) of `pattern` and `s[i .. n - 1]`.
- Let $R$ be the Longest Common Suffix (LCS) of `pattern` and `s[i .. i + m - 1]`.
If there is at most 1 mismatch, the matching prefix from the left and matching suffix from the right must meet or overlap, which translates to:
$$\mathbf{L + R \ge m - 1}$$
Instead of error-prone rolling hashes that risk modulo collisions, the **Z-algorithm** computes $L$ and $R$ for all positions in strictly deterministic $\mathcal{O}(N + M)$ time!

**🛠️ Approach**

1. ⏩ **Forward Z-Algorithm**: Construct `pattern + "#" + s`. The Z-array gives $L = z_1[m + 1 + i]$ for each index $i$ in $s$.
2. ⏪ **Backward Z-Algorithm**: Reverse both strings and construct `rev(pattern) + "#" + rev(s)`. The Z-array gives $R = z_2[m + 1 + (n - m - i)]$.
3. 🎯 **Find First Match**: Iterate $i$ from $0$ to $n - m$. The very first index satisfying $L + R \ge m - 1$ is returned. If no such index exists, return $-1$.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(N + M)$ — Computing the two Z-arrays runs in linear time. Checking each index $i$ takes $\mathcal{O}(1)$.
- 💾 **Space Complexity**: $\mathcal{O}(N + M)$ — Space for concatenated strings and Z-arrays.

**⚖️ Comparison of Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Brute Force Window | $\mathcal{O}(N \times M)$ | $\mathcal{O}(1)$ | ❌ TLE ($9 \cdot 10^{10}$ ops) |
| Rolling Hash + Binary Search | $\mathcal{O}(N \log M)$ | $\mathcal{O}(N)$ | ⚠️ Hash collision risk |
| **Bidirectional Z-Algorithm** | $\mathcal{O}(N + M)$ | $\mathcal{O}(N + M)$ | **✅ Accepted (Optimal & 100% Deterministic)** |

**💻 Code**

**C++ (with fast I/O speed hack)**

**Python 3**

**Java**

**🛡️ Edge Cases & Pitfalls**

- ⚠️ **Exact Match**: When $L = m$, $L + R = m + R \ge m - 1$, which handles 0-mismatch matches correctly.
- ⚠️ **Mismatches at Boundaries**: When the single mismatch is at index 0 ($L = 0, R = m - 1$) or at the end ($L = m - 1, R = 0$), $L + R = m - 1$ holds seamlessly.

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/find-the-occurrence-of-first-almost-equal-substring/solutions/8516922/)_

```python
class Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring_Approach2:
    def minStartingIndex(self, s: str, pattern: str) -> int:
        def compute_z(st: str) -> list[int]:
            L = len(st)
            z = [0] * L
            l, r = 0, 0
            for i in range(1, L):
                if i <= r:
                    z[i] = min(r - i + 1, z[i - l])
                while i + z[i] < L and st[z[i]] == st[i + z[i]]:
                    z[i] += 1
                if i + z[i] - 1 > r:
                    l = i
                    r = i + z[i] - 1
            return z

        n, m = len(s), len(pattern)
        if m > n:
            return -1

        s1 = pattern + "#" + s
        z1 = compute_z(s1)

        s2 = pattern[::-1] + "#" + s[::-1]
        z2 = compute_z(s2)

        for i in range(n - m + 1):
            lcp = min(z1[m + 1 + i], m)
            rev_idx = n - m - i
            lcs = min(z2[m + 1 + rev_idx], m)
            if lcp + lcs >= m - 1:
                return i
        return -1
```
