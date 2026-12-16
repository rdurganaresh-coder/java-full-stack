[← Back to Dynamic Programming](../../README.md)

# 🧩 #2019 — The Score of Students Solving Math Expression (Python)

## 📖 Problem Statement

You are given a string `s` that contains digits `0-9`, addition symbols `'+'`, and multiplication symbols `'*'` **only** , representing a **valid** math expression of **single digit numbers** (e.g., `3+5*2`). This expression was given to `n` elementary school students. The students were instructed to get the answer of the expression by following this **order of operations** :

  1. Compute **multiplication** , reading from **left to right** ; Then,
  2. Compute **addition** , reading from **left to right**.



You are given an integer array `answers` of length `n`, which are the submitted answers of the students in no particular order. You are asked to grade the `answers`, by following these **rules** :

  * If an answer **equals** the correct answer of the expression, this student will be rewarded `5` points;
  * Otherwise, if the answer **could be interpreted** as if the student applied the operators **in the wrong order** but had **correct arithmetic** , this student will be rewarded `2` points;
  * Otherwise, this student will be rewarded `0` points.



Return _the sum of the points of the students_.

**Example 1:**

![](../java/images/lc_2019_the_score_of_students_solving_math_expression_img1.png)
    
    
    **Input:** s = "7+3*1*2", answers = [20,13,42]
    **Output:** 7
    **Explanation:** As illustrated above, the correct answer of the expression is 13, therefore one student is rewarded 5 points: [20,_**13**_ ,42]
    A student might have applied the operators in this wrong order: ((7+3)*1)*2 = 20. Therefore one student is rewarded 2 points: [_**20**_ ,13,42]
    The points for the students are: [2,5,0]. The sum of the points is 2+5+0=7.
    

**Example 2:**
    
    
    **Input:** s = "3+5*2", answers = [13,0,10,13,13,16,16]
    **Output:** 19
    **Explanation:** The correct answer of the expression is 13, therefore three students are rewarded 5 points each: [**_13_** ,0,10,**_13_** ,**_13_** ,16,16]
    A student might have applied the operators in this wrong order: ((3+5)*2 = 16. Therefore two students are rewarded 2 points: [13,0,10,13,13,**_16_** ,**_16_**]
    The points for the students are: [5,0,0,5,5,2,2]. The sum of the points is 5+0+0+5+5+2+2=19.
    

**Example 3:**
    
    
    **Input:** s = "6+0*1", answers = [12,9,6,4,8,6]
    **Output:** 10
    **Explanation:** The correct answer of the expression is 6.
    If a student had incorrectly done (6+0)*1, the answer would also be 6.
    By the rules of grading, the students will still be rewarded 5 points (as they got the correct answer), not 2 points.
    The points for the students are: [0,0,5,0,0,5]. The sum of the points is 10.
    

**Constraints:**

  * `3 <= s.length <= 31`
  * `s` represents a valid expression that contains only digits `0-9`, `'+'`, and `'*'` only.
  * All the integer operands in the expression are in the **inclusive** range `[0, 9]`.
  * `1 <=` The count of all operators (`'+'` and `'*'`) in the math expression `<= 15`
  * Test data are generated such that the correct answer of the expression is in the range of `[0, 1000]`.
  * Test data are generated such that value never exceeds 10^9 in intermediate steps of multiplication.
  * `n == answers.length`
  * `1 <= n <= 10^4`
  * `0 <= answers[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach1_test.py`](../../../../../../test/python/dp/lc_2019_the_score_of_students_solving_math_expression/Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach1_test.py) · [`Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach2_test.py`](../../../../../../test/python/dp/lc_2019_the_score_of_students_solving_math_expression/Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach2_test.py) · [`Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3_test.py`](../../../../../../test/python/dp/lc_2019_the_score_of_students_solving_math_expression/Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3_test.py)

### 🐍 Python 1: The Score of Students Solving Math Expression-Expression Parsing & DP-Based Evaluation Optimization. — [`Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach1.py`](./Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/the-score-of-students-solving-math-expression/solutions/8149650/)_

```python
class Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach1:
    def scoreOfStudents(self, s: str, answers: List[int]) -> int:

        @cache
        def fn(lo, hi): 
            """Return possible answers of s[lo:hi]."""
            if lo+1 == hi: return {int(s[lo])}
            ans = set()
            for mid in range(lo+1, hi, 2): 
                for x in fn(lo, mid): 
                    for y in fn(mid+1, hi): 
                        if s[mid] == "+" and x + y <= 1000: ans.add(x + y)
                        elif s[mid] == "*" and x * y <= 1000: ans.add(x * y)
            return ans 

        target = eval(s)
        cand = fn(0, len(s))
        ans = 0 
        for x in answers: 
            if x == target: ans += 5
            elif x in cand: ans += 2
        return ans
```

### 🐍 Python 2: Easy Recursive Python Solution — [`Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach2.py`](./Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/the-score-of-students-solving-math-expression/solutions/7251027/)_

```python
from typing import List

class Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach2:
    def scoreOfStudents(self, s: str, answers: List[int]) -> int:
        def compute_correct(s):
            nums= []
            i = 0
            while i < len(s):
                if s[i].isdigit():
                    nums.append(int(s[i]))
                else:
                    if s[i] == '*':
                        nums[-1] = nums[-1] * int(s[i + 1])
                    else:
                        nums.append(int(s[i + 1]))
                    i += 1
                i += 1
            return sum(nums)

        correct = compute_correct(s)
        memo = {}

        def compute_all(l, r):
            if (l, r) in memo:
                return memo[(l, r)]
            if l == r:
                return {int(s[l])}

            results = set()
            for i in range(l + 1, r, 2):
                op = s[i]
                left_vals = compute_all(l, i - 1)
                right_vals = compute_all(i + 1, r)
                for a in left_vals:
                    for b in right_vals:
                        val = a * b if op == '*' else a + b
                        if 0 <= val <= 1000: 
                            results.add(val)
            memo[(l, r)] = results
            return results

        all_answers = compute_all(0, len(s) - 1)
        total = 0
        for ans in answers:
            if ans == correct:
                total += 5
            elif ans in all_answers:
                total += 2
        return total
```

### 🐍 Python 3: DP, MCM — [`Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3.py`](./Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/the-score-of-students-solving-math-expression/solutions/6356339/)_

```python
class Solution2019_TheScoreOfStudentsSolvingMathExpression_Approach3:

    def __init__(self):
        self.mem = {}

    def findVals(self, s, i, j):
        if j - 1 == i:
            return {int(s[i])}
        if (i, j) in self.mem:
            return self.mem[(i, j)]
        arr = set()
        for k in range(i + 1, j, 2):
            left = self.findVals(s, i, k) 
            right = self.findVals(s, k + 1, j)
            for x in left:
                for y in right:
                    num = x + y if s[k] == '+' else x * y
                    if num <= 1000:
                        arr.add(num)
        self.mem[(i, j)] = arr
        return arr

    def scoreOfStudents(self, s: str, answers: list[int]) -> int:
        n = len(s)
        m = len(answers)
        vals = self.findVals(s, 0, n)
        terms = s.split('+')
        correctVal = 0
        for x in terms:
            nums = x.split('*')
            num = 1
            for z in nums:
                num *= int(z)
            correctVal += num
        ans = 0
        for i in range(m):
            if answers[i] == correctVal:
                ans += 5
            elif answers[i] in vals:
                ans += 2
        return ans
```
