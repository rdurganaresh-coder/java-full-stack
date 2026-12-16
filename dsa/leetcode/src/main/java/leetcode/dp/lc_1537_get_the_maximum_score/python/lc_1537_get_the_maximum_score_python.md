[← Back to Dynamic Programming](../../README.md)

# 🧩 #1537 — Get the Maximum Score (Python)

## 📖 Problem Statement

You are given two **sorted** arrays of distinct integers `nums1` and `nums2`.

A **valid** __** path** is defined as follows:

  * Choose array `nums1` or `nums2` to traverse (from index-0).
  * Traverse the current array from left to right.
  * If you are reading any value that is present in `nums1` and `nums2` you are allowed to change your path to the other array. (Only one repeated value is considered in the valid path).



The **score** is defined as the sum of unique values in a valid path.

Return _the maximum score you can obtain of all possible**valid paths**_. Since the answer may be too large, return it modulo `10^9 + 7`.

**Example 1:**

![](../java/images/lc_1537_get_the_maximum_score_img1.png)
    
    
    **Input:** nums1 = [2,4,5,8,10], nums2 = [4,6,8,9]
    **Output:** 30
    **Explanation:** Valid paths:
    [2,4,5,8,10], [2,4,5,8,9], [2,4,6,8,9], [2,4,6,8,10],  (starting from nums1)
    [4,6,8,9], [4,5,8,10], [4,5,8,9], [4,6,8,10]    (starting from nums2)
    The maximum is obtained with the path in green **[2,4,6,8,10]**.
    

**Example 2:**
    
    
    **Input:** nums1 = [1,3,5,7,9], nums2 = [3,5,100]
    **Output:** 109
    **Explanation:** Maximum sum is obtained with the path **[1,3,5,100]**.
    

**Example 3:**
    
    
    **Input:** nums1 = [1,2,3,4,5], nums2 = [6,7,8,9,10]
    **Output:** 40
    **Explanation:** There are no common elements between nums1 and nums2.
    Maximum sum is obtained with the path [6,7,8,9,10].
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^7`
  * `nums1` and `nums2` are strictly increasing.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1537_GetTheMaximumScore_Approach1_test.py`](../../../../../../test/python/dp/lc_1537_get_the_maximum_score/Solution1537_GetTheMaximumScore_Approach1_test.py) · [`Solution1537_GetTheMaximumScore_Approach2_test.py`](../../../../../../test/python/dp/lc_1537_get_the_maximum_score/Solution1537_GetTheMaximumScore_Approach2_test.py) · [`Solution1537_GetTheMaximumScore_Approach3_test.py`](../../../../../../test/python/dp/lc_1537_get_the_maximum_score/Solution1537_GetTheMaximumScore_Approach3_test.py)

### 🐍 Python 1: Get the Maximum Score. — [`Solution1537_GetTheMaximumScore_Approach1.py`](./Solution1537_GetTheMaximumScore_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/get-the-maximum-score/solutions/8089132/)_

```python
class Solution1537_GetTheMaximumScore_Approach1:
    def maxSum(self, nums1: List[int], nums2: List[int]) -> int:
        ## RC ##
        ## APPROACH : GREEDY ##
        ## LOGIC ##
        ## 1. similar to merging 2 sorted arrays
        ## 2. Maintain sum for each array
        ## 3. when you find the same element in both arrays, only take maximum of sum1, sum2 and reset them

        p1, p2, sum1, sum2, result = 0, 0, 0, 0, 0
        while(p1 < len(nums1) and p2 < len(nums2)):
            if nums1[p1] == nums2[p2]:
                result += max(sum1, sum2) + nums1[p1]
                sum1, sum2 = 0, 0
                p1, p2 = p1 + 1, p2 + 1
            elif nums1[p1] < nums2[p2]:
                sum1 += nums1[p1]
                p1 += 1
            else:
                sum2 += nums2[p2]
                p2 += 1

        while(p1 < len(nums1)):
            sum1 += nums1[p1]
            p1 += 1

        while(p2 < len(nums2)):
            sum2 += nums2[p2]
            p2 += 1

        return (result + max(sum1 , sum2)) % (10**9 + 7)
```

### 🐍 Python 2: Fastest python3 solution — [`Solution1537_GetTheMaximumScore_Approach2.py`](./Solution1537_GetTheMaximumScore_Approach2.py)

```python
class Solution1537_GetTheMaximumScore_Approach2:
    def maxSum(self, nums1: List[int], nums2: List[int]) -> int:
        it1 = iter(nums1)
        it2 = iter(nums2)
        sum1 = sum2 = 0
        try:
            while True:
                num1 = next(it1)
                sum1 += num1
                num2 = next(it2)
                sum2 += num2
                while num1 != num2:
                    if num1 > num2:
                        num2 = next(it2)
                        sum2 += num2
                    else:
                        num1 = next(it1)
                        sum1 += num1
                sum1 = sum2 = max(sum1, sum2)
        except StopIteration:
            sum1 += sum(it1)
            sum2 += sum(it2)
            return max(sum1, sum2) % 1_000_000_007
```

### 🐍 Python 3: Beginner + Advanced Two Pointers Solutions! — [`Solution1537_GetTheMaximumScore_Approach3.py`](./Solution1537_GetTheMaximumScore_Approach3.py)

#### 📝 Explanation

**Beginner Solution**

---

**Advanced Solution**

_Explanation source: [original post](https://leetcode.com/problems/get-the-maximum-score/solutions/6505123/)_

```python
class Solution1537_GetTheMaximumScore_Approach3:
    def maxSum(self, nums1: List[int], nums2: List[int]) -> int:
        ans = i = j = 0
        curr1, curr2 = nums1[0], nums2[0]
        m, n = len(nums1), len(nums2)
        while i < m or j < n:
            if i == m:
                curr2 += sum(nums2[j+1:n])
                j = n
                break
            elif j == n:
                curr1 += sum(nums1[i+1:m])
                i = m
                break
            if nums1[i] == nums2[j]:
                ans += max(curr1, curr2)
                i += 1
                j += 1
                curr1 = nums1[i] if i != m else 0
                curr2 = nums2[j] if j != n else 0
            elif nums1[i] < nums2[j]:
                i += 1
                curr1 += nums1[i] if i != m else 0
            elif nums1[i] > nums2[j]:
                j += 1
                curr2 += nums2[j] if j != n else 0
        return (ans + max(curr1, curr2)) % (10**9 + 7)
```
