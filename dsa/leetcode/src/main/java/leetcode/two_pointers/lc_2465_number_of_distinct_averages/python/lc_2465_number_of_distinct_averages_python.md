[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2465 — Number of Distinct Averages (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of **even** length.

As long as `nums` is **not** empty, you must repetitively:

  * Find the minimum number in `nums` and remove it.
  * Find the maximum number in `nums` and remove it.
  * Calculate the average of the two removed numbers.



The **average** of two numbers `a` and `b` is `(a + b) / 2`.

  * For example, the average of `2` and `3` is `(2 + 3) / 2 = 2.5`.



Return _the number of**distinct** averages calculated using the above process_.

**Note** that when there is a tie for a minimum or maximum number, any can be removed.

**Example 1:**
    
    
    **Input:** nums = [4,1,4,0,3,5]
    **Output:** 2
    **Explanation:**
    1. Remove 0 and 5, and the average is (0 + 5) / 2 = 2.5. Now, nums = [4,1,4,3].
    2. Remove 1 and 4. The average is (1 + 4) / 2 = 2.5, and nums = [4,3].
    3. Remove 3 and 4, and the average is (3 + 4) / 2 = 3.5.
    Since there are 2 distinct numbers among 2.5, 2.5, and 3.5, we return 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,100]
    **Output:** 1
    **Explanation:**
    There is only one average to be calculated after removing 1 and 100, so we return 1.
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `nums.length` is even.
  * `0 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2465_NumberOfDistinctAverages_test.py`](../../../../../../test/python/two_pointers/lc_2465_number_of_distinct_averages/Solution2465_NumberOfDistinctAverages_test.py)

### 🐍 Python 1: Two Pointers 🔥🔥🔥 | Beats 100% 🚀 | Easy to Understand 🧠 — [`Solution2465_NumberOfDistinctAverages.py`](./Solution2465_NumberOfDistinctAverages.py)

#### 📝 Explanation

**🧠Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We want to form distinct averages by pairing the smallest and largest numbers from the list, using each element exactly once. This naturally suggests a two-pointer approach after sorting.

**🚀Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the list to arrange elements in ascending order.

1. Use two pointers:

    - left starts at beginning (smallest element)

    - right starts at end (largest element)

1. Form pairs (nums[left], nums[right])

1. Compute average and store in a set to keep only unique values.

1. Move pointers inward after each pair.

1. Return the number of distinct averages stored in the set.

**⏱️Complexity**

- Time complexity: O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**📊Two Pointers**

_Explanation source: [original post](https://leetcode.com/problems/number-of-distinct-averages/solutions/6639907/)_

```python
class Solution2465_NumberOfDistinctAverages:
    def distinctAverages(self, nums: List[int]) -> int:
        res = set()
        nums = sorted(nums)
        left , right = 0 , len(nums) - 1
        while left < right:
            res.add(((nums[left] + nums[right]) / 2))
            left += 1
            right -= 1
        return len(res)
```
