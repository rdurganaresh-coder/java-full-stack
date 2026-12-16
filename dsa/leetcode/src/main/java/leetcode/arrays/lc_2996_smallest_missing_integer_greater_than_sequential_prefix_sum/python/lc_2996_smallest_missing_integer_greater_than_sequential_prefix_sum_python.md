[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2996 — Smallest Missing Integer Greater Than Sequential Prefix Sum (Python)

## 📖 Problem Statement

**Note:** The updated title is **"Smallest Missing Integer Greater Than or Equal to Sequential Prefix Sum".**

You are given a **0-indexed** array of integers `nums`.

A prefix `nums[0..i]` is **sequential** if, for all `1 <= j <= i`, `nums[j] = nums[j - 1] + 1`. In particular, the prefix consisting only of `nums[0]` is **sequential**.

Return _the**smallest** integer_ `x` _missing from_ `nums` _such that_ `x` _is greater than or equal to the sum of the**longest** sequential prefix._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,2,5]
    **Output:** 6
    **Explanation:** The longest sequential prefix of nums is [1,2,3] with a sum of 6. 6 is not in the array, therefore 6 is the smallest missing integer greater than or equal to the sum of the longest sequential prefix.
    

**Example 2:**
    
    
    **Input:** nums = [3,4,5,1,12,14,13]
    **Output:** 15
    **Explanation:** The longest sequential prefix of nums is [3,4,5] with a sum of 12. 12, 13, and 14 belong to the array while 15 does not. Therefore 15 is the smallest missing integer greater than or equal to the sum of the longest sequential prefix.
    

**Constraints:**

  * `1 <= nums.length <= 50`
  * `1 <= nums[i] <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1_test.py`](../../../../../../test/python/arrays/lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum/Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1_test.py) · [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2_test.py`](../../../../../../test/python/arrays/lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum/Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2_test.py) · [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3_test.py`](../../../../../../test/python/arrays/lc_2996_smallest_missing_integer_greater_than_sequential_prefix_sum/Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1.py`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1.py)

```python
class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1:
    def missingInteger(self, nums: list[int]) -> int:
        total = nums[0]

        for a, b in pairwise(nums):
            if b == a + 1:
                total += b
            else:
                break

        num_set = set(nums)

        while total in num_set:
            total += 1

        return total
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2.py`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2.py)

```python
class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2:
    def missingInteger(self, nums: list[int]) -> int:
        prefix_len = 1
        num_set = set(nums)

        for prev, curr in zip(nums, nums[1:]):
            if curr == prev + 1:
                prefix_len += 1
            else:
                break

        total = (nums[prefix_len - 1] + nums[0]) * prefix_len // 2
        while total in num_set:
            total += 1

        return total
```

### 🐍 Python 3: Using Hash Set → Boolean Array | Optimal Solution | Beats 100% — [`Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3.py`](./Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3.py)

#### 📝 Explanation

**Intuition**

First, we need to find the $longest~sequential~prefix$.
- Starting from the $first~element$, we keep adding elements as long as each element is exactly $1$ greater than the previous one.

**For example**

{:align=center}

Now, we need the $smallest~missing~integer$ that is at least equal to $sum$.

- Starting from the $sum$, we keep increasing $+1$ until we found a values that does not exist in the array:

In this case:

{:align=center}

Since $21$ is not present, it is the answer.

---

**Using Hash Set**

- We put every element into a $hash~set$.
- Then, we compute the sequential prefix $sum$.
- Starting from the $sum$, we check if the value exists in the set:
  - We keep $increasing$ the $sum$ by $1$, until we find the first missing value.

**Time Complexity:** $O(n)$
**Space Complexity:** $O(n)$

---

**Optimization**

The idea is the same as the previous approach, but since $$1\le nums[i]\le50$$:

A $bitset/boolean~array$ is enough to record the existence of each value:

* A size of at least $51$ is used (since the array is $0$-based),
  - but we adjust this to $52$, so we can also check numbers greater than $50$.
* We compute the sequential prefix $sum$, and concurrently mark the values as $seen$.
* If the sum is greater than $50$, we can return it immediately since it already exceed the $seen$ array.

Finally, we check the $seen~array$ starting from the $sum$:
- When $seen[i]$ is $false$, we have found the first missing value.

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/solutions/8453461/)_

```python
class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach3:
    def missingInteger(self, A: list[int]) -> int:
        n = len(A)
        seen = set(A)
        sum = A[0]

        for i in range(1, n):
            if A[i] == A[i - 1] + 1:
                sum += A[i]
            else:
                break

        while sum in seen:
            sum += 1

        return sum
```
