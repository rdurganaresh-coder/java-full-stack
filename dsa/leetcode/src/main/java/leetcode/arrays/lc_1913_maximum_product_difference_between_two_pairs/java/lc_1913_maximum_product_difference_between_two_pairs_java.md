<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1913 — Maximum Product Difference Between Two Pairs

### *Arrays, Hashing & Greedy · Array, Sorting, Quicksort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1913** | 🟢 Easy | Array, Sorting, Quicksort | [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1.java`](./Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1.java) · [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2.java`](./Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2.java) · [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3.java`](./Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-product-difference-between-two-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **product difference** between two pairs `(a, b)` and `(c, d)` is defined as `(a * b) - (c * d)`.

  * For example, the product difference between `(5, 6)` and `(2, 7)` is `(5 * 6) - (2 * 7) = 16`.



Given an integer array `nums`, choose four **distinct** indices `w`, `x`, `y`, and `z` such that the **product difference** between pairs `(nums[w], nums[x])` and `(nums[y], nums[z])` is **maximized**.

Return _the**maximum** such product difference_.

**Example 1:**
    
    
    **Input:** nums = [5,6,2,7,4]
    **Output:** 34
    **Explanation:** We can choose indices 1 and 3 for the first pair (6, 7) and indices 2 and 4 for the second pair (2, 4).
    The product difference is (6 * 7) - (2 * 4) = 34.
    

**Example 2:**
    
    
    **Input:** nums = [4,2,5,9,7,4,8]
    **Output:** 64
    **Explanation:** We can choose indices 3 and 6 for the first pair (9, 8) and indices 1 and 5 for the second pair (2, 4).
    The product difference is (9 * 8) - (2 * 4) = 64.
    

**Constraints:**

  * `4 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1.java`](./Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1.java)

```java
import java.util.*;

public class Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1 {
    public int maxProductDifference(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length - 1] * nums[nums.length - 2] - nums[0] * nums[1];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2.java`](./Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2.java)

```java
import java.util.*;

public class Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2 {
    public int maxProductDifference(int[] nums) {
        int biggest = 0;
        int secondBiggest = 0;
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        
        for (int num : nums) {
            if (num > biggest) {
                secondBiggest = biggest;
                biggest = num;
            } else {
                secondBiggest = Math.max(secondBiggest, num);
            }
            
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else {
                secondSmallest = Math.min(secondSmallest, num);
            }
        }
        
        return biggest * secondBiggest - smallest * secondSmallest;
    }
}
```

### 💡 Approach 3: [C++/C#/Java/C/JavaScript/TypeScript] - O(N) Solutions || Easy to understand — [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3.java`](./Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3.java)

#### 📝 Explanation

To maximize the expression (nums[w] * nums[x]) - (nums[y] * nums[z]):

- nums[w] * nums[x] to be as large as possible.
- nums[y] * nums[z] to be as small as possible.

Given the properties of multiplication, the largest product for any two numbers in a list is obtained when both numbers are the largest in the list, and the smallest product is obtained when both numbers are the smallest.

**Solution**

The difference product would always be between first two and last two elements of the [**sorted**](https://docs.microsoft.com/en-us/dotnet/api/system.array.sort?view=net-6.0#system-array-sort(system-array)) array. The time complexity would be O(NLogN).
This problem can be solved with O(N) solutions also. Please see the code samples.

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-difference-between-two-pairs/solutions/2084079/)_

```java
import java.util.*;

public class Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3 {
    public int maxProductDifference(int[] nums) {
        int max1 = 0, max2 = 0, min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max1 || nums[i] > max2) {
                max2 = Math.max(max1, max2);
                max1 = nums[i];
            }
            if (nums[i] < min1 || nums[i] < min2) {
                min2 = Math.min(min1, min2);
                min1 = nums[i];
            }
        }
        return (max1 * max2) - (min1 * min2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1913_maximum_product_difference_between_two_pairs/java/Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach1Test.java)
- [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1913_maximum_product_difference_between_two_pairs/java/Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2Test.java)
- [`Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1913_maximum_product_difference_between_two_pairs/java/Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
