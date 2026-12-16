[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2488 — Count Subarrays With Median K (Python)

## 📖 Problem Statement

You are given an array `nums` of size `n` consisting of **distinct** integers from `1` to `n` and a positive integer `k`.

Return _the number of non-empty subarrays in_`nums` _that have a**median** equal to _`k`.

**Note** :

  * The median of an array is the **middle** element after sorting the array in **ascending** order. If the array is of even length, the median is the **left** middle element. 
    * For example, the median of `[2,3,1,4]` is `2`, and the median of `[8,4,3,5,1]` is `4`.
  * A subarray is a contiguous part of an array.



**Example 1:**
    
    
    **Input:** nums = [3,2,1,4,5], k = 4
    **Output:** 3
    **Explanation:** The subarrays that have a median equal to 4 are: [4], [4,5] and [1,4,5].
    

**Example 2:**
    
    
    **Input:** nums = [2,3,1], k = 3
    **Output:** 1
    **Explanation:** [3] is the only subarray that has a median equal to 3.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i], k <= n`
  * The integers in `nums` are distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2488_CountSubarraysWithMedianK_test.py`](../../../../../../test/python/arrays/lc_2488_count_subarrays_with_median_k/Solution2488_CountSubarraysWithMedianK_test.py)

### 🐍 Python 1: Python 3   |||   7 lines,  w/ example   ||   T/S: 62% / 99% — [`Solution2488_CountSubarraysWithMedianK.py`](./Solution2488_CountSubarraysWithMedianK.py)

#### 📝 Explanation

[https://leetcode.com/problems/count-subarrays-with-median-k/submissions/1277527921/](https://leetcode.com/problems/count-subarrays-with-median-k/submissions/1277527921/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*) *N* ~ `len(nums)`

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-median-k/solutions/2854521/)_

```python
class Solution2488_CountSubarraysWithMedianK:
    def countSubarrays(self, nums: List[int], k: int) -> int:

        d, iMed = defaultdict(int), nums.index(k)   #  Ex:  [3, 2, 1, 4, 5]   k = 4
        ans, diff, d[0] = 0, 0, 1
                                                    #   i     n    diff   ans      d
        for i, n in enumerate(nums):                #  ––––  ––––  ––––  ––––   ––––
                                                    #   0     3     -1     0    {0: 1, -1: 1}
            diff+= (n>k) - (n<k)                    #   1     2     -2     0    {0: 1, -1: 1, -2: 1}
                                                    #   2     1     -3     0    {0: 1, -1: 1, -2: 1, -3: 1}
            if i < iMed: d[diff]+= 1                #   3     4     -3     1    {0: 1, -1: 1, -2: 1, -3: 1, -4: 0}
                                                    #   4     5     -2     3    {0: 1, -1: 1, -2: 1, -3: 1, -4: 0}
            else: ans += (d[diff] + d[diff-1])      #                      |
                                                    #                    return 3
        return ans
```
