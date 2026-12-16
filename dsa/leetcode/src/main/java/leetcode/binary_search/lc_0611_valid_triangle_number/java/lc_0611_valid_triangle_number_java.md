<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #611 — Valid Triangle Number

### *Binary Search · Array, Two Pointers, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#611** | 🟡 Medium | Array, Two Pointers, Binary Search, Greedy, Sorting | [`Solution0611_ValidTriangleNumber_Approach1.java`](./Solution0611_ValidTriangleNumber_Approach1.java) · [`Solution0611_ValidTriangleNumber_Approach2.java`](./Solution0611_ValidTriangleNumber_Approach2.java) · [`Solution0611_ValidTriangleNumber_Approach3.java`](./Solution0611_ValidTriangleNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-triangle-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the number of triplets chosen from the array that can make triangles if we take them as side lengths of a triangle_.

**Example 1:**
    
    
    **Input:** nums = [2,2,3,4]
    **Output:** 3
    **Explanation:** Valid combinations are: 
    2,3,4 (using the first 2)
    2,3,4 (using the second 2)
    2,2,3
    

**Example 2:**
    
    
    **Input:** nums = [4,2,3,4]
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0611_ValidTriangleNumber_Approach1.java`](./Solution0611_ValidTriangleNumber_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

To form a triangle with three sides `a, b, c`, the rule is:
`a + b > c` (assuming `a ≤ b ≤ c`).

If we sort the array, the largest element of the triplet will always be at the end.
So, for each index `i` (largest side), we can use two pointers to find how many pairs `(left, right)` satisfy the condition.

**Approach**

1. Sort the array.
2. Fix the largest side at index `i` (from `n-1` to `0`).
3. Use two pointers:
   - `left = 0`, `right = i-1`.
   - If `nums[left] + nums[right] > nums[i]`:
     then all pairs from `left ... right-1` are valid.
     So, add `(right - left)` to count and move `right--`.
   - Otherwise, move `left++`.
4. Return the total count.

**Complexity**

- **Time Complexity:** `O(n^2)`
- **Space Complexity:** `O(1)`

**Code (Java, C++, Python)**

_Explanation source: [original post](https://leetcode.com/problems/valid-triangle-number/solutions/7224465/)_

```java
import java.util.*;

public class Solution0611_ValidTriangleNumber_Approach1 {
    public int triangleNumber(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] > nums[k] && 
                        nums[i] + nums[k] > nums[j] && 
                        nums[j] + nums[k] > nums[i]) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0611_ValidTriangleNumber_Approach2.java`](./Solution0611_ValidTriangleNumber_Approach2.java)

```java
import java.util.*;

public class Solution0611_ValidTriangleNumber_Approach2 {
    int binarySearch(int nums[], int l, int r, int x) {
        while (r >= l && r < nums.length) {
            int mid = (l + r) / 2;
            if (nums[mid] >= x)
                r = mid - 1;
            else
                l = mid + 1;
        }
        return l;
    }
    public int triangleNumber(int[] nums) {
        int count = 0;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            int k = i + 2;
            for (int j = i + 1; j < nums.length - 1 && nums[i] != 0; j++) {
                k = binarySearch(nums, k, nums.length - 1, nums[i] + nums[j]);
                count += k - j - 1;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0611_ValidTriangleNumber_Approach3.java`](./Solution0611_ValidTriangleNumber_Approach3.java)

```java
import java.util.*;

public class Solution0611_ValidTriangleNumber_Approach3 {
    public int triangleNumber(int[] nums) {
        int count = 0;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            int k = i + 2;
            for (int j = i + 1; j < nums.length - 1 && nums[i] != 0; j++) {
                while (k < nums.length && nums[i] + nums[j] > nums[k])
                    k++;
                count += k - j - 1;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0611_ValidTriangleNumber_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0611_valid_triangle_number/java/Solution0611_ValidTriangleNumber_Approach1Test.java)
- [`Solution0611_ValidTriangleNumber_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0611_valid_triangle_number/java/Solution0611_ValidTriangleNumber_Approach2Test.java)
- [`Solution0611_ValidTriangleNumber_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0611_valid_triangle_number/java/Solution0611_ValidTriangleNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
