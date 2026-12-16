[← Back to Strings](../../README.md)

# 🧩 #1758 — Minimum Changes To Make Alternating Binary String (Python)

## 📖 Problem Statement

You are given a string `s` consisting only of the characters `'0'` and `'1'`. In one operation, you can change any `'0'` to `'1'` or vice versa.

The string is called alternating if no two adjacent characters are equal. For example, the string `"010"` is alternating, while the string `"0100"` is not.

Return _the**minimum** number of operations needed to make_ `s` _alternating_.

**Example 1:**
    
    
    **Input:** s = "0100"
    **Output:** 1
    **Explanation:** If you change the last character to '1', s will be "0101", which is alternating.
    

**Example 2:**
    
    
    **Input:** s = "10"
    **Output:** 0
    **Explanation:** s is already alternating.
    

**Example 3:**
    
    
    **Input:** s = "1111"
    **Output:** 2
    **Explanation:** You need two operations to reach "0101" or "1010".
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1_test.py`](../../../../../../test/python/strings/lc_1758_minimum_changes_to_make_alternating_binary_string/Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1_test.py) · [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2_test.py`](../../../../../../test/python/strings/lc_1758_minimum_changes_to_make_alternating_binary_string/Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2_test.py) · [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3_test.py`](../../../../../../test/python/strings/lc_1758_minimum_changes_to_make_alternating_binary_string/Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1.py`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1.py)

```python
class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach1:
    def minOperations(self, s: str) -> int:
        start0 = 0
        start1 = 0

        for i in range(len(s)):
            if i % 2 == 0:
                if s[i] == "0":
                    start1 += 1
                else:
                    start0 += 1
            else:
                if s[i] == "1":
                    start1 += 1
                else:
                    start0 += 1

        return min(start0, start1)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2.py`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2.py)

```python
class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2:
    def minOperations(self, s: str) -> int:
        start0 = 0

        for i in range(len(s)):
            if i % 2 == 0:
                if s[i] == "1":
                    start0 += 1
            else:
                if s[i] == "0":
                    start0 += 1

        return min(start0, len(s) - start0)
```

### 🐍 Python 3: several Iterative codes->branchless->1-line||Beats 100% — [`Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3.py`](./Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
done before.

Easy problem. There are just 2 Alternating Binary Strings of length n
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please Turn on English subtitles if necessary]
op[0] count op need for "0101.."
op[1] count op need for "1010.."
Iterate over s[i] & check for those both Alternating Binary Strings.

3 versions are providied, 1 uses 2 loops without if-banches, the 2nd one uses 1 loop with 1 if-branch; the 3rd one consists of 1 single loop without if-branch. Python code is also made.

Thanks to @DrinkJasmineTea who pointed out the fact `op[0]+op[1]=n`.
Using this fact, 3rd version, both in C++ & python, are implemented.

Add a C code in 3rd Approach. Add 1 Py3 1-liner.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Code|C++ 0ms**

**Code with 1-loop 0ms Beats 100%**

**Python solution**

**Code using the fact op[0]+op[1]=n branchless**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/solutions/7625784/)_

```python
class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach3:
    def minOperations(self, s: str) -> int:
        n=len(s)
        op=[0]*2

        for i in range(0, n, 2):
            op[ord(s[i])&1]+=1
            if i+1<n:
                op[1-(ord(s[i+1])&1)]+=1
        return min(op[0], op[1])
```
