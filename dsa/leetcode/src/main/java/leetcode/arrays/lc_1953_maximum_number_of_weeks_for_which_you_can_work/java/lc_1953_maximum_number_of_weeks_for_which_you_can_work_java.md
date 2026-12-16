<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1953 — Maximum Number of Weeks for Which You Can Work

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1953** | 🟡 Medium | Array, Greedy | [`Solution1953_MaximumNumberOfWeeksForWhichYouCanWork.java`](./Solution1953_MaximumNumberOfWeeksForWhichYouCanWork.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-weeks-for-which-you-can-work/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` projects numbered from `0` to `n - 1`. You are given an integer array `milestones` where each `milestones[i]` denotes the number of milestones the `i^th` project has.

You can work on the projects following these two rules:

  * Every week, you will finish **exactly one** milestone of **one** project. You **must** work every week.
  * You **cannot** work on two milestones from the same project for two **consecutive** weeks.



Once all the milestones of all the projects are finished, or if the only milestones that you can work on will cause you to violate the above rules, you will **stop working**. Note that you may not be able to finish every project's milestones due to these constraints.

Return _the**maximum** number of weeks you would be able to work on the projects without violating the rules mentioned above_.

**Example 1:**
    
    
    **Input:** milestones = [1,2,3]
    **Output:** 6
    **Explanation:** One possible scenario is:
    ​​​​- During the 1^st week, you will work on a milestone of project 0.
    - During the 2^nd week, you will work on a milestone of project 2.
    - During the 3^rd week, you will work on a milestone of project 1.
    - During the 4^th week, you will work on a milestone of project 2.
    - During the 5^th week, you will work on a milestone of project 1.
    - During the 6^th week, you will work on a milestone of project 2.
    The total number of weeks is 6.
    

**Example 2:**
    
    
    **Input:** milestones = [5,2,1]
    **Output:** 7
    **Explanation:** One possible scenario is:
    - During the 1^st week, you will work on a milestone of project 0.
    - During the 2^nd week, you will work on a milestone of project 1.
    - During the 3^rd week, you will work on a milestone of project 0.
    - During the 4^th week, you will work on a milestone of project 1.
    - During the 5^th week, you will work on a milestone of project 0.
    - During the 6^th week, you will work on a milestone of project 2.
    - During the 7^th week, you will work on a milestone of project 0.
    The total number of weeks is 7.
    Note that you cannot work on the last milestone of project 0 on 8^th week because it would violate the rules.
    Thus, one milestone in project 0 will remain unfinished.
    

**Constraints:**

  * `n == milestones.length`
  * `1 <= n <= 10^5`
  * `1 <= milestones[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: B K's Solution (0ms with 100% Beats and Very Simple Solution) — [`Solution1953_MaximumNumberOfWeeksForWhichYouCanWork.java`](./Solution1953_MaximumNumberOfWeeksForWhichYouCanWork.java)

#### 📝 Explanation

**Intuition**

1. The problem is about distributing work over several weeks such that no two consecutive weeks are spent on the same project.
2. Each project has a certain number of milestones.
3. Intuitively, if one project has significantly more milestones than the sum of all others, it will determine how many weeks we can schedule before being forced to repeat it.

**Approach**

1. Calculate the total milestones (sum) and find the project with the maximum milestones (max).
    * Loop through the array once to get both values.
2. Check if the largest project dominates the schedule.
    * If the largest project has more milestones than all other projects combined, i.e., max > (sum - max).
    * Then we can only alternate until the smaller projects run out.
    * After that, we can work on the largest project one more time.
    * Hence, the total number of weeks = 2 * (sum - max) + 1.

3. Otherwise, if the largest project does not dominate.
    * We can distribute all milestones without consecutive repeats.
    * The total number of weeks = sum.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-weeks-for-which-you-can-work/solutions/7318735/)_

```java
import java.util.*;

public class Solution1953_MaximumNumberOfWeeksForWhichYouCanWork {
    public long numberOfWeeks(int[] milestones) {
        long sum = 0;
        int  max = 0;
        for(int miles : milestones) {
            sum += miles;
            max = Math.max(max , miles);
        } 
        if(max > (sum - max)) {
            return 2 * (sum - max) + 1;
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1953_MaximumNumberOfWeeksForWhichYouCanWorkTest.java`](../../../../../../test/java/leetcode/arrays/lc_1953_maximum_number_of_weeks_for_which_you_can_work/java/Solution1953_MaximumNumberOfWeeksForWhichYouCanWorkTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
