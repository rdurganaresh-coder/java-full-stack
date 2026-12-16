<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3131 — Find the Integer Added to Array I

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3131** | 🟢 Easy | Array | [`Solution3131_FindTheIntegerAddedToArrayI_Approach1.java`](./Solution3131_FindTheIntegerAddedToArrayI_Approach1.java) · [`Solution3131_FindTheIntegerAddedToArrayI_Approach2.java`](./Solution3131_FindTheIntegerAddedToArrayI_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-integer-added-to-array-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays of equal length, `nums1` and `nums2`.

Each element in `nums1` has been increased (or decreased in the case of negative) by an integer, represented by the variable `x`.

As a result, `nums1` becomes **equal** to `nums2`. Two arrays are considered **equal** when they contain the same integers with the same frequencies.

Return the integer `x`.

**Example 1:**

**Input:** nums1 = [2,6,4], nums2 = [9,7,5]

**Output:** 3

**Explanation:**

The integer added to each element of `nums1` is 3.

**Example 2:**

**Input:** nums1 = [10], nums2 = [5]

**Output:** -5

**Explanation:**

The integer added to each element of `nums1` is -5.

**Example 3:**

**Input:** nums1 = [1,1,1,1], nums2 = [1,1,1,1]

**Output:** 0

**Explanation:**

The integer added to each element of `nums1` is 0.

**Constraints:**

  * `1 <= nums1.length == nums2.length <= 100`
  * `0 <= nums1[i], nums2[i] <= 1000`
  * The test cases are generated in a way that there is an integer `x` such that `nums1` can become equal to `nums2` by adding `x` to each element of `nums1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Using (sum2-Sum1)/n is better than if - else condition|| 0 ms Beats 100.00% — [`Solution3131_FindTheIntegerAddedToArrayI_Approach1.java`](./Solution3131_FindTheIntegerAddedToArrayI_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)
- 0 ms | Beats 100.00%

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
- 45.10 MB | Beats 37.29%
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-integer-added-to-array-i/solutions/7431612/)_

```java
import java.util.*;

public class Solution3131_FindTheIntegerAddedToArrayI_Approach1 {
    public int addedInteger(int[] nums1, int[] nums2) {
        int n = nums1.length, sum1 = 0, sum2 = 0;
        for(int i = 0; i < n; i++){
            sum1+=nums1[i];
            sum2+=nums2[i];
        }
        return (sum2-sum1)/n;
    }
}
```

### 💡 Approach 2: Simple Java Code — [`Solution3131_FindTheIntegerAddedToArrayI_Approach2.java`](./Solution3131_FindTheIntegerAddedToArrayI_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-the-integer-added-to-array-i/solutions/6534698/)_

```java
import java.util.*;

public class Solution3131_FindTheIntegerAddedToArrayI_Approach2 {
    public int addedInteger(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        return nums2[0]-nums1[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3131_FindTheIntegerAddedToArrayI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3131_find_the_integer_added_to_array_i/java/Solution3131_FindTheIntegerAddedToArrayI_Approach1Test.java)
- [`Solution3131_FindTheIntegerAddedToArrayI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3131_find_the_integer_added_to_array_i/java/Solution3131_FindTheIntegerAddedToArrayI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
