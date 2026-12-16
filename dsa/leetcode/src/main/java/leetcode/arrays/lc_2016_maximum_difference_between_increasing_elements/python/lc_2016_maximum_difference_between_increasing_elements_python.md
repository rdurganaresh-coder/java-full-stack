[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2016 — Maximum Difference Between Increasing Elements (Python)

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of size `n`, find the **maximum difference** between `nums[i]` and `nums[j]` (i.e., `nums[j] - nums[i]`), such that `0 <= i < j < n` and `nums[i] < nums[j]`.

Return _the**maximum difference**. _If no such `i` and `j` exists, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [7,**_1_** ,**_5_** ,4]
    **Output:** 4
    **Explanation:**
    The maximum difference occurs with i = 1 and j = 2, nums[j] - nums[i] = 5 - 1 = 4.
    Note that with i = 1 and j = 0, the difference nums[j] - nums[i] = 7 - 1 = 6, but i > j, so it is not valid.
    

**Example 2:**
    
    
    **Input:** nums = [9,4,3,2]
    **Output:** -1
    **Explanation:**
    There is no i and j such that i < j and nums[i] < nums[j].
    

**Example 3:**
    
    
    **Input:** nums = [**_1_** ,5,2,**_10_**]
    **Output:** 9
    **Explanation:**
    The maximum difference occurs with i = 0 and j = 3, nums[j] - nums[i] = 10 - 1 = 9.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 1000`
  * `1 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1_test.py`](../../../../../../test/python/arrays/lc_2016_maximum_difference_between_increasing_elements/Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1_test.py) · [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2_test.py`](../../../../../../test/python/arrays/lc_2016_maximum_difference_between_increasing_elements/Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2_test.py) · [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3_test.py`](../../../../../../test/python/arrays/lc_2016_maximum_difference_between_increasing_elements/Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1.py`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1.py)

```python
class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1:
    def maximumDifference(self, nums: List[int]) -> int:
        n = len(nums)
        ans, premin = -1, nums[0]

        for i in range(1, n):
            if nums[i] > premin:
                ans = max(ans, nums[i] - premin)
            else:
                premin = nums[i]

        return ans
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨ 2 Approach 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2.py`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2.py)

#### 📝 Explanation

---

**✅ Intuition**

We need to find the maximum difference `nums[j] - nums[i]` such that `j > i` and `nums[i] < nums[j]`.
The naive way is to try all pairs `(i, j)` and track the maximum valid difference.

---

**✅ Approach**

* Iterate through all pairs `(i, j)` where `j > i`.
* Check if `nums[i] < nums[j]`.
* If yes, compute `nums[j] - nums[i]` and update the maximum difference found so far.
* If no such pair exists, return `-1`.

---

**✅ Complexity**

* **Time complexity:** $O(n^2)$
  We check every pair of indices in the array.

* **Space complexity:** $O(1)$
  We only use constant space to track the answer.

---

----

**APPROACH (2)**

---

**✅ Intuition**

Instead of checking all possible pairs, we can just keep track of the **minimum value seen so far** and check the difference between the current value and that minimum.
If `nums[i] > minVal`, the current value can form a valid increasing pair and we compute the difference.

---

**✅ Approach**

* Start with the first element as the minimum (`minVal`).
* Traverse the array from the second element.
* For each element:

  * If it's greater than `minVal`, update `maxDiff` with `nums[i] - minVal`.
  * Otherwise, update `minVal` to the current number.
* Return `maxDiff` (or `-1` if no valid pair was found).

---

**✅ Complexity**

* **Time complexity:** $O(n)$
  Single pass through the list.

* **Space complexity:** $O(1)$
  Constant extra space.

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-increasing-elements/solutions/6848804/)_

```python
class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach2:
    def maximumDifference(self, nums: List[int]) -> int:
        ans = -1
        for i in range(len(nums) - 1):
            for j in range(i + 1, len(nums)):
                if nums[i] < nums[j]:
                    ans = max(ans, nums[j] - nums[i])
        return ans
```

### 🐍 Python 3: Tracking min vs 2-pointer|C++ Py3 beats 100% — [`Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3.py`](./Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
An easy question.
Track min in `num`
2nd approach is to use 2-pointer method which is more subtle.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `xMin=nums[0], n=nums.size()`
2. let `maxD=-1` be the current max difference
3. Proceed from i=1 to i=n-1 do the following

4. `maxD` is the answer
5. Python code is made in the similar way
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++, Python 0ms**

**2-pointer Method**

1. Let `l=0, r=n-1` be 2 pointers
2. The left part to track min; the right part to track the max
3. Set `int maxD=-1, xMinL=1e9, xMaxR=-1`
4. Proceed the 2-pointer procedure as follows

5. return `maxD==0?-1:maxD`, since 0 is impossible

**code|0ms**

**similar question LC 121**

[121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/solutions/3758901/c-python-greedy-explain-w-pyplot/)
[Please turn on English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-between-increasing-elements/solutions/6848046/)_

```python
class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach3:
    def maximumDifference(self, nums: List[int]) -> int:
        xMin, n=10**9, len(nums)
        maxD=-1
        for x in nums:
            if x<=xMin: xMin=x
            else: maxD=max(maxD, x-xMin)
        return maxD
```
