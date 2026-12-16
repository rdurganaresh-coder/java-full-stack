[← Back to Dynamic Programming](../../README.md)

# 🧩 #2140 — Solving Questions With Brainpower (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `questions` where `questions[i] = [points_i, brainpower_i]`.

The array describes the questions of an exam, where you have to process the questions **in order** (i.e., starting from question `0`) and make a decision whether to **solve** or **skip** each question. Solving question `i` will **earn** you `points_i` points but you will be **unable** to solve each of the next `brainpower_i` questions. If you skip question `i`, you get to make the decision on the next question.

  * For example, given `questions = [[3, 2], [4, 3], [4, 4], [2, 5]]`: 
    * If question `0` is solved, you will earn `3` points but you will be unable to solve questions `1` and `2`.
    * If instead, question `0` is skipped and question `1` is solved, you will earn `4` points but you will be unable to solve questions `2` and `3`.



Return _the**maximum** points you can earn for the exam_.

**Example 1:**
    
    
    **Input:** questions = [[3,2],[4,3],[4,4],[2,5]]
    **Output:** 5
    **Explanation:** The maximum points can be earned by solving questions 0 and 3.
    - Solve question 0: Earn 3 points, will be unable to solve the next 2 questions
    - Unable to solve questions 1 and 2
    - Solve question 3: Earn 2 points
    Total points earned: 3 + 2 = 5. There is no other way to earn 5 or more points.
    

**Example 2:**
    
    
    **Input:** questions = [[1,1],[2,2],[3,3],[4,4],[5,5]]
    **Output:** 7
    **Explanation:** The maximum points can be earned by solving questions 1 and 4.
    - Skip question 0
    - Solve question 1: Earn 2 points, will be unable to solve the next 2 questions
    - Unable to solve questions 2 and 3
    - Solve question 4: Earn 5 points
    Total points earned: 2 + 5 = 7. There is no other way to earn 7 or more points.
    

**Constraints:**

  * `1 <= questions.length <= 10^5`
  * `questions[i].length == 2`
  * `1 <= points_i, brainpower_i <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2140_SolvingQuestionsWithBrainpower_Approach1_test.py`](../../../../../../test/python/dp/lc_2140_solving_questions_with_brainpower/Solution2140_SolvingQuestionsWithBrainpower_Approach1_test.py) · [`Solution2140_SolvingQuestionsWithBrainpower_Approach2_test.py`](../../../../../../test/python/dp/lc_2140_solving_questions_with_brainpower/Solution2140_SolvingQuestionsWithBrainpower_Approach2_test.py) · [`Solution2140_SolvingQuestionsWithBrainpower_Approach3_test.py`](../../../../../../test/python/dp/lc_2140_solving_questions_with_brainpower/Solution2140_SolvingQuestionsWithBrainpower_Approach3_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2140_SolvingQuestionsWithBrainpower_Approach1.py`](./Solution2140_SolvingQuestionsWithBrainpower_Approach1.py)

#### 📝 Explanation

-----

-----

**Intuition**

The problem requires us to determine the maximum points we can earn while adhering to the constraints of brainpower usage. Since each question either contributes points or allows us to skip, this is a typical **dynamic programming** problem where the **optimal substructure** property holds.

We need to decide at each step whether to take the current question (and skip the next few due to brainpower usage) or to skip it and move to the next question.

---

**Approach**

- Define an array **dp**, where `dp[i]` stores the maximum points we can earn starting from question `i`.
- Traverse the **questions array** in reverse order (bottom-up DP).
- For each question at index `i`:
  - Option 1: **Take** the current question and move to the next allowed question (`i + brainpower + 1`).
  - Option 2: **Skip** the current question and move to `i + 1`.
  - Store the **maximum** of these two choices in `dp[i]`.
- The final result will be stored in `dp[0]`, representing the maximum points from the beginning.

---

**Complexity Analysis**

- **Time Complexity:** \(O(n)\), since we iterate through the questions array once.
- **Space Complexity:** \(O(n)\), for storing results in the **dp array** (can be optimized to \(O(1)\) with a rolling variable approach).

----

-----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/solving-questions-with-brainpower/solutions/6602738/)_

```python
class Solution2140_SolvingQuestionsWithBrainpower_Approach1:
    def mostPoints(self, questions: List[List[int]]) -> int:
        n = len(questions)
        dp = [0] * (n + 1)

        for i in range(n - 1, -1, -1):
            points = questions[i][0]
            brainpower = questions[i][1]
            next_q = i + brainpower + 1

            take = points + (dp[next_q] if next_q < n else 0)
            skip = dp[i + 1]

            dp[i] = max(take, skip)

        return dp[0]
```

### 🐍 Python 2: ✔Optimized DP Solution | Detailed Explanation |  Java | C++ | Python — [`Solution2140_SolvingQuestionsWithBrainpower_Approach2.py`](./Solution2140_SolvingQuestionsWithBrainpower_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Simple Intuition Take or Dont take.

**Suggestion**

Modified  198. ***House Robber***
check out my 0ms 100% Beats sol(https://leetcode.com/problems/house-robber/solutions/6601574/simple-1d-dp-solution-0ms-100-beats-java-fstz/)
**Approach**

<!-- Describe your approach to solving the problem. -->

Approach, if you decided to pick the curr question, then you have to skip next curr's brainpower questions.
else move to next question.
**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/solving-questions-with-brainpower/solutions/6601586/)_

```python
from typing import List

class Solution2140_SolvingQuestionsWithBrainpower_Approach2:
    def rec(self, i: int, questions: List[List[int]], dp: List[int], n: int) -> int:
        if i >= n:
            return 0
        if dp[i] != -1:
            return dp[i]

        take = questions[i][0] + self.rec(i + questions[i][1] + 1, questions, dp, n)
        dont = self.rec(i + 1, questions, dp, n)

        dp[i] = max(take, dont)
        return dp[i]

    def mostPoints(self, questions: List[List[int]]) -> int:
        n = len(questions)
        dp = [-1] * n
        return self.rec(0, questions, dp, n)
```

### 🐍 Python 3: (Bottom-Up Ap)BEST SOLUTİON !!! Solving Questions With Brainpower: A Dynamic Programming Masterclass — [`Solution2140_SolvingQuestionsWithBrainpower_Approach3.py`](./Solution2140_SolvingQuestionsWithBrainpower_Approach3.py)

#### 📝 Explanation

**Intuition**

**Key Intuition**
This is a classic decision problem where for each question, we have two choices:

Solve the question and earn points but skip the next few questions
Skip the question and move to the next one

The overlap in subproblems makes this perfect for dynamic programming - the maximum points from a position depends on optimal decisions for future positions.

This problem is a classic dynamic programming problem where we need to decide at each step whether to solve a question or skip it. If we solve a question, we earn points but have to skip some future questions; if we skip, we don't earn points but can proceed to the next question.

**Approach**

I used a bottom-up dynamic programming approach, working backwards from the end of the array:

1.) Create a DP array where **dp[i]** represents the maximum points we can earn starting from question i

2.) For each question, we have two choices:

- Solve the question: Get its points + maximum points from the next available question after skipping brainpower questions
- Skip the question: Get maximum points from the next question

3.) We take the maximum of these two options

**Key Insights**

1.) State Definition: The key is defining dp[i] as **"maximum points possible starting from question i"**

2.) Transitions: For each state, we compute the max between solving and skipping

3.) Direction: Bottom-up (iterative) is more efficient than top-down (recursive) due to less overhead

4.) Edge Cases: We handle situations where solving a question would skip beyond the array bounds

**Why This Solution Is Optimal**

- It has the minimum possible time complexity (we must consider each question at least once)

- It uses a straightforward approach that's easy to understand and implement
- It avoids redundant calculations by computing each state exactly once

**Complexity**

**Time complexity:**
- Time complexity: O(n) where n is the number of questions
- Space complexity: O(n) for the dp array

**Space complexity:**
O(n) for the dp array

- We maintain an array of size n+1 to store our intermediate results

_Explanation source: [original post](https://leetcode.com/problems/solving-questions-with-brainpower/solutions/6601532/)_

```python
class Solution2140_SolvingQuestionsWithBrainpower_Approach3:
    def mostPoints(self, questions: List[List[int]]) -> int:
        # Get the number of questions
        n = len(questions)

        # Initialize DP array where dp[i] represents the maximum points
        # we can earn starting from the ith question
        dp = [0] * n

        # Base case: For the last question, we just take its points value
        dp[n-1] = questions[n-1][0]

        # Fill the dp array from right to left (bottom-up approach)
        for i in range(n-2,-1,-1):
            points,brainpower = questions[i]

            # Option 1: Solve the current question
            # We add the points of current question and the maximum points we can get
            # after skipping the next 'brainpower' questions
            next_available_index = min(i + brainpower + 1 , n)
            solve_points = points + (dp[next_available_index] if next_available_index < n else 0)

            # Option 2: Skip the current question
            # We take the maximum points we can get starting from the next question
            skip_points = dp[i+1]

            # The optimal strategy is to take the maximum of the two options
            dp[i] = max(solve_points , skip_points)

        # dp[0] now contains the maximum points possible starting from the first question
        return dp[0]
```
