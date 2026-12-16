<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1968 — Array With Elements Not Equal to Average of Neighbors

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1968** | 🟡 Medium | Array, Greedy, Sorting | [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach1.java`](./Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach1.java) · [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2.java`](./Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2.java) | [Open Problem](https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of **distinct** integers. You want to rearrange the elements in the array such that every element in the rearranged array is **not** equal to the **average** of its neighbors.

More formally, the rearranged array should have the property such that for every `i` in the range `1 <= i < nums.length - 1`, `(nums[i-1] + nums[i+1]) / 2` is **not** equal to `nums[i]`.

Return _**any** rearrangement of _`nums` _that meets the requirements_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** [1,2,4,5,3]
    **Explanation:**
    When i=1, nums[i] = 2, and the average of its neighbors is (1+4) / 2 = 2.5.
    When i=2, nums[i] = 4, and the average of its neighbors is (2+5) / 2 = 3.5.
    When i=3, nums[i] = 5, and the average of its neighbors is (4+3) / 2 = 3.5.
    

**Example 2:**
    
    
    **Input:** nums = [6,2,0,9,7]
    **Output:** [9,7,6,2,0]
    **Explanation:**
    When i=1, nums[i] = 7, and the average of its neighbors is (9+6) / 2 = 7.5.
    When i=2, nums[i] = 6, and the average of its neighbors is (7+2) / 2 = 4.5.
    When i=3, nums[i] = 2, and the average of its neighbors is (6+0) / 2 = 3.
    Note that the original array [6,2,0,9,7] also satisfies the conditions.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Approach and Easy to Understand (Beat 80%) 😊😊 — [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach1.java`](./Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

After sorting the array, numbers will be arranged in increasing order:

If we want to ensure the array satisfies:

(or just break arithmetic progression / local average pattern)

then we want to avoid situations like:

because medium becomes the mean of small & large.

A simple trick to break this pattern is to swap adjacent pairs:

This guarantees neighbors are not perfectly centered.

**🛠 Approach**

1. Sort the array
So we have increasing sequence

2. Swap in pairs
For i = 1, 3, 5, …:

3. This creates a zig-zag / wave-like pattern:

**🎯 Why It Works**

Sorted makes values predictable.
Swapping adjacent values ensures:

✔ local peak/trough alternation
✔ no element becomes exact average of neighbors
✔ valid rearrangement with minimal moves

This is essentially turning sorted array into a wave array like:

**⏳ Complexity**

Sorting dominates:

**🌟 Key Insight**

The key idea is:

>Sorted list gives structure; swapping adjacent pairs destroys arithmetic progression patterns.

_Explanation source: [original post](https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/solutions/7501792/)_

```java
import java.util.*;

public class Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach1 {
    public int[] rearrangeArray(int[] nums) {
        int len = nums.length;
        Arrays.sort(nums);

        for(int i = 1;i < len;i += 2){
            int temp = nums[i];
            nums[i] = nums[i-1];
            nums[i-1] = temp;
        }
        
        return nums;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2.java`](./Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2.java)

```java
import java.util.*;

public class Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2 {
  
  // Two pass Solution
    public int[] rearrangeArray(int[] nums) {
       
        Arrays.sort(nums);
        int n = nums.length;
        int[] result = new int[n];
        
        int median = 0;
        if (n % 2 == 0) {
            median = (nums[n / 2 - 1] + nums[n / 2]) / 2; 
        } else {
            median = nums[n / 2]; 
        }

        int j = 0;
        for (int i = 0; i < n; i += 2) {
            result[i] = nums[j++];
        }

        for (int i = 1; i < n; i += 2) {
            result[i] = nums[j++];
        }

        return result;
    }
}

// One Pass Solution
    public int[] rearrangeArray(int[] nums) { 
        for(int i=1; i <= nums.length-2; i++){
            if( ( ( nums[i-1] < nums[i] && nums[i] < nums[i+1] ) || ( nums[i-1] > nums[i] && nums[i] > nums[i+1] ) )){ //swap
                int temp = nums[i+1];
                nums[i+1] = nums[i];
                nums[i] = temp; 
            }
        }
        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1968_array_with_elements_not_equal_to_average_of_neighbors/java/Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach1Test.java)
- [`Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1968_array_with_elements_not_equal_to_average_of_neighbors/java/Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
