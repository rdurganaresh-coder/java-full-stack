[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3512 — Minimum Operations to Make Array Sum Divisible by K (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You can perform the following operation any number of times:

  * Select an index `i` and replace `nums[i]` with `nums[i] - 1`.



Return the **minimum** number of operations required to make the sum of the array divisible by `k`.

**Example 1:**

**Input:** nums = [3,9,7], k = 5

**Output:** 4

**Explanation:**

  * Perform 4 operations on `nums[1] = 9`. Now, `nums = [3, 5, 7]`.
  * The sum is 15, which is divisible by 5.



**Example 2:**

**Input:** nums = [4,1,3], k = 4

**Output:** 0

**Explanation:**

  * The sum is 8, which is already divisible by 4. Hence, no operations are needed.



**Example 3:**

**Input:** nums = [3,2], k = 6

**Output:** 5

**Explanation:**

  * Perform 3 operations on `nums[0] = 3` and 2 operations on `nums[1] = 2`. Now, `nums = [0, 0]`.
  * The sum is 0, which is divisible by 6.



**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`
  * `1 <= k <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3512_minimum_operations_to_make_array_sum_divisible_by_k/Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1_test.py) · [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3512_minimum_operations_to_make_array_sum_divisible_by_k/Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2_test.py) · [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3512_minimum_operations_to_make_array_sum_divisible_by_k/Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1.py`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1.py)

```python
class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1:
    def minOperations(self, nums: List[int], k: int) -> int:
        return sum(nums) % k
```

### 🐍 Python 2: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2.py`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2.py)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.....**

**Have a nice day.....**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/solutions/7380126/)_

```python
class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach2(object):
    def minOperations(self, nums, k):
        return sum(nums) % k
```

### 🐍 Python 3: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡ — [`Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3.py`](./Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3.py)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to reduce the sum of the array until it becomes divisible by k. Since we can only decrement elements, I should calculate the current sum and see how many decrements are needed to make it divisible by k. The modulo operation tells me the remainder, which is exactly how many operations I need.

**Approach**

I'm using sum calculation with a while loop to count operations:
1. Calculate the initial sum of all elements in the array
2. Initialize a counter to track operations
3. While the sum is not divisible by k (s % k != 0):
   - Decrement the sum by 1
   - Increment the operation counter
4. Once the sum becomes divisible by k, return the count

The loop continues until we find a sum that's perfectly divisible by k, with each iteration representing one decrement operation.

**Complexity**

- Time complexity: $$O(n + k)$$
  where n is the length of the array and k is the given divisor. Calculating the sum takes O(n), and the while loop runs at most k-1 times (the remainder is always less than k).

- Space complexity: $$O(1)$$
  We only use two variables to store the sum and count, regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/solutions/7386576/)_

```python
class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3(object):
    def minOperations(self, nums, k):
        s = sum(nums)
        count = 0
        while (s % k != 0):
            s -= 1
            count += 1
        return count
```
