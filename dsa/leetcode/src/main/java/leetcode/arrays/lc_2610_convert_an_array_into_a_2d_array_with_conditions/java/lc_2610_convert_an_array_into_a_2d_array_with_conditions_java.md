<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2610 — Convert an Array Into a 2D Array With Conditions

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2610** | 🟡 Medium | Array, Hash Table | [`Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1.java`](./Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1.java) · [`Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach2.java`](./Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach2.java) | [Open Problem](https://leetcode.com/problems/convert-an-array-into-a-2d-array-with-conditions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. You need to create a 2D array from `nums` satisfying the following conditions:

  * The 2D array should contain **only** the elements of the array `nums`.
  * Each row in the 2D array contains **distinct** integers.
  * The number of rows in the 2D array should be **minimal**.



Return _the resulting array_. If there are multiple answers, return any of them.

**Note** that the 2D array can have a different number of elements on each row.

**Example 1:**
    
    
    **Input:** nums = [1,3,4,1,2,3,1]
    **Output:** [[1,3,4,2],[1,3],[1]]
    **Explanation:** We can create a 2D array that contains the following rows:
    - 1,3,4,2
    - 1,3
    - 1
    All elements of nums were used, and each row of the 2D array contains distinct integers, so it is a valid answer.
    It can be shown that we cannot have less than 3 rows in a valid array.

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** [[4,3,2,1]]
    **Explanation:** All elements of the array are distinct, so we can keep all of them in the first row of the 2D array.
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1.java`](./Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---
**Approaches**

(Also explained in the code)

**Approach 1**

1. **Frequency Calculation:** The code starts by creating an unordered map `um` to count the frequency of each element in the input vector `v`. The frequency map stores the count of occurrences of each unique element.

1. **Creating the Resultant Matrix:** The code proceeds to create the resultant matrix `ans`. It loops until the frequency map um becomes empty.

1. **Constructing Rows of the Matrix:** Within each iteration of the loop, it initializes a `temp` vector to store elements for a row. Then, it iterates through the frequency map `um`, adding elements to `temp` and decreasing their count in the map. If an element\'s count becomes zero, it is added to the `toErase` vector.

1. **Adding Rows to the Matrix:** Once a row (`temp`) is constructed, it is appended to the `ans` matrix. After constructing a row, elements that have a count of zero are removed from the frequency map (`um`) using the `toErase` vector.

1. **Repeat Until Map is Empty:** This process continues until the frequency map `um` becomes empty, and at each step, it constructs a row based on the available counts of elements.

1. **Return the Result:** Finally, it returns the resultant matrix `ans`, which contains rows of integers based on their frequency counts from the input vector v.

**Complexity**

- Time complexity:
   $$O(n^2)$$

- Space complexity:
   $$ O(n)$$

**Approach 2**

1. `frequency` vector is initialized with a size of `nums.size() + 1` to accommodate indexing from 0 to `nums.size()`.
1. For each integer num in the nums vector:
    - If the frequency of integer `num` (`frequency[c]`) is equal to or greater than the size of ans, it means we need to add a new empty subarray to the result `result`.
    - The integer `num` is then added to the subarray in `ans` corresponding to its current frequency (`frequency[c]`).
    - Finally, the frequency of integer `num` is incremented.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/convert-an-array-into-a-2d-array-with-conditions/solutions/4489526/)_

```java
import java.util.*;

public class Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1 {

    public List<List<Integer>> findMatrix(int[] nums) {
        int freq[] = new int[nums.length + 1];

        ArrayList<List<Integer>> ans = new ArrayList<>();
        for (int c : nums) {
            if (freq[c] >= ans.size()) {
                ans.add(new ArrayList<>());
            }

            // Store the integer in the list corresponding to its current frequency.
            ans.get(freq[c]).add(c);
            freq[c]++;
        }

        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach2.java`](./Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach2.java)

```java
import java.util.*;

public class Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach2 {
    public List<List<Integer>> findMatrix(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        List<List<Integer>> res = new ArrayList<>();

        for (int n : nums) {
            int row = count.getOrDefault(n, 0);
            if (res.size() == row) {
                res.add(new ArrayList<>());
            }
            res.get(row).add(n);
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2610_convert_an_array_into_a_2d_array_with_conditions/java/Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach1Test.java)
- [`Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2610_convert_an_array_into_a_2d_array_with_conditions/java/Solution2610_ConvertAnArrayIntoA2dArrayWithConditions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
