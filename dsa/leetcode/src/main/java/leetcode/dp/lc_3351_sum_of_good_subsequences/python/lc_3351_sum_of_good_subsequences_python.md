[← Back to Dynamic Programming](../../README.md)

# 🧩 #3351 — Sum of Good Subsequences (Python)

## 📖 Problem Statement

You are given an integer array `nums`. A **good** subsequence is defined as a subsequence of `nums` where the absolute difference between any **two** consecutive elements in the subsequence is **exactly** 1.

Return the **sum** of all _possible_ **good subsequences** of `nums`.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Note** that a subsequence of size 1 is considered good by definition.

**Example 1:**

**Input:** nums = [1,2,1]

**Output:** 14

**Explanation:**

  * Good subsequences are: `[1]`, `[2]`, `[1]`, `[1,2]`, `[2,1]`, `[1,2,1]`.
  * The sum of elements in these subsequences is 14.



**Example 2:**

**Input:** nums = [3,4,5]

**Output:** 40

**Explanation:**

  * Good subsequences are: `[3]`, `[4]`, `[5]`, `[3,4]`, `[4,5]`, `[3,4,5]`.
  * The sum of elements in these subsequences is 40.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3351_SumOfGoodSubsequences_test.py`](../../../../../../test/python/dp/lc_3351_sum_of_good_subsequences/Solution3351_SumOfGoodSubsequences_test.py)

### 🐍 Python 1: The most intuitive way to solve! (Beginner Friendly!) — [`Solution3351_SumOfGoodSubsequences.py`](./Solution3351_SumOfGoodSubsequences.py)

#### 📝 Explanation

**Intuition**

A very Intuitive way to solve this question.

**Approach**

When we first get the question, we look for immediate patterns. We can easily tell that if a subsequence has any pre-subsequence that is one above or one below, then all the subsequences that builds up to the pre-subsequence satisfies and should be counted. Hence, the **amount of** new subsequent should be 1(the number itself) plus all the previous subsequences that either ends one above or one below the current number.

The sum of all the numbers in all the subsequences is also easy to calculate. All you need to do is take the previous sum of the subsequences that is either one above or one below, and add the amount of subsequences used multiplied by the current number (since all the new subsequences all end with the current number).

It's essentially a DP question, but for the simplicity, I wrote it in a way that everyone can understand using a hash-map.

Please ask in the comment section if there is any questions!

Lastly, happy Leetcoding! Hope we all find a suitable job soon!
**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-good-subsequences/solutions/6881876/)_

```python
class Solution3351_SumOfGoodSubsequences:
    def sumOfGoodSubsequences(self, nums: List[int]) -> int:
        mod = 10 ** 9 + 7
        ans = 0
        dic = defaultdict()
        for i in nums:
            if i in dic:
                dic[i][0] += i
                dic[i][1] += 1
            else:
                dic[i] = [i, 1]
            if i - 1 in dic:
                dic[i][0] += i * dic[i - 1][1] + dic[i - 1][0]
                dic[i][1] += dic[i - 1][1]
            if i + 1 in dic:
                dic[i][0] += i * dic[i + 1][1] + dic[i + 1][0]
                dic[i][1] += dic[i + 1][1]
        for i in dic:
            ans += dic[i][0] % mod
        return ans % mod
```
