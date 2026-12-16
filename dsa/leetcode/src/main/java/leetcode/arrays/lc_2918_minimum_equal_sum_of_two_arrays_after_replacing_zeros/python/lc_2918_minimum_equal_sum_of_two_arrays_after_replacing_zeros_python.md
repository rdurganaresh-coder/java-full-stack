[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2918 — Minimum Equal Sum of Two Arrays After Replacing Zeros (Python)

## 📖 Problem Statement

You are given two arrays `nums1` and `nums2` consisting of positive integers.

You have to replace **all** the `0`'s in both arrays with **strictly** positive integers such that the sum of elements of both arrays becomes **equal**.

Return _the**minimum** equal sum you can obtain, or _`-1` _if it is impossible_.

**Example 1:**
    
    
    **Input:** nums1 = [3,2,0,1,0], nums2 = [6,5,0]
    **Output:** 12
    **Explanation:** We can replace 0's in the following way:
    - Replace the two 0's in nums1 with the values 2 and 4. The resulting array is nums1 = [3,2,2,1,4].
    - Replace the 0 in nums2 with the value 1. The resulting array is nums2 = [6,5,1].
    Both arrays have an equal sum of 12. It can be shown that it is the minimum sum we can obtain.
    

**Example 2:**
    
    
    **Input:** nums1 = [2,0,2,0], nums2 = [1,4]
    **Output:** -1
    **Explanation:** It is impossible to make the sum of both arrays equal.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `0 <= nums1[i], nums2[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1_test.py`](../../../../../../test/python/arrays/lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros/Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1_test.py) · [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2_test.py`](../../../../../../test/python/arrays/lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros/Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2_test.py) · [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3_test.py`](../../../../../../test/python/arrays/lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros/Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1.py`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1.py)

```python
class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1:
    def minSum(self, nums1: List[int], nums2: List[int]) -> int:
        sum1 = sum2 = 0
        zero1 = zero2 = 0

        for i in nums1:
            sum1 += i
            if i == 0:
                sum1 += 1
                zero1 += 1

        for i in nums2:
            sum2 += i
            if i == 0:
                sum2 += 1
                zero2 += 1

        if (zero1 == 0 and sum2 > sum1) or (zero2 == 0 and sum1 > sum2):
            return -1

        return max(sum1, sum2)
```

### 🐍 Python 2: Beats 97%✅ || 💡Minimize Equalized Array Sums with Zero Replacement — [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2.py`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

To make the sums of both arrays equal, we can replace `0`s with minimum value `1`. But if an array has no `0` and still has a lower sum, then balancing is impossible.

**🛠️ Approach**

- 🔁 Traverse both arrays
- ➕ Count `0`s and calculate sum assuming `0` becomes `1`
- ❌ If balancing isn't possible due to missing `0`s, return `-1`
- ✅ Else, return the larger adjusted sum

**⏱️ Complexity**

- **Time Complexity:** $$O(n + m)$$
- **Space Complexity:** $$O(1)$$

**🧾 Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/solutions/6729687/)_

```python
class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2:
    def minSum(self, nums1, nums2):
        nums1_sum = sum(x if x != 0 else 1 for x in nums1)
        nums2_sum = sum(x if x != 0 else 1 for x in nums2)

        nums1_zeros = nums1.count(0)
        nums2_zeros = nums2.count(0)

        if (nums1_zeros == 0 and nums2_sum > nums1_sum) or \
           (nums2_zeros == 0 and nums1_sum > nums2_sum):
            return -1
        return max(nums1_sum, nums2_sum)
```

### 🐍 Python 3: Greedy Method|C++98.98% C 100% Py3 1-liner — [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3.py`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Compute the sum & count the zeroes for `nums1 & nums2`.
If there are zeroes for both arrays, the answer is the `max(sum+zeroes)` otherwise it needs a careful check.
C++, C & Python are made
Python 1 liner is made.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on English subtitles if necessary]
1. let `sum1=0, sum2=0` be  declared as `long long`
2. let `zero1=0, zero2=0`
3. Use a loop to compute `sum1+=x` & `zero1+x==0` for `x in nums1`
4. Use a loop to compute `sum2+=x` & `zero2+x==0` for `x in nums2`
5. if some array contains no zero which means this array cannot be changed. So if `(zero1==0 && sum1<sum2+zero2)||(zero2==0 && sum2<sum1+zero1)` return -1
6. otherwise return `max(sum1+zero1, sum2+zero2)`
7. C code is given in the similar way which beats 100%
7. Python code uses `sum, count` to compute `sum1, sum2, zero1, zero2`
8. 2nd C++ is made in use of STL `reduce & count` for  `sum1, sum2, zero1, zero2`
9. Python 1-liner is made using the same logic.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n1+n2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code| C 128ms beats 100%|C++ 69ms Beats 97.63%**

**2nd C++ using STL reduce & count||C++55ms Beats 98.98%**

**Python 1-liner|829ms Beats 89.61%**

_Explanation source: [original post](https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/solutions/6729072/)_

```python
class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3:
    def minSum(self, nums1: List[int], nums2: List[int]) -> int:
        sum1, zero1=sum(nums1), nums1.count(0)
        sum2, zero2=sum(nums2), nums2.count(0)
        if (zero1==0 and sum1<sum2+zero2)or(zero2==0 and sum2<sum1+zero1):
            return -1
        return max(sum1+zero1, sum2+zero2)
```
