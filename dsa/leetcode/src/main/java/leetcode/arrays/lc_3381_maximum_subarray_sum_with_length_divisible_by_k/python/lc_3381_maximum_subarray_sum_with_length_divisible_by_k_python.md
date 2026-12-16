[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3381 — Maximum Subarray Sum With Length Divisible by K (Python)

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `k`.

Return the **maximum** sum of a subarray of `nums`, such that the size of the subarray is **divisible** by `k`.

**Example 1:**

**Input:** nums = [1,2], k = 1

**Output:** 3

**Explanation:**

The subarray `[1, 2]` with sum 3 has length equal to 2 which is divisible by 1.

**Example 2:**

**Input:** nums = [-1,-2,-3,-4,-5], k = 4

**Output:** -10

**Explanation:**

The maximum sum subarray is `[-1, -2, -3, -4]` which has length equal to 4 which is divisible by 4.

**Example 3:**

**Input:** nums = [-5,1,2,-3,4], k = 2

**Output:** 4

**Explanation:**

The maximum sum subarray is `[1, 2, -3, 4]` which has length equal to 4 which is divisible by 2.

**Constraints:**

  * `1 <= k <= nums.length <= 2 * 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1_test.py`](../../../../../../test/python/arrays/lc_3381_maximum_subarray_sum_with_length_divisible_by_k/Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1_test.py) · [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2_test.py`](../../../../../../test/python/arrays/lc_3381_maximum_subarray_sum_with_length_divisible_by_k/Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2_test.py) · [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3_test.py`](../../../../../../test/python/arrays/lc_3381_maximum_subarray_sum_with_length_divisible_by_k/Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1.py`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1.py)

```python
class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1:
    def maxSubarraySum(self, nums: List[int], k: int) -> int:
        n = len(nums)
        prefixSum = 0
        maxSum = -sys.maxsize
        kSum = [sys.maxsize // 2] * k
        kSum[k - 1] = 0
        for i in range(n):
            prefixSum += nums[i]
            maxSum = max(maxSum, prefixSum - kSum[i % k])
            kSum[i % k] = min(kSum[i % k], prefixSum)
        return maxSum
```

### 🐍 Python 2: min prefix sum for i%k|beats 100% — [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2.py`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Fairly easy if you know the Kadane's algorithm.
compute the prefix sum & record the values for min of prefix sums for each congruence i%k .
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. declare `minS(k, LLONG_MAX/2)` where `minS[i%k]=`the  min of prefix sums up to indices r with the equivalent relation `r%k=i%k`; it's to note when `r=r'(mod k) with r'>r` prefix[r']-prefix[r] is the sum of the subarray `nums[r+1..r']` with length of k-multiple.
3. let `prefix=0, ans=LLONG_MIN`
4. Set `minS[k-1]`=0. It's to note the 1st subarray with length k-multiple is `nums[0..k-1]`
5. Proceed the loop

6. return `ans`
7. Add C code
8. Add Python code
9. Add Java
10. Add Rust
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(k)$
**Code|C++ Rust 0ms**

**Solution to the Similar question cf [974. Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/solutions/5281688/array-for-prefix-sum-mod-k-sum-vs-recurs-2hh5/)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/solutions/7376601/)_

```python
class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2:
    def maxSubarraySum(self, nums: List[int], k: int) -> int:
        n=len(nums)
        minS=[inf]*(k-1)+[0]
        prefix, ans=0, -inf
        for i, x in enumerate(nums):
            prefix+=x
            ik=i%k
            ans=max(ans, prefix-minS[ik])
            minS[ik]=min(prefix, minS[ik])
        return ans
```

### 🐍 Python 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3.py`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3.py)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/solutions/7376581/)_

```python
class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3(object):
    def maxSubarraySum(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        INF = 10**30
        minPrefix = [INF] * k
        minPrefix[0] = 0

        prefix = 0
        answer = -10**30

        for i, x in enumerate(nums):
            prefix += x
            mod = (i + 1) % k

            if minPrefix[mod] != INF:
                answer = max(answer, prefix - minPrefix[mod])

            if prefix < minPrefix[mod]:
                minPrefix[mod] = prefix

        return answer
```
