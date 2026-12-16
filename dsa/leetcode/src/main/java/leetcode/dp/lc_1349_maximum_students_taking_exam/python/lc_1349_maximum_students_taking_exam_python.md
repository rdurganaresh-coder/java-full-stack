[← Back to Dynamic Programming](../../README.md)

# 🧩 #1349 — Maximum Students Taking Exam (Python)

## 📖 Problem Statement

Given a `m * n` matrix `seats` that represent seats distributions in a classroom. If a seat is broken, it is denoted by `'#'` character otherwise it is denoted by a `'.'` character.

Students can see the answers of those sitting next to the left, right, upper left and upper right, but he cannot see the answers of the student sitting directly in front or behind him. Return the **maximum** number of students that can take the exam together without any cheating being possible.

Students must be placed in seats in good condition.

**Example 1:**

![](../java/images/lc_1349_maximum_students_taking_exam_img1.png)
    
    
    **Input:** seats = [["#",".","#","#",".","#"],
                    [".","#","#","#","#","."],
                    ["#",".","#","#",".","#"]]
    **Output:** 4
    **Explanation:** Teacher can place 4 students in available seats so they don't cheat on the exam. 
    

**Example 2:**
    
    
    **Input:** seats = [[".","#"],
                    ["#","#"],
                    ["#","."],
                    ["#","#"],
                    [".","#"]]
    **Output:** 3
    **Explanation:** Place all students in available seats. 
    
    

**Example 3:**
    
    
    **Input:** seats = [["#",".","**.** ",".","#"],
                    ["**.** ","#","**.** ","#","**.** "],
                    ["**.** ",".","#",".","**.** "],
                    ["**.** ","#","**.** ","#","**.** "],
                    ["#",".","**.** ",".","#"]]
    **Output:** 10
    **Explanation:** Place students in available seats in column 1, 3 and 5.
    

**Constraints:**

  * `seats` contains only characters `'.' and``'#'.`
  * `m == seats.length`
  * `n == seats[i].length`
  * `1 <= m <= 8`
  * `1 <= n <= 8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1349_MaximumStudentsTakingExam_Approach1_test.py`](../../../../../../test/python/dp/lc_1349_maximum_students_taking_exam/Solution1349_MaximumStudentsTakingExam_Approach1_test.py) · [`Solution1349_MaximumStudentsTakingExam_Approach2_test.py`](../../../../../../test/python/dp/lc_1349_maximum_students_taking_exam/Solution1349_MaximumStudentsTakingExam_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1349_MaximumStudentsTakingExam_Approach1.py`](./Solution1349_MaximumStudentsTakingExam_Approach1.py)

```python
class Solution1349_MaximumStudentsTakingExam_Approach1:
    def maxStudents(self, seats: List[List[str]]) -> int:
        m, n = len(seats), len(seats[0])

        broken = []

        for row in seats:
            mask = 0

            for c in range(n):
                if row[c] == '#':
                    mask |= 1 << c

            broken.append(mask)

        dp = {0: 0}

        for r in range(m):
            next_dp = {}

            for curr in range(1 << n):
                if curr & broken[r]:
                    continue

                if curr & (curr >> 1):
                    continue

                students = curr.bit_count()

                for prev, count in dp.items():
                    if curr & (prev >> 1):
                        continue

                    if curr & (prev << 1):
                        continue

                    next_dp[curr] = max(
                        next_dp.get(curr, 0),
                        count + students
                    )

            dp = next_dp

        return max(dp.values())
```

### 🐍 Python 2: Maximum Students Taking Exam — Bitmask DP & Seat Constraint Optimization. — [`Solution1349_MaximumStudentsTakingExam_Approach2.py`](./Solution1349_MaximumStudentsTakingExam_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-students-taking-exam/solutions/7917296/)_

```python
class Solution1349_MaximumStudentsTakingExam_Approach2:
    def maxStudents(self, seats: List[List[str]]) -> int:

        m,n = len(seats),len(seats[0])
        dp = {}

        def dfs(prev_row,cur_row,pos):
            r,c = pos//n,pos%n
            if r==m: return 0
            if c==0:
                prev_row = cur_row
                cur_row = 0

            if (prev_row,cur_row,pos) in dp: return dp[(prev_row,cur_row,pos)]

            seat,not_seat = 0,0
            not_seat = dfs(prev_row,cur_row,pos+1)

            if seats[r][c]==".":
                left = c>0 and cur_row&1<<(c-1)
                up_l = c>0 and r>0 and prev_row&1<<(c-1)
                up_r = c<n-1 and r>0 and prev_row&1<<(c+1)
                if not left and not up_l and not up_r: 
                    cur_row^=1<<c
                    seat = 1 + dfs(prev_row,cur_row,pos+1)
                    cur_row^=1<<c

            dp[(prev_row,cur_row,pos)] = max(seat,not_seat)
            return dp[(prev_row,cur_row,pos)]

        return dfs(0,0,0)
```
