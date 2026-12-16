[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1984 — Minimum Difference Between Highest and Lowest of K Scores (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, where `nums[i]` represents the score of the `i^th` student. You are also given an integer `k`.

Pick the scores of any `k` students from the array so that the **difference** between the **highest** and the **lowest** of the `k` scores is **minimized**.

Return _the**minimum** possible difference_.

**Example 1:**
    
    
    **Input:** nums = [90], k = 1
    **Output:** 0
    **Explanation:** There is one way to pick score(s) of one student:
    - [**_90_**]. The difference between the highest and lowest score is 90 - 90 = 0.
    The minimum possible difference is 0.
    

**Example 2:**
    
    
    **Input:** nums = [9,4,1,7], k = 2
    **Output:** 2
    **Explanation:** There are six ways to pick score(s) of two students:
    - [**_9_** ,**_4_** ,1,7]. The difference between the highest and lowest score is 9 - 4 = 5.
    - [**_9_** ,4,**_1_** ,7]. The difference between the highest and lowest score is 9 - 1 = 8.
    - [**_9_** ,4,1,**_7_**]. The difference between the highest and lowest score is 9 - 7 = 2.
    - [9,**_4_** ,**_1_** ,7]. The difference between the highest and lowest score is 4 - 1 = 3.
    - [9,**_4_** ,1,**_7_**]. The difference between the highest and lowest score is 7 - 4 = 3.
    - [9,4,**_1_** ,**_7_**]. The difference between the highest and lowest score is 7 - 1 = 6.
    The minimum possible difference is 2.

**Constraints:**

  * `1 <= k <= nums.length <= 1000`
  * `0 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores/Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1_test.py) · [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores/Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2_test.py) · [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores/Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1.py`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1.py)

```python
class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1:
    def minimumDifference(self, nums: List[int], k: int) -> int:
        nums.sort()
        return min(nums[i + k - 1] - nums[i] for i in range(len(nums) - k + 1))
```

### 🐍 Python 2: (radix) sort then sliding window -> 1-liner|beats 100% — [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2.py`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Sort + sliding window of fixed size
LC said:
> Pick the scores of any k students from the array so that the difference between the highest and the lowest of the k scores is minimized.

So, apply sliding window of window size k to the sorted data to find the min of diff of highest and the lowest of the k scores.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. if k==1 then return 0 as the early stop for the special case
3. sort `nums`; for decing the time complexity it could be replaced by other custom sorting method. Since the constraints `1 <= k <= nums.length <= 1000, 0 <= nums[i] <= 10^5`, counting sort would be inefficient for that.
4. Initialize `diff=INT_MAX` as the returning result
5. proceed the single loop as the sliding window of fixed size kas follows: since `nums` is sorted `nums[r]>=nums[l]`

6. return `diff`
7. Add a Python 1-liner
8. For reducing the time complexity, the version of radix sort is applied with 64 buckets in use. 3 rounds will be sufficient to do the sorting task.
9. Add a C-version of radix sort implementation
10. Add a java version
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)$
radix sort: $O(n\log_{64}M)$ where $M=\max(nums)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|sort|)$
**Code|C++ 0ms Java 7ms**

**Python 1-liner|0ms**

**Radix sort|C, C++ 0ms**

**Sliding window of fixed window size can do in a single loop**

Other Leetcode question [2090. K Radius Subarray Averages](https://leetcode.com/problems/k-radius-subarray-averages/solutions/3658985/w-explanationcpythonc-solutions-sliding-wq4o0/) can be solved by such kind of sliding window.
[Please turn on the English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/solutions/7521735/)_

```python
class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2:
    def minimumDifference(self, nums: List[int], k: int) -> int:
        return  nums.sort() or min(R-L for L, R in zip(nums, nums[k-1:]))
```

### 🐍 Python 3: Most Optimised Sliding Window | O(NlogN) | O(1)  — [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3.py`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Sort the Array**: The difference between any two numbers is minimized when the numbers are close to each other in value. By sorting the array, the closest `k` numbers will always be contiguous (next to each other).
2. **Sliding Window**: Once sorted, any valid selection of $k$ students will form a "window" in the array.
    * For a window starting at index `i`, the lowest score is `nums[i]` and the highest is `nums[i + k - 1]`.
    * The difference for this window is `nums[i + k - 1] - nums[i]`.
3. **Iterate**: We simply slide this window of size $k$ across the array and keep track of the minimum difference found.

**Complexity**

- Time complexity: O(NlogN)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(logN) for sorting
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/solutions/7521921/)_

```python
class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3:
    def minimumDifference(self, nums: list[int], k: int) -> int:
        if k == 1:
            return 0

        nums.sort()

        min_diff = float('inf')

        for i in range(len(nums) - k + 1):
            current_diff = nums[i + k - 1] - nums[i]
            min_diff = min(min_diff, current_diff)

        return min_diff
```
