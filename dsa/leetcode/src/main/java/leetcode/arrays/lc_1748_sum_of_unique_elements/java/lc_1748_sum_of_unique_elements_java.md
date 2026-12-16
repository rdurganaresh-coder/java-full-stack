<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1748 — Sum of Unique Elements

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1748** | 🟢 Easy | Array, Hash Table, Counting | [`Solution1748_SumOfUniqueElements.java`](./Solution1748_SumOfUniqueElements.java) | [Open Problem](https://leetcode.com/problems/sum-of-unique-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. The unique elements of an array are the elements that appear **exactly once** in the array.

Return _the**sum** of all the unique elements of _`nums`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,2]
    **Output:** 4
    **Explanation:** The unique elements are [1,3], and the sum is 4.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1,1]
    **Output:** 0
    **Explanation:** There are no unique elements, and the sum is 0.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 15
    **Explanation:** The unique elements are [1,2,3,4,5], and the sum is 15.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 5 Different Approaches — [`Solution1748_SumOfUniqueElements.java`](./Solution1748_SumOfUniqueElements.java)

#### 📝 Explanation

**Idea**

We iterate through the array and add the first occurence to our result `sum` or `r`. If we encounter a num for the second time we subtract it from `sum`, as if we never added it. So in steps:
 - **First Occurence**: Add the current num to our result
 - **Second Occurenec**: Remove it from our result
 - **Third, Fourth, Fifth Occurence**: Ignore/Skip

All of the following approaches achieve this in a different way. (Apart from the Sort approach #5)

**2 HashSets**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

**HashMap**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

**Frequency Array 2 Pass**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

**Frequency Array 1 Pass**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

**Sorting**

- Time complexity: $O(n \cdot \log n)$
- Space complexity: $O(n)$

**Please Upvote if you liked these approaches**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-unique-elements/solutions/8557362/)_

```java
import java.util.*;

public class Solution1748_SumOfUniqueElements {
    public int sumOfUnique(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();
        int r = 0;
        for(int c : nums) {
            if(duplicate.contains(c)) continue;
            if(seen.add(c)) r += c;
            else {
                r -= c;
                duplicate.add(c);
            }
        }
        return r;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1748_SumOfUniqueElementsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1748_sum_of_unique_elements/java/Solution1748_SumOfUniqueElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
