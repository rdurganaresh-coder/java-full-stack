[← Back to Dynamic Programming](../../README.md)

# 🧩 #3533 — Concatenated Divisibility (Python)

## 📖 Problem Statement

You are given an array of positive integers `nums` and a positive integer `k`.

A permutation of `nums` is said to form a **divisible concatenation** if, when you _concatenate_ _the decimal representations_ of the numbers in the order specified by the permutation, the resulting number is **divisible by** `k`.

Return the **lexicographically smallest** permutation (when considered as a list of integers) that forms a **divisible concatenation**. If no such permutation exists, return an empty list.

**Example 1:**

**Input:** nums = [3,12,45], k = 5

**Output:** [3,12,45]

**Explanation:**

Permutation | Concatenated Value | Divisible by 5  
---|---|---  
[3, 12, 45] | 31245 | Yes  
[3, 45, 12] | 34512 | No  
[12, 3, 45] | 12345 | Yes  
[12, 45, 3] | 12453 | No  
[45, 3, 12] | 45312 | No  
[45, 12, 3] | 45123 | No  
  
The lexicographically smallest permutation that forms a divisible concatenation is `[3,12,45]`.

**Example 2:**

**Input:** nums = [10,5], k = 10

**Output:** [5,10]

**Explanation:**

Permutation | Concatenated Value | Divisible by 10  
---|---|---  
[5, 10] | 510 | Yes  
[10, 5] | 105 | No  
  
The lexicographically smallest permutation that forms a divisible concatenation is `[5,10]`.

**Example 3:**

**Input:** nums = [1,2,3], k = 5

**Output:** []

**Explanation:**

Since no permutation of `nums` forms a valid divisible concatenation, return an empty list.

**Constraints:**

  * `1 <= nums.length <= 13`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3533_ConcatenatedDivisibility_Approach1_test.py`](../../../../../../test/python/dp/lc_3533_concatenated_divisibility/Solution3533_ConcatenatedDivisibility_Approach1_test.py) · [`Solution3533_ConcatenatedDivisibility_Approach2_test.py`](../../../../../../test/python/dp/lc_3533_concatenated_divisibility/Solution3533_ConcatenatedDivisibility_Approach2_test.py) · [`Solution3533_ConcatenatedDivisibility_Approach3_test.py`](../../../../../../test/python/dp/lc_3533_concatenated_divisibility/Solution3533_ConcatenatedDivisibility_Approach3_test.py)

### 🐍 Python 1: Fully Explained: From Brute Force -> Bitmask DP — [`Solution3533_ConcatenatedDivisibility_Approach1.py`](./Solution3533_ConcatenatedDivisibility_Approach1.py)

#### 📝 Explanation

**Intuition**

First pass brute force (TLE): just sort and get all permutations and return the first one that works.

Intuition tells us that we can do better. After all, if we try the smaller `nums[i]` first, the very first one that works is the lexicographically smallest choice at that position. Thus, a better approach is like this:
- We build the output one position at a time.
- At each step, we scan the unused `i` in *sorted* order.
- We *simulate* “what if I pick `nums[i]` next?”
- We only actually commit to it if picking `nums[i]` still leaves us a path to a complete solution.

**Approach**

We keep the following values:
- **Mask** (`mask: int`): a bitmask of length *n* where bit *i* is 1 if and only if we’ve already placed `nums[i]` in our permutation e.g. if `n=4` and `mask = 0b0101`, it means we’ve used `nums[0]` and `nums[2]` so far.
- **Remainder** (`rem: int`): the current value of $$(\text{concatenation of used numbers so far}) \bmod k.$$ Not many residues so it's pretty feasible

-
    `power[i]` is $$10^{\text{lens}[i]}\bmod k$$. We use it because if your current remainder is `rem` and you append the digits of `nums[i]`, the new remainder is $$( \; rem \times 10^{\text{len}(nums[i])} \;+\; nums[i] \;)\bmod k$$ and since we reuse this value it's efficient to precompute.

Using these values, we update our dp using the following rule.
- **Base case**: If you’ve used all numbers (`mask == full_mask`), you only succeed if your current remainder `rem` is exactly 0.
- **Recurrence**: Otherwise, try *every* unused index `i` in ascending numeric order.  Compute the new state `(new_mask, new_rem)`, and if *that* state can finish, you know `(mask, rem)` can finish.

_Explanation source: [original post](https://leetcode.com/problems/concatenated-divisibility/solutions/6691156/)_

```python
class Solution3533_ConcatenatedDivisibility_Approach1:
    def concatenatedDivisibility(self, nums: List[int], k: int) -> List[int]:
        nums.sort()
        nums = list(map(str, nums))
        res = []

        def backtrack(start):
            nonlocal res

            if start == len(nums):
                print(''.join(nums))
                if int(''.join(nums)) % k == 0:
                    print(nums)
                    res = list(map(int, nums))
                return

            for i in range(start, len(nums)):
                nums[start], nums[i] = nums[i], nums[start]
                backtrack(start + 1)
                if res: break
                nums[start], nums[i] = nums[i], nums[start]

        backtrack(0)
        return res
```

### 🐍 Python 2: Smallest Permutation with mask and modulo K DP — [`Solution3533_ConcatenatedDivisibility_Approach2.py`](./Solution3533_ConcatenatedDivisibility_Approach2.py)

```python
class Solution3533_ConcatenatedDivisibility_Approach2:
    def concatenatedDivisibility(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        pow10 = [pow(10, len(str(x)), k) for x in nums]
        dp = [dict() for _ in range(1 << n)]
        dp[0][0] = []
        for mask in range(1 << n):
            for rem, seq in list(dp[mask].items()):
                for i in range(n):
                    if not mask & (1 << i):
                        nm = mask | (1 << i)
                        nr = (rem * pow10[i] + nums[i]) % k
                        cand = seq + [nums[i]]
                        if nr not in dp[nm] or cand < dp[nm][nr]:
                            dp[nm][nr] = cand
        full = (1 << n) - 1
        return dp[full].get(0, [])
```

### 🐍 Python 3: Simple and short python solutions — [`Solution3533_ConcatenatedDivisibility_Approach3.py`](./Solution3533_ConcatenatedDivisibility_Approach3.py)

#### 📝 Explanation

**Intuition**

We want to find a permutation of the numbers that, when concatenated, results in a number divisible by k.
	•	Start by trying the smallest numbers first (sorting helps).
	•	Use a bitmask to keep track of which numbers we’ve already used.
	•	Optimization Trick: Instead of tracking the full concatenated number (which could be very large), only track the remainder modulo k. This drastically reduces the number of unique states we need to consider, making the algorithm much faster.

_Explanation source: [original post](https://leetcode.com/problems/concatenated-divisibility/solutions/6693643/)_

```python
class Solution3533_ConcatenatedDivisibility_Approach3:
    def concatenatedDivisibility(self, nums: List[int], k: int) -> List[int]:
        nums.sort()
        n = len(nums)
        @lru_cache(None)
        def helper(mask, cur):
            if mask ==(1<<n)-1 and cur%k==0:
                return (True, [])
            for ind, num in enumerate(nums):
                if (1<<ind)&mask:
                    continue
                number = cur*10**len(str(num))+num
                f, val = helper((1<<ind)|mask, number%k)
                if f: return True, [num]+val
            return (False, [])
        return helper(0, 0)[1]
```
