[← Back to Backtracking](../../README.md)

# 🧩 #1238 — Circular Permutation in Binary Representation (Python)

## 📖 Problem Statement

Given 2 integers `n` and `start`. Your task is return **any** permutation `p` of `(0,1,2.....,2^n -1) `such that :

  * `p[0] = start`
  * `p[i]` and `p[i+1]` differ by only one bit in their binary representation.
  * `p[0]` and `p[2^n -1]` must also differ by only one bit in their binary representation.



**Example 1:**
    
    

    **Input:** n = 2, start = 3

    **Output:** [3,2,0,1]

    **Explanation:** The binary representation of the permutation is (11,10,00,01). 

    All the adjacent element differ by one bit. Another valid permutation is [3,1,0,2]

    

**Example 2:**
    
    

    **Input:** n = 3, start = 2

    **Output:** [2,6,7,5,4,0,1,3]

    **Explanation:** The binary representation of the permutation is (010,110,111,101,100,000,001,011).

    

**Constraints:**

  * `1 <= n <= 16`
  * `0 <= start < 2 ^ n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1238_CircularPermutationInBinaryRepresentation_Approach1_test.py`](../../../../../../test/python/backtracking/lc_1238_circular_permutation_in_binary_representation/Solution1238_CircularPermutationInBinaryRepresentation_Approach1_test.py) · [`Solution1238_CircularPermutationInBinaryRepresentation_Approach2_test.py`](../../../../../../test/python/backtracking/lc_1238_circular_permutation_in_binary_representation/Solution1238_CircularPermutationInBinaryRepresentation_Approach2_test.py) · [`Solution1238_CircularPermutationInBinaryRepresentation_Approach3_test.py`](../../../../../../test/python/backtracking/lc_1238_circular_permutation_in_binary_representation/Solution1238_CircularPermutationInBinaryRepresentation_Approach3_test.py)

### 🐍 Python 1: python3 — [`Solution1238_CircularPermutationInBinaryRepresentation_Approach1.py`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach1.py)

```python
class Solution1238_CircularPermutationInBinaryRepresentation_Approach1:
    def circularPermutation(self, n, start):
        ans = []
        limit = 1 << n
        idx = -1
        for i in range(limit):
            gray = i ^ (i >> 1)
            if gray == start:
                idx = i
            ans.append(gray)
        ptr1, ptr2 = 0, idx
        while ptr1 < ptr2:
            ans[ptr1], ans[ptr2] = ans[ptr2], ans[ptr1]
            ptr1 += 1; ptr2 -= 1
        ptr1, ptr2 = idx + 1, len(ans) - 1
        while ptr1 < ptr2:
            ans[ptr1], ans[ptr2] = ans[ptr2], ans[ptr1]
            ptr1 += 1; ptr2 -= 1
        return ans
```

### 🐍 Python 2: Simple One Liner Python Solution - Beats 100% — [`Solution1238_CircularPermutationInBinaryRepresentation_Approach2.py`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach2.py)

```python
class Solution1238_CircularPermutationInBinaryRepresentation_Approach2:
    def circularPermutation(self, n: int, start: int) -> list[int]:
        return [start ^ i ^ (i >> 1) for i in range(1 << n)]
```

### 🐍 Python 3: Backtracking solution without using bit manipulation  — [`Solution1238_CircularPermutationInBinaryRepresentation_Approach3.py`](./Solution1238_CircularPermutationInBinaryRepresentation_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/circular-permutation-in-binary-representation/solutions/6986029/)_

```python
class Solution1238_CircularPermutationInBinaryRepresentation_Approach3:
    def circularPermutation(self, n: int, start: int) -> List[int]:
        ans=[]
        l=list(f"{int(bin(start)[2:]):0{n}d}")
        def bt(i,l):
            if i==len(l):
                ans.append(int(''.join(l),2))
                return
            bt(i+1,l)
            l[i]=str(0+(not(int(l[i]))))
            bt(i+1,l)
        bt(0,l)
        return ans
```
