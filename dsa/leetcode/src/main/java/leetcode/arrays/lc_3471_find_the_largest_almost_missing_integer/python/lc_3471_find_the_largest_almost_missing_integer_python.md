[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3471 — Find the Largest Almost Missing Integer (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

An integer `x` is **almost missing** from `nums` if `x` appears in _exactly_ one subarray of size `k` within `nums`.

Return the **largest** **almost missing** integer from `nums`. If no such integer exists, return `-1`.

A **subarray** is a contiguous sequence of elements within an array. 

**Example 1:**

**Input:** nums = [3,9,2,1,7], k = 3

**Output:** 7

**Explanation:**

  * 1 appears in 2 subarrays of size 3: `[9, 2, 1]` and `[2, 1, 7]`.
  * 2 appears in 3 subarrays of size 3: `[3, 9, 2]`, `[9, 2, 1]`, `[2, 1, 7]`.
  * 3 appears in 1 subarray of size 3: `[3, 9, 2]`.
  * 7 appears in 1 subarray of size 3: `[2, 1, 7]`.
  * 9 appears in 2 subarrays of size 3: `[3, 9, 2]`, and `[9, 2, 1]`.



We return 7 since it is the largest integer that appears in exactly one subarray of size `k`.

**Example 2:**

**Input:** nums = [3,9,7,2,1,7], k = 4

**Output:** 3

**Explanation:**

  * 1 appears in 2 subarrays of size 4: `[9, 7, 2, 1]`, `[7, 2, 1, 7]`.
  * 2 appears in 3 subarrays of size 4: `[3, 9, 7, 2]`, `[9, 7, 2, 1]`, `[7, 2, 1, 7]`.
  * 3 appears in 1 subarray of size 4: `[3, 9, 7, 2]`.
  * 7 appears in 3 subarrays of size 4: `[3, 9, 7, 2]`, `[9, 7, 2, 1]`, `[7, 2, 1, 7]`.
  * 9 appears in 2 subarrays of size 4: `[3, 9, 7, 2]`, `[9, 7, 2, 1]`.



We return 3 since it is the largest and only integer that appears in exactly one subarray of size `k`.

**Example 3:**

**Input:** nums = [0,0], k = 1

**Output:** -1

**Explanation:**

There is no integer that appears in only one subarray of size 1.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `0 <= nums[i] <= 50`
  * `1 <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3471_FindTheLargestAlmostMissingInteger_Approach1_test.py`](../../../../../../test/python/arrays/lc_3471_find_the_largest_almost_missing_integer/Solution3471_FindTheLargestAlmostMissingInteger_Approach1_test.py) · [`Solution3471_FindTheLargestAlmostMissingInteger_Approach2_test.py`](../../../../../../test/python/arrays/lc_3471_find_the_largest_almost_missing_integer/Solution3471_FindTheLargestAlmostMissingInteger_Approach2_test.py) · [`Solution3471_FindTheLargestAlmostMissingInteger_Approach3_test.py`](../../../../../../test/python/arrays/lc_3471_find_the_largest_almost_missing_integer/Solution3471_FindTheLargestAlmostMissingInteger_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3471_FindTheLargestAlmostMissingInteger_Approach1.py`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach1.py)

```python
class Solution3471_FindTheLargestAlmostMissingInteger_Approach1:
    def largestInteger(self, nums: List[int], k: int) -> int:
        n = len(nums)
        if n == k:
            return max(nums)
        count = [0] * 51
        for x in nums:
            count[x] += 1
        if k == 1:
            for i in range(50, -1, -1):
                if count[i] == 1:
                    return i
            return -1
        res = -1
        if count[nums[0]] == 1:
            res = max(res, nums[0])
        if count[nums[-1]] == 1:
            res = max(res, nums[-1])
        return res
```

### 🐍 Python 2: Max Almost Missing Integer | ​Greedy | 3 Cases Explained | Beats 100% — [`Solution3471_FindTheLargestAlmostMissingInteger_Approach2.py`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach2.py)

#### 📝 Explanation

**Intuition**

An integer element $x$ is $“{{Almost~Missing}}”:$
   $~~~~~$If $x$ appears in $exactly~one$ subarray of size $k$ within $nums$.

Depending on the size of subarray $k$, there are a few cases to consider:

---

**Case 1: **$k=n$**

  - Only $one$ subarray of size $k$ exists, so every $x$ is a $valid$ $“\text{{Almost~Missing}}”$ candidate:

{:align=center}

> where $n=\text{nums.size()}$.
---

**Case 2: **$k=1$**

- Every element forms its own $subarray$, so every $x$ such that  $freq[x]=1$, is a $valid$ candidate.

{:align=center}

---

**Case 3:  **$1<k<n$**

- The $middle$ elements belong to $multiple$ subarrays.
- However, the $first$ and $last$ elements belong to only one subarray:

{:align=center}

- So in this case, $x$ is a $valid$ candidate, only when it is at the $start$ or $end$ of $nums$.

{:align=center}

- In the end, we $return$ the global $maximum$ of the valid candidates.
- If none exists, $return~-1$.

---
**Explicit Code**

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-almost-missing-integer/solutions/8467385/)_

```python
class Solution3471_FindTheLargestAlmostMissingInteger_Approach2:

    def largestInteger(self, A: List[int], k: int) -> int:

        f = [0] * 51

        for x in A:

            f[x] += 1


        res, n = -1, len(A)

        for i, c in enumerate(A):

            if k == n or (f[c]==1 and (k==1 or not i or i+1==n)):

                res = max(res, c)


        return res
```

### 🐍 Python 3: ✔️Hash Table | Python | C++ | Java | JS | C# — [`Solution3471_FindTheLargestAlmostMissingInteger_Approach3.py`](./Solution3471_FindTheLargestAlmostMissingInteger_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem asks for the largest integer that appears in **exactly one** subarray of size k. My first thought is to count how many subarrays **each integer** appears in, then find the largest one that appears exactly once.

**Approach**

1. Use a hash table `subarray_count` to track how many subarrays each number appears in.
2. Iterate through all possible starting positions for k-sized subarrays.
3. For each subarray, use a set to get unique elements, then update the count for each element.
4. Finally, find the largest number that appears exactly once and return it (or -1 if none exists).

**Complexity**

- Time complexity: O(n * k)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-almost-missing-integer/solutions/6485946/)_

```python
class Solution3471_FindTheLargestAlmostMissingInteger_Approach3:
    def largestInteger(self, nums: List[int], k: int) -> int:
        n = len(nums)

        subarray_count = {}

        # Process all subarrays of size k
        for i in range(n - k + 1):
            for num in set(nums[i:i+k]):
                subarray_count[num] = subarray_count.get(num, 0) + 1

        # Find the largest integer that appears in exactly one subarray
        ans = -1
        for num, count in subarray_count.items():
            if count == 1 and num > ans:
                ans = num

        return ans
```
