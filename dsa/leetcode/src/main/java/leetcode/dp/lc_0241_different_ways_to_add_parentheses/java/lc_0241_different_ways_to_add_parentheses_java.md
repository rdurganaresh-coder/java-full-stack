<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #241 — Different Ways to Add Parentheses

### *Dynamic Programming · Math, String, Dynamic Programming, Recursion, Memoization, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#241** | 🟡 Medium | Math, String, Dynamic Programming, Recursion, Memoization, Bracket Sequences | [`Solution0241_DifferentWaysToAddParentheses_Approach1.java`](./Solution0241_DifferentWaysToAddParentheses_Approach1.java) · [`Solution0241_DifferentWaysToAddParentheses_Approach2.java`](./Solution0241_DifferentWaysToAddParentheses_Approach2.java) · [`Solution0241_DifferentWaysToAddParentheses_Approach3.java`](./Solution0241_DifferentWaysToAddParentheses_Approach3.java) | [Open Problem](https://leetcode.com/problems/different-ways-to-add-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `expression` of numbers and operators, return _all possible results from computing all the different possible ways to group numbers and operators_. You may return the answer in **any order**.

The test cases are generated such that the output values fit in a 32-bit integer and the number of different results does not exceed `10^4`.

**Example 1:**
    
    
    **Input:** expression = "2-1-1"
    **Output:** [0,2]
    **Explanation:**
    ((2-1)-1) = 0 
    (2-(1-1)) = 2
    

**Example 2:**
    
    
    **Input:** expression = "2*3-4*5"
    **Output:** [-34,-14,-10,-10,10]
    **Explanation:**
    (2*(3-(4*5))) = -34 
    ((2*3)-(4*5)) = -14 
    ((2*(3-4))*5) = -10 
    (2*((3-4)*5)) = -10 
    (((2*3)-4)*5) = 10
    

**Constraints:**

  * `1 <= expression.length <= 20`
  * `expression` consists of digits and the operator `'+'`, `'-'`, and `'*'`.
  * All the integer values in the input expression are in the range `[0, 99]`.
  * The integer values in the input expression do not have a leading `'-'` or `'+'` denoting the sign.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0241_DifferentWaysToAddParentheses_Approach1.java`](./Solution0241_DifferentWaysToAddParentheses_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public class Solution {
        public List<Integer> diffWaysToCompute(String input) {
            List<Integer> ret = new LinkedList<Integer>();
            for (int i=0; i<input.length(); i++) {
                if (input.charAt(i) == '-' ||
                    input.charAt(i) == '*' ||
                    input.charAt(i) == '+' ) {
                    String part1 = input.substring(0, i);
                    String part2 = input.substring(i+1);
                    List<Integer> part1Ret = diffWaysToCompute(part1);
                    List<Integer> part2Ret = diffWaysToCompute(part2);
                    for (Integer p1 :   part1Ret) {
                        for (Integer p2 :   part2Ret) {
                            int c = 0;
                            switch (input.charAt(i)) {
                                case '+': c = p1+p2;
                                    break;
                                case '-': c = p1-p2;
                                    break;
                                case '*': c = p1*p2;
                                    break;
                            }
                            ret.add(c);
                        }
                    }
                }
            }
            if (ret.size() == 0) {
                ret.add(Integer.valueOf(input));
            }
            return ret;
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/different-ways-to-add-parentheses/solutions/66328/)_

```java
import java.util.*;

public class Solution0241_DifferentWaysToAddParentheses_Approach1 {

    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> results = new ArrayList<>();

        // Base case: if the string is empty, return an empty list
        if (expression.length() == 0) return results;

        // Base case: if the string is a single character, treat it as a number and return it
        if (expression.length() == 1) {
            results.add(Integer.parseInt(expression));
            return results;
        }

        // If the string has only two characters and the first character is a digit, parse it as a number
        if (
            expression.length() == 2 && Character.isDigit(expression.charAt(0))
        ) {
            results.add(Integer.parseInt(expression));
            return results;
        }

        // Recursive case: iterate through each character
        for (int i = 0; i < expression.length(); i++) {
            char currentChar = expression.charAt(i);

            // Skip if the current character is a digit
            if (Character.isDigit(currentChar)) continue;

            // Split the expression into left and right parts
            List<Integer> leftResults = diffWaysToCompute(
                expression.substring(0, i)
            );
            List<Integer> rightResults = diffWaysToCompute(
                expression.substring(i + 1)
            );

            // Combine results from left and right parts
            for (int leftValue : leftResults) {
                for (int rightValue : rightResults) {
                    int computedResult = 0;

                    // Perform the operation based on the current character
                    switch (currentChar) {
                        case '+':
                            computedResult = leftValue + rightValue;
                            break;
                        case '-':
                            computedResult = leftValue - rightValue;
                            break;
                        case '*':
                            computedResult = leftValue * rightValue;
                            break;
                    }

                    results.add(computedResult);
                }
            }
        }

        return results;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0241_DifferentWaysToAddParentheses_Approach2.java`](./Solution0241_DifferentWaysToAddParentheses_Approach2.java)

```java
import java.util.*;

public class Solution0241_DifferentWaysToAddParentheses_Approach2 {

    public List<Integer> diffWaysToCompute(String expression) {
        // Initialize memoization array to store results of subproblems
        List<Integer>[][] memo =
            new ArrayList[expression.length()][expression.length()];
        // Solve for the entire expression
        return computeResults(expression, memo, 0, expression.length() - 1);
    }

    private List<Integer> computeResults(
        String expression,
        List<Integer>[][] memo,
        int start,
        int end
    ) {
        // If result is already memoized, return it
        if (memo[start][end] != null) {
            return memo[start][end];
        }

        List<Integer> results = new ArrayList<>();

        // Base case: single digit
        if (start == end) {
            results.add(expression.charAt(start) - '0');
            return results;
        }

        // Base case: two-digit number
        if (end - start == 1 && Character.isDigit(expression.charAt(start))) {
            int tens = expression.charAt(start) - '0';
            int ones = expression.charAt(end) - '0';
            results.add(10 * tens + ones);
            return results;
        }

        // Recursive case: split the expression at each operator
        for (int i = start; i <= end; i++) {
            char currentChar = expression.charAt(i);
            if (Character.isDigit(currentChar)) {
                continue;
            }

            List<Integer> leftResults = computeResults(
                expression,
                memo,
                start,
                i - 1
            );
            List<Integer> rightResults = computeResults(
                expression,
                memo,
                i + 1,
                end
            );

            // Combine results from left and right subexpressions
            for (int leftValue : leftResults) {
                for (int rightValue : rightResults) {
                    switch (currentChar) {
                        case '+':
                            results.add(leftValue + rightValue);
                            break;
                        case '-':
                            results.add(leftValue - rightValue);
                            break;
                        case '*':
                            results.add(leftValue * rightValue);
                            break;
                    }
                }
            }
        }

        // Memoize the result for this subproblem
        memo[start][end] = results;

        return results;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0241_DifferentWaysToAddParentheses_Approach3.java`](./Solution0241_DifferentWaysToAddParentheses_Approach3.java)

```java
import java.util.*;

public class Solution0241_DifferentWaysToAddParentheses_Approach3 {

    public List<Integer> diffWaysToCompute(String expression) {
        int n = expression.length();
        // Create a 2D array of lists to store results of subproblems
        List<Integer>[][] dp = new ArrayList[n][n];

        initializeBaseCases(expression, dp);

        // Fill the dp table for all possible subexpressions
        for (int length = 3; length <= n; length++) {
            for (int start = 0; start + length - 1 < n; start++) {
                int end = start + length - 1;
                processSubexpression(expression, dp, start, end);
            }
        }

        // Return the results for the entire expression
        return dp[0][n - 1];
    }

    private void initializeBaseCases(String expression, List<Integer>[][] dp) {
        int n = expression.length();
        // Initialize the dp array with empty lists
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = new ArrayList<>();
            }
        }

        // Handle base cases: single digits and two-digit numbers
        for (int i = 0; i < n; i++) {
            if (Character.isDigit(expression.charAt(i))) {
                // Check if it's a two-digit number
                int dig1 = expression.charAt(i) - '0';
                if (i + 1 < n && Character.isDigit(expression.charAt(i + 1))) {
                    int dig2 = expression.charAt(i + 1) - '0';
                    int number = dig1 * 10 + dig2;
                    dp[i][i + 1].add(number);
                }
                // Single digit case
                dp[i][i].add(dig1);
            }
        }
    }

    private void processSubexpression(
        String expression,
        List<Integer>[][] dp,
        int start,
        int end
    ) {
        // Try all possible positions to split the expression
        for (int split = start; split <= end; split++) {
            if (Character.isDigit(expression.charAt(split))) continue;

            List<Integer> leftResults = dp[start][split - 1];
            List<Integer> rightResults = dp[split + 1][end];

            computeResults(
                expression.charAt(split),
                leftResults,
                rightResults,
                dp[start][end]
            );
        }
    }

    private void computeResults(
        char op,
        List<Integer> leftResults,
        List<Integer> rightResults,
        List<Integer> results
    ) {
        // Compute results based on the operator at position 'split'
        for (int leftValue : leftResults) {
            for (int rightValue : rightResults) {
                switch (op) {
                    case '+':
                        results.add(leftValue + rightValue);
                        break;
                    case '-':
                        results.add(leftValue - rightValue);
                        break;
                    case '*':
                        results.add(leftValue * rightValue);
                        break;
                }
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0241_DifferentWaysToAddParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0241_different_ways_to_add_parentheses/java/Solution0241_DifferentWaysToAddParentheses_Approach1Test.java)
- [`Solution0241_DifferentWaysToAddParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0241_different_ways_to_add_parentheses/java/Solution0241_DifferentWaysToAddParentheses_Approach2Test.java)
- [`Solution0241_DifferentWaysToAddParentheses_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0241_different_ways_to_add_parentheses/java/Solution0241_DifferentWaysToAddParentheses_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
