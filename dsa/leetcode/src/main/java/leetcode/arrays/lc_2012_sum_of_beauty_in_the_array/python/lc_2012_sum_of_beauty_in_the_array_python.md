[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2012 — Sum of Beauty in the Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. For each index `i` (`1 <= i <= nums.length - 2`) the **beauty** of `nums[i]` equals:

  * `2`, if `nums[j] < nums[i] < nums[k]`, for **all** `0 <= j < i` and for **all** `i < k <= nums.length - 1`.
  * `1`, if `nums[i - 1] < nums[i] < nums[i + 1]`, and the previous condition is not satisfied.
  * `0`, if none of the previous conditions holds.



Return _the**sum of beauty** of all _`nums[i]`_where_`1 <= i <= nums.length - 2`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 2
    **Explanation:** For each index i in the range 1 <= i <= 1:
    - The beauty of nums[1] equals 2.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,6,4]
    **Output:** 1
    **Explanation:** For each index i in the range 1 <= i <= 2:
    - The beauty of nums[1] equals 1.
    - The beauty of nums[2] equals 0.
    

**Example 3:**
    
    
    **Input:** nums = [3,2,1]
    **Output:** 0
    **Explanation:** For each index i in the range 1 <= i <= 1:
    - The beauty of nums[1] equals 0.
    

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2012_SumOfBeautyInTheArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2012_sum_of_beauty_in_the_array/Solution2012_SumOfBeautyInTheArray_Approach1_test.py) · [`Solution2012_SumOfBeautyInTheArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2012_sum_of_beauty_in_the_array/Solution2012_SumOfBeautyInTheArray_Approach2_test.py) · [`Solution2012_SumOfBeautyInTheArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_2012_sum_of_beauty_in_the_array/Solution2012_SumOfBeautyInTheArray_Approach3_test.py)

### 🐍 Python 1: Easy to follow Solution!!!! — [`Solution2012_SumOfBeautyInTheArray_Approach1.py`](./Solution2012_SumOfBeautyInTheArray_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to calculate the sum of "beauties" for each element. An element $nums[i]$ gets beauty $2$ if it's greater than all previous elements AND smaller than all future elements. It gets beauty $1$ if it's just between its immediate neighbors ($nums[i-1] < nums[i] < nums[i+1]$). We use prefix (max of previous) and suffix (min of future) arrays for efficient checks.
**Approach**

<!-- Describe your approach to solving the problem. -->
* Build prefix array: $prefix[i] = max(nums[0...i-1])$ (maximum of all elements before i).

* Build suffix array: $suffix[i] = min(nums[i+1...n-1])$ (minimum of all elements after i).

* Calculate beauty: For each $i$ from $1$ to $n-2$:

    * If $prefix[i] < nums[i] < suffix[i]$: beauty += 2.

    * Else if $nums[i-1] < nums[i] < nums[i+1]$: beauty += 1.

* Return total beauty.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
* $O(n)$, where $n=len(nums)$.
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* $O(n)$.

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-in-the-array/solutions/8383036/)_

```python
class Solution2012_SumOfBeautyInTheArray_Approach1:
    def sumOfBeauties(self, nums: List[int]) -> int:
        n = len(nums)

        prefix = [0]*n
        suffix = [0]*n

        prefix[0] = nums[0]
        suffix[n-1] = nums[n-1]

        for i in range(1, n):
            prefix[i] = max(nums[i-1], prefix[i-1])

        for i in range(n-2, -1, -1):
            suffix[i] = min(nums[i+1], suffix[i+1])

        ans = 0
        for i in range(1, n-1):
            if prefix[i] < nums[i] < suffix[i]:
                ans += 2
            elif nums[i-1] < nums[i] < nums[i+1]:
                ans += 1
        return ans
```

### 🐍 Python 2: Prefix and Suffix Approach — [`Solution2012_SumOfBeautyInTheArray_Approach2.py`](./Solution2012_SumOfBeautyInTheArray_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are required to give beauty scores to each index
Find a way to minimize the redudant calculations everytime
**Approach**

<!-- Describe your approach to solving the problem. -->
Use Prefix Max and Suffix Mins to reduce no. of operations

After that,
Compare the indexes with both the arrays

**Condition 1 (Beauty Score = 2)**

Anything left of current index should be smaller
Anything right of current index should be greater

prefix_max[i-1] < nums[i] < suffix_min[i+1]

**Condition 2 (Beauty Score = 1)**

Left element should be smaller, right element should be greater

nums[i-1] < nums[i] < nums[i+1]

**Condition 3 (Beauty Score = 0)**

Rest all -> All  elements which don't satisfy the condition are given a score of zero, and they don't contribute to our answer

Note => First and last index always has a score of Zero.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Prefix_max = O(N)
Suffix_max = O(N)
Final_loop = O(N)

Total = 3 * O(N) = O(N)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Prefix_max = O(N)
Suffix_max = O(N)
Final_loop = O(N)
pm,sm, res = 3 * O(1)

Total = 3 * O(N) + 3 * O(1) = O(N)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-in-the-array/solutions/7995674/)_

```python
class Solution2012_SumOfBeautyInTheArray_Approach2:
    def sumOfBeauties(self, nums: List[int]) -> int:
        res = 0
        n = len(nums)
        pm = - float('inf')
        prefix_max = [0] * n
        sm = float('inf')
        suffix_min = [0] * n

        for i in range(len(nums)):
            pm = max(pm, nums[i])
            prefix_max[i] = pm
        for i in range(len(nums)-1,-1,-1):
            sm = min(sm, nums[i])
            suffix_min[i] = sm

        for i in range(1, len(nums)-1):
            if prefix_max[i-1] < nums[i] < suffix_min[i+1]:
                res += 2
            elif nums[i-1] < nums[i] < nums[i+1]:
                res += 1
            else:
                res += 0
        return res
```

### 🐍 Python 3: 2012. Sum of Beauty in the Array - Solution — [`Solution2012_SumOfBeautyInTheArray_Approach3.py`](./Solution2012_SumOfBeautyInTheArray_Approach3.py)

#### 📝 Explanation

**Sum of Beauties**

**Problem Statement**

You are given an integer array `nums` of size `n`. For each element at index `i` (1 <= i <= n - 2), you determine its **beauty** as follows:

- Beauty is `2` if `nums[i - 1] < nums[i] < nums[i + 1]` **AND**
  - All previous elements are strictly smaller than `nums[i]`, and
  - All subsequent elements are strictly larger than `nums[i]`.

- Beauty is `1` if only `nums[i - 1] < nums[i] < nums[i + 1]` holds.

- Otherwise, the beauty is `0`.

You must return the **sum of beauties** of all valid `i`.

---

**🔍 Intuition**

To determine the "beauty" of each element (except the first and last), we need to compare it with both its **immediate neighbors** and also the **max of previous** and **min of next** elements:

- To check if `nums[i]` is greater than all to its left → use a prefix maximum.
- To check if `nums[i]` is less than all to its right → use a suffix minimum.

This allows checking the full condition in O(1) time per element.

---

**🧠 Approach**

1. **Prefix Array**:
   `pref[i]` will store the **maximum** of `nums[0..i]`. This helps in checking if `nums[i] > max of left`.

2. **Suffix Array**:
   `suf[i]` will store the **minimum** of `nums[i..n-1]`. This helps in checking if `nums[i] < min of right`.

3. Iterate over each element from `1` to `n-2`:
   - If `nums[i] > pref[i-1]` and `nums[i] < suf[i+1]`, add 2.
   - Else if `nums[i] > nums[i-1]` and `nums[i] < nums[i+1]`, add 1.

---

**⏱️ Complexity**

- **Time complexity**:
  $$O(n)$$
  - One pass for prefix, one for suffix, and one for scoring.

- **Space complexity**:
  $$O(n)$$
  - Extra space used for `pref` and `suf` arrays.

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-in-the-array/solutions/6925919/)_

```python
class Solution2012_SumOfBeautyInTheArray_Approach3:
    def sumOfBeauties(self, nums):
        n = len(nums)
        pref = [0] * n
        suf = [0] * n

        pref[0] = nums[0]
        for i in range(1, n - 1):
            pref[i] = max(pref[i - 1], nums[i])

        suf[n - 1] = nums[n - 1]
        for i in range(n - 2, 0, -1):
            suf[i] = min(suf[i + 1], nums[i])

        res = 0
        for i in range(1, n - 1):
            if nums[i] > pref[i - 1] and nums[i] < suf[i + 1]:
                res += 2
            elif nums[i] > nums[i - 1] and nums[i] < nums[i + 1]:
                res += 1
        return res
```
