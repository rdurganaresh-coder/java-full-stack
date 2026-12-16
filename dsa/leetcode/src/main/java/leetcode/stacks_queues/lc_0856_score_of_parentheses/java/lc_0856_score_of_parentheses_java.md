<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #856 — Score of Parentheses

### *Stacks & Queues · String, Stack, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#856** | 🟡 Medium | String, Stack, Bracket Sequences | [`Solution0856_ScoreOfParentheses_Approach1.java`](./Solution0856_ScoreOfParentheses_Approach1.java) · [`Solution0856_ScoreOfParentheses_Approach2.java`](./Solution0856_ScoreOfParentheses_Approach2.java) · [`Solution0856_ScoreOfParentheses_Approach3.java`](./Solution0856_ScoreOfParentheses_Approach3.java) | [Open Problem](https://leetcode.com/problems/score-of-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a balanced parentheses string `s`, return _the**score** of the string_.

The **score** of a balanced parentheses string is based on the following rule:

  * `"()"` has score `1`.
  * `AB` has score `A + B`, where `A` and `B` are balanced parentheses strings.
  * `(A)` has score `2 * A`, where `A` is a balanced parentheses string.



**Example 1:**
    
    
    **Input:** s = "()"
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** s = "(())"
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** s = "()()"
    **Output:** 2
    

**Constraints:**

  * `2 <= s.length <= 50`
  * `s` consists of only `'('` and `')'`.
  * `s` is a balanced parentheses string.

---

## ☕ Java Solutions

### 💡 Approach 1: Divide and Conquer / Recursion ➠ Stack ➠ Counting Cores ➠ Super Easy — [`Solution0856_ScoreOfParentheses_Approach1.java`](./Solution0856_ScoreOfParentheses_Approach1.java)

#### 📝 Explanation

**Approach 1: Divide and Conquer / Recursion**

**Intuition**

The problem states three main rules for calculating the score of a balanced parentheses string:
1. `()` has a score of `1`.
2. `AB` has a score of `A + B`, where `A` and `B` are balanced parentheses strings.
3. `(A)` has a score of `2 * A`, where `A` is a balanced parentheses string.

---
**Let's take one example, in order to solve this problem**

Input : `"( ( ) ( ( ) ) )"`
Output : `6`

<div align=center>

</div>

---
These rules naturally lend themselves to a **divide and conquer** strategy.

Any balanced parentheses string can be broken down into one or more **primitive** balanced substrings (a primitive string is one that cannot be split into two smaller balanced strings).

For example, `()(())` can be split into two primitives: `()` and `(())`.

By keeping track of a balance counter (adding `1` for `(` and subtracting `1` for `)`), we know we've found a primitive substring the moment the balance reaches `0`.

We can then compute the score of this primitive substring:
* If the primitive is exactly `()`, its score is `1`.
* If it is longer, it must be of the form `(A)`. Its score is `2 * score(A)`.

---

We recursively calculate the scores of all primitive substrings and sum them up.

**Algorithm**

1. Define a helper function `F(i, j)` that calculates the score of the balanced substring `S[i:j]`.
2. Initialize `ans = 0` (to accumulate the score) and `bal = 0` (to track the balance).
3. Iterate a pointer `k` from `i` to `j - 1`:
   - Update `bal` by adding `1` if the current character is `(`, or `-1` if it is `)`.
   - When `bal == 0`, we have isolated a primitive balanced substring starting at `i` and ending at `k`.
   - Check the length of this primitive substring (`k - i`):
     - If the length is `1` (meaning it represents `()`), add `1` to `ans`.
     - Otherwise, the string represents `(A)`. Recursively call `F(i + 1, k)` to get the score of `A`, multiply it by `2`, and add it to `ans`.
   - Update the start pointer `i = k + 1` to find the next primitive substring.
4. Return `ans`.

**Complexity Analysis**

* **Time Complexity:** $\mathcal{O}(N^2)$ in the worst case, where $N$ is the length of the string `S`. The worst case occurs when the string is heavily nested, such as `(((((...)))))`. In this case, each recursive call only strips the outermost layer, and we still iterate through the remaining $N-2$ characters, leading to a sum of series $N + (N-2) + (N-4) + ... = \mathcal{O}(N^2)$.
* **Space Complexity:** $\mathcal{O}(N)$. The recursion stack depth corresponds to the maximum nesting depth of the parentheses, which can reach $\frac{N}{2}$ in the worst-case scenario.

---

**Approach 2: Stack**

**Intuition**

Every pair of parentheses establishes a new "layer" or "frame" of computation. This nested structure perfectly mirrors how mathematical expressions work, making a **Stack** an ideal data structure for this problem.

We can use a stack to maintain the score of each active layer. The bottom of the stack will hold our total score.
* When we encounter an open parenthesis `(`, it means we are entering a new inner layer. We push a `0` onto the stack to represent the initial score of this new layer.
* When we encounter a closed parenthesis `)`, it means we are exiting the current inner layer. We evaluate the score of this newly closed layer and add it to the layer immediately outside of it.

If the inner layer had a score of `0` (meaning it was empty, forming `()`), its evaluated score becomes `1`.

If it had a score `v > 0` (meaning it contained nested elements, forming `(A)`), its evaluated score becomes `2 * v`.

We then add this evaluated score to the outer layer's ongoing sum.

**Algorithm**

1. Initialize a `stack` and push `0` onto it. This first `0` represents the global score of the outermost frame.
2. Iterate through each character in the string `S`:
   - If the character is `(`, push a `0` onto the stack to initialize a new nested frame.
   - If the character is `)`:
     - Pop the top element `v`. This represents the accumulated score of the inner frame that is just closing.
     - Pop the next element `w`. This represents the accumulated score of the outer frame so far.
     - Compute the score of the closed section: if `v == 0`, it's `1`; otherwise, it's `2 * v`. This can be neatly written as `max(2 * v, 1)`.
     - Add this computed score to `w` and push the sum back onto the stack.
3. After the loop, the stack will contain exactly one element. Pop and return it as the final total score.

**Complexity Analysis**

* **Time Complexity:** $\mathcal{O}(N)$, where $N$ is the length of the string. We iterate through the string exactly once, and each stack operation (`push`, `pop`) takes $\mathcal{O}(1)$ time.
* **Space Complexity:** $\mathcal{O}(N)$. In the worst-case scenario where the string contains fully nested parentheses like `(((((...)))))`, the stack's size will grow proportionally to $\frac{N}{2}$, which is bounded by $\mathcal{O}(N)$.

---

**Approach 3: Count Cores**

**Intuition**

If we look closely at how the score is calculated, we can see that the final sum is entirely driven by the innermost `()` pairs, which we can call "cores".

Think of the rules as mathematical distribution. When a string like `A + B` is wrapped in parentheses to become `(A + B)`, its score doubles:

<div align=center>

`2 * (A + B) = 2 * A + 2 * B`.

</div>

Because this doubling distributes across addition, we can evaluate each core `()` independently based on how deeply it is nested!

A core `()` wrapped in $n$ layers of outer parentheses contributes exactly $2^n$ to the final score.

For example, in `(()(()))`:

{:align=center}

* The first `()` is nested inside 1 layer of parentheses:
  - `( _ (...) )`.
  - It contributes $2^1 = 2$.
* The second `()` is nested inside 2 layers of parentheses:
  - `( (...) ( _ ) )`.
  - It contributes $2^2 = 4$.
* Total score = $2 + 4 = 6$.

We can simply keep track of the current nesting depth (balance). Every time we encounter a core `()`, we add $2^{\text{depth}}$ to our answer.

**Algorithm**

1. Initialize `ans = 0` to store the total score, and `bal = 0` to track the current nesting depth.
2. Iterate through the string `S` with an index `i`:
   - If the current character `S[i]` is `(`, it means we are entering a new layer. Increment the depth: `bal++`.
   - If the current character `S[i]` is `)`, it means we are exiting a layer. Decrement the depth: `bal--`.
   - Check if this `)` immediately followed a `(` (i.e., `S[i-1] == '('`). If it did, we have found a core `()`. Add its contribution to `ans`.
   - The contribution is $2^{\text{bal}}$, which can be efficiently calculated using the bitwise left-shift operator: `1 << bal`.
3. Return `ans`.

**Complexity Analysis**

* **Time Complexity:** $\mathcal{O}(N)$, where $N$ is the length of the string `S`. We iterate through the string exactly once, performing $\mathcal{O}(1)$ operations at each step.
* **Space Complexity:** $\mathcal{O}(1)$. We only use two integer variables (`ans` and `bal`) to track the state, requiring constant extra space regardless of the input size. This makes it the most memory-efficient approach.

---

My english is not that great, some explantions are provided by Ask Leet.

IMAGE CREDITS to old post by user: @hi-malik

_Explanation source: [original post](https://leetcode.com/problems/score-of-parentheses/solutions/8556204/)_

```java
import java.util.*;

public class Solution0856_ScoreOfParentheses_Approach1 {
    public int scoreOfParentheses(String S) {
        return F(S, 0, S.length());
    }

    private int F(String S, int i, int j) {
        int ans = 0, bal = 0;

        // Split string into primitives
        for (int k = i; k < j; ++k) {
            bal += S.charAt(k) == '(' ? 1 : -1;
            if (bal == 0) {
                if (k - i == 1) {
                    ans++;
                } else {
                    ans += 2 * F(S, i + 1, k);
                }
                // Move start pointer for the next primitive
                i = k + 1; 
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0856_ScoreOfParentheses_Approach2.java`](./Solution0856_ScoreOfParentheses_Approach2.java)

#### 📝 Explanation

---

**Approach**

1. Start with `score = 0` and `depth = 0`.
2. Go through the string from left to right.
   - `(` → increase `depth`.
   - `)` → decrease `depth`.
3. After seeing `)`, check whether the previous character was `(`.
   - If yes, we found `()`.
   - Add `2^depth` to `score`.
4. Return `score`.

Here, `1 << depth` is simply another way to calculate `2^depth`.

---

_Explanation source: [original post](https://leetcode.com/problems/score-of-parentheses/solutions/8556245/)_

```java
import java.util.*;

public class Solution0856_ScoreOfParentheses_Approach2 {
    public int scoreOfParentheses(String s) {
        int score = 0, depth = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == '(') {
                ++depth;
            } else {
                --depth;
                if (s.charAt(i - 1) == '(') {
                    score += 1 << depth;
                }
            }
        }
        return score;
    }
}
```

### 💡 Approach 3: ⚡ 0ms | 100% Beats 🚀 — Score of Parentheses | Stack Magic for Nested Scores 🧠🔥 — [`Solution0856_ScoreOfParentheses_Approach3.java`](./Solution0856_ScoreOfParentheses_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

Use a **stack** to store the score of each nested level.

- When we see `(`, start a new score with `0`.
- When we see `()`, its score is `1`.
- When we see `)`, calculate the current score and add it to the parent.

**🚀 Approach**

Example:

**⏱️ Complexity**

- **Time:** `O(n)`
- **Space:** `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/score-of-parentheses/solutions/8556208/)_

```java
import java.util.*;

public class Solution0856_ScoreOfParentheses_Approach3 {
    public int scoreOfParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        st.push(0);

        for (char c : s.toCharArray()) {
            if (c == '(') {
                st.push(0);
            } else {
                int current = st.pop();
                st.push(st.pop() + Math.max(1, 2 * current));
            }
        }

        return st.peek();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0856_ScoreOfParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0856_score_of_parentheses/java/Solution0856_ScoreOfParentheses_Approach1Test.java)
- [`Solution0856_ScoreOfParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0856_score_of_parentheses/java/Solution0856_ScoreOfParentheses_Approach2Test.java)
- [`Solution0856_ScoreOfParentheses_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0856_score_of_parentheses/java/Solution0856_ScoreOfParentheses_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
