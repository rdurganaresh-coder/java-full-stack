[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3090 — Maximum Length Substring With Two Occurrences (Python)

## 📖 Problem Statement

Given a string `s`, return the **maximum** length of a substring such that it contains _at most two occurrences_ of each character. 

**Example 1:**

**Input:** s = "bcbbbcba"

**Output:** 4

**Explanation:**

The following substring has a length of 4 and contains at most two occurrences of each character: `"bcbb _bcba_ "`.

**Example 2:**

**Input:** s = "aaaa"

**Output:** 2

**Explanation:**

The following substring has a length of 2 and contains at most two occurrences of each character: `"_aa_ aa"`.

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3090_maximum_length_substring_with_two_occurrences/Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1_test.py) · [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3090_maximum_length_substring_with_two_occurrences/Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2_test.py) · [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3090_maximum_length_substring_with_two_occurrences/Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1.py`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1.py)

```python
class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1:
    def maximumLengthSubstring(self, s: str) -> int:
        n = len(s)
        res = 0
        for left in range(n):
            count = [0] * 26
            for right in range(left, n):
                ch = ord(s[right]) - ord("a")
                count[ch] += 1
                if count[ch] > 2:
                    break
                res = max(res, right - left + 1)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2.py`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2.py)

```python
class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2:
    def maximumLengthSubstring(self, s: str) -> int:
        count = [0] * 26
        left = 0
        res = 0
        for right, c in enumerate(s):
            ch = ord(c) - ord("a")
            count[ch] += 1
            while count[ch] > 2:
                ch2 = ord(s[left]) - ord("a")
                count[ch2] -= 1
                left += 1
            res = max(res, right - left + 1)
        return res
```

### 🐍 Python 3: Sliding Window | Freq. Array | Bit Manipulation | Beats 100% T&S — [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3.py`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3.py)

#### 📝 Explanation

**Intuition**

>This problem is similar to <a href="https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/description/?envType=daily-question&envId=2026-08-12">2958. Length of Longest Subarray With at Most K Frequency</a>. In this case, $K=2$.

The goal is to find the $longest~substring$ where every character appears at most $twice$.

Let's consider a substring from index $l$ to $r$:

- To determine whether this substring is valid, we only need to count how many times each character appears.

{:align=center}

---

- As we extend $r$, the substring may become $invalid$ when some character appears more than $2\times$.

{:align=center}

---

- Instead of $restarting$ the loop, we can move $l$ forward and remove characters until the substring becomes $valid$ again.

{:align=center}

Essentially, we implement a standard $sliding~window$ approach.

---

**Algorithm**

Let the current window be

$$
\begin{aligned}
s[l\dots r].
\end{aligned}
$$

- We monitor the $frequency$ of every character inside the window.
>Ideally using a hashmap, but we can simply use $26-length$ array to keep track of each $letter$.
- After adding $s[r]$, suppose the frequency becomes $freq[s[r]]>2$:
  - Then, the window is no longer valid.
- We then move $l$ forward, decreasing the frequency of each removed character, until $$freq[s[r]]\le2.$$
- In this case, every character in the window appears at most $twice$:
  - Hence, the window $length=r-l+1$ is a valid candidate.

Finally, we take the $maximum$ of all valid window length.

---

**Standard Implementation**

---

**Space Optimization**

Since each character appears at most $twice$, only $2$ bits are needed to store the frequency of one character.

- For all $26$ lowercase letters, then $26\times2=52$ bits are enough.

---
Therefore, the entire $frequency~table$ can be stored inside a single $64$-bit integer.

- Each character is assigned $2$-bits:

{:align=center}

---
When the designated  $2-bit$ slot for a character become $11_2$ or $3_{10}$, the character appears $more~than~2\times$, so the sliding window becomes $invalid$.

- The left boundary is then moved forward while decreasing the corresponding frequency until the window becomes valid again.

- The sliding-window logic remains unchanged, meanwhile the space is is compressed from a $26$-element array into a single $64$-bit integer.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/solutions/8459632/)_

```python
class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3:
    def maximumLengthSubstring(self, s: str) -> int:
        res = l = 0
        fq = defaultdict(int)

        for r, ch in enumerate(s):
            fq[ch] += 1
            while fq[ch] > 2:
                fq[s[l]] -= 1
                l += 1

            res = max(res, r - l + 1)

        return res
```
