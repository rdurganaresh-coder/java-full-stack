[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2956 — Find Common Elements Between Two Arrays (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` of sizes `n` and `m`, respectively. Calculate the following values:

  * `answer1` : the number of indices `i` such that `nums1[i]` exists in `nums2`.
  * `answer2` : the number of indices `i` such that `nums2[i]` exists in `nums1`.



Return `[answer1,answer2]`.

**Example 1:**

**Input:** nums1 = [2,3,2], nums2 = [1,2]

**Output:** [2,1]

**Explanation:**

![](../java/images/lc_2956_find_common_elements_between_two_arrays_img1.gif)

**Example 2:**

**Input:** nums1 = [4,3,2,3,1], nums2 = [2,2,5,2,3,6]

**Output:** [3,4]

**Explanation:**

The elements at indices 1, 2, and 3 in `nums1` exist in `nums2` as well. So `answer1` is 3.

The elements at indices 0, 1, 3, and 4 in `nums2` exist in `nums1`. So `answer2` is 4.

**Example 3:**

**Input:** nums1 = [3,4,2,3], nums2 = [1,5]

**Output:** [0,0]

**Explanation:**

No numbers are common between `nums1` and `nums2`, so answer is [0,0].

**Constraints:**

  * `n == nums1.length`
  * `m == nums2.length`
  * `1 <= n, m <= 100`
  * `1 <= nums1[i], nums2[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach1_test.py`](../../../../../../test/python/arrays/lc_2956_find_common_elements_between_two_arrays/Solution2956_FindCommonElementsBetweenTwoArrays_Approach1_test.py) · [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach2_test.py`](../../../../../../test/python/arrays/lc_2956_find_common_elements_between_two_arrays/Solution2956_FindCommonElementsBetweenTwoArrays_Approach2_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% 🔥 | Easy to Understand 💡 | Efficient ⚡ | 2 Approaches 🔄 — [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach1.py`](./Solution2956_FindCommonElementsBetweenTwoArrays_Approach1.py)

#### 📝 Explanation

---
**Approach 1**

---

**Intuition**

Looking at this problem, I need to count how many elements from nums1 exist in nums2, and vice versa. Two separate counts are needed - one for each direction. I'll iterate through each array and check membership in the other array.

**Approach**

I'm using two separate counting loops:
1. Initialize left counter to 0 (for nums1 elements in nums2)
2. Initialize right counter to 0 (for nums2 elements in nums1)
3. First loop through nums1:
   - For each element, check if it exists in nums2
   - If yes, increment left counter
4. Second loop through nums2:
   - For each element, check if it exists in nums1
   - If yes, increment right counter
5. Return both counts as a list [left, right]

The two passes ensure we count both directions of intersection independently.

**Complexity**

- Time complexity: $$O(n \cdot m)$$
  where n is the length of nums1 and m is the length of nums2. For each element in nums1, we check membership in nums2 (O(m)), and vice versa.

- Space complexity: $$O(1)$$
  We only use two counter variables regardless of input size (not counting the output list).

**Approach 2**

---

**Intuition**

Looking at this problem, I realized the previous approach was inefficient because checking membership in a list is O(n). Converting the arrays to sets first makes membership checks O(1) on average, which speeds things up significantly when dealing with larger arrays.

**Approach**

I'm using sets for efficient membership testing:
1. Convert nums1 to set1 for fast lookups
2. Convert nums2 to set2 for fast lookups
3. Count elements from nums1 that exist in set2:
   - Use a generator expression with sum()
   - For each x in nums1, check if x is in set2
   - Count 1 for each match
4. Count elements from nums2 that exist in set1:
   - Same approach in reverse direction
5. Return both counts as [left, right]

The set conversion is the key optimization - it trades some upfront space for much faster lookups.

**Complexity**

- Time complexity: $$O(n + m)$$
  where n is the length of nums1 and m is the length of nums2. Converting to sets takes O(n) + O(m), and counting with set membership checks is O(n) + O(m).

- Space complexity: $$O(n + m)$$
  We create two sets that store unique elements from both arrays, which in the worst case could be all elements.

_Explanation source: [original post](https://leetcode.com/problems/find-common-elements-between-two-arrays/solutions/7414610/)_

```python
class Solution2956_FindCommonElementsBetweenTwoArrays_Approach1(object):
    def findIntersectionValues(self, nums1, nums2):
        left = 0
        right = 0

        for i in nums1:
            if i in nums2:
                left += 1

        for j in nums2:
            if j in nums1:
                right += 1

        return [left, right]
```

### 🐍 Python 2: Simple Python Solution - Beats 100% — [`Solution2956_FindCommonElementsBetweenTwoArrays_Approach2.py`](./Solution2956_FindCommonElementsBetweenTwoArrays_Approach2.py)

```python
class Solution2956_FindCommonElementsBetweenTwoArrays_Approach2:
    def findIntersectionValues(self, nums1: list[int], nums2: list[int]) -> list[int]:
        ans1, ans2 = 0, 0
        set1, set2 = set(nums1), set(nums2)
        for num in nums1:
            if num in set2:
                ans1 += 1
        for num in nums2:
            if num in set1:
                ans2 += 1
        return [ans1, ans2]
```
