[← Back to Dynamic Programming](../../README.md)

# 🧩 #1947 — Maximum Compatibility Score Sum (Python)

## 📖 Problem Statement

There is a survey that consists of `n` questions where each question's answer is either `0` (no) or `1` (yes).

The survey was given to `m` students numbered from `0` to `m - 1` and `m` mentors numbered from `0` to `m - 1`. The answers of the students are represented by a 2D integer array `students` where `students[i]` is an integer array that contains the answers of the `i^th` student (**0-indexed**). The answers of the mentors are represented by a 2D integer array `mentors` where `mentors[j]` is an integer array that contains the answers of the `j^th` mentor (**0-indexed**).

Each student will be assigned to **one** mentor, and each mentor will have **one** student assigned to them. The **compatibility score** of a student-mentor pair is the number of answers that are the same for both the student and the mentor.

  * For example, if the student's answers were `[1, _0_ , _1_]` and the mentor's answers were `[0, _0_ , _1_]`, then their compatibility score is 2 because only the second and the third answers are the same.



You are tasked with finding the optimal student-mentor pairings to **maximize** the**sum of the compatibility scores**.

Given `students` and `mentors`, return _the**maximum compatibility score sum** that can be achieved._

**Example 1:**
    
    
    **Input:** students = [[1,1,0],[1,0,1],[0,0,1]], mentors = [[1,0,0],[0,0,1],[1,1,0]]
    **Output:** 8
    **Explanation:** We assign students to mentors in the following way:
    - student 0 to mentor 2 with a compatibility score of 3.
    - student 1 to mentor 0 with a compatibility score of 2.
    - student 2 to mentor 1 with a compatibility score of 3.
    The compatibility score sum is 3 + 2 + 3 = 8.
    

**Example 2:**
    
    
    **Input:** students = [[0,0],[0,0],[0,0]], mentors = [[1,1],[1,1],[1,1]]
    **Output:** 0
    **Explanation:** The compatibility score of any student-mentor pair is 0.
    

**Constraints:**

  * `m == students.length == mentors.length`
  * `n == students[i].length == mentors[j].length`
  * `1 <= m, n <= 8`
  * `students[i][k]` is either `0` or `1`.
  * `mentors[j][k]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1947_MaximumCompatibilityScoreSum_test.py`](../../../../../../test/python/dp/lc_1947_maximum_compatibility_score_sum/Solution1947_MaximumCompatibilityScoreSum_test.py)

### 🐍 Python 1: Beginner Friendly Pythonic Solution 🔥🔥🔥 — [`Solution1947_MaximumCompatibilityScoreSum.py`](./Solution1947_MaximumCompatibilityScoreSum.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Constraints are simple, so we can iterate through every combination. To make it efficint, however, we could use a bitmask to denote the availability of the ith mentor for the current pairing.

_Explanation source: [original post](https://leetcode.com/problems/maximum-compatibility-score-sum/solutions/6679816/)_

```python
class Solution1947_MaximumCompatibilityScoreSum:
    def maxCompatibilitySum(self, students: List[List[int]], mentors: List[List[int]]) -> int:
        m,n=len(students),len(students[0])
        @cache
        def dp(student,mentor):
            if student==m:return 0
            res=0
            for i in range(m):
                if mentor&(1<<i):continue
                score=sum(1 for j in range(n) if students[student][j]==mentors[i][j])
                res=max(res,score+dp(student+1,mentor|(1<<i)))
            return res
        return dp(0,0)
```
