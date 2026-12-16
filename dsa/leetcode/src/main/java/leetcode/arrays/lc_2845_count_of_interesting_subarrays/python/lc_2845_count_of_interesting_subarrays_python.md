[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2845 — Count of Interesting Subarrays (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, an integer `modulo`, and an integer `k`.

Your task is to find the count of subarrays that are **interesting**.

A **subarray** `nums[l..r]` is **interesting** if the following condition holds:

  * Let `cnt` be the number of indices `i` in the range `[l, r]` such that `nums[i] % modulo == k`. Then, `cnt % modulo == k`.



Return _an integer denoting the count of interesting subarrays._

**Note:** A subarray is _a contiguous non-empty sequence of elements within an array_.

**Example 1:**
    
    
    **Input:** nums = [3,2,4], modulo = 2, k = 1
    **Output:** 3
    **Explanation:** In this example the interesting subarrays are: 
    The subarray nums[0..0] which is [3]. 
    - There is only one index, i = 0, in the range [0, 0] that satisfies nums[i] % modulo == k. 
    - Hence, cnt = 1 and cnt % modulo == k.  
    The subarray nums[0..1] which is [3,2].
    - There is only one index, i = 0, in the range [0, 1] that satisfies nums[i] % modulo == k.  
    - Hence, cnt = 1 and cnt % modulo == k.
    The subarray nums[0..2] which is [3,2,4]. 
    - There is only one index, i = 0, in the range [0, 2] that satisfies nums[i] % modulo == k. 
    - Hence, cnt = 1 and cnt % modulo == k. 
    It can be shown that there are no other interesting subarrays. So, the answer is 3.

**Example 2:**
    
    
    **Input:** nums = [3,1,9,6], modulo = 3, k = 0
    **Output:** 2
    **Explanation:** In this example the interesting subarrays are: 
    The subarray nums[0..3] which is [3,1,9,6]. 
    - There are three indices, i = 0, 2, 3, in the range [0, 3] that satisfy nums[i] % modulo == k. 
    - Hence, cnt = 3 and cnt % modulo == k. 
    The subarray nums[1..1] which is [1]. 
    - There is no index, i, in the range [1, 1] that satisfies nums[i] % modulo == k. 
    - Hence, cnt = 0 and cnt % modulo == k. 
    It can be shown that there are no other interesting subarrays. So, the answer is 2.

**Constraints:**

  * `1 <= nums.length <= 10^5 `
  * `1 <= nums[i] <= 10^9`
  * `1 <= modulo <= 10^9`
  * `0 <= k < modulo`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2845_CountOfInterestingSubarrays_Approach1_test.py`](../../../../../../test/python/arrays/lc_2845_count_of_interesting_subarrays/Solution2845_CountOfInterestingSubarrays_Approach1_test.py) · [`Solution2845_CountOfInterestingSubarrays_Approach2_test.py`](../../../../../../test/python/arrays/lc_2845_count_of_interesting_subarrays/Solution2845_CountOfInterestingSubarrays_Approach2_test.py) · [`Solution2845_CountOfInterestingSubarrays_Approach3_test.py`](../../../../../../test/python/arrays/lc_2845_count_of_interesting_subarrays/Solution2845_CountOfInterestingSubarrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2845_CountOfInterestingSubarrays_Approach1.py`](./Solution2845_CountOfInterestingSubarrays_Approach1.py)

```python
class Solution2845_CountOfInterestingSubarrays_Approach1:
    def countInterestingSubarrays(
        self, nums: List[int], modulo: int, k: int
    ) -> int:
        n = len(nums)
        cnt = Counter([0])
        res = 0
        prefix = 0
        for i in range(n):
            prefix += 1 if nums[i] % modulo == k else 0
            res += cnt[(prefix - k + modulo) % modulo]
            cnt[prefix % modulo] += 1
        return res
```

### 🐍 Python 2: Prefix Sum+hashmap vs vector/array|Beats 100% — [`Solution2845_CountOfInterestingSubarrays_Approach2.py`](./Solution2845_CountOfInterestingSubarrays_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use prefix sum with hashmap which is very straightforward & slow but accepted; C++ & Python are done.
When having time, try other approach! A substition of vector for the unordered_map is possible which is fast & runs in 3ms.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. declare `unordered_map<int, int> mp` & reserve space for it
3. set `mp[0]=1`,`ans=0`, `prefix=0`
4. Proceed a loop

5. return `ans`
6. Replace the container `unordered_map<int, int> mp` by `vector<int> mp`  to speed up the code with the same structure which runs in 3ms & beats 100%
7. A C-array version is made. Since `prefix<=n` & `n<=10000`, a static array `int mp[100001]` is sufficient.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code using hashmap**

**Similar to solve [523. Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/solutions/5277106/mod-k-prefix-sum-hash-table-array-from-mle-to-86ms-beats-99-75/)**

[Please turn on the English subtitles if necessary. LC 523]
**C++ code using vector||3ms Beats 100%| array version 0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-of-interesting-subarrays/solutions/6684826/)_

```python
class Solution2845_CountOfInterestingSubarrays_Approach2:
    def countInterestingSubarrays(self, nums: List[int], modulo: int, k: int) -> int:
        n=len(nums)
        mp=defaultdict(int)
        mp[0]=1
        ans, prefix=0, 0
        for i, x in enumerate(nums):
            prefix+=(x%modulo==k)
            ans+=mp[(prefix+modulo-k)%modulo]
            mp[prefix%modulo]+=1
        return ans
```

### 🐍 Python 3: Python3 — [`Solution2845_CountOfInterestingSubarrays_Approach3.py`](./Solution2845_CountOfInterestingSubarrays_Approach3.py)

```python
class Solution2845_CountOfInterestingSubarrays_Approach3:
    def countInterestingSubarrays(self, nums: List[int], modulo: int, k: int) -> int:
        prefixModCount = {0: 1}
        prefixSum = 0
        result = 0

        for num in nums:
            if num % modulo == k:
                prefixSum += 1
            remainder = prefixSum % modulo
            target = (remainder - k) % modulo
            result += prefixModCount.get(target, 0)            
            prefixModCount[remainder] = prefixModCount.get(remainder, 0) + 1

        return result
```
