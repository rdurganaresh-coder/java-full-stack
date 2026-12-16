[← Back to Dynamic Programming](../../README.md)

# 🧩 #3578 — Count Partitions With Max-Min Difference at Most K (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. Your task is to partition `nums` into one or more **non-empty** contiguous segments such that in each segment, the difference between its **maximum** and **minimum** elements is **at most** `k`.

Return the total number of ways to partition `nums` under this condition.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [9,4,1,3,7], k = 4

**Output:** 6

**Explanation:**

There are 6 valid partitions where the difference between the maximum and minimum elements in each segment is at most `k = 4`:

  * `[[9], [4], [1], [3], [7]]`
  * `[[9], [4], [1], [3, 7]]`
  * `[[9], [4], [1, 3], [7]]`
  * `[[9], [4, 1], [3], [7]]`
  * `[[9], [4, 1], [3, 7]]`
  * `[[9], [4, 1, 3], [7]]`



**Example 2:**

**Input:** nums = [3,3,4], k = 0

**Output:** 2

**Explanation:**

There are 2 valid partitions that satisfy the given conditions:

  * `[[3], [3], [4]]`
  * `[[3, 3], [4]]`



**Constraints:**

  * `2 <= nums.length <= 5 * 10^4`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1_test.py`](../../../../../../test/python/dp/lc_3578_count_partitions_with_max_min_difference_at_most_k/Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1_test.py) · [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2_test.py`](../../../../../../test/python/dp/lc_3578_count_partitions_with_max_min_difference_at_most_k/Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2_test.py) · [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3_test.py`](../../../../../../test/python/dp/lc_3578_count_partitions_with_max_min_difference_at_most_k/Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1.py`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1.py)

```python
class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1:
    def countPartitions(self, nums: List[int], k: int) -> int:
        n = len(nums)
        mod = 10**9 + 7
        dp = [0] * (n + 1)
        prefix = [0] * (n + 1)
        cnt = SortedList()

        dp[0] = 1
        prefix[0] = 1

        j = 0
        for i in range(n):
            cnt.add(nums[i])
            # adjust window
            while j <= i and cnt[-1] - cnt[0] > k:
                cnt.remove(nums[j])
                j += 1
            dp[i + 1] = (prefix[i] - (prefix[j - 1] if j > 0 else 0)) % mod
            prefix[i + 1] = (prefix[i] + dp[i + 1]) % mod

        return dp[n]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2.py`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2.py)

```python
class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach2:
    def countPartitions(self, nums: List[int], k: int) -> int:
        n = len(nums)
        mod = 10**9 + 7
        dp = [0] * (n + 1)
        prefix = [0] * (n + 1)
        min_q = deque()
        max_q = deque()

        dp[0] = 1
        prefix[0] = 1
        j = 0

        for i in range(n):
            # maintain the maximum value queue
            while max_q and nums[max_q[-1]] <= nums[i]:
                max_q.pop()
            max_q.append(i)

            # maintain the minimum value queue
            while min_q and nums[min_q[-1]] >= nums[i]:
                min_q.pop()
            min_q.append(i)

            # adjust window
            while max_q and min_q and nums[max_q[0]] - nums[min_q[0]] > k:
                if max_q[0] == j:
                    max_q.popleft()
                if min_q[0] == j:
                    min_q.popleft()
                j += 1

            if j > 0:
                dp[i + 1] = (prefix[i] - prefix[j - 1] + mod) % mod
            else:
                dp[i + 1] = prefix[i] % mod
            prefix[i + 1] = (prefix[i] + dp[i + 1]) % mod

        return dp[n]
```

### 🐍 Python 3: Sliding window+prefix sum+multiset vs Mono queue|Beats 100% — [`Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3.py`](./Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
3 approaches, implemented in C, C++, Python
**Use Sliding window + prefix sum + (multiset or 2 kinds of mono queue)**
the multiset `win` holds the elements for the current window which is easy to identify the min & max element in the current window.

This approach is slow with elapsed time 223ms Beats 43.92%, later try other ones.

Try monotonic queue to replace the role of multiset `win`, & obtain a really fast code in linear time.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. let `constexpr int mod=1e9+7`
3. declare `multiset<int> win` to hold the elements for the current window
4. let `cnt=0`
5. declare `sum[n+2]` as the 1-indexed prefix sum for the ways of valid partitions before index r filled with 0 except for `sum[1]=1`
6. Proceed the standard sliding window as follows:

7. return `cnt`
8. Use C-arrays with variables to implement deques:

9. In `int countPartitions(vector<int>& nums, int k)` reset monotonic queues by `frontX=frontN=0; backX=backN=-1;`
10. In the main loop, maintain max queue by proceeding

11. maintain min queue

12. The part for shrinking window:

13. A variant for mono queue is done in which `qMax[N], qMin[N]` hold the values instead of indices.
14. For  max queue, it should be modifed by changing `<=` to `<` as such `while (backX>=frontX && qMax[backX]<x) backX--;` to ensure every current max is the queue otherwise it will fail for shrinking window
15. In a similar way, for min queue, it should be modifed by changing `>=` to `>`
16.  Add a Python code of 3rd approach.
17. Implement C code which has almost the same elapsed time of C++.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)$
mono queue: $O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code multiset version|C++  223ms Beats 43.92%**

**Mono queue version|11ms Beats 99.53%**

**Mono queue Variant|C++ 15ms beats 99.53%|C code 16ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/count-partitions-with-max-min-difference-at-most-k/solutions/7394786/)_

```python
class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach3:
    def countPartitions(self, nums, k):
        n=len(nums)
        MOD=10**9+7

        sum=[0]*(n+2)
        sum[1]=1

        qMax=deque()  
        qMin=deque() 

        l=0
        cnt=0

        for r, x in enumerate(nums):

            # max queue 
            while qMax and qMax[-1]<x:
                qMax.pop()
            qMax.append(x)

            # min queue 
            while qMin and qMin[-1]>x:
                qMin.pop()
            qMin.append(x)

            # shrink window
            while qMax[0]-qMin[0]>k:
                y=nums[l]
                if qMax[0]==y:
                    qMax.popleft()
                if qMin[0]==y:
                    qMin.popleft()
                l+=1

            #  update cnt & sum[r+2]
            cnt=(sum[r+1]-sum[l])%MOD
            sum[r+2]=(sum[r+1]+cnt)%MOD

        return cnt
```
