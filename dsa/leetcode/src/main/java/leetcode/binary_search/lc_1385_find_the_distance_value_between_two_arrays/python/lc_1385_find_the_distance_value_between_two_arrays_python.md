[← Back to Binary Search](../../README.md)

# 🧩 #1385 — Find the Distance Value Between Two Arrays (Python)

## 📖 Problem Statement

You are given two integer arrays `arr1` and `arr2`, and an integer `d`.

An element `arr1[i]` is called **far** when every element `arr2[j]` satisfies `|arr1[i] - arr2[j]| > d`. In other words, no element of `arr2` lies within distance `d` of it.

Return the **distance** value, which is the number of **far** elements in `arr1`.

**Example 1:**

**Input:** arr1 = [4,5,8], arr2 = [10,9,1,8], d = 2

**Output:** 2

**Explanation:**

  * 4 is far. Its nearest value in `arr2` is 1, and `|4 - 1| = 3`, which is greater than `d = 2`.
  * 5 is far. Its nearest value in `arr2` is 8, and `|5 - 8| = 3`, which is greater than `d = 2`.
  * 8 is not far, because `|8 - 8| = 0` is at most `d = 2`.
  * Two elements are far, so the distance value is 2.



**Example 2:**

**Input:** arr1 = [1,4,2,3], arr2 = [-4,-3,6,10,20,30], d = 3

**Output:** 2

**Explanation:**

  * 1 is far. Its nearest value in `arr2` is -3, and `|1 - (-3)| = 4`, which is greater than `d = 3`.
  * 2 is far. Its nearest value in `arr2` is 6, and `|2 - 6| = 4`, which is greater than `d = 3`.
  * 4 is not far, because `|4 - 6| = 2` is at most `d = 3`.
  * 3 is not far, because `|3 - 6| = 3` is at most `d = 3`.
  * Two elements are far, so the distance value is 2.



**Example 3:**

**Input:** arr1 = [2,1,100,3], arr2 = [-5,-2,10,-3,7], d = 6

**Output:** 1

**Explanation:**

  * 100 is far. Its nearest value in `arr2` is 10, and `|100 - 10| = 90`, which is greater than `d = 6`.
  * 2 is not far, because `|2 - (-2)| = 4` is at most `d = 6`.
  * 1 is not far, because `|1 - (-2)| = 3` is at most `d = 6`.
  * 3 is not far, because `|3 - 7| = 4` is at most `d = 6`.
  * One element is far, so the distance value is 1.



**Constraints:**

  * `1 <= arr1.length, arr2.length <= 500`
  * `-1000 <= arr1[i], arr2[j] <= 1000`
  * `0 <= d <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1385_find_the_distance_value_between_two_arrays/Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1_test.py) · [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1385_find_the_distance_value_between_two_arrays/Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2_test.py) · [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1385_find_the_distance_value_between_two_arrays/Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1.py`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1.py)

```python
class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach1:
    def findTheDistanceValue(
        self, arr1: List[int], arr2: List[int], d: int
    ) -> int:
        cnt = 0
        for x in arr1:
            if all(abs(x - y) > d for y in arr2):
                cnt += 1
        return cnt
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2.py`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2.py)

```python
class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2:
    def findTheDistanceValue(
        self, arr1: List[int], arr2: List[int], d: int
    ) -> int:
        arr2.sort()
        cnt = 0
        for x in arr1:
            p = bisect.bisect_left(arr2, x)
            if p == len(arr2) or abs(x - arr2[p]) > d:
                if p == 0 or abs(x - arr2[p - 1]) > d:
                    cnt += 1
        return cnt
```

### 🐍 Python 3: God is Great 515 — [`Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3.py`](./Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-the-distance-value-between-two-arrays/solutions/8602153/)_

```python
class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3:
    def findTheDistanceValue(self, arr1: List[int], arr2: List[int], d: int) -> int:
        count=0
        for i in arr1:
            for j in arr2:
                if abs(i-j)<=d:
                    count+=1
                    break
        return len(arr1)-count
  #please upvote me it would encourage me alot
```
