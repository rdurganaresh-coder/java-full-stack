<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3227 — Vowels Game in a String

### *Bit Manipulation & Math · Math, String, Brainteaser, Game Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3227** | 🟡 Medium | Math, String, Brainteaser, Game Theory | [`Solution3227_VowelsGameInAString_Approach1.java`](./Solution3227_VowelsGameInAString_Approach1.java) · [`Solution3227_VowelsGameInAString_Approach2.java`](./Solution3227_VowelsGameInAString_Approach2.java) · [`Solution3227_VowelsGameInAString_Approach3.java`](./Solution3227_VowelsGameInAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/vowels-game-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob are playing a game on a string.

You are given a string `s`, Alice and Bob will take turns playing the following game where Alice starts **first** :

  * On Alice's turn, she has to remove any **non-empty** substring from `s` that contains an **odd** number of vowels.
  * On Bob's turn, he has to remove any **non-empty** substring from `s` that contains an **even** number of vowels.



The first player who cannot make a move on their turn loses the game. We assume that both Alice and Bob play **optimally**.

Return `true` if Alice wins the game, and `false` otherwise.

The English vowels are: `a`, `e`, `i`, `o`, and `u`.

**Example 1:**

**Input:** s = "leetcoder"

**Output:** true

**Explanation:**  
Alice can win the game as follows:

  * Alice plays first, she can delete the underlined substring in `s = "_**leetco**_ der"` which contains 3 vowels. The resulting string is `s = "der"`.
  * Bob plays second, he can delete the underlined substring in `s = "_**d**_ er"` which contains 0 vowels. The resulting string is `s = "er"`.
  * Alice plays third, she can delete the whole string `s = "**_er_** "` which contains 1 vowel.
  * Bob plays fourth, since the string is empty, there is no valid play for Bob. So Alice wins the game.



**Example 2:**

**Input:** s = "bbcd"

**Output:** false

**Explanation:**  
There is no valid play for Alice in her first turn, so Alice loses the game.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3227_VowelsGameInAString_Approach1.java`](./Solution3227_VowelsGameInAString_Approach1.java)

```java
import java.util.*;

public class Solution3227_VowelsGameInAString_Approach1 {

    public boolean doesAliceWin(String s) {
        return s
            .chars()
            .anyMatch(c -> {
                return "aeiou".indexOf(c) != -1;
            });
    }
}
```

### 💡 Approach 2: Vowels Game in a String | with Proof | Beats 100%   — [`Solution3227_VowelsGameInAString_Approach2.java`](./Solution3227_VowelsGameInAString_Approach2.java)

#### 📝 Explanation

---

<details>
<summary>Bitmask explained:</summary>

To check if `s[i]` is a vowel (assuming $s$ consist of lowercase letters):

Essentially, the expression evaluates to $1$ if the character at $\text{s[i]}$ is a vowel, otherwise $0$:
- $$\underline{\text{0x104111}}$$ = bitmask for vowels = $\text{0b00000000000100000100000100010001}$
- $$\underline{(\text{s[i]} - 97)} = $$ remaps characters 'a - z' to indices  $0,1,2,\ldots,25$.
- $$\underline{\gg}~=$$ right shift the bitmask by the character’s index.
- $$\underline{\&~1} = $$ extracts the least significant bit (LSB) to test membership.
---

<details>
<summary>
Examples:
</summary>

Ex: `s[i] = 'o'`

$$
\begin{array}{r}
000000000001000001 \\
\&000000000000000001 \\
\hline
000000000000000001
\end{array}
$$

$result = 1$

Thus: 'o' is a $vowel$.

---

Ex: `s[i] = 'g'`

$$
\begin{array}{r}
00000000000100000100000100 \\
\& 00000000000000000000000001 \\
\hline
00000000000000000000000000
\end{array}
$$

$result = 0$

Thus: 'g' is not a $vowel$.

</details>

</details>

---

**Intuition and proof**

So why does the existence of a vowel guarantee that Alice wins?

**For example:**

$$
\begin{aligned}
\large s =``b\color{orange}aa\color{x}bbbb\color{orange}a\color{x}"
\end{aligned}
$$
Alice can greedily take the entire string because it has $3$ vowels (odd).

$$
\begin{aligned}
\large s =``\underline{b\color{orange}aa\color{x}bbbb\color{orange}a\color{x}}"
\end{aligned}
$$

Thus, Alice WINS  in the first turn.

---
Another case:

Initially:

$$
\begin{aligned}
\large s =``b\color{orange}a\color{x}bbb\color{orange}a\color{x}bb"
\end{aligned}
$$

Alice can remove any substring with an odd number of vowels.
$$
\begin{aligned}
\large s=``b\color{orange}a\color{x}\underline{bbb\color{orange}a\color{x}bb\color{orange}}"  \text{ or }
``\underline{b\color{orange}a\color{x}bbb\color{orange}}\color{orange}a\color{x}bb"\end{aligned}
$$

Current state:

$$
\begin{aligned}
\large s =``b\color{orange}a\color{x}" \text{~or~}``\color{orange}a\color{x}bb"
\end{aligned}
$$
It seems Bob cannot make a move...
But not yet, he is allowed to remove substrings with an even $(0)$ number of vowels.

$$
\begin{aligned}
\large s =``\underline{b}\color{orange}a\color{x}" \text{ or }``\color{orange}a\color{x}\underline{bb}"
\end{aligned}
$$
Current state:

$$
\begin{aligned}
\large s =``\color{orange}a\color{x}"
\end{aligned}
$$

Now the remaining string is a single vowel, which is odd. Alice can freely take it.

ALICE WINS.

---

Since Alice is always the first one to make a move:
  * She can make sure Bob will NOT get EVEN number of vowels, by greedily taking odd number of vowels until $0$ or $1$ vowel remains.
  *    Effectively, Bob cannot take control of the board, and he can never remove the *last* vowel.
  * So no matter what Bob does, if a vowel exists, Alice will always have a valid  move.

---

Conclusion:

If there are no vowels, Alice cannot start and loses immediately.
  If there is at least one vowel, Alice can always win by eventually taking all vowels each turn.

---
* Time Complexity: $O(n)$
* Space Complexity: $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/vowels-game-in-a-string/solutions/7180481/)_

```java
import java.util.*;

public class Solution3227_VowelsGameInAString_Approach2 {
public:
    bool doesAliceWin(string s) {
        for (int i = 0; i < s.size(); i++)
            if ((0x104111 >> (s[i] - 97)) & 1)
                return 1;                                
        return 0;
    }
};
```

### 💡 Approach 3: Overthinking Not Required: Just Find a Vowel! 😉 — [`Solution3227_VowelsGameInAString_Approach3.java`](./Solution3227_VowelsGameInAString_Approach3.java)

#### 📝 Explanation

**Solution Explanation**

This is a **game theory question in disguise**. At first glance, it looks like we might need recursion, minimax, or dynamic programming to simulate all possible moves by Alice and Bob. However, the actual requirement is only to check **if Alice can win**.

The key detail here is in the phrasing: *can win*. This is not asking whether Alice will always win, nor asking us to count how many ways Alice or Bob could win. It only asks us to check if there exists a way for Alice to win.

---

**Core Insight**

* Alice loses immediately if there are no vowels, because she has no valid first move.
* If there is **at least one vowel**, Alice always has a way to win. Why?

  * On her first move, she can always choose a substring with an odd number of vowels.
  * Even if the total vowel count is even, Alice can remove a smaller odd-length vowel-containing substring. After that, Bob may or may not be able to make a move, but eventually Alice will again have the chance to remove vowels.
  * Since the problem only asks if Alice *can* win (not whether she always does), the presence of at least one vowel guarantees that there is a scenario where Alice wins.

So the problem reduces to: **Does the string contain at least one vowel?** If yes, return `true`. Otherwise, return `false`.

---

**Complexity Analysis**

* **Time Complexity:** `O(n)` in the worst case (when there are no vowels). But in practice, as soon as a vowel is found, we return immediately.
* **Space Complexity:** `O(1)` because we are not storing anything extra.

---

**Conclusion**

This is a perfect example of a problem that looks like heavy game theory but simplifies to a **single scan**. Alice *can* win as long as there is at least one vowel in the string.

_Explanation source: [original post](https://leetcode.com/problems/vowels-game-in-a-string/solutions/7180539/)_

```java
import java.util.*;

public class Solution3227_VowelsGameInAString_Approach3 {
    public boolean doesAliceWin(String s) {
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
                return true;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3227_VowelsGameInAString_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3227_vowels_game_in_a_string/java/Solution3227_VowelsGameInAString_Approach1Test.java)
- [`Solution3227_VowelsGameInAString_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3227_vowels_game_in_a_string/java/Solution3227_VowelsGameInAString_Approach2Test.java)
- [`Solution3227_VowelsGameInAString_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3227_vowels_game_in_a_string/java/Solution3227_VowelsGameInAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
