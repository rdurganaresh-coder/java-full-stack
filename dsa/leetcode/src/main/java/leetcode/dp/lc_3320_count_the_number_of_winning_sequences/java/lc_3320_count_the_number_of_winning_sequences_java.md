<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3320 — Count The Number of Winning Sequences

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3320** | 🔴 Hard | String, Dynamic Programming | [`Solution3320_CountTheNumberOfWinningSequences.java`](./Solution3320_CountTheNumberOfWinningSequences.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-winning-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob are playing a fantasy battle game consisting of `n` rounds where they summon one of three magical creatures each round: a Fire Dragon, a Water Serpent, or an Earth Golem. In each round, players **simultaneously** summon their creature and are awarded points as follows:

  * If one player summons a Fire Dragon and the other summons an Earth Golem, the player who summoned the **Fire Dragon** is awarded a point.
  * If one player summons a Water Serpent and the other summons a Fire Dragon, the player who summoned the **Water Serpent** is awarded a point.
  * If one player summons an Earth Golem and the other summons a Water Serpent, the player who summoned the **Earth Golem** is awarded a point.
  * If both players summon the same creature, no player is awarded a point.



You are given a string `s` consisting of `n` characters `'F'`, `'W'`, and `'E'`, representing the sequence of creatures Alice will summon in each round:

  * If `s[i] == 'F'`, Alice summons a Fire Dragon.
  * If `s[i] == 'W'`, Alice summons a Water Serpent.
  * If `s[i] == 'E'`, Alice summons an Earth Golem.



Bob’s sequence of moves is unknown, but it is guaranteed that Bob will never summon the same creature in two consecutive rounds. Bob _beats_ Alice if the total number of points awarded to Bob after `n` rounds is **strictly greater** than the points awarded to Alice.

Return the number of distinct sequences Bob can use to beat Alice.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** s = "FFF"

**Output:** 3

**Explanation:**

Bob can beat Alice by making one of the following sequences of moves: `"WFW"`, `"FWF"`, or `"WEW"`. Note that other winning sequences like `"WWE"` or `"EWW"` are invalid since Bob cannot make the same move twice in a row.

**Example 2:**

**Input:** s = "FWEFW"

**Output:** 18

**Explanation:**

Bob can beat Alice by making one of the following sequences of moves: `"FWFWF"`, `"FWFWE"`, `"FWEFE"`, `"FWEWE"`, `"FEFWF"`, `"FEFWE"`, `"FEFEW"`, `"FEWFE"`, `"WFEFE"`, `"WFEWE"`, `"WEFWF"`, `"WEFWE"`, `"WEFEF"`, `"WEFEW"`, `"WEWFW"`, `"WEWFE"`, `"EWFWE"`, or `"EWEWE"`.

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is one of `'F'`, `'W'`, or `'E'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3320_CountTheNumberOfWinningSequences.java`](./Solution3320_CountTheNumberOfWinningSequences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

1. Take Nottake standard technique
**Modulus mod**

The solution involves modulo arithmetic to avoid overflow. mod = 1e9 + 7 is a common prime number used for modular operations.

**Main Function**

1. The main function is countWinningSequences().
2. It starts by converting the input string s so that:
\'F\' \u2192 \'A\'
\'E\' \u2192 \'B\'
\'W\' \u2192 \'C\'
3. These new values (\'A\', \'B\', \'C\') are then mapped to numerical values (0, 1, 2), corresponding to \'A\' being "0", \'B\' being "1", and \'C\' being "2".
**Dynamic Programming Table dp**

1. A 3D DP table is initialized with size n + 500 (to allow extra space), where n is the length of the string s.
**The dimensions are**

1. The first index ind tracks the current position in the string.
The second index last + 1 tracks the last chosen option (\'A\', \'B\', \'C\') converted to indices 0, 1, 2.
2. The third index score + 1000 tracks the current score but shifted by 1000 to handle negative scores.
**Recursive Function**

1. The function total_count() is a recursive DP function, where:

ind is the current index in the string s.
last is the last chosen event (\'A\', \'B\', or \'C\'). It helps avoid selecting the same event consecutively.
score keeps track of the score at that point.
**Base Case**

1. If we reach the end of the string (ind >= s.length()), return 1 if the score is positive (score > 0), otherwise return 0.
**Memoization**

1. If the value at dp[ind][last + 1][score + 1000] is already calculated (i.e., not -1), return that cached value.
**Recursive Transitions**

1. For each character in the string (converted to 0, 1, or 2 for \'A\', \'B\', \'C\'), the algorithm tries multiple transitions based on the current event and the last chosen event:

2. If the current event is \'A\' (i.e., val == 0), it attempts  transitions:
3. If the last event wasn\u2019t \'A\', it moves to the next index with \'A\' and keeps the score unchanged.
4. If the last event wasn\u2019t \'B\', it moves to the next index with \'B\' and decreases the score by 1.
5. If the last event wasn\u2019t \'C\', it moves to the next index with \'C\' and increases the score by 1.
6. Similar logic applies for \'B\' (val == 1) and \'C\' (val == 2), but with different score adjustments.
7. All valid transitions are recursively evaluated, and the results are memoized in the dp table.

**Return Result**

1. After evaluating all valid paths, the result is the total number of ways the string can be traversed such that the score is positive at the end.

**Example**

string s = "FEW";

1. The string is first converted into:

\'F\' \u2192 \'A\'
\'E\' \u2192 \'B\'
\'W\' \u2192 \'C\' So, the new string is "ABC".
2. Now, starting from the first character \'A\' (mapped as 0):

3. You recursively try different combinations of choices based on the transitions allowed by the previous choice and the current score.
4. The goal is to explore all possible ways to traverse the string so that by the time you reach the end, the score is positive.

5. For each valid sequence (where the score is positive at the end), the function keeps a count.

Time Complexity:
Since this uses memoization, the time complexity is bounded by the size of the DP table, which is
O(n\xD73\xD72001), where:

n is the length of the string.
3 represents the three possible choices for the last character.
2001 accounts for possible score values ranging from -1000 to 1000.
**Complexity**

- Time complexity:
O(N * 4 * 2001)
- Space complexity:
O(N * 4 * 2001)

Since this uses memoization, the time complexity is bounded by the size of the DP table, which is
O(n\xD73\xD72001), where:

n is the length of the string.
3 represents the three possible choices for the last character.
2001 accounts for possible score values ranging from -1000 to 1000.

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-winning-sequences/solutions/5928211/)_

```java
import java.util.*;

public class Solution3320_CountTheNumberOfWinningSequences {
    public int countWinningSequences(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3320_CountTheNumberOfWinningSequencesTest.java`](../../../../../../test/java/leetcode/dp/lc_3320_count_the_number_of_winning_sequences/java/Solution3320_CountTheNumberOfWinningSequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
