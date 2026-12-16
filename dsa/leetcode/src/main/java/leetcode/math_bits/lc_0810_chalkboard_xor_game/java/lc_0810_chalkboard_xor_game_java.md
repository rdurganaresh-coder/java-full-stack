<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #810 — Chalkboard XOR Game

### *Bit Manipulation & Math · Array, Math, Bit Manipulation, Brainteaser, Game Theory, Zero-Sum Game, Impartial Game*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#810** | 🔴 Hard | Array, Math, Bit Manipulation, Brainteaser, Game Theory, Zero-Sum Game, Impartial Game | [`Solution0810_ChalkboardXorGame_Approach1.java`](./Solution0810_ChalkboardXorGame_Approach1.java) · [`Solution0810_ChalkboardXorGame_Approach2.java`](./Solution0810_ChalkboardXorGame_Approach2.java) · [`Solution0810_ChalkboardXorGame_Approach3.java`](./Solution0810_ChalkboardXorGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/chalkboard-xor-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` represents the numbers written on a chalkboard.

Alice and Bob take turns erasing exactly one number from the chalkboard, with Alice starting first. If erasing a number causes the bitwise XOR of all the elements of the chalkboard to become `0`, then that player loses. The bitwise XOR of one element is that element itself, and the bitwise XOR of no elements is `0`.

Also, if any player starts their turn with the bitwise XOR of all the elements of the chalkboard equal to `0`, then that player wins.

Return `true` _if and only if Alice wins the game, assuming both players play optimally_.

**Example 1:**
    
    
    **Input:** nums = [1,1,2]
    **Output:** false
    **Explanation:** 
    Alice has two choices: erase 1 or erase 2. 
    If she erases 1, the nums array becomes [1, 2]. The bitwise XOR of all the elements of the chalkboard is 1 XOR 2 = 3. Now Bob can remove any element he wants, because Alice will be the one to erase the last element and she will lose. 
    If Alice erases 2 first, now nums become [1, 1]. The bitwise XOR of all the elements of the chalkboard is 1 XOR 1 = 0. Alice will lose.
    

**Example 2:**
    
    
    **Input:** nums = [0,1]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** true
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] < 2^16`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0810_ChalkboardXorGame_Approach1.java`](./Solution0810_ChalkboardXorGame_Approach1.java)

```java
import java.util.*;

public class Solution0810_ChalkboardXorGame_Approach1 {
    public boolean xorGame(int[] nums) {
      int x = 0;
      for (int v : nums) x ^= v;
      return x == 0 || nums.length % 2 == 0;
    }
}
```

### 💡 Approach 2: simple explanation — [`Solution0810_ChalkboardXorGame_Approach2.java`](./Solution0810_ChalkboardXorGame_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Alice and Bob take turns erasing exactly one number from the chalkboard, with Alice starting first. If erasing a number causes the bitwise XOR of all the elements of the chalkboard to become 0, then that player loses. The bitwise XOR of one element is that element itself, and the bitwise XOR of no elements is 0.

Also, if any player starts their turn with the bitwise XOR of all the elements of the chalkboard equal to 0, then that player wins.

**Approach**

<!-- Describe your approach to solving the problem. -->
Imagine Alice and Bob are playing a game with a list of numbers.

How the game works:

On your turn, you have to erase exactly one number from the list.

After you erase that number, if the XOR of all the numbers left is zero, you lose.

If when you start your turn, the XOR of all the numbers is already zero, you win already and return true.

First, look at all the numbers together and calculate their XOR.

If the XOR is already zero before Alice starts, then Alice wins immediately and we return true.

If the XOR is not zero at the start, then:

If the list has an even number of numbers, Alice can still win by carefully picking which number to erase. as alice will play optimally and the first chance is hers so she will pick up very carefully which makes her to win.

But if the list has an odd number of numbers and the XOR isn’t zero, then Alice will lose. as we assume both players play optimally means both are intelligent.

---

**IN MORE SIMPLER WORDS TO SAY**

we have three possible ways which are:-

-> if the number of numbers are even then alice wins.
-> if xor of the numbers is 0 then alice wins
-> if any else happens then loses and we have to return false.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/chalkboard-xor-game/solutions/6909829/)_

```java
import java.util.*;

public class Solution0810_ChalkboardXorGame_Approach2 {
    public boolean xorGame(int[] nums) {
        int totalXor = 0;
        for (int value : nums) {
            totalXor ^= value;
        }
        boolean isXorZero = (totalXor == 0);
        boolean hasEvenLength = (nums.length % 2 == 0);
        
        return isXorZero || hasEvenLength;
    }
}
```

### 💡 Approach 3: 30/7/26 - Brainteaser and Math — [`Solution0810_ChalkboardXorGame_Approach3.java`](./Solution0810_ChalkboardXorGame_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/chalkboard-xor-game/solutions/8431035/)_

```java
import java.util.*;

public class Solution0810_ChalkboardXorGame_Approach3 {
    public boolean xorGame(int[] nums) {

        /*
         * Intuition:
         *
         * Let X be the XOR of all the numbers currently on the board.
         *
         * If a player removes a number 'a', the new XOR becomes:
         *
         *      X ^ a
         *
         * A player loses immediately if the new XOR becomes 0.
         * Therefore, the only losing move is removing a number equal to X,
         * because:
         *
         *      X ^ a = 0  =>  a = X
         *
         * ---------------------------------------------------------------
         * Key Observation:
         *
         * Suppose the current XOR is non-zero and the number of remaining
         * elements is even.
         *
         * It is impossible for every move to be losing.
         *
         * If removing every element made the XOR 0, then every element
         * would have to be equal to X.
         *
         * The array would look like:
         *
         *      [X, X, X, ..., X]   (even copies)
         *
         * whose XOR is 0, contradicting the assumption that X != 0.
         *
         * Hence, with an even number of elements and XOR != 0,
         * there is always at least one safe move.
         *
         * ---------------------------------------------------------------
         * Game Theory:
         *
         * Alice starts first.
         *
         * - If the initial XOR is already 0, Alice wins immediately
         *   according to the problem statement.
         *
         * - Otherwise:
         *      Even number of elements:
         *          Alice always has a safe move and hands Bob an odd-sized
         *          board. From then on, Alice always receives an even-sized
         *          board while Bob always receives an odd-sized board.
         *          This parity invariant guarantees Alice can force a win.
         *
         *      Odd number of elements:
         *          Alice starts from the unfavorable parity, allowing Bob
         *          to force the win.
         *
         * Therefore,
         *      Alice wins iff
         *          (initial XOR == 0) OR (number of elements is even).
         */

        int xor = 0;
        for (int num : nums)
            xor ^= num;

        return xor == 0 || nums.length % 2 == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0810_ChalkboardXorGame_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0810_chalkboard_xor_game/java/Solution0810_ChalkboardXorGame_Approach1Test.java)
- [`Solution0810_ChalkboardXorGame_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0810_chalkboard_xor_game/java/Solution0810_ChalkboardXorGame_Approach2Test.java)
- [`Solution0810_ChalkboardXorGame_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0810_chalkboard_xor_game/java/Solution0810_ChalkboardXorGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
