<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1464 — Maximum Product of Two Elements in an Array

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1464** | 🟢 Easy | Array, Sorting, Heap (Priority Queue) | [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1.java`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1.java) · [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2.java`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2.java) · [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3.java`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`.

Choose two **different** indices `i` and `j` of that array.

Return the **maximum** value of `(nums[i] - 1) * (nums[j] - 1)`.

**Example 1:**
    
    
    **Input:** nums = [3,4,5,2]
    **Output:** 12 
    **Explanation:** If you choose the indices i=1 and j=2 (indexed from 0), you will get the maximum value, that is, (nums[1]-1)*(nums[2]-1) = (4-1)*(5-1) = 3*4 = 12. 
    

**Example 2:**
    
    
    **Input:** nums = [1,5,4,5]
    **Output:** 16
    **Explanation:** Choosing the indices i=1 and j=3 (indexed from 0), you will get the maximum value of (5-1)*(5-1) = 16.
    

**Example 3:**
    
    
    **Input:** nums = [3,7]
    **Output:** 12
    

**Constraints:**

  * `2 <= nums.length <= 500`
  * `1 <= nums[i] <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1.java`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Example Explanation**

Let\'s create a step-by-step explanation using a table:

| **Iteration** | **Array Element** | **max1** | **max2** |
|---------------|-------------------|----------|----------|
| 1             | 3                 | 3        | -\u221E      |
| 2             | 4                 | 4        | 3        |
| 3             | 5                 | 5        | 4        |
| 4             | 2                 | 5        | 4        |

Now, we have the two maximum elements, `max1` and `max2`. The result is calculated as `(max1 - 1) * (max2 - 1)`:

**Result = (5 - 1) x (4 - 1) = 4 x 3 = 12**

So, for the input array \\([3, 4, 5, 2]\\), the maximum product is \\(12\\).

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To maximize the product `(nums[i]-1) * (nums[j]-1)`, we need to find the two maximum elements in the array. Subtracting 1 from each of these maximum elements will result in the maximum possible product.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize two variables, `max1` and `max2`, to store the two maximum elements. Set them to `Integer.MIN_VALUE`.
2. Iterate through the array, updating `max1` and `max2` accordingly.
3. Calculate and return the maximum product using the formula `(max1 - 1) * (max2 - 1)`.

**Complexity**

- Time Complexity: `O(N)`, where N is the length of the array. We iterate through the array once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space Complexity: `O(1)`, as we use a constant amount of extra space.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/solutions/4392809/)_

```java
import java.util.*;

public class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1 {
    public int maxProduct(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                ans = Math.max(ans, (nums[i] - 1) * (nums[j] - 1));
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2.java`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2 {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int x = nums[nums.length - 1];
        int y = nums[nums.length - 2];
        return (x - 1) * (y - 1);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3.java`](./Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3.java)

```java
import java.util.*;

public class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3 {
    public int maxProduct(int[] nums) {
        int biggest = 0;
        int secondBiggest = 0;
        for (int num : nums) {
            if (num > biggest) {
                secondBiggest = biggest;
                biggest = num;
            } else {
                secondBiggest = Math.max(secondBiggest, num);
            }
        }
        
        return (biggest - 1) * (secondBiggest - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1464_maximum_product_of_two_elements_in_an_array/java/Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1Test.java)
- [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1464_maximum_product_of_two_elements_in_an_array/java/Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2Test.java)
- [`Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1464_maximum_product_of_two_elements_in_an_array/java/Solution1464_MaximumProductOfTwoElementsInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
