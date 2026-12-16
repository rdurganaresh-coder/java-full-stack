[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2122 — Recover the Original Array (Python)

## 📖 Problem Statement

Alice had a **0-indexed** array `arr` consisting of `n` **positive** integers. She chose an arbitrary **positive integer** `k` and created two new **0-indexed** integer arrays `lower` and `higher` in the following manner:

  1. `lower[i] = arr[i] - k`, for every index `i` where `0 <= i < n`
  2. `higher[i] = arr[i] + k`, for every index `i` where `0 <= i < n`



Unfortunately, Alice lost all three arrays. However, she remembers the integers that were present in the arrays `lower` and `higher`, but not the array each integer belonged to. Help Alice and recover the original array.

Given an array `nums` consisting of `2n` integers, where **exactly** `n` of the integers were present in `lower` and the remaining in `higher`, return _the**original** array_ `arr`. In case the answer is not unique, return _**any** valid array_.

**Note:** The test cases are generated such that there exists **at least one** valid array `arr`.

**Example 1:**
    
    
    **Input:** nums = [2,10,6,4,8,12]
    **Output:** [3,7,11]
    **Explanation:**
    If arr = [3,7,11] and k = 1, we get lower = [2,6,10] and higher = [4,8,12].
    Combining lower and higher gives us [2,6,10,4,8,12], which is a permutation of nums.
    Another valid possibility is that arr = [5,7,9] and k = 3. In that case, lower = [2,4,6] and higher = [8,10,12]. 
    

**Example 2:**
    
    
    **Input:** nums = [1,1,3,3]
    **Output:** [2,2]
    **Explanation:**
    If arr = [2,2] and k = 1, we get lower = [1,1] and higher = [3,3].
    Combining lower and higher gives us [1,1,3,3], which is equal to nums.
    Note that arr cannot be [1,3] because in that case, the only possible way to obtain [1,1,3,3] is with k = 0.
    This is invalid since k must be positive.
    

**Example 3:**
    
    
    **Input:** nums = [5,435]
    **Output:** [220]
    **Explanation:**
    The only possible combination is arr = [220] and k = 215. Using them, we get lower = [5] and higher = [435].
    

**Constraints:**

  * `2 * n == nums.length`
  * `1 <= n <= 1000`
  * `1 <= nums[i] <= 10^9`
  * The test cases are generated such that there exists **at least one** valid array `arr`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2122_RecoverTheOriginalArray_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2122_recover_the_original_array/Solution2122_RecoverTheOriginalArray_Approach1_test.py) · [`Solution2122_RecoverTheOriginalArray_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2122_recover_the_original_array/Solution2122_RecoverTheOriginalArray_Approach2_test.py)

### 🐍 Python 1: Recover the Original Array — Sorting & Difference-Based Reconstruction Optimization. — [`Solution2122_RecoverTheOriginalArray_Approach1.py`](./Solution2122_RecoverTheOriginalArray_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/recover-the-original-array/solutions/8157179/)_

```python
class Solution2122_RecoverTheOriginalArray_Approach1:
    def recoverArray(self, nums: List[int]) -> List[int]:
        nums.sort()
        cnt = Counter(nums)
        for i in range(1, len(nums)): 
            diff = nums[i] - nums[0]
            if diff and diff&1 == 0: 
                ans = []
                freq = cnt.copy()
                for k, v in freq.items(): 
                    if v: 
                        if freq[k+diff] < v: break 
                        ans.extend([k+diff//2]*v)
                        freq[k+diff] -= v
                else: return ans
```

### 🐍 Python 2: # 🧩 Difference Pairing + Frequency Counter — [`Solution2122_RecoverTheOriginalArray_Approach2.py`](./Solution2122_RecoverTheOriginalArray_Approach2.py)

#### 📝 Explanation

**Intuition**

We’re told that the array `nums` was created by taking an original array `arr`, adding a positive integer `k` to each element, and merging both arrays. So, for each `x` in `arr`, both `x - k` and `x + k` appear in `nums`. Our job is to recover `arr`.

The key observation: if we sort `nums`, then every smallest unused number must pair with a number `2k` larger than it. So, if we pick the smallest number and try pairing it with another number `diff` away, then `diff` must be `2k`. That’s where our `k` comes from!

---

**Approach**

1. **Sort** the array to align potential pairs.
2. Iterate over each unique number `ele` and compute `diff = ele - min_num`.
   * Only consider even `diff` (since `2k` must be even).
3. For each possible `k = diff / 2`, check if we can form valid `(x, x + 2k)` pairs using frequency counts.
4. Once a valid `k` is found, rebuild the original array by pairing each `x` with `x + 2k`.

We use two helpers:

* `is_k_possible(k)` to test if `k` can explain all pairs.
* `recover(k)` to reconstruct the original array when a valid `k` is found.

---

**Complexity Analysis**

- **Time Complexity:** $$O(N^2)$$ — for each candidate difference, we potentially scan all unique numbers to verify and reconstruct the array.
- **Space Complexity:** $$O(N)$$ — due to the `Counter` used for frequency tracking.

---

**Key Insight**

The trick lies in recognising that every valid `k` corresponds to **half of the difference** between two elements of the sorted array. Testing all possible such `k` efficiently gives us the unique valid solution.

---

_Explanation source: [original post](https://leetcode.com/problems/recover-the-original-array/solutions/7314796/)_

```python
class Solution2122_RecoverTheOriginalArray_Approach2:
    def recoverArray(self, nums: List[int]) -> List[int]:
        nums.sort()
        unique_nums = sorted(set(nums))

        def is_k_possible(k):
            freq = Counter(nums)
            for key in unique_nums:
                cnt = freq[key]
                if cnt == 0:
                    continue
                if freq[key + 2 * k] < cnt:
                    return False
                freq[key] -= cnt
                freq[key + 2 * k] -= cnt
            return True

        def recover(k):
            freq = Counter(nums)
            ans = []
            for key in unique_nums:
                cnt = freq[key]
                if cnt == 0:
                    continue
                ans.extend([key + k] * cnt)
                freq[key] -= cnt
                freq[key + 2 * k] -= cnt
            return ans

        for ele in unique_nums:
            diff = ele - unique_nums[0]
            if diff % 2 == 0:
                k = diff // 2
                if k > 0 and is_k_possible(k):
                    return recover(k)
```
