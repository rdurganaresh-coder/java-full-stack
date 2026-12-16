[← Back to Backtracking](../../README.md)

# 🧩 #301 — Remove Invalid Parentheses (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0301_RemoveInvalidParentheses_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0301_remove_invalid_parentheses/Solution0301_RemoveInvalidParentheses_Approach1_test.py) · [`Solution0301_RemoveInvalidParentheses_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0301_remove_invalid_parentheses/Solution0301_RemoveInvalidParentheses_Approach2_test.py) · [`Solution0301_RemoveInvalidParentheses_Approach3_test.py`](../../../../../../test/python/backtracking/lc_0301_remove_invalid_parentheses/Solution0301_RemoveInvalidParentheses_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0301_RemoveInvalidParentheses_Approach1.py`](./Solution0301_RemoveInvalidParentheses_Approach1.py)

```python
class Solution0301_RemoveInvalidParentheses_Approach1(object):

    def __init__(self):
        self.valid_expressions = None
        self.min_removed = None

    def reset(self):
        self.valid_expressions = set()
        self.min_removed = float("inf")

    """
        string: The original string we are recursing on.
        index: current index in the original string.
        left: number of left parentheses till now.
        right: number of right parentheses till now.
        ans: the resulting expression in this particular recursion.
        ignored: number of parentheses ignored in this particular recursion.
    """
    def remaining(self, string, index, left_count, right_count, expr, rem_count):
        # If we have reached the end of string.
        if index == len(string):

            # If the current expression is valid. The only scenario where it can be
            # invalid here is if left > right. The other way around we handled early on in the recursion.
            if left_count == right_count:

                if rem_count <= self.min_removed:
                    # This is the resulting expression.
                    # Strings are immutable in Python so we move around a list in the recursion
                    # and eventually join to get the final string.
                    possible_ans = "".join(expr)

                    # If the current count of brackets removed < current minimum, ignore
                    # previous answers and update the current minimum count.
                    if rem_count < self.min_removed:
                        self.valid_expressions = set()
                        self.min_removed = rem_count

                    self.valid_expressions.add(possible_ans)    
        else:        

            current_char = string[index]

            # If the current character is not a parenthesis, just recurse one step ahead.
            if current_char != '(' and  current_char != ')':
                expr.append(current_char)
                self.remaining(string, index + 1, left_count, right_count, expr, rem_count)
                expr.pop()
            else:
                # Else, one recursion is with ignoring the current character.
                # So, we increment the ignored counter and leave the left and right untouched.
                self.remaining(string, index + 1, left_count, right_count, expr, rem_count + 1)

                expr.append(current_char)

                # If the current parenthesis is an opening bracket, we consider it
                # and increment left and  move forward
                if string[index] == '(':
                    self.remaining(string, index + 1, left_count + 1, right_count, expr, rem_count)
                elif right_count < left_count:
                    # If the current parenthesis is a closing bracket, we consider it only if we
                    # have more number of opening brackets and increment right and move forward.
                    self.remaining(string, index + 1, left_count, right_count + 1, expr, rem_count)

                expr.pop()

    def removeInvalidParentheses(self, s):
        """
        :type s: str
        :rtype: List[str]
        """

        # Reset the class level variables that we use for every test case.
        self.reset()

        # Recursive call
        self.remaining(s, 0, 0, 0, [], 0)
        return list(self.valid_expressions)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0301_RemoveInvalidParentheses_Approach2.py`](./Solution0301_RemoveInvalidParentheses_Approach2.py)

```python
class Solution0301_RemoveInvalidParentheses_Approach2:
    def removeInvalidParentheses(self, s):
        """
        :type s: str
        :rtype: List[str]
        """

        left = 0
        right = 0

        # First, we find out the number of misplaced left and right parentheses.
        for char in s:

            # Simply record the left one.
            if char == '(':
                left += 1
            elif char == ')':
                # If we don't have a matching left, then this is a misplaced right, record it.
                right = right + 1 if left == 0 else right

                # Decrement count of left parentheses because we have found a right
                # which CAN be a matching one for a left.
                left = left - 1 if left > 0 else left

        result = {}
        def recurse(s, index, left_count, right_count, left_rem, right_rem, expr):
            # If we reached the end of the string, just check if the resulting expression is
            # valid or not and also if we have removed the total number of left and right
            # parentheses that we should have removed.
            if index == len(s):
                if left_rem == 0 and right_rem == 0:
                    ans = "".join(expr)
                    result[ans] = 1
            else:

                # The discard case. Note that here we have our pruning condition.
                # We don't recurse if the remaining count for that parenthesis is == 0.
                if (s[index] == '(' and left_rem > 0) or (s[index] == ')' and right_rem > 0):
                    recurse(s, index + 1,
                            left_count,
                            right_count,
                            left_rem - (s[index] == '('),
                            right_rem - (s[index] == ')'), expr)

                expr.append(s[index])    

                # Simply recurse one step further if the current character is not a parenthesis.
                if s[index] != '(' and s[index] != ')':
                    recurse(s, index + 1,
                            left_count,
                            right_count,
                            left_rem,
                            right_rem, expr)
                elif s[index] == '(':
                    # Consider an opening bracket.
                    recurse(s, index + 1,
                            left_count + 1,
                            right_count,
                            left_rem,
                            right_rem, expr)
                elif s[index] == ')' and left_count > right_count:
                    # Consider a closing bracket.
                    recurse(s, index + 1,
                            left_count,
                            right_count + 1,
                            left_rem,
                            right_rem, expr)

                # Pop for backtracking.
                expr.pop()                 

        # Now, the left and right variables tell us the number of misplaced left and
        # right parentheses and that greatly helps pruning the recursion.
        recurse(s, 0, 0, 0, left, right, [])     
        return list(result.keys())
```

### 🐍 Python 3: Minimum Removals | DFS Branching | Forward + Reverse Pass | Bracket Balance | Beats 100% — [`Solution0301_RemoveInvalidParentheses_Approach3.py`](./Solution0301_RemoveInvalidParentheses_Approach3.py)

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

```python
class Solution0301_RemoveInvalidParentheses_Approach3:  # Iterative

    def removeInvalidParentheses(self, s: str) -> List[str]:

        res = []

        stack = [(s, 0, 0, ("(", ")"))]


        while stack:

            cur, li, lj, par = stack.pop()

            n = len(cur)

            bal = 0

            match = False


            for i in range(li, n):

                bal += (cur[i] == par[0]) - (cur[i] == par[1])

                if bal >= 0:

                    continue


                for j in range(lj, i + 1):

                    if cur[j] == par[1] and (j == lj or cur[j - 1] != par[1]):

                        nxt = cur[:j] + cur[j + 1 :]

                        stack.append((nxt, i, j, par))


                match = True

                break


            if not match:

                rev = cur[::-1]


                if par[0] == "(":

                    stack.append((rev, 0, 0, (")", "(")))

                else:

                    res.append(rev)


        return res
```
