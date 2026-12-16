<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1927 — Sum Game

### *Bit Manipulation & Math · Math, String, Greedy, Game Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1927** | 🟡 Medium | Math, String, Greedy, Game Theory | [`Solution1927_SumGame_Approach1.java`](./Solution1927_SumGame_Approach1.java) · [`Solution1927_SumGame_Approach2.java`](./Solution1927_SumGame_Approach2.java) · [`Solution1927_SumGame_Approach3.java`](./Solution1927_SumGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob take turns playing a game, with **Alice****starting first**.

You are given a string `num` of **even length** consisting of digits and `'?'` characters. On each turn, a player will do the following if there is still at least one `'?'` in `num`:

  1. Choose an index `i` where `num[i] == '?'`.
  2. Replace `num[i]` with any digit between `'0'` and `'9'`.



The game ends when there are no more `'?'` characters in `num`.

For Bob to win, the sum of the digits in the first half of `num` must be **equal** to the sum of the digits in the second half. For Alice to win, the sums must **not be equal**.

  * For example, if the game ended with `num = "243801"`, then Bob wins because `2+4+3 = 8+0+1`. If the game ended with `num = "243803"`, then Alice wins because `2+4+3 != 8+0+3`.



Assuming Alice and Bob play **optimally** , return `true` _if Alice will win and_`false` _if Bob will win_.

**Example 1:**
    
    
    **Input:** num = "5023"
    **Output:** false
    **Explanation:** There are no moves to be made.
    The sum of the first half is equal to the sum of the second half: 5 + 0 = 2 + 3.
    

**Example 2:**
    
    
    **Input:** num = "25??"
    **Output:** true
    **Explanation:** Alice can replace one of the '?'s with '9' and it will be impossible for Bob to make the sums equal.
    

**Example 3:**
    
    
    **Input:** num = "?3295???"
    **Output:** false
    **Explanation:** It can be proven that Bob will always win. One possible outcome is:
    - Alice replaces the first '?' with '9'. num = "93295???".
    - Bob replaces one of the '?' in the right half with '9'. num = "932959??".
    - Alice replaces one of the '?' in the right half with '2'. num = "9329592?".
    - Bob replaces the last '?' in the right half with '7'. num = "93295927".
    Bob wins because 9 + 3 + 2 + 9 = 5 + 9 + 2 + 7.
    

**Constraints:**

  * `2 <= num.length <= 10^5`
  * `num.length` is **even**.
  * `num` consists of only digits and `'?'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1927_SumGame_Approach1.java`](./Solution1927_SumGame_Approach1.java)

```java
import java.util.*;

public class Solution1927_SumGame_Approach1 {

    public boolean sumGame(String num) {
        int n = num.length();
        int[] left = get(num.substring(0, n / 2));
        int[] right = get(num.substring(n / 2, n));

        int n0 = left[0],
            q0 = left[1];
        int n1 = right[0],
            q1 = right[1];

        return (q0 + q1) % 2 == 1 || n0 - n1 != ((q1 - q0) * 9) / 2;
    }

    private int[] get(String s) {
        int nn = 0,
            qq = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '?') {
                qq++;
            } else {
                nn += ch - '0';
            }
        }
        return new int[] { nn, qq };
    }
}
```

### 💡 Approach 2: 1927. Sum Game: Alice vs Bob Optimal Strategy Explained — [`Solution1927_SumGame_Approach2.java`](./Solution1927_SumGame_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Alice wants the two half sums to be different.

Bob wants to make them equal.

So instead of simulating the game, compare the final possible balance between the two halves.

Let:

Also count question marks:

Each ? can become any digit from 0 to 9.

A question mark on the left can increase diff.

A question mark on the right can decrease diff.

**The key trick:**

Bob can force equality only when the unknown digits can perfectly compensate the current diff.

**Observation**

Each player controls exactly half of the ? positions overall only if the number of ? is even.

If the total number of ? is odd, Alice gets one extra move.

That extra move is enough to break equality.

**So:**

Now assume total ? is even.

The net effect of unmatched question marks is:

Why 9?

Because in optimal play, one side can offset the other by at most 9 per extra question mark pair.

Bob wins only if:

Otherwise Alice wins.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Split the string into two halves.
2. Compute:
  - leftSum
  - rightSum
  - leftQ
  - rightQ
3. If total question marks is odd, return true.
4. Compute:

5. If diff == target, Bob can force a tie, so return false.
6. Otherwise, Alice wins, return true.

**Visual Representation**

Example:

Split into halves:

Known sums:

Question marks:

Total ? is even, so Bob may have a chance.

Compare:

They are not equal, so Alice wins.

**Flow Diagram**

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-game/solutions/8477288/)_

```java
import java.util.*;

public class Solution1927_SumGame_Approach2 {
  public boolean sumGame(String num) {
    final int n = num.length();
    double ans = 0.0;

    for (int i = 0; i < n / 2; ++i)
      ans += getExpectation(num.charAt(i));

    for (int i = n / 2; i < n; ++i)
      ans -= getExpectation(num.charAt(i));

    return ans != 0.0;
  }

  private double getExpectation(char c) {
    return c == '?' ? 4.5 : c - '0';
  }
}
```

### 💡 Approach 3: Clean O(n) Solution | C++ | Python | Java — [`Solution1927_SumGame_Approach3.java`](./Solution1927_SumGame_Approach3.java)

#### 📝 Explanation

**Intuition**

- Split the string into two halves and calculate the sum of known digits and the number of `?` on each side.
- The key is the difference between the number of `?` on the two sides.
- Every 2 extra `?` on one side can create a maximum sum difference of `9`.
- So, if `rightQ - leftQ` is the difference in the number of `?`, the extra `?` can create a difference of:
  `(rightQ - leftQ) / 2 * 9`

**Approach**

- Calculate `leftSum` and `rightSum` for the known digits.
- Count `leftQ` and `rightQ`.
- Bob wins only if he can use the `?` moves to exactly cancel the existing difference in sums.

  So Bob wins when:

  `leftSum - rightSum == (rightQ - leftQ) / 2 * 9`

- To avoid division by `2`, multiply both sides by `2`:

  `leftSum - rightSum) * 2 == (rightQ - leftQ) * 9`

- If this condition is true, Bob can force equal sums, so Alice loses.
- Otherwise, Alice wins.

- If the total number of `?` is odd, `rightQ - leftQ` is also odd.
- Then `(rightQ - leftQ) * 9` is odd, while `(leftSum - rightSum) * 2` is always even.
- Therefore, the equation can never be true, so Alice automatically wins.

**Complexity**

- Time complexity: `O(n)`
- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/sum-game/solutions/8477251/)_

```java
import java.util.*;

public class Solution1927_SumGame_Approach3 {
    public boolean sumGame(String num) {
        int n = num.length();

        int leftSum = 0, rightSum = 0;
        int leftQ = 0, rightQ = 0;

        for (int i = 0; i < n / 2; i++) {
            if (num.charAt(i) == '?')
                leftQ++;
            else
                leftSum += num.charAt(i) - '0';
        }

        for (int i = n / 2; i < n; i++) {
            if (num.charAt(i) == '?')
                rightQ++;
            else
                rightSum += num.charAt(i) - '0';
        }

        return (leftSum - rightSum) * 2 != (rightQ - leftQ) * 9;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1927_SumGame_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1927_sum_game/java/Solution1927_SumGame_Approach1Test.java)
- [`Solution1927_SumGame_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1927_sum_game/java/Solution1927_SumGame_Approach2Test.java)
- [`Solution1927_SumGame_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1927_sum_game/java/Solution1927_SumGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
