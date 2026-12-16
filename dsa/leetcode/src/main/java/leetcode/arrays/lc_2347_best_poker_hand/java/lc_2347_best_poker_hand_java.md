<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2347 — Best Poker Hand

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2347** | 🟢 Easy | Array, Hash Table, Counting | [`Solution2347_BestPokerHand.java`](./Solution2347_BestPokerHand.java) | [Open Problem](https://leetcode.com/problems/best-poker-hand/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `ranks` and a character array `suits`. You have `5` cards where the `i^th` card has a rank of `ranks[i]` and a suit of `suits[i]`.

The following are the types of **poker hands** you can make from best to worst:

  1. `"Flush"`: Five cards of the same suit.
  2. `"Three of a Kind"`: Three cards of the same rank.
  3. `"Pair"`: Two cards of the same rank.
  4. `"High Card"`: Any single card.



Return _a string representing the**best** type of **poker hand** you can make with the given cards._

**Note** that the return values are **case-sensitive**.

**Example 1:**
    
    
    **Input:** ranks = [13,2,3,1,9], suits = ["a","a","a","a","a"]
    **Output:** "Flush"
    **Explanation:** The hand with all the cards consists of 5 cards with the same suit, so we have a "Flush".
    

**Example 2:**
    
    
    **Input:** ranks = [4,4,2,4,4], suits = ["d","a","a","b","c"]
    **Output:** "Three of a Kind"
    **Explanation:** The hand with the first, second, and fourth card consists of 3 cards with the same rank, so we have a "Three of a Kind".
    Note that we could also make a "Pair" hand but "Three of a Kind" is a better hand.
    Also note that other cards could be used to make the "Three of a Kind" hand.

**Example 3:**
    
    
    **Input:** ranks = [10,10,2,12,9], suits = ["a","b","c","a","d"]
    **Output:** "Pair"
    **Explanation:** The hand with the first and second card consists of 2 cards with the same rank, so we have a "Pair".
    Note that we cannot make a "Flush" or a "Three of a Kind".
    

**Constraints:**

  * `ranks.length == suits.length == 5`
  * `1 <= ranks[i] <= 13`
  * `'a' <= suits[i] <= 'd'`
  * No two cards have the same rank and suit.

---

## ☕ Java Solutions

### 💡 Approach 1: Best Poker Hand || 100% Beats || Efficient ✨ — [`Solution2347_BestPokerHand.java`](./Solution2347_BestPokerHand.java)

#### 📝 Explanation

**Intuition**

The problem is about determining the best hand in a simplified poker game. A hand consists of:

- Flush: All cards have the same suit.
- Three of a Kind: At least three cards have the same rank.
- Pair: Exactly two cards have the same rank.
- High Card: If no other hand matches.

The approach focuses on efficiently counting ranks and suits and determining the best possible hand.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. Count Suits:
    - Use an array arr1 of size 4 to store the count of each suit.
    - Suits are represented as characters a, b, c, d mapped to indices using suits[i] - 'a'.

2. Count Ranks:
    - Use an array arr2 of size 14 to store the frequency of each rank.
    - Ranks range from 1 to 13, and the frequency is counted by incrementing the index ranks[i].

3. Find Maximum Frequency:
    - a: The highest frequency of ranks (used to determine if it's a pair or three of a kind).
    - b: The highest frequency of suits (used to check for a flush).

4. Decision Logic:
    - If b == 5, all suits are the same → "Flush".
    - If a >= 3, at least three cards have the same rank → "Three of a Kind".
    - If a >= 2, exactly two cards have the same rank → "Pair".
    - Otherwise → "High Card".
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(1)$$, The input size is fixed (5 cards). Both loops run a constant number of iterations.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$, Two fixed-size arrays arr1 and arr2 are used.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/best-poker-hand/solutions/6166059/)_

```java
import java.util.*;

public class Solution2347_BestPokerHand {
    public String bestHand(int[] ranks, char[] suits) {
        int arr1[] = new int[4];
        int arr2[] = new int[14];
        for(int i=0; i<5; i++) arr2[ranks[i]]++;
        for(int i=0; i<5; i++) arr1[suits[i]-'a']++;

        int a = 0;
        int b = 0;
        for(int i=1; i<14; i++) a = Math.max(a,arr2[i]);
        for(int i=0; i<4; i++) b = Math.max(b,arr1[i]);

        if(b==5){
            return "Flush";
        }else if(a>=3){
            return "Three of a Kind";
        }else if(a>=2){
            return "Pair";
        }else return "High Card";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2347_BestPokerHandTest.java`](../../../../../../test/java/leetcode/arrays/lc_2347_best_poker_hand/java/Solution2347_BestPokerHandTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
