<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #301 — Remove Invalid Parentheses

### *Backtracking · String, Backtracking, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#301** | 🔴 Hard | String, Backtracking, Breadth-First Search | [`Solution0301_RemoveInvalidParentheses_Approach1.java`](./Solution0301_RemoveInvalidParentheses_Approach1.java) · [`Solution0301_RemoveInvalidParentheses_Approach2.java`](./Solution0301_RemoveInvalidParentheses_Approach2.java) · [`Solution0301_RemoveInvalidParentheses_Approach3.java`](./Solution0301_RemoveInvalidParentheses_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-invalid-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` that contains parentheses and letters, remove the minimum number of invalid parentheses to make the input string valid.

Return _a list of**unique strings** that are valid with the minimum number of removals_. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** s = "()())()"
    **Output:** ["(())()","()()()"]
    

**Example 2:**
    
    
    **Input:** s = "(a)())()"
    **Output:** ["(a())()","(a)()()"]
    

**Example 3:**
    
    
    **Input:** s = ")("
    **Output:** [""]
    

**Constraints:**

  * `1 <= s.length <= 25`
  * `s` consists of lowercase English letters and parentheses `'('` and `')'`.
  * There will be at most `20` parentheses in `s`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0301_RemoveInvalidParentheses_Approach1.java`](./Solution0301_RemoveInvalidParentheses_Approach1.java)

```java
import java.util.*;

public class Solution0301_RemoveInvalidParentheses_Approach1 {

  private Set<String> validExpressions = new HashSet<String>();
  private int minimumRemoved;

  private void reset() {
    this.validExpressions.clear();
    this.minimumRemoved = Integer.MAX_VALUE;
  }

  private void recurse(
      String s,
      int index,
      int leftCount,
      int rightCount,
      StringBuilder expression,
      int removedCount) {

    // If we have reached the end of string.
    if (index == s.length()) {

      // If the current expression is valid.
      if (leftCount == rightCount) {

        // If the current count of removed parentheses is <= the current minimum count
        if (removedCount <= this.minimumRemoved) {

          // Convert StringBuilder to a String. This is an expensive operation.
          // So we only perform this when needed.
          String possibleAnswer = expression.toString();

          // If the current count beats the overall minimum we have till now
          if (removedCount < this.minimumRemoved) {
            this.validExpressions.clear();
            this.minimumRemoved = removedCount;
          }
          this.validExpressions.add(possibleAnswer);
        }
      }
    } else {

      char currentCharacter = s.charAt(index);
      int length = expression.length();

      // If the current character is neither an opening bracket nor a closing one,
      // simply recurse further by adding it to the expression StringBuilder
      if (currentCharacter != '(' && currentCharacter != ')') {
        expression.append(currentCharacter);
        this.recurse(s, index + 1, leftCount, rightCount, expression, removedCount);
        expression.deleteCharAt(length);
      } else {

        // Recursion where we delete the current character and move forward
        this.recurse(s, index + 1, leftCount, rightCount, expression, removedCount + 1);
        expression.append(currentCharacter);

        // If it's an opening parenthesis, consider it and recurse
        if (currentCharacter == '(') {
          this.recurse(s, index + 1, leftCount + 1, rightCount, expression, removedCount);
        } else if (rightCount < leftCount) {
          // For a closing parenthesis, only recurse if right < left
          this.recurse(s, index + 1, leftCount, rightCount + 1, expression, removedCount);
        }

        // Undoing the append operation for other recursions.
        expression.deleteCharAt(length);
      }
    }
  }

  public List<String> removeInvalidParentheses(String s) {

    this.reset();
    this.recurse(s, 0, 0, 0, new StringBuilder(), 0);
    return new ArrayList(this.validExpressions);
  }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0301_RemoveInvalidParentheses_Approach2.java`](./Solution0301_RemoveInvalidParentheses_Approach2.java)

```java
import java.util.*;

public class Solution0301_RemoveInvalidParentheses_Approach2 {

  private Set<String> validExpressions = new HashSet<String>();

  private void recurse(
      String s,
      int index,
      int leftCount,
      int rightCount,
      int leftRem,
      int rightRem,
      StringBuilder expression) {

    // If we reached the end of the string, just check if the resulting expression is
    // valid or not and also if we have removed the total number of left and right
    // parentheses that we should have removed.
    if (index == s.length()) {
      if (leftRem == 0 && rightRem == 0) {
        this.validExpressions.add(expression.toString());
      }

    } else {
      char character = s.charAt(index);
      int length = expression.length();

      // The discard case. Note that here we have our pruning condition.
      // We don't recurse if the remaining count for that parenthesis is == 0.
      if ((character == '(' && leftRem > 0) || (character == ')' && rightRem > 0)) {
        this.recurse(
            s,
            index + 1,
            leftCount,
            rightCount,
            leftRem - (character == '(' ? 1 : 0),
            rightRem - (character == ')' ? 1 : 0),
            expression);
      }

      expression.append(character);

      // Simply recurse one step further if the current character is not a parenthesis.
      if (character != '(' && character != ')') {

        this.recurse(s, index + 1, leftCount, rightCount, leftRem, rightRem, expression);

      } else if (character == '(') {

        // Consider an opening bracket.
        this.recurse(s, index + 1, leftCount + 1, rightCount, leftRem, rightRem, expression);

      } else if (rightCount < leftCount) {

        // Consider a closing bracket.
        this.recurse(s, index + 1, leftCount, rightCount + 1, leftRem, rightRem, expression);
      }

      // Delete for backtracking.
      expression.deleteCharAt(length);
    }
  }

  public List<String> removeInvalidParentheses(String s) {

    int left = 0, right = 0;

    // First, we find out the number of misplaced left and right parentheses.
    for (int i = 0; i < s.length(); i++) {

      // Simply record the left one.
      if (s.charAt(i) == '(') {
        left++;
      } else if (s.charAt(i) == ')') {
        // If we don't have a matching left, then this is a misplaced right, record it.
        right = left == 0 ? right + 1 : right;

        // Decrement count of left parentheses because we have found a right
        // which CAN be a matching one for a left.
        left = left > 0 ? left - 1 : left;
      }
    }

    this.recurse(s, 0, 0, 0, left, right, new StringBuilder());
    return new ArrayList<String>(this.validExpressions);
  }
}
```

### 💡 Approach 3: Minimum Removals | DFS Branching | Forward + Reverse Pass | Bracket Balance | Beats 100% — [`Solution0301_RemoveInvalidParentheses_Approach3.java`](./Solution0301_RemoveInvalidParentheses_Approach3.java)

#### 📝 Explanation

**Intuition**

We may solve this using $BFS$ by generating all possible strings from the original.

Since every removal costs $1$, this approach naturally finds a $valid$ string using the minimum number of removals.

However, we can avoid exploring all possible removals at each step.

---

**Let's take an example**

$$

\begin{aligned}

s=“()())()”

\end{aligned}

$$

Recall: A $VPS$ string must have a balance of $0$ at the end, while the balance must never become negative.

- $“(”$ gives $+1$
- $“)”$ gives $-1$

---

{:align=center}

As we scan the string, the balance becomes $-1$ at index $4$, so the string becomes $invalid$.

- At this invalid state, we know that one of the previous $“)”$ characters must be $removed$.

We can create different branches, where each branch removes a different $“)”$ from the grey region.

{:align=center}

Each branch represents a different valid choice for fixing this invalid state.

Following these branches gives the two possible results:

$$

\begin{aligned}

res=[“(())()”,~“()()()”]
\end{aligned}

$$

---

**Negative Balance**

Let's take another example:

>For simplicity, we can ignore $alphabetic$ characters, since they do not affect the balance.

$$
\begin{aligned}
s = “()()()))((”
\end{aligned}
$$

Here, when the balance becomes $negative$, we use $DFS$ to explore the possible removals of the extra $“)”$ characters.

{:align=center}

---

**Positive Balance**

However, some branches can still finish with a $positive$ balance because of the extra $“(”$ characters at the end.

{:align=center}

---

**From the forward perspective**

We can see that the extra $“(”$ characters at the end need to be removed for the balance to become $0$.

To handle this case, we apply the same process as before, but in $reverse$.

{:align=center}

---

Conceptually, we can $reverse$ the process:

* Instead of removing an extra $“)”$ when the balance becomes negative,
* We remove an extra $“(”$ when the balance remains positive.

We can then apply the same $DFS$ process in the $opposite$ direction, removing one of the extra $“(”$ characters until the balance becomes $0$.

---
**Algorithm**

We split the process into two passes.

**1. Forward Pass**

Start with a balance of $0$ and traverse from $left$ to $right$.

* If the balance becomes negative at index $i$, one of the $“)”$ characters before or at $i$ must be removed.
* Create a branch for each possible $“)”$ that can be removed.
* Skip consecutive identical $“)”$ choices, since removing any of them produces the same string.
* After removing one, continue the same process from the new string.

We only branch at the $first~invalid~state$, because everything before it is already valid.

When the whole string finishes without a negative balance, there are no extra $“)”$ characters left.

---

**2. Reverse Pass**

There may still be extra $“(”$ characters, leaving the final balance positive.

We now apply the same idea in reverse:

* Traverse from $right$ to $left$.
* If the balance becomes negative, one of the $“(”$ characters must be removed.
* Create a branch for each possible $“(”$ removal.
* Again, skip consecutive identical choices.

When this pass finishes without an $invalid$ state, the balance is exactly $0$.

- Thus, the current string is a $valid$ answer.

> Alternatively, we can $reverse$ the string and apply the same forward process.

---
Because we only remove a parenthesis when it is necessary to fix an $invalid$ state, and we explore all possible choices at that state,

Therefore, the final $result$ strings used the $minimum$ number of removals.

---

**Explicit Code**

**Time Complexity:** $$O(n \cdot 2^p)$$
**Space Complexity:** $$O(n \cdot 2^p)$$

_Explanation source: [original post](https://leetcode.com/problems/remove-invalid-parentheses/solutions/8559704/)_

```java
import java.util.*;

public class Solution0301_RemoveInvalidParentheses_Approach3 {
    public List<String> removeInvalidParentheses(String s) {
        List<String> res = new ArrayList<>();
        fwd(s, res, 0, 0);

        return res;
    }

    private void fwd(String s, List<String> res, int li, int lj) {
        int bal = 0;

        for (int i = li; i < s.length(); i++) {
            if (s.charAt(i) == '(') bal++;
            if (s.charAt(i) == ')') bal--;

            if (bal >= 0) continue;

            for (int j = lj; j <= i; j++)
                if (s.charAt(j) == ')' && (j == lj || s.charAt(j - 1) != ')'))
                    fwd(s.substring(0, j) + s.substring(j + 1), res, i, j);

            return;
        }

        bwd(s, res, s.length() - 1, s.length() - 1);
    }

    private void bwd(String s, List<String> res, int ri, int rj) {
        int bal = 0;

        for (int i = ri; i >= 0; i--) {
            if (s.charAt(i) == ')') bal++;
            if (s.charAt(i) == '(') bal--;

            if (bal >= 0) continue;

            for (int j = rj; j >= i; j--)
                if (s.charAt(j) == '(' && (j == rj || s.charAt(j + 1) != '('))
                    bwd(s.substring(0, j) + s.substring(j + 1), res, i - 1, j - 1);

            return;
        }

        res.add(s);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0301_RemoveInvalidParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0301_remove_invalid_parentheses/java/Solution0301_RemoveInvalidParentheses_Approach1Test.java)
- [`Solution0301_RemoveInvalidParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0301_remove_invalid_parentheses/java/Solution0301_RemoveInvalidParentheses_Approach2Test.java)
- [`Solution0301_RemoveInvalidParentheses_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0301_remove_invalid_parentheses/java/Solution0301_RemoveInvalidParentheses_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
