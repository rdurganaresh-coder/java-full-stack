[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2644 — Find the Maximum Divisibility Score (Python)

## 📖 Problem Statement

You are given two integer arrays `nums` and `divisors`.

The **divisibility score** of `divisors[i]` is the number of indices `j` such that `nums[j]` is divisible by `divisors[i]`.

Return the integer `divisors[i]` with the **maximum** divisibility score. If multiple integers have the maximum score, return the smallest one.

**Example 1:**

**Input:** nums = [2,9,15,50], divisors = [5,3,7,2]

**Output:** 2

**Explanation:**

The divisibility score of `divisors[0]` is 2 since `nums[2]` and `nums[3]` are divisible by 5.

The divisibility score of `divisors[1]` is 2 since `nums[1]` and `nums[2]` are divisible by 3.

The divisibility score of `divisors[2]` is 0 since none of the numbers in `nums` is divisible by 7.

The divisibility score of `divisors[3]` is 2 since `nums[0]` and `nums[3]` are divisible by 2.

As `divisors[0]`, `divisors[1]`, and `divisors[3]` have the same divisibility score, we return the smaller one which is `divisors[3]`.

**Example 2:**

**Input:** nums = [4,7,9,3,9], divisors = [5,2,3]

**Output:** 3

**Explanation:**

The divisibility score of `divisors[0]` is 0 since none of numbers in `nums` is divisible by 5.

The divisibility score of `divisors[1]` is 1 since only `nums[0]` is divisible by 2.

The divisibility score of `divisors[2]` is 3 since `nums[2]`, `nums[3]` and `nums[4]` are divisible by 3.

**Example 3:**

**Input:** nums = [20,14,21,10], divisors = [10,16,20]

**Output:** 10

**Explanation:**

The divisibility score of `divisors[0]` is 2 since `nums[0]` and `nums[3]` are divisible by 10.

The divisibility score of `divisors[1]` is 0 since none of the numbers in `nums` is divisible by 16.

The divisibility score of `divisors[2]` is 1 since `nums[0]` is divisible by 20.

**Constraints:**

  * `1 <= nums.length, divisors.length <= 1000`
  * `1 <= nums[i], divisors[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2644_FindTheMaximumDivisibilityScore_Approach1_test.py`](../../../../../../test/python/arrays/lc_2644_find_the_maximum_divisibility_score/Solution2644_FindTheMaximumDivisibilityScore_Approach1_test.py) · [`Solution2644_FindTheMaximumDivisibilityScore_Approach2_test.py`](../../../../../../test/python/arrays/lc_2644_find_the_maximum_divisibility_score/Solution2644_FindTheMaximumDivisibilityScore_Approach2_test.py)

### 🐍 Python 1: 2644. Find the Maximum Divisibility Score, Time complexity: O(N*D), Space complexity: O(1) — [`Solution2644_FindTheMaximumDivisibilityScore_Approach1.py`](./Solution2644_FindTheMaximumDivisibilityScore_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N*D)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-divisibility-score/solutions/6176874/)_

```python
class Solution2644_FindTheMaximumDivisibilityScore_Approach1:
    def maxDivScore(self, nums, divisors):
        max_divisibility_score = None
        max_divisibility_score_divisor = None

        for i, d in enumerate(divisors):
            divisibility_score = 0
            for n in nums:
                if (n % d == 0):
                    divisibility_score += 1

            if (max_divisibility_score is None or divisibility_score >= max_divisibility_score):
                max_divisibility_score_divisor = min(max_divisibility_score_divisor, d) if divisibility_score == max_divisibility_score else d
                max_divisibility_score = divisibility_score

        return max_divisibility_score_divisor
```

### 🐍 Python 2: 🌟 Simplest Solution Python3 💯🔥 — [`Solution2644_FindTheMaximumDivisibilityScore_Approach2.py`](./Solution2644_FindTheMaximumDivisibilityScore_Approach2.py)

```python
class Solution2644_FindTheMaximumDivisibilityScore_Approach2:
    def maxDivScore(self, nums: List[int], divisors: List[int]) -> int:
        res = [-1, -1]
        for i in sorted(divisors):
            c = len([1 for n in nums if n % i == 0])
            if i > res[0] and c > res[1]:
                res[0], res[1] = i, c
        return res[0]
```
