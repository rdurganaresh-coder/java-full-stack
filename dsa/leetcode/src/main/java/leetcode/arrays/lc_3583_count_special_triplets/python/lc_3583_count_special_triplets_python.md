[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3583 — Count Special Triplets (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

A **special triplet** is defined as a triplet of indices `(i, j, k)` such that:

  * `0 <= i < j < k < n`, where `n = nums.length`
  * `nums[i] == nums[j] * 2`
  * `nums[k] == nums[j] * 2`



Return the total number of **special triplets** in the array.

Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [6,3,6]

**Output:** 1

**Explanation:**

The only special triplet is `(i, j, k) = (0, 1, 2)`, where:

  * `nums[0] = 6`, `nums[1] = 3`, `nums[2] = 6`
  * `nums[0] = nums[1] * 2 = 3 * 2 = 6`
  * `nums[2] = nums[1] * 2 = 3 * 2 = 6`



**Example 2:**

**Input:** nums = [0,1,0,0]

**Output:** 1

**Explanation:**

The only special triplet is `(i, j, k) = (0, 2, 3)`, where:

  * `nums[0] = 0`, `nums[2] = 0`, `nums[3] = 0`
  * `nums[0] = nums[2] * 2 = 0 * 2 = 0`
  * `nums[3] = nums[2] * 2 = 0 * 2 = 0`



**Example 3:**

**Input:** nums = [8,4,2,8,4]

**Output:** 2

**Explanation:**

There are exactly two special triplets:

  * `(i, j, k) = (0, 1, 3)`
    * `nums[0] = 8`, `nums[1] = 4`, `nums[3] = 8`
    * `nums[0] = nums[1] * 2 = 4 * 2 = 8`
    * `nums[3] = nums[1] * 2 = 4 * 2 = 8`
  * `(i, j, k) = (1, 2, 4)`
    * `nums[1] = 4`, `nums[2] = 2`, `nums[4] = 4`
    * `nums[1] = nums[2] * 2 = 2 * 2 = 4`
    * `nums[4] = nums[2] * 2 = 2 * 2 = 4`



**Constraints:**

  * `3 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3583_CountSpecialTriplets_Approach1_test.py`](../../../../../../test/python/arrays/lc_3583_count_special_triplets/Solution3583_CountSpecialTriplets_Approach1_test.py) · [`Solution3583_CountSpecialTriplets_Approach2_test.py`](../../../../../../test/python/arrays/lc_3583_count_special_triplets/Solution3583_CountSpecialTriplets_Approach2_test.py) · [`Solution3583_CountSpecialTriplets_Approach3_test.py`](../../../../../../test/python/arrays/lc_3583_count_special_triplets/Solution3583_CountSpecialTriplets_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3583_CountSpecialTriplets_Approach1.py`](./Solution3583_CountSpecialTriplets_Approach1.py)

```python
class Solution3583_CountSpecialTriplets_Approach1:
    def specialTriplets(self, nums: List[int]) -> int:
        MOD = 10**9 + 7
        num_cnt = {}
        num_partial_cnt = {}

        for v in nums:
            num_cnt[v] = num_cnt.get(v, 0) + 1

        ans = 0
        for v in nums:
            target = v * 2
            l_cnt = num_partial_cnt.get(target, 0)
            num_partial_cnt[v] = num_partial_cnt.get(v, 0) + 1
            r_cnt = num_cnt.get(target, 0) - num_partial_cnt.get(target, 0)
            ans = (ans + l_cnt * r_cnt) % MOD

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3583_CountSpecialTriplets_Approach2.py`](./Solution3583_CountSpecialTriplets_Approach2.py)

```python
class Solution3583_CountSpecialTriplets_Approach2:
    def specialTriplets(self, nums: List[int]) -> int:
        MOD = 10**9 + 7
        pos = defaultdict(list)

        for i, v in enumerate(nums):
            pos[v].append(i)

        def upper_bound(arr, i):
            l, r = 0, len(arr) - 1
            while l < r:
                mid = l + ((r - l + 1) >> 1)
                if i >= arr[mid]:
                    l = mid
                else:
                    r = mid - 1
            return l + 1, len(arr) - 1 - l

        ans = 0
        for i in range(1, len(nums) - 1):
            target = nums[i] * 2
            if target in pos and len(pos[target]) > 1 and pos[target][0] < i:
                l, r = upper_bound(pos[target], i)
                if nums[i] == 0:
                    l -= 1
                ans = (ans + l * r) % MOD

        return ans
```

### 🐍 Python 3: prefix sum of freq 2 passes->1 pass|beats 100% — [`Solution3583_CountSpecialTriplets_Approach3.py`](./Solution3583_CountSpecialTriplets_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Combinatorial problem, use the formula
$$
cnt=\sum_{i=0..n-1, x=nums[i]}prev[2x](freq[2x]-prev[2x]-(x==0))
$$
where `freq[x]`= freq of x in `nums`&
`prev[x]`= the freq of x before the index i for current value `nums[i]=x`.

Note that `[0]*N` is the edge case
implementation: C, C++, Java, Python, Rust
**Approach**

<!-- Describe your approach to solving the problem. -->
0. let `mod=1e9+7` as `int`
1. let `int M=100001, n=|nums|`
2. Declare the arrays `freq[M]={0}, prev[M]={0}` filled with `0`
3. count `freq[x]++` for x in `nums`
4. Initialize `cnt=0` as `long long` to avoid of overflowing & to save modular reductions
5. Set `prev[nums[0]]++`
6. Proceed the loop as follows:

7. return `cnt%mod` which the unique one operation for modular reduction.
8. Add a Python code which uses `Counter`
9. Add a C code whose complier is GCC with the elapsed time 33ms; when the arrays `freq[], prev[]` are put as global variables, the elapsed time is reduced to 15ms.
10. Add a Java code whose complier is supposed to be GCJ with the elapsed time 29ms
11. Add a Rust code with slight modification with `freq[x]-=1` when it is used.
12. Thank to @hj-core mentioning the possibility of 1-pass code, add a 1-pass solution. Use `freq[x]`=$|\{j : nums[j]=x, i<k\}| $ & `Prev[x]`=$|\{(i, j):nums[i]=2x, nums[j]=x, i<j<k\}|$ where k is the current index.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(M)$ where $M=\max(nums)$
**Code|C++ 30ms,C 33ms->15ms Beats 100%|Java 29ms beats 98.45%|Rust 26ms beats 100%**

**1 pass|C++ 16ms**

_Explanation source: [original post](https://leetcode.com/problems/count-special-triplets/solutions/7401309/)_

```python
class Solution3583_CountSpecialTriplets_Approach3:
    def specialTriplets(self, nums: List[int]) -> int:
        n, MOD=len(nums), 10**9+7
        freq, prev=Counter(nums), Counter()
        cnt=0
        prev[nums[0]]+=1
        for i in range(1, n-1):
            x=nums[i]
            x2=x<<1
            cnt+=prev[x2]*(freq[x2]-prev[x2]-(x==0))
            prev[x]+=1
        return cnt%MOD
```
