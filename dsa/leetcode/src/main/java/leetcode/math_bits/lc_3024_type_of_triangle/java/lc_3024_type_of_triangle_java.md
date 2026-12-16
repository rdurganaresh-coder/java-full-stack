<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3024 — Type of Triangle

### *Bit Manipulation & Math · Array, Math, Sorting, Polygons*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3024** | 🟢 Easy | Array, Math, Sorting, Polygons | [`Solution3024_TypeOfTriangle_Approach1.java`](./Solution3024_TypeOfTriangle_Approach1.java) · [`Solution3024_TypeOfTriangle_Approach2.java`](./Solution3024_TypeOfTriangle_Approach2.java) · [`Solution3024_TypeOfTriangle_Approach3.java`](./Solution3024_TypeOfTriangle_Approach3.java) | [Open Problem](https://leetcode.com/problems/type-of-triangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `3` which can form the sides of a triangle.

  * A triangle is called **equilateral** if it has all sides of equal length.
  * A triangle is called **isosceles** if it has exactly two sides of equal length.
  * A triangle is called **scalene** if all its sides are of different lengths.



Return _a string representing_ _the type of triangle that can be formed_ _or_`"none"`_if it**cannot** form a triangle._

**Example 1:**
    
    
    **Input:** nums = [3,3,3]
    **Output:** "equilateral"
    **Explanation:** Since all the sides are of equal length, therefore, it will form an equilateral triangle.
    

**Example 2:**
    
    
    **Input:** nums = [3,4,5]
    **Output:** "scalene"
    **Explanation:** 
    nums[0] + nums[1] = 3 + 4 = 7, which is greater than nums[2] = 5.
    nums[0] + nums[2] = 3 + 5 = 8, which is greater than nums[1] = 4.
    nums[1] + nums[2] = 4 + 5 = 9, which is greater than nums[0] = 3. 
    Since the sum of the two sides is greater than the third side for all three cases, therefore, it can form a triangle.
    As all the sides are of different lengths, it will form a scalene triangle.
    

**Constraints:**

  * `nums.length == 3`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3024_TypeOfTriangle_Approach1.java`](./Solution3024_TypeOfTriangle_Approach1.java)

```java
import java.util.*;

public class Solution3024_TypeOfTriangle_Approach1 {

    public String triangleType(int[] nums) {
        Arrays.sort(nums);
        if (nums[0] + nums[1] <= nums[2]) {
            return "none";
        } else if (nums[0] == nums[2]) {
            return "equilateral";
        } else if (nums[0] == nums[1] || nums[1] == nums[2]) {
            return "isosceles";
        } else {
            return "scalene";
        }
    }
}
```

### 💡 Approach 2: Cpp / Java ||🫅Sorting ||👍100% beats ||😊easy to understand  — [`Solution3024_TypeOfTriangle_Approach2.java`](./Solution3024_TypeOfTriangle_Approach2.java)

#### 📝 Explanation

**Intuition**

The triangle type depends on two checks:
1. Whether the side lengths can form a valid triangle using the triangle inequality.
2. The number of unique side lengths:
   - 1 unique → equilateral
   - 2 unique → isosceles
   - 3 unique → scalene

---
**Approach**

1. Sort the array to ensure the largest side is last.
2. Check the **triangle inequality**: if `a + b <= c`, it can't form a triangle.
3. Use a `set` to count the number of distinct side lengths:
   - Size 1 → "equilateral"
   - Size 2 → "isosceles"
   - Size 3 → "scalene"

---
**Complexity**

- Time complexity: $$O(n \log n)$$ due to sorting
- Space complexity: $$O(n)$$ for the set

---

---

_Explanation source: [original post](https://leetcode.com/problems/type-of-triangle/solutions/6757592/)_

```java
import java.util.*;

public class Solution3024_TypeOfTriangle_Approach2 {
    public String triangleType(int[] nums) {
        Arrays.sort(nums);
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        if (nums[0] + nums[1] <= nums[2]) return "none";
        if (set.size() == 1) return "equilateral";
        if (set.size() == 2) return "isosceles";
        return "scalene";
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution3024_TypeOfTriangle_Approach3.java`](./Solution3024_TypeOfTriangle_Approach3.java)

#### 📝 Explanation

-----
-----

**🧠 **Intuition**

To determine the type of triangle from side lengths, we rely on two foundational geometric rules:

1. The **Triangle Inequality Theorem**: For three sides to form a triangle, the sum of the lengths of any two sides must be greater than the length of the remaining side.
2. **Triangle classification by sides**:

   * **Equilateral**: All three sides are equal.
   * **Isosceles**: Exactly two sides are equal.
   * **Scalene**: All three sides are different.

---

**🧭 **Approach**

1. **Validate Triangle**: First, check whether the input side lengths can form a triangle using the `_isTriangle` method.
2. **Classify Triangle**:

   * If valid, check if all sides are equal using `isEquilateral`.
   * If not, check if any two sides are equal using `isIsoscales`.
   * If none are equal, it’s a `scalene` triangle.
3. If the triangle condition fails, return `"none"`.

---

**⏱️ **Complexity**

* **Time Complexity:**
  $O(1)$
  All operations involve a constant number of comparisons.

* **Space Complexity:**
  $O(1)$
  No additional space is used beyond fixed-size variables.

---

**✅ **Code**

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/type-of-triangle/solutions/6758324/)_

```java
import java.util.*;

public class Solution3024_TypeOfTriangle_Approach3 {
    public String triangleType(int[] nums) {
        if (!isTriangle(nums)) return "none";
        if (isEquilateral(nums)) return "equilateral";
        if (isIsosceles(nums)) return "isosceles";
        return "scalene";
    }

    private boolean isTriangle(int[] nums) {
        return nums[0] + nums[1] > nums[2] &&
               nums[0] + nums[2] > nums[1] &&
               nums[1] + nums[2] > nums[0];
    }

    private boolean isEquilateral(int[] nums) {
        return nums[0] == nums[1] && nums[1] == nums[2];
    }

    private boolean isIsosceles(int[] nums) {
        return nums[0] == nums[1] || nums[1] == nums[2] || nums[0] == nums[2];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3024_TypeOfTriangle_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3024_type_of_triangle/java/Solution3024_TypeOfTriangle_Approach1Test.java)
- [`Solution3024_TypeOfTriangle_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3024_type_of_triangle/java/Solution3024_TypeOfTriangle_Approach2Test.java)
- [`Solution3024_TypeOfTriangle_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3024_type_of_triangle/java/Solution3024_TypeOfTriangle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
