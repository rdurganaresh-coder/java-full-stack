<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2971 — Find Polygon With the Largest Perimeter

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Prefix Sum, Polygons*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2971** | 🟡 Medium | Array, Greedy, Sorting, Prefix Sum, Polygons | [`Solution2971_FindPolygonWithTheLargestPerimeter_Approach1.java`](./Solution2971_FindPolygonWithTheLargestPerimeter_Approach1.java) · [`Solution2971_FindPolygonWithTheLargestPerimeter_Approach2.java`](./Solution2971_FindPolygonWithTheLargestPerimeter_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-polygon-with-the-largest-perimeter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **positive** integers `nums` of length `n`.

A **polygon** is a closed plane figure that has at least `3` sides. The **longest side** of a polygon is **smaller** than the sum of its other sides.

Conversely, if you have `k` (`k >= 3`) **positive** real numbers `a_1`, `a_2`, `a_3`, ..., `a_k` where `a_1 <= a_2 <= a_3 <= ... <= a_k` **and** `a_1 + a_2 + a_3 + ... + a_k-1 > a_k`, then there **always** exists a polygon with `k` sides whose lengths are `a_1`, `a_2`, `a_3`, ..., `a_k`.

The **perimeter** of a polygon is the sum of lengths of its sides.

Return _the**largest** possible **perimeter** of a **polygon** whose sides can be formed from_ `nums`, _or_ `-1` _if it is not possible to create a polygon_.

**Example 1:**
    
    
    **Input:** nums = [5,5,5]
    **Output:** 15
    **Explanation:** The only possible polygon that can be made from nums has 3 sides: 5, 5, and 5. The perimeter is 5 + 5 + 5 = 15.
    

**Example 2:**
    
    
    **Input:** nums = [1,12,1,2,5,50,3]
    **Output:** 12
    **Explanation:** The polygon with the largest perimeter which can be made from nums has 5 sides: 1, 1, 2, 3, and 5. The perimeter is 1 + 1 + 2 + 3 + 5 = 12.
    We cannot have a polygon with either 12 or 50 as the longest side because it is not possible to include 2 or more smaller sides that have a greater sum than either of them.
    It can be shown that the largest possible perimeter is 12.
    

**Example 3:**
    
    
    **Input:** nums = [5,5,50]
    **Output:** -1
    **Explanation:** There is no possible way to form a polygon from nums, as a polygon has at least 3 sides and 50 > 5 + 5.
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2971_FindPolygonWithTheLargestPerimeter_Approach1.java`](./Solution2971_FindPolygonWithTheLargestPerimeter_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**DO GIVE IT A LIKE IF THAT WAS HELPFUL\uD83E\uDEE1\uD83D\uDC47**

---

---

**Approaches**

(Also explained in the code)

**Approach 1( With Backward Iteration)**

1. Sum all the elements in the nums array.
1. Traverse the array backwards.
2. Check if the sum minus the current element is greater than the current element.
3. If the condition is met, return the sum plus the current element as the perimeter.
4. If no suitable perimeter is found, return -1.

**Complexity**

- Time complexity:
   $$O(nlogn)$$

- Space complexity:
   $$O(1)$$

**Approach 2 ( With Forward Iteration )**

1. **Sort the array:** Start by sorting the array of numbers in ascending order.

1. **Initialize variables:** Set up variables to track the running sum (`sum`) and the largest perimeter found so far (`ans`).

1. **Iterate through the sorted array:** Loop through each number in the sorted array.

1. **Check polygon condition:** For each number, check if it\'s smaller than the sum of all previous numbers encountered.

1. **Update largest perimeter:** If the condition is met, update `ans` with the sum of the current number and the running `sum`. Finally, return the largest perimeter found (`ans`).

**Complexity**

- Time complexity:
   $$O(nlogn)$$

- Space complexity:
   $$O(1)$$

**DO GIVE IT A LIKE IF THAT WAS HELPFUL\uD83E\uDEE1\uD83D\uDC47**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/find-polygon-with-the-largest-perimeter/solutions/4729097/)_

```java
import java.util.*;

public class Solution2971_FindPolygonWithTheLargestPerimeter_Approach1 {
    public long largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        long previousElementsSum = 0;
        long ans = -1;
        for (int num : nums) {
            if (num < previousElementsSum) {
                ans = num + previousElementsSum;
            }
            previousElementsSum += num;
        }
        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2971_FindPolygonWithTheLargestPerimeter_Approach2.java`](./Solution2971_FindPolygonWithTheLargestPerimeter_Approach2.java)

```java
import java.util.*;

public class Solution2971_FindPolygonWithTheLargestPerimeter_Approach2 {
    
    public long largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        long res = -1, amt = 0;

        for (int i : nums) {
            if (amt > i)
                res = amt + i;
            amt += i;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2971_FindPolygonWithTheLargestPerimeter_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2971_find_polygon_with_the_largest_perimeter/java/Solution2971_FindPolygonWithTheLargestPerimeter_Approach1Test.java)
- [`Solution2971_FindPolygonWithTheLargestPerimeter_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2971_find_polygon_with_the_largest_perimeter/java/Solution2971_FindPolygonWithTheLargestPerimeter_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
