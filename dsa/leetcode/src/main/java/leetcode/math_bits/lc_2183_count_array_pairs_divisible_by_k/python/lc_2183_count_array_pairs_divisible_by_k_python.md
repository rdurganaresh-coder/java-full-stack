[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2183 — Count Array Pairs Divisible by K (Python)

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of length `n` and an integer `k`, return _the**number of pairs**_ `(i, j)` _such that:_

  * `0 <= i < j <= n - 1` _and_
  * `nums[i] * nums[j]` _is divisible by_ `k`.



**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5], k = 2
    **Output:** 7
    **Explanation:** 
    The 7 pairs of indices whose corresponding products are divisible by 2 are
    (0, 1), (0, 3), (1, 2), (1, 3), (1, 4), (2, 3), and (3, 4).
    Their products are 2, 4, 6, 8, 10, 12, and 20 respectively.
    Other pairs such as (0, 2) and (2, 4) have products 3 and 15 respectively, which are not divisible by 2.    
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], k = 5
    **Output:** 0
    **Explanation:** There does not exist any pair of indices whose corresponding product is divisible by 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i], k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2183_CountArrayPairsDivisibleByK_test.py`](../../../../../../test/python/math_bits/lc_2183_count_array_pairs_divisible_by_k/Solution2183_CountArrayPairsDivisibleByK_test.py)

### 🐍 Python 1: Count Array Pairs Divisible by K — GCD-Based Hashing & Pair Counting Optimization. — [`Solution2183_CountArrayPairsDivisibleByK.py`](./Solution2183_CountArrayPairsDivisibleByK.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-array-pairs-divisible-by-k/solutions/8165589/)_

```python
class Solution2183_CountArrayPairsDivisibleByK:
    def countPairs(self, nums: List[int], k: int) -> int:
        counter = Counter() #hashmap dicitionary of python
        ans = 0
        n = len(nums)

        for i in range(n):
            x = math.gcd(k,nums[i]) #ex: 10 = k and we have nums[i] as 12 so gcd will be 2
            want = k // x #what do we want from upper ex: we need 5
            for num in counter:
                if num % want == 0: #so if we find a number that is divisible by 5 then we can multiply it to 12 and make it a factor of 10 for ex we find 20 so it will be 240 which is divisible by 10 hence we will add it to answer
                    ans += counter[num] #we are adding the freq as we can find no of numbers that have same factor
            counter[x] += 1 #here we are increasing the freq of 2 so that if we find 5 next time we can add these to the answer
        return ans
```
