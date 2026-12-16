[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1577 — Number of Ways Where Square of Number Is Equal to Product of Two Numbers (Python)

## 📖 Problem Statement

Given two arrays of integers `nums1` and `nums2`, return the number of triplets formed (type 1 and type 2) under the following rules:

  * Type 1: Triplet (i, j, k) if `nums1[i]^2 == nums2[j] * nums2[k]` where `0 <= i < nums1.length` and `0 <= j < k < nums2.length`.
  * Type 2: Triplet (i, j, k) if `nums2[i]^2 == nums1[j] * nums1[k]` where `0 <= i < nums2.length` and `0 <= j < k < nums1.length`.



**Example 1:**
    
    
    **Input:** nums1 = [7,4], nums2 = [5,2,8,9]
    **Output:** 1
    **Explanation:** Type 1: (1, 1, 2), nums1[1]^2 = nums2[1] * nums2[2]. (4^2 = 2 * 8). 
    

**Example 2:**
    
    
    **Input:** nums1 = [1,1], nums2 = [1,1,1]
    **Output:** 9
    **Explanation:** All Triplets are valid, because 1^2 = 1 * 1.
    Type 1: (0,0,1), (0,0,2), (0,1,2), (1,0,1), (1,0,2), (1,1,2).  nums1[i]^2 = nums2[j] * nums2[k].
    Type 2: (0,0,1), (1,0,1), (2,0,1). nums2[i]^2 = nums1[j] * nums1[k].
    

**Example 3:**
    
    
    **Input:** nums1 = [7,7,8,3], nums2 = [1,2,9,7]
    **Output:** 2
    **Explanation:** There are 2 valid triplets.
    Type 1: (3,0,2).  nums1[3]^2 = nums2[0] * nums2[2].
    Type 2: (3,0,1).  nums2[3]^2 = nums1[0] * nums1[1].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `1 <= nums1[i], nums2[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers_test.py`](../../../../../../test/python/two_pointers/lc_1577_number_of_ways_where_square_of_number_is_equal_to_product_of_t/Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers_test.py)

### 🐍 Python 1: Two Pointers + Hash | O(n^2) Time  — [`Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers.py`](./Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers.py)

#### 📝 Explanation

**Approach**

Two Pointers + Hash

**Complexity**

- Time complexity: $$O(n^2)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-where-square-of-number-is-equal-to-product-of-two-numbers/solutions/6875328/)_

```python
class Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers:
    def numTriplets(self, nums1: List[int], nums2: List[int]) -> int:
        nums1.sort()
        nums2.sort()
        def countTriplets(numsA, numsB):
            cnt = Counter(numsB)
            count  = 0
            for i in range(len(numsA)):
                target = numsA[i] * numsA[i]
                j, k = 0, len(numsB) - 1
                while j < k:
                    if numsB[j] * numsB[k] > target:
                        k -= 1
                    elif numsB[j] * numsB[k] < target:
                        j += 1
                    else:
                        if numsB[j] == numsB[k]:
                            # compute combination: 
                            # C(cnt[j], 2) = cnt[j]! / (cnt[j] - 2)! * 2! = (cnt[j] * (cnt[j] - 1)) / 2
                            count += (cnt[numsB[j]] * (cnt[numsB[j]] - 1) // 2)
                            break
                        else:
                            count += cnt[numsB[j]] * cnt[numsB[k]]
                            val_j, val_k = numsB[j], numsB[k]
                        while j < k and numsB[j] == val_j:
                            j += 1
                        while j < k and numsB[k] == val_k:
                            k -= 1
            return count
        return countTriplets(nums1, nums2) + countTriplets(nums2, nums1)
```
