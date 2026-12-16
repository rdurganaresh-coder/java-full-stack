<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #464 — Can I Win

### *Dynamic Programming · Math, Dynamic Programming, Bit Manipulation, Memoization, Game Theory, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#464** | 🟡 Medium | Math, Dynamic Programming, Bit Manipulation, Memoization, Game Theory, Bitmask | [`Solution0464_CanIWin.java`](./Solution0464_CanIWin.java) | [Open Problem](https://leetcode.com/problems/can-i-win/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In the "100 game" two players take turns adding, to a running total, any integer from `1` to `10`. The player who first causes the running total to **reach or exceed** 100 wins.

What if we change the game so that players **cannot** re-use integers?

For example, two players might take turns drawing from a common pool of numbers from 1 to 15 without replacement until they reach a total >= 100.

Given two integers `maxChoosableInteger` and `desiredTotal`, return `true` if the first player to move can force a win, otherwise, return `false`. Assume both players play **optimally**.

**Example 1:**
    
    
    **Input:** maxChoosableInteger = 10, desiredTotal = 11
    **Output:** false
    **Explanation:**
    No matter which integer the first player choose, the first player will lose.
    The first player can choose an integer from 1 up to 10.
    If the first player choose 1, the second player can only choose integers from 2 up to 10.
    The second player will win by choosing 10 and get a total = 11, which is >= desiredTotal.
    Same with other integers chosen by the first player, the second player will always win.
    

**Example 2:**
    
    
    **Input:** maxChoosableInteger = 10, desiredTotal = 0
    **Output:** true
    

**Example 3:**
    
    
    **Input:** maxChoosableInteger = 10, desiredTotal = 1
    **Output:** true
    

**Constraints:**

  * `1 <= maxChoosableInteger <= 20`
  * `0 <= desiredTotal <= 300`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0464_CanIWin.java`](./Solution0464_CanIWin.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

intutuon is simple we will maintain which number been taken which is not using the mask and then we will check optimally whether it posiible to win or not.

**Approach**

suppose 1st person was `alice` and 2nd was `bob`.
approach is that if the arget becomes non positive then we are going to return true if we have selected odd number of times (i.e. number of set bits are odd in mask) this tell us that alice was last one to choose the number(base condition).
`if (target <= 0) {`
    `return dp[mask] = (countBits(mask) &1); //true for odd set bits`
`}`

Now suppose its alice chance to pick so she just need any one number through which he can win there might be others too also there can be other number through which he can loose. but as she is playing optimally he just need 1 case that return true , if all are false then it is not possible for her to win and we will return false.

Now suppose its bob chance to pick so he just need any one number through which he can win there might be others too also there can be other number through which he can loose. but as he is playing optimaaly he just need 1 case that return false , if all are true then it is not possible for him to win and we will return true (as we are returning whether alice wins or not).

`int bitsUsed = countBits(mask);`
`for(int i=0;i<n;i++)`
`{`
    `if((mask)&(1<<i))continue;`  //that means that number is taken
    `int new_mask=(mask)|(1<<i);` //mark that current number is taken
    `if((bitsUsed&1) && !get_ans(new_mask , target-i-1 , n , dp))`//its bob chance and he find out one way to defeat alice.
    `{`
        `return dp[mask]= false;`
    `}`
    `if(!(bitsUsed&1) && get_ans(new_mask , target-i-1 , n , dp))`//its alice chance and she find out one way to win .
    `{`
        `return dp[mask]=true;`
    `}`
`}`
`return dp[mask] = usedBits&1` // when the one whose chance to choose was not able make a move to win so opponent won for even set bit it alice chance to win and was not able to find out any way to win.
and vice versa
**Complexity**

- Time complexity:$$O((2^n)*n)$$

- Space complexity: $$O((2^n))$$

_Explanation source: [original post](https://leetcode.com/problems/can-i-win/solutions/6153051/)_

```java
import java.util.*;

public class Solution0464_CanIWin {
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0464_CanIWinTest.java`](../../../../../../test/java/leetcode/dp/lc_0464_can_i_win/java/Solution0464_CanIWinTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
