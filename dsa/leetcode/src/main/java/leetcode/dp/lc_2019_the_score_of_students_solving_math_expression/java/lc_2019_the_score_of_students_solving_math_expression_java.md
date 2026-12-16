<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2019 — The Score of Students Solving Math Expression

### *Dynamic Programming · Array, Hash Table, Math, String, Dynamic Programming, Stack, Memoization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2019** | 🔴 Hard | Array, Hash Table, Math, String, Dynamic Programming, Stack, Memoization | [`Solution2019_TheScoreOfStudentsSolvingMathExpression.java`](./Solution2019_TheScoreOfStudentsSolvingMathExpression.java) | [Open Problem](https://leetcode.com/problems/the-score-of-students-solving-math-expression/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

![](./images/lc_2019_the_score_of_students_solving_math_expression_img1.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: 2019. The Score of Students Solving Math Expression — [`Solution2019_TheScoreOfStudentsSolvingMathExpression.java`](./Solution2019_TheScoreOfStudentsSolvingMathExpression.java)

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

_Explanation source: [original post](https://leetcode.com/problems/the-score-of-students-solving-math-expression/solutions/6294629/)_

```java
import java.util.*;

public class Solution2019_TheScoreOfStudentsSolvingMathExpression {
    public int scoreOfStudents(String s, int[] answers) {
        int length = s.length();
        Set<Integer>[][] dpMatrix = new Set[length][length];
        
        for (int i = 0; i < length; i += 2) {
            dpMatrix[i][i] = new HashSet<>(Arrays.asList(s.charAt(i) - '0'));
        }
        
        for (int subExprLength = 3; subExprLength <= length; subExprLength += 2) {
            for (int start = 0; start + subExprLength <= length; start += 2) {
                int end = start + subExprLength - 1;
                dpMatrix[start][end] = new HashSet<>();
                for (int operatorPos = start + 1; operatorPos < end; operatorPos += 2) {
                    for (int leftVal : dpMatrix[start][operatorPos - 1]) {
                        for (int rightVal : dpMatrix[operatorPos + 1][end]) {
                            int result = s.charAt(operatorPos) == '*' ? leftVal * rightVal : leftVal + rightVal;
                            if (result <= 1000) {
                                dpMatrix[start][end].add(result);
                            }
                        }
                    }
                }
            }
        }
        
        int correctEval = performCorrectEvaluation(s);
        return computeTotalScore(answers, correctEval, dpMatrix[0][length - 1]);
    }
    
    public int performCorrectEvaluation(String s) {
        int index = 0;
        Stack<Integer> numStack = new Stack<>();
        char currentOperator = '+';
        int currentNum = 0;
        
        while (index < s.length()) {
            char currentChar = s.charAt(index++);
            if (Character.isDigit(currentChar)) {
                currentNum = currentChar - '0';
            }
            if (index == s.length() || currentChar == '+' || currentChar == '*') {
                if (currentOperator == '+') numStack.push(currentNum);
                else numStack.push(numStack.pop() * currentNum);
                currentOperator = currentChar;
                currentNum = 0;
            }
        }
        return numStack.stream().mapToInt(Integer::intValue).sum();
    }

    private int computeTotalScore(int[] studentAnswers, int correctAnswer, Set<Integer> possibleIncorrectResults) {
        int score = 0;
        for (int studentAnswer : studentAnswers) {
            if (studentAnswer == correctAnswer) score += 5;
            else if (possibleIncorrectResults.contains(studentAnswer)) score += 2;
        }
        return score;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2019_TheScoreOfStudentsSolvingMathExpressionTest.java`](../../../../../../test/java/leetcode/dp/lc_2019_the_score_of_students_solving_math_expression/java/Solution2019_TheScoreOfStudentsSolvingMathExpressionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
