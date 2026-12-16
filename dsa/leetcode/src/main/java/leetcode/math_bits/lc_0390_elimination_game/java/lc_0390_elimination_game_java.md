<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #390 — Elimination Game

### *Bit Manipulation & Math · Math, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#390** | 🟡 Medium | Math, Recursion | [`Solution0390_EliminationGame_Approach1.java`](./Solution0390_EliminationGame_Approach1.java) · [`Solution0390_EliminationGame_Approach2.java`](./Solution0390_EliminationGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/elimination-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a list `arr` of all integers in the range `[1, n]` sorted in a strictly increasing order. Apply the following algorithm on `arr`:

  * Starting from left to right, remove the first number and every other number afterward until you reach the end of the list.
  * Repeat the previous step again, but this time from right to left, remove the rightmost number and every other number from the remaining numbers.
  * Keep repeating the steps again, alternating left to right and right to left, until a single number remains.



Given the integer `n`, return _the last number that remains in_ `arr`.

**Example 1:**
    
    
    **Input:** n = 9
    **Output:** 6
    **Explanation:**
    arr = [_1_ , 2, _3_ , 4, _5_ , 6, _7_ , 8, _9_]
    arr = [2, _4_ , 6, _8_]
    arr = [_2_ , 6]
    arr = [6]
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 1ms/100% Java O(log n) time, O(1) space, fast, short, well explained with optimizations — [`Solution0390_EliminationGame_Approach1.java`](./Solution0390_EliminationGame_Approach1.java)

#### 📝 Explanation

**Observations**: We start with two key observations:
* The gap between elements grows as successive powers of two with each pass.
* The first element is eliminated when the pass direction is left to right, **or** when the pass direction is right-to-left and there are an odd number of elements.

**Intuition**: We can track which pass we are on and how many elements there are, as well as the first element and the gap between elements, meaning we can do this in constant space.  We can repeat dividing the count by 2 (rounding down) each pass, meaning we can have an O(log n) time solution.  Here are the key things to track each pass so we can determine the answer:
* which pass are we on?
* how many elements are there?
* what is the gap between elements?
* what is the leftmost element?

Then, we can iterate until our count is 1 and return the leftmost remaining element which we have been tracking.

**Optimizations**:  When we need to divide a value `x` by 2 rounding down, we use `x >>= 1`.  When we need to multiply a value `x` by 2 (e.g. for gaps), we use `x <<= 1`.  We determine odd parity of a value `x` using `(x & 1) == 1` and we only change the first (leftmost) element if we know it will be modified (we avoid assignment of `first = first + 0`).  Avoiding assignments can be significantly faster than say determining the value to add (which could be 0) and saying `first += <expression equal to zero>`.

**Java Code**: O(1) space, O(log n) time, ~3-5ms as of May, 2022 (see updates below for ~1ms and faster than 100%):

**Note**: I thought about changing the if statement to be `if (((passes | count) & 1) == 1)` to see if it was faster, but I thought it would hurt readability too much.  But perhaps using bitwise operations instead of remainder `%`, multipication `*` and division `/` is even going too far in sacrificing readability for speed?  Would you write production code this way or stick with things like `(count % 2) == 1` or `count /= 2` or `gap *= 2`?  I'd love to hear some comments/opinions on that.

Anyway, thanks for reading and happy coding!

----

**Update**: here is the java code with comments removed and made more compact, in case you prefer to see the code without comments and each declaration on its own line:

**Update 2**: here is the compact java code with the modified if statement mentioned in the **Note** above:

(And upon some brief testing, it seems to have approximately the same range of runtimes as the original code as of October, 2022.  If there is an advantage, it is small enough to be difficult to measure.)

**Update 3**: we do not need to use addition to increment the `passes` variable. We can rename it to `passParity` instead and `xor` it each loop with `1` to toggle the parity from `0` to `1` or vice versa. This reduces the runtime to ~1ms as of October, 2023, which is faster than 100%:

_Explanation source: [original post](https://leetcode.com/problems/elimination-game/solutions/2096264/)_

```java
import java.util.*;

public class Solution0390_EliminationGame_Approach1 {

    public int lastRemaining(int n) {
        int passes = 0; // the number of passes begun/completed
        int count = n;  // the count of retained values
        int gap = 1;    // the difference between successive retained values
        int first = 1;  // the first retained value
        while (count > 1) {
            passes++; // increment -> the pass we are beginning
            // If we are beginning an odd pass, or an even pass with an odd count,
            // then the current first element will be eliminated leaving first + gap
            // as the first element.  Otherwise the first element will remain the same.
            if ((passes & 1) == 1 || (count & 1) == 1) {
                first += gap;
            }
            count >>= 1; // divides by 2, rounding down
            gap <<= 1;   // multiplies by 2
        }
        return first;
    }

}
```

### 💡 Approach 2: 😼 O(log n) 2 Approaches: Two Pointers vs. Recursion  — [`Solution0390_EliminationGame_Approach2.java`](./Solution0390_EliminationGame_Approach2.java)

#### 📝 Explanation

**Contents**

- [Problem Rehearsal](#problem-rehearsal)
- [Observations](#observations)
- [#1 Boundary Tracking](#1-boundary-tracking)
    - [Idea 1](#idea-1)
    - [Idea 2](#idea-2)
- [#2 Recursion via Divide and Conquer](#2-recursion-via-divide-and-conquer)
    - [Idea 3](#idea-3)

**Problem Rehearsal**

We start with the array $1, 2, \dots, n$. We repeatedly remove every other number, but the direction we start from flips every round: first pass left to right, second pass right to left, third pass left to right again, and so on, until only one number survives.

Walking through it by hand:

- `[1..20]`, remove from the left: drop every odd number, keep `[2, 4, 6, 8, 10, 12, 14, 16, 18, 20]`
- remove from the right: drop `20, 16, 12, 8, 4`, keep `[2, 6, 10, 14, 18]`
- remove from the left: drop `2, 10, 18`, keep `[6, 14]`
- remove from the right: drop `14`, keep `[6]`

The final answer for $n = 20$ is `6`.

**Observations**

Simulating the array directly works for small examples, but with $n$ up to $10^9$ we cannot afford to rebuild an array every pass. Two things about the process above are worth noticing:

- The amount of remaining numbers roughly halves every pass: `nums -> ` $\lfloor nums / 2 \rfloor$.
- The gap between two consecutive survivors doubles every pass. Originally every number differs from its neighbor by `1`. After the very first pass we only kept every second number, so neighbors are now `2` apart. After the next pass they are `4` apart, then `8`, then `16`, and so on.

Because the survivors always form an evenly spaced sequence, we never need the array itself. Knowing just the smallest surviving number (`left`), the largest surviving number (`right`), and the current gap (`step`) is enough to describe the whole array: `left, left + step, left + 2*step, ..., right`.

**1 Boundary Tracking**

We keep exactly three numbers, `left`, `right`, `step`, plus a flag for which direction we are currently eliminating from. Every iteration of the loop simulates one full pass, without touching an actual array.

**Idea 1**

If the survivors are `left, left + step, ..., right`, the amount of survivors before this pass is

$$left + (x \cdot step) = right$$
$$right-left = x \cdot step$$
$$x = \frac{right-left}{step}+1$$

This is our formula for the length of `arr` for any given boundary + and step.

For example, tracing $n = 20$:

| Pass | Direction | left | right | step | nums before this pass |
|---|---|---|---|---|---|
| start | - | 1 | 20 | 1 | - |
| 1 | Left to Right | 2 | 20 | 2 | 20 |
| 2 | Right to Left | 2 | 18 | 4 | 10 |
| 3 | Left to Right | 6 | 14 | 8 | 5 |
| 4 | Right to Left | 6 | 6 | 16 | 2 |

The loop stops once `left == right`, giving `6`, just as the example above.

**Idea 2**

Whichever side we eliminate from, the first survivor on that side is always dropped, so the boundary on that side unconditionally shifts inward by one `step`.

Whether the *other* boundary also moves depends only on the parity of `nums`. Numbering the current survivors `1` through `nums`, the pass removes every odd-numbered one (`1st, 3rd, 5th, ...`). The far boundary sits at position `nums`. It only gets removed if `nums` is odd; if `nums` is even, it is safely kept.

So for a left to right pass: `left += step` always, and `right -= step` only if `nums` is odd. A right to left pass is the mirror image: `right -= step` always, and `left += step` only if `nums` is odd.

Putting both ideas together:

- **Time Complexity:** $O(\log n)$, since `step` doubles every iteration
- **Space Complexity:** $O(1)$

**2 Recursion via Divide and Conquer**

The same shrinking behavior can be expressed as a self-recursive formula instead of an explicit loop.

**Idea 3**

After one left to right pass over $1, \dots, n$, the survivors are exactly $2, 4, \dots, 2\lfloor n/2 \rfloor$, which is just twice the values of a fresh list $1, \dots, \lfloor n/2 \rfloor$. The catch is that the elimination direction on this smaller list is now right to left, since the outer algorithm just finished a left to right pass.

Define $L(m)$ as the answer when eliminating $1, \dots, m$ starting from the left, which is exactly `lastRemaining(m)`, and $R(m)$ as the answer when eliminating the same list starting from the right instead. The list $1, \dots, m$ is symmetric under the mapping $i \mapsto m + 1 - i$, so eliminating from the right is the same as eliminating the mirrored list from the left:

$$R(m) = m + 1 - L(m)$$

Since the sub-problem of size $\lfloor n/2 \rfloor$ is eliminated from the right, its result is $R(\lfloor n/2 \rfloor)$, and scaling back to the original labels by a factor of `2` gives:

$$L(n) = 2 \cdot R\left(\lfloor n/2 \rfloor\right) = 2\left(\lfloor n/2 \rfloor + 1 - L\left(\lfloor n/2 \rfloor\right)\right)$$

with base case $L(1) = 1$. This is a direct self-recursion:

- **Time Complexity:** $O(\log n)$
- **Space Complexity:** $O(\log n)$ for the recursion stack

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/elimination-game/solutions/8508305/)_

```java
import java.util.*;

public class Solution0390_EliminationGame_Approach2 {
    public int lastRemaining(int n) {
        int left = 1;
        int right = n;
        int step = 1;
        boolean fromLeft = true;

        while (left < right) {
            int nums = (right - left) / step + 1;
            if (fromLeft) {
                left += step;
                if (nums % 2 == 1) right -= step;
            } else {
                right -= step;
                if (nums % 2 == 1) left += step;
            }
            fromLeft = !fromLeft;
            step *= 2;
        }
        return left;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0390_EliminationGame_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0390_elimination_game/java/Solution0390_EliminationGame_Approach1Test.java)
- [`Solution0390_EliminationGame_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0390_elimination_game/java/Solution0390_EliminationGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
