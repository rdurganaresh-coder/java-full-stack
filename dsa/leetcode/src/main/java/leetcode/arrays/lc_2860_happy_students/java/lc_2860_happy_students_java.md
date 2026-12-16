<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2860 — Happy Students

### *Arrays, Hashing & Greedy · Array, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2860** | 🟡 Medium | Array, Sorting, Enumeration | [`Solution2860_HappyStudents.java`](./Solution2860_HappyStudents.java) | [Open Problem](https://leetcode.com/problems/happy-students/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n` where `n` is the total number of students in the class. The class teacher tries to select a group of students so that all the students remain happy.

The `i^th` student will become happy if one of these two conditions is met:

  * The student is selected and the total number of selected students is**strictly greater than** `nums[i]`.
  * The student is not selected and the total number of selected students is **strictly** **less than** `nums[i]`.



Return _the number of ways to select a group of students so that everyone remains happy._

**Example 1:**
    
    
    **Input:** nums = [1,1]
    **Output:** 2
    **Explanation:** 
    The two possible ways are:
    The class teacher selects no student.
    The class teacher selects both students to form the group. 
    If the class teacher selects just one student to form a group then the both students will not be happy. Therefore, there are only two possible ways.
    

**Example 2:**
    
    
    **Input:** nums = [6,0,3,3,6,7,2,7]
    **Output:** 3
    **Explanation:** 
    The three possible ways are:
    The class teacher selects the student with index = 1 to form the group.
    The class teacher selects the students with index = 1, 2, 3, 6 to form the group.
    The class teacher selects all the students to form the group.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Fast Java Solution of 2860. Happy Students — [`Solution2860_HappyStudents.java`](./Solution2860_HappyStudents.java)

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

_Explanation source: [original post](https://leetcode.com/problems/happy-students/solutions/8605172/)_

```java
import java.util.*;

import java.util.List;

public class Solution2860_HappyStudents {
    public int countWays(List<Integer> nums) {
        int n = nums.size();
        
        // Step 1: Use a frequency array (Counting Sort) since 0 <= nums[i] < n
        int[] count = new int[n];
        for (int num : nums) {
            count[num]++;
        }
        
        // Step 2: Flatten the frequencies into a sorted primitive array
        int[] sorted = new int[n];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            int freq = count[i];
            while (freq > 0) {
                sorted[idx++] = i;
                freq--;
            }
        }
        
        int ans = 0;
        
        // Step 3: Check boundary condition for choosing 0 students
        // Valid if the smallest element is strictly greater than 0
        if (sorted[0] > 0) {
            ans++;
        }
        
        // Step 4: Check conditions for choosing between 1 and n-1 students
        for (int i = 1; i < n; i++) {
            if (sorted[i - 1] < i && sorted[i] > i) {
                ans++;
            }
        }
        
        // Step 5: Check boundary condition for choosing all n students
        // Valid if the largest element is strictly less than n
        if (sorted[n - 1] < n) {
            ans++;
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2860_HappyStudentsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2860_happy_students/java/Solution2860_HappyStudentsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
