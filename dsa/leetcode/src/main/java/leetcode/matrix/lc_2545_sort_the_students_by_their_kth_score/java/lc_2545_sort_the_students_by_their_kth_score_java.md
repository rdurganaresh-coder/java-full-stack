<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2545 — Sort the Students by Their Kth Score

### *Matrices & Grids · Array, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2545** | 🟡 Medium | Array, Sorting, Matrix | [`Solution2545_SortTheStudentsByTheirKthScore.java`](./Solution2545_SortTheStudentsByTheirKthScore.java) | [Open Problem](https://leetcode.com/problems/sort-the-students-by-their-kth-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a class with `m` students and `n` exams. You are given a **0-indexed** `m x n` integer matrix `score`, where each row represents one student and `score[i][j]` denotes the score the `i^th` student got in the `j^th` exam. The matrix `score` contains **distinct** integers only.

You are also given an integer `k`. Sort the students (i.e., the rows of the matrix) by their scores in the `k^th` (**0-indexed**) exam from the highest to the lowest.

Return _the matrix after sorting it._

**Example 1:**

![](./images/lc_2545_sort_the_students_by_their_kth_score_img1.png)
    
    
    **Input:** score = [[10,6,9,1],[7,5,11,2],[4,8,3,15]], k = 2
    **Output:** [[7,5,11,2],[10,6,9,1],[4,8,3,15]]
    **Explanation:** In the above diagram, S denotes the student, while E denotes the exam.
    - The student with index 1 scored 11 in exam 2, which is the highest score, so they got first place.
    - The student with index 0 scored 9 in exam 2, which is the second highest score, so they got second place.
    - The student with index 2 scored 3 in exam 2, which is the lowest score, so they got third place.
    

**Example 2:**

![](./images/lc_2545_sort_the_students_by_their_kth_score_img2.png)
    
    
    **Input:** score = [[3,4],[5,6]], k = 0
    **Output:** [[5,6],[3,4]]
    **Explanation:** In the above diagram, S denotes the student, while E denotes the exam.
    - The student with index 1 scored 5 in exam 0, which is the highest score, so they got first place.
    - The student with index 0 scored 3 in exam 0, which is the lowest score, so they got second place.
    

**Constraints:**

  * `m == score.length`
  * `n == score[i].length`
  * `1 <= m, n <= 250`
  * `1 <= score[i][j] <= 10^5`
  * `score` consists of **distinct** integers.
  * `0 <= k < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2545_SortTheStudentsByTheirKthScore.java`](./Solution2545_SortTheStudentsByTheirKthScore.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Sort on `A[i][k]`
<br>

**Complexity**

Time `O(quick sort)`
Space `O(quick sort)`
<br>

**Java**

**C++**

**Python**
return new copy

_Explanation source: [original post](https://leetcode.com/problems/sort-the-students-by-their-kth-score/solutions/3083946/)_

```java
import java.util.*;

public class Solution2545_SortTheStudentsByTheirKthScore {
    public int[][] sortTheStudents(int[][] score, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2545_SortTheStudentsByTheirKthScoreTest.java`](../../../../../../test/java/leetcode/matrix/lc_2545_sort_the_students_by_their_kth_score/java/Solution2545_SortTheStudentsByTheirKthScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
