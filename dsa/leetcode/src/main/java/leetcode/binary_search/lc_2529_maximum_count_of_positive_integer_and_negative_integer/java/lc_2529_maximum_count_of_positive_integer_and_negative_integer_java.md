<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2529 — Maximum Count of Positive Integer and Negative Integer

### *Binary Search · Array, Binary Search, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2529** | 🟢 Easy | Array, Binary Search, Counting | [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1.java`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1.java) · [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2.java`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2.java) · [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3.java`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` sorted in **non-decreasing** order, return _the maximum between the number of positive integers and the number of negative integers._

  * In other words, if the number of positive integers in `nums` is `pos` and the number of negative integers is `neg`, then return the maximum of `pos` and `neg`.



**Note** that `0` is neither positive nor negative.

**Example 1:**
    
    
    **Input:** nums = [-2,-1,-1,1,2,3]
    **Output:** 3
    **Explanation:** There are 3 positive integers and 3 negative integers. The maximum count among them is 3.
    

**Example 2:**
    
    
    **Input:** nums = [-3,-2,-1,0,0,1,2]
    **Output:** 3
    **Explanation:** There are 2 positive integers and 3 negative integers. The maximum count among them is 3.
    

**Example 3:**
    
    
    **Input:** nums = [5,20,66,1314]
    **Output:** 4
    **Explanation:** There are 4 positive integers and 0 negative integers. The maximum count among them is 4.
    

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `-2000 <= nums[i] <= 2000`
  * `nums` is sorted in a **non-decreasing order**.



**Follow up:** Can you solve the problem in `O(log(n))` time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1.java`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1.java)

```java
import java.util.*;

public class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1 {

    public int maximumCount(int[] nums) {
        int positiveCount = 0, negativeCount = 0;

        for (int num : nums) {
            if (num > 0) {
                positiveCount++;
            } else if (num < 0) {
                negativeCount++;
            }
        }

        return Math.max(positiveCount, negativeCount);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2.java`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2.java)

```java
import java.util.*;

public class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2 {

    // Return the first index where the value is equal to or greater than zero.
    private int lowerBound(int[] nums) {
        int start = 0, end = nums.length - 1;
        int index = nums.length;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (nums[mid] < 0) {
                start = mid + 1;
            } else if (nums[mid] >= 0) {
                end = mid - 1;
                index = mid;
            }
        }

        return index;
    }

    // Return the first index where the value is greater than zero.
    private int upperBound(int[] nums) {
        int start = 0, end = nums.length - 1;
        int index = nums.length;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (nums[mid] <= 0) {
                start = mid + 1;
            } else if (nums[mid] > 0) {
                end = mid - 1;
                index = mid;
            }
        }

        return index;
    }

    public int maximumCount(int[] nums) {
        // All integers from the first non-zero to last will be positive
        // integers.
        int positiveCount = nums.length - upperBound(nums);
        // All integers from the index 0 to index before the first zero index
        // will be negative.
        int negativeCount = lowerBound(nums);

        return Math.max(positiveCount, negativeCount);
    }
}
```

### 💡 Approach 3: ✔️ Binary Search | Python | C++ | Java | JavaScript | C# | Go | Swift | Rust | Kotlin — [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3.java`](./Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to find the maximum between the count of positive integers and the count of negative integers in a sorted array. Since the array is sorted in non-decreasing order, all negative numbers will be at the beginning, followed by zeros (if any), and then positive numbers. This property allows us to use **binary search** to efficiently find the counts instead of iterating through the entire array.

**Approach**

**We use binary search twice**

1. First to find the index of the first non-negative number (0 or positive), which gives us the count of negative numbers
2. Second to find the index of the first positive number, which helps us calculate the count of positive numbers

We implement a helper function `binary_search(nums, target)` that *finds the index of the first element greater than or equal to the target*.
**This function is used to**

- Find the first index where the value is ≥ 0 (giving us the negative count)
- Find the first index where the value is ≥ 1 (allowing us to calculate the positive count)

**Complexity**

- Time complexity: O(log(n))

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/solutions/6526338/)_

```java
import java.util.*;

public class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3 {
    public int maximumCount(int[] nums) {
        int negCount = binarySearch(nums, 0);
        int posCount = nums.length - binarySearch(nums, 1);
        return Math.max(negCount, posCount);
    }

    private int binarySearch(int[] nums, int target) {
        int left = 0, right = nums.length - 1, result = nums.length;
        
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                result = mid;
                right = mid - 1;
            }
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2529_maximum_count_of_positive_integer_and_negative_integer/java/Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach1Test.java)
- [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2529_maximum_count_of_positive_integer_and_negative_integer/java/Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2Test.java)
- [`Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2529_maximum_count_of_positive_integer_and_negative_integer/java/Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
