<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #402 — Remove K Digits

### *Stacks & Queues · String, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#402** | 🟡 Medium | String, Stack, Greedy, Monotonic Stack | [`Solution0402_RemoveKDigits.java`](./Solution0402_RemoveKDigits.java) | [Open Problem](https://leetcode.com/problems/remove-k-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given string num representing a non-negative integer `num`, and an integer `k`, return _the smallest possible integer after removing_ `k` _digits from_ `num`.

**Example 1:**
    
    
    **Input:** num = "1432219", k = 3
    **Output:** "1219"
    **Explanation:** Remove the three digits 4, 3, and 2 to form the new number 1219 which is the smallest.
    

**Example 2:**
    
    
    **Input:** num = "10200", k = 1
    **Output:** "200"
    **Explanation:** Remove the leading 1 and the number is 200. Note that the output must not contain leading zeroes.
    

**Example 3:**
    
    
    **Input:** num = "10", k = 2
    **Output:** "0"
    **Explanation:** Remove all the digits from the number and it is left with nothing which is 0.
    

**Constraints:**

  * `1 <= k <= num.length <= 10^5`
  * `num` consists of only digits.
  * `num` does not have any leading zeros except for the zero itself.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0402_RemoveKDigits.java`](./Solution0402_RemoveKDigits.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

- We have a string `num` representing non-negative integer and an integer `k`(k digits to remove from `num`).
- We need to remove `k` digits from `num` such that it\'s the smallest possible integer after removing `k` digits from `num`.
**\uD83E\uDDE0Thinking Behind the Solution**

- If you see my approach or others\'s approaches to solutions for this problem, you will mostly find that most solutions use a greddy approach and stack to solve this problem. But why a greedy approach with a stack chosen for solving the "Remove K Digits" problem? The reason is:

**Greedy Approach**

- The problem requires us to minimize the resulting number by removing k digits from the given number num.
- A greedy approach is suitable because at each step (processing each digit), we make a locally optimal choice (keeping the smallest possible digit) with the aim of achieving the overall optimal solution (smallest resulting number).
- By prioritizing smaller digits for the most significant places (leftmost positions), we ensure that the resulting number is minimized.

**Use of Stack**

- A stack is employed to facilitate the greedy decision-making process:
    - We traverse each digit of num and compare it with the top of the stack (the most recent digit we\'ve chosen to keep).
    - If the current digit is smaller than the top of the stack and we still have removals (k > 0) remaining, we pop digits from the stack until a suitable position for the current digit is found.
    - This stack-based approach allows us to maintain the order of digits while dynamically removing larger, less significant digits to form the smallest possible number.
**\u2705Approach**

- Initialize an empty stack.
- Traverse each digit of num.
    - For each digit, while the stack is not empty and k is greater than zero, check if the current digit is smaller than the top of the stack. If so, pop from the stack (remove the top digit) and decrement k.
    - Push the current digit onto the stack.
- After processing all digits, handle remaining k (if any) by popping from the stack.
- Construct the resulting number from the stack and remove any leading zeros.
- Return the smallest possible number as a string.

**Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF**

Let\'s walk through the code step by step with the input `num = "1432219"` and `k = 3`.

1. **Initial Values**:
   - `k`: 3
   - `stack`: []

2. **Iteration 1 (`digit = \'1\'`)**:
   - `digit`: \'1\'
   - `k`: 3
   - `stack`: [1]

3. **Iteration 2 (`digit = \'4\'`)**:
   - `digit`: \'4\'
   - `k`: 3
   - `stack`: [1, 4]

4. **Iteration 3 (`digit = \'3\'`)**:
   - `digit`: \'3\'
   - `k`: 2 (Remove \'4\' from stack because \'4\' > \'3\')
   - `stack`: [1, 3] (Remove \'4\' from stack because \'4\' > \'3\')

5. **Iteration 4 (`digit = \'2\'`)**:
   - `digit`: \'2\'
   - `k`: 1 (Remove \'3\' from stack because \'3\' > \'2\')
   - `stack`: [1, 2] (Remove \'3\' from stack because \'3\' > \'2\')

6. **Iteration 5 (`digit = \'2\'`)**:
   - `digit`: \'2\'
   - `k`: 1
   - `stack`: [1, 2, 2] (No removal needed)

7. **Iteration 6 (`digit = \'1\'`)**:
   - `digit`: \'1\'
   - `k`: 0 (Remove \'2\' from stack because \'2\' > \'1\')
   - `stack`: [1, 2, 1] ( (Remove \'2\' from stack because \'2\' > \'1\')

8. **Iteration 7 (`digit = \'9\'`)**:
   - `digit`: \'9\'
   - `k`: 0
   - `stack`: [1, 2, 1, 9]

**After Loop**

   - `stack`: [1, 2, 1, 9]

9. **Post-processing**:
   - `stack = stack[:-k]` (Remove last `k` elements from `stack`): [1, 2, 1, 9]
   - `\'\'.join(stack)`: \'1219\'
   - `\'1219\'.lstrip(\'0\')`: \'1219\' (No leading zeros to strip)
   - `result`: \'1219\'

**Final Output**

The resulting smallest number after removing 3 digits from `num = "1432219"` is `\'1219\'`.

_Explanation source: [original post](https://leetcode.com/problems/remove-k-digits/solutions/5005706/)_

```java
import java.util.*;

public class Solution0402_RemoveKDigits {
    public String removeKdigits(String num, int k) {
        if(k >= num.length())
            return "0";

        Stack<Character> stack = new Stack<>();
        for(char d: num.toCharArray()){
            while(!stack.empty() && d < stack.peek() && k > 0){
                stack.pop();
                k--;
            }
            stack.push(d);
        }
        while(!stack.empty() && k > 0){
            stack.pop();
            k--;
        }

        StringBuilder res = new StringBuilder();
        while(!stack.empty()){
            res.insert(0, stack.pop());
        }
        
        for(int i = 0; i < res.length(); i++){
            if(res.charAt(i) != '0'){
                return res.toString().substring(i, res.length());
            }
        }
        return "0";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0402_RemoveKDigitsTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0402_remove_k_digits/java/Solution0402_RemoveKDigitsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
