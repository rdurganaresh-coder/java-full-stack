[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3514 — Number of Unique XOR Triplets II (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

A **XOR triplet** is defined as the XOR of three elements `nums[i] XOR nums[j] XOR nums[k]` where `i <= j <= k`.

Return the number of **unique** XOR triplet values from all possible triplets `(i, j, k)`.

**Example 1:**

**Input:** nums = [1,3]

**Output:** 2

**Explanation:**

The possible XOR triplet values are:

  * `(0, 0, 0) → 1 XOR 1 XOR 1 = 1`
  * `(0, 0, 1) → 1 XOR 1 XOR 3 = 3`
  * `(0, 1, 1) → 1 XOR 3 XOR 3 = 1`
  * `(1, 1, 1) → 3 XOR 3 XOR 3 = 3`



The unique XOR values are `{1, 3}`. Thus, the output is 2.

**Example 2:**

**Input:** nums = [6,7,8,9]

**Output:** 4

**Explanation:**

The possible XOR triplet values are `{6, 7, 8, 9}`. Thus, the output is 4.

**Constraints:**

  * `1 <= nums.length <= 1500`
  * `1 <= nums[i] <= 1500`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3514_NumberOfUniqueXorTripletsIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3514_number_of_unique_xor_triplets_ii/Solution3514_NumberOfUniqueXorTripletsIi_Approach1_test.py) · [`Solution3514_NumberOfUniqueXorTripletsIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3514_number_of_unique_xor_triplets_ii/Solution3514_NumberOfUniqueXorTripletsIi_Approach2_test.py) · [`Solution3514_NumberOfUniqueXorTripletsIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3514_number_of_unique_xor_triplets_ii/Solution3514_NumberOfUniqueXorTripletsIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3514_NumberOfUniqueXorTripletsIi_Approach1.py`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach1.py)

```python
class Solution3514_NumberOfUniqueXorTripletsIi_Approach1:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        m = max(nums)
        u = 1
        while u <= m:
            u <<= 1
        s = [False] * u
        n = len(nums)
        for i in range(n):
            for j in range(i, n):
                s[nums[i] ^ nums[j]] = True
        t = [False] * u
        for x in range(u):
            if not s[x]:
                continue
            for v in nums:
                t[x ^ v] = True
        return sum(1 for b in t if b)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3514_NumberOfUniqueXorTripletsIi_Approach2.py`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach2.py)

```python
class Solution3514_NumberOfUniqueXorTripletsIi_Approach2:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        m = max(nums)
        u = 1
        while u <= m:
            u <<= 1
        one = [False] * u
        two = [False] * u
        three = [False] * u
        for v in nums:
            one[v] = True
            for x in range(u):
                if one[x]:
                    two[x ^ v] = True
        for v in nums:
            for x in range(u):
                if two[x]:
                    three[x ^ v] = True
        return sum(1 for b in three if b)
```

### 🐍 Python 3: XOR State Compression  | video solution available — [`Solution3514_NumberOfUniqueXorTripletsIi_Approach3.py`](./Solution3514_NumberOfUniqueXorTripletsIi_Approach3.py)

#### 📝 Explanation

**Intuition**

**steps**

1. brute force is taking every possible triplet (i,j,k) such that i<=j<=k
- then compute the triplet xor and store in a set. then the size of the set will be the number of unique xor values.
- but total possible triplet = O(n^3) and for n<=1500, it is not possible to generate all triplets.
2. can we do it in O(n^2) ??
- yes
- a^b^c = (a^b)^c => associative property
- take every possible pair (a,b) and take xor a^b and store
but possible values of a<=1500 and b<=1500.
so total pairs = 1500 * 1500
- since nums[i]<=1500 < 2^11 (= 2048). So total possible Xor values are [0..2047] i.e. 2048 total.
- though we have 1500*1500 pairs but unique xor values are only 2048.
3. treat every pair XOR as the first two elements of the triplet.
- For every stored XOR value x, XOR it with every element in the array.
- Triplet XOR = x ^ nums[k]

**time complexity**

total pairs = O(n^2)
unique pair xor values = 2048, we xor with every array element
so it takes 2048*n

so overall = O(n^2 + 2048*n) which equals O(n^2)

_Explanation source: [original post](https://leetcode.com/problems/number-of-unique-xor-triplets-ii/solutions/8415634/)_

```python
class Solution3514_NumberOfUniqueXorTripletsIi_Approach3:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        MAX_XOR = 2048

        pair_xor = [False] * MAX_XOR
        triplet_xor = [False] * MAX_XOR

        n = len(nums)

        for i in range(n):
            for j in range(i, n):
                pair_xor[nums[i] ^ nums[j]] = True

        for x in range(MAX_XOR):
            if not pair_xor[x]:
                continue

            for v in nums:
                triplet_xor[x ^ v] = True

        return sum(triplet_xor)
```
