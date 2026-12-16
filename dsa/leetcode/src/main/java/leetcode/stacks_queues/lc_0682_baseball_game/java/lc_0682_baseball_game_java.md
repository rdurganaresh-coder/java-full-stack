<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #682 — Baseball Game

### *Stacks & Queues · Array, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#682** | 🟢 Easy | Array, Stack, Simulation | [`Solution0682_BaseballGame_Approach1.java`](./Solution0682_BaseballGame_Approach1.java) · [`Solution0682_BaseballGame_Approach2.java`](./Solution0682_BaseballGame_Approach2.java) · [`Solution0682_BaseballGame_Approach3.java`](./Solution0682_BaseballGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/baseball-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are keeping the scores for a baseball game with strange rules. At the beginning of the game, you start with an empty record.

You are given a list of strings `operations`, where `operations[i]` is the `i^th` operation you must apply to the record and is one of the following:

  * An integer `x`. 
    * Record a new score of `x`.
  * `'+'`. 
    * Record a new score that is the sum of the previous two scores.
  * `'D'`. 
    * Record a new score that is the double of the previous score.
  * `'C'`. 
    * Invalidate the previous score, removing it from the record.



Return _the sum of all the scores on the record after applying all the operations_.

The test cases are generated such that the answer and all intermediate calculations fit in a **32-bit** integer and that all operations are valid.

**Example 1:**
    
    
    **Input:** ops = ["5","2","C","D","+"]
    **Output:** 30
    **Explanation:**
    "5" - Add 5 to the record, record is now [5].
    "2" - Add 2 to the record, record is now [5, 2].
    "C" - Invalidate and remove the previous score, record is now [5].
    "D" - Add 2 * 5 = 10 to the record, record is now [5, 10].
    "+" - Add 5 + 10 = 15 to the record, record is now [5, 10, 15].
    The total sum is 5 + 10 + 15 = 30.
    

**Example 2:**
    
    
    **Input:** ops = ["5","-2","4","C","D","9","+","+"]
    **Output:** 27
    **Explanation:**
    "5" - Add 5 to the record, record is now [5].
    "-2" - Add -2 to the record, record is now [5, -2].
    "4" - Add 4 to the record, record is now [5, -2, 4].
    "C" - Invalidate and remove the previous score, record is now [5, -2].
    "D" - Add 2 * -2 = -4 to the record, record is now [5, -2, -4].
    "9" - Add 9 to the record, record is now [5, -2, -4, 9].
    "+" - Add -4 + 9 = 5 to the record, record is now [5, -2, -4, 9, 5].
    "+" - Add 9 + 5 = 14 to the record, record is now [5, -2, -4, 9, 5, 14].
    The total sum is 5 + -2 + -4 + 9 + 5 + 14 = 27.
    

**Example 3:**
    
    
    **Input:** ops = ["1","C"]
    **Output:** 0
    **Explanation:**
    "1" - Add 1 to the record, record is now [1].
    "C" - Invalidate and remove the previous score, record is now [].
    Since the record is empty, the total sum is 0.
    

**Constraints:**

  * `1 <= operations.length <= 1000`
  * `operations[i]` is `"C"`, `"D"`, `"+"`, or a string representing an integer in the range `[-3 * 10^4, 3 * 10^4]`.
  * For operation `"+"`, there will always be at least two previous scores on the record.
  * For operations `"C"` and `"D"`, there will always be at least one previous score on the record.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0682_BaseballGame_Approach1.java`](./Solution0682_BaseballGame_Approach1.java)

```java
import java.util.*;

public class Solution0682_BaseballGame_Approach1 {
    public int calPoints(String[] ops) {
        Stack<Integer> stack = new Stack();

        for(String op : ops) {
            if (op.equals("+")) {
                int top = stack.pop();
                int newtop = top + stack.peek();
                stack.push(top);
                stack.push(newtop);
            } else if (op.equals("C")) {
                stack.pop();
            } else if (op.equals("D")) {
                stack.push(2 * stack.peek());
            } else {
                stack.push(Integer.valueOf(op));
            }
        }

        int ans = 0;
        for(int score : stack) ans += score;
        return ans;
    }
}
```

### 💡 Approach 2: Stack | Score Management | Dry Run | Beginner Friendly | Made Easy — [`Solution0682_BaseballGame_Approach2.java`](./Solution0682_BaseballGame_Approach2.java)

#### 📝 Explanation

**Intuition**

We are given an array of operations representing scores in a baseball game. Each operation can be:

- **Integer:** Add a new score.
- **`C`:** Remove the previous score.
- **`D`:** Add double the previous score.
- **`+`:** Add the sum of the previous two scores.

We use a **Stack** because we need to access and update the most recent scores.

Your approach uses `Peek()` and `Pop()` to access the previous scores and calculate the total at the end.

**Approach**

1. Create a `Stack<int>` to store valid scores.
2. Traverse the `operations` array.
3. If the operation is an integer, parse it and push it onto the stack.
4. If the operation is `C`, pop the previous score.
5. If the operation is `D`, push double the top score.
6. If the operation is `+`:
   - Store the top score in `prevFirstScore` and pop it.
   - Read the next score as `prevSecondScore`.
   - Push `prevFirstScore` back.
   - Push the sum of both scores.
7. Pop all remaining scores and add them to `totalResult`.
8. Return `totalResult`.

**Dry Run**

**Input:** `operations = ["5", "2", "C", "D", "+"]`

**Complexity Analysis**

Let \(N\) be the number of operations.

- **Time Complexity:** `O(N)` — Each operation takes constant time, and summing the remaining scores takes at most `O(N)`.
- **Space Complexity:** `O(N)` — The stack can store up to `N` scores.

**Code — All Languages**

_Explanation source: [original post](https://leetcode.com/problems/baseball-game/solutions/8575202/)_

```java
import java.util.*;

public class Solution0682_BaseballGame_Approach2 {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        int totalResult = 0;
        for (int i = 0; i < operations.length; i++) {
            if (!operations[i].equals("C") && !operations[i].equals("D") && !operations[i].equals("+")) {
                stack.push(Integer.parseInt(operations[i]));
            } else if (operations[i].equals("C")) {
                if (stack.size() > 0) stack.pop();
            } else if (operations[i].equals("D")) {
                if (stack.size() > 0) stack.push(stack.peek() * 2);
            } else {
                if (stack.size() > 0) {
                    int prevFirstScore = stack.peek();
                    stack.pop();
                    if (stack.size() > 0) {
                        int prevSecondScore = stack.peek();
                        stack.push(prevFirstScore);
                        stack.push(prevFirstScore + prevSecondScore);
                    } else stack.push(prevFirstScore);
                }
            }
        }
        while (stack.size() > 0) {
            totalResult += stack.peek();
            stack.pop();
        }
        return totalResult;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0682_BaseballGame_Approach3.java`](./Solution0682_BaseballGame_Approach3.java)

```java
import java.util.*;

public class Solution0682_BaseballGame_Approach3 {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();

        for(String op : operations) {
            if(op.equals("+") && st.size() >= 2) {
                int score1 = st.pop();
                int score2 = st.peek();
                int score3 = score1 + score2;
                st.push(score1);
                st.push(score3);
            } else if(op.equals("D") && !st.isEmpty()) {
                int score = st.peek();
                st.push(score*2);
            } else if(op.equals("C") && !st.isEmpty()) {
                st.pop();
            } else {
                st.push(Integer.parseInt(op));
            }
        }

        int sum = 0;
        while(!st.isEmpty()) {
            sum += st.pop();
        }

        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0682_BaseballGame_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0682_baseball_game/java/Solution0682_BaseballGame_Approach1Test.java)
- [`Solution0682_BaseballGame_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0682_baseball_game/java/Solution0682_BaseballGame_Approach2Test.java)
- [`Solution0682_BaseballGame_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0682_baseball_game/java/Solution0682_BaseballGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
