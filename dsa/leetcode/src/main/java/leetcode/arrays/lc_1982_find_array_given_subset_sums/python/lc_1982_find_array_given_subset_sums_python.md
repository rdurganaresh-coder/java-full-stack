[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1982 — Find Array Given Subset Sums (Python)

## 📖 Problem Statement

You are given an integer `n` representing the length of an unknown array that you are trying to recover. You are also given an array `sums` containing the values of all `2^n` **subset sums** of the unknown array (in no particular order).

Return _the array_`ans` _of length_`n` _representing the unknown array. If**multiple** answers exist, return **any** of them_.

An array `sub` is a **subset** of an array `arr` if `sub` can be obtained from `arr` by deleting some (possibly zero or all) elements of `arr`. The sum of the elements in `sub` is one possible **subset sum** of `arr`. The sum of an empty array is considered to be `0`.

**Note:** Test cases are generated such that there will **always** be at least one correct answer.

**Example 1:**
    
    
    **Input:** n = 3, sums = [-3,-2,-1,0,0,1,2,3]
    **Output:** [1,2,-3]
    **Explanation:**[1,2,-3] is able to achieve the given subset sums:
    - []: sum is 0
    - [1]: sum is 1
    - [2]: sum is 2
    - [1,2]: sum is 3
    - [-3]: sum is -3
    - [1,-3]: sum is -2
    - [2,-3]: sum is -1
    - [1,2,-3]: sum is 0
    Note that any permutation of [1,2,-3] and also any permutation of [-1,-2,3] will also be accepted.
    

**Example 2:**
    
    
    **Input:** n = 2, sums = [0,0,0,0]
    **Output:** [0,0]
    **Explanation:** The only correct answer is [0,0].
    

**Example 3:**
    
    
    **Input:** n = 4, sums = [0,0,5,5,4,-1,4,9,9,-1,4,3,4,8,3,8]
    **Output:** [0,-1,4,5]
    **Explanation:** [0,-1,4,5] is able to achieve the given subset sums.
    

**Constraints:**

  * `1 <= n <= 15`
  * `sums.length == 2^n`
  * `-10^4 <= sums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1982_FindArrayGivenSubsetSums_Approach1_test.py`](../../../../../../test/python/arrays/lc_1982_find_array_given_subset_sums/Solution1982_FindArrayGivenSubsetSums_Approach1_test.py) · [`Solution1982_FindArrayGivenSubsetSums_Approach2_test.py`](../../../../../../test/python/arrays/lc_1982_find_array_given_subset_sums/Solution1982_FindArrayGivenSubsetSums_Approach2_test.py) · [`Solution1982_FindArrayGivenSubsetSums_Approach3_test.py`](../../../../../../test/python/arrays/lc_1982_find_array_given_subset_sums/Solution1982_FindArrayGivenSubsetSums_Approach3_test.py)

### 🐍 Python 1: Simple solution by DP in Python3 — [`Solution1982_FindArrayGivenSubsetSums_Approach1.py`](./Solution1982_FindArrayGivenSubsetSums_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-array-given-subset-sums/solutions/7786297/)_

```python
from collections import Counter

class Solution1982_FindArrayGivenSubsetSums_Approach1:
    def recoverArray(self, n: int, sums: List[int]) -> List[int]:
        sums.sort()
        res = []

        for _ in range(n):
            # The difference between the smallest two sums is a candidate element
            d = sums[1] - sums[0]

            # Partition the sums into two halves
            left_part = []
            right_part = []
            count = Counter(sums)

            # Greedily pair up sums that differ by exactly 'd'
            for s in sums:
                if count[s] > 0:
                    left_part.append(s)
                    right_part.append(s + d)
                    count[s] -= 1
                    count[s + d] -= 1

            # Check if 0 is in the left partition to determine the sign of d
            # If 0 is in left_part, then 'd' is the original element.
            # If not, '-d' is the original element and we use right_part for the next iteration.
            if 0 in Counter(left_part):
                res.append(d)
                sums = left_part
            else:
                res.append(-d)
                sums = right_part

        return res
```

### 🐍 Python 2: Multiset Solution — [`Solution1982_FindArrayGivenSubsetSums_Approach2.py`](./Solution1982_FindArrayGivenSubsetSums_Approach2.py)

```python
class Solution1982_FindArrayGivenSubsetSums_Approach2:
    def recoverArray(self, n: int, sums: List[int]) -> List[int]:
        # Sort the subset sums
        sums.sort()
        result = []

        # recover one element at a time
        for _ in range(n):
            # The smallest element is always 0 (empty subset)
            # The second smallest is the next element difference
            x = sums[1] - sums[0]

            # Counter to manage multiset
            count = Counter(sums)

            # Two groups:
            # group_without_x: subset sums NOT having x
            # group_with_x: subset sums having x
            group_without_x = []
            group_with_x = []

            # divide sums into two groups
            for s in sums:
                if count[s] == 0:
                    continue

                # s belongs to group_without_x
                group_without_x.append(s)
                count[s] -= 1

                # s + x must exist in the multiset
                count[s + x] -= 1
                group_with_x.append(s + x)

            # Decide whether x is positive or negative
            # The empty subset (0) must be in group_without_x
            if 0 in group_without_x:
                # x is positive
                result.append(x)
                sums = group_without_x
            else:
                # x is negative
                result.append(-x)
                sums = group_with_x

            # Prepare for next iteration
            sums.sort()

        return result
```

### 🐍 Python 3: Find Array Given Subset Sums OR Recover Original Array from Subset Sums — [`Solution1982_FindArrayGivenSubsetSums_Approach3.py`](./Solution1982_FindArrayGivenSubsetSums_Approach3.py)

#### 📝 Explanation

**Intuition**

We are given all subset sums of an array. If we sort the sums, the difference between the smallest two sums must be one element of the original array (or its negative). We can then **split the sums** into those that include this element and those that don’t, and recursively recover the rest of the array.

**Approach**

1. Sort the subset sums.
2. The smallest non-zero difference `x = sums[1] - sums[0]` is a candidate element of the original array.
3. Use a `Counter` to pair sums that include `x` with sums that don’t.
4. Recursively solve the problem for the smaller array (`n-1`).
5. Handle negative numbers correctly by checking which set contains 0.

**Complexity**

* **Time complexity:** $$O(n . 2^n)$$, because we process all subset sums recursively.
* **Space complexity:** $$O(2^n)$$, for storing the subset sums and counters.

_Explanation source: [original post](https://leetcode.com/problems/find-array-given-subset-sums/solutions/7321480/)_

```python
class Solution1982_FindArrayGivenSubsetSums_Approach3:
    def recoverArray(self, n: int, sums: List[int]) -> List[int]:
        # Step 1: sort the subset sums to find the smallest differences
        sums.sort()

        # Base case: if n == 1, just return the non-zero element
        if n == 1:
            return [sums[1]] if sums[0] == 0 else [sums[0]]  

        # Step 2: candidate element is the difference between smallest sums
        x = sums[1] - sums[0]

        # Step 3: use Counter to keep track of available sums
        counter = Counter(sums)
        without_x = []  # sums that do NOT include the candidate x

        # Step 4: group sums into those with x and without x
        for s in sums:
            if counter[s] > 0:
                without_x.append(s)       # sum without x
                counter[s] -= 1
                counter[s + x] -= 1       # remove the pair sum that includes x

        # Step 5: decide if the candidate element is positive or negative
        if 0 in without_x:
            # x is positive
            return [x] + self.recoverArray(n - 1, without_x)
        else:
            # x is negative
            with_x = [s + x for s in without_x]
            return [-x] + self.recoverArray(n - 1, with_x)
```
