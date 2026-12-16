<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #822 — Card Flipping Game

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#822** | 🟡 Medium | Array, Hash Table | [`Solution0822_CardFlippingGame_Approach1.java`](./Solution0822_CardFlippingGame_Approach1.java) · [`Solution0822_CardFlippingGame_Approach2.java`](./Solution0822_CardFlippingGame_Approach2.java) | [Open Problem](https://leetcode.com/problems/card-flipping-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `fronts` and `backs` of length `n`, where the `i^th` card has the positive integer `fronts[i]` printed on the front and `backs[i]` printed on the back. Initially, each card is placed on a table such that the front number is facing up and the other is facing down. You may flip over any number of cards (possibly zero).

After flipping the cards, an integer is considered **good** if it is facing down on some card and **not** facing up on any card.

Return _the minimum possible good integer after flipping the cards_. If there are no good integers, return `0`.

**Example 1:**
    
    
    **Input:** fronts = [1,2,4,4,7], backs = [1,3,4,1,3]
    **Output:** 2
    **Explanation:**
    If we flip the second card, the face up numbers are [1,3,4,4,7] and the face down are [1,2,4,1,3].
    2 is the minimum good integer as it appears facing down but not facing up.
    It can be shown that 2 is the minimum possible good integer obtainable after flipping some cards.
    

**Example 2:**
    
    
    **Input:** fronts = [1], backs = [1]
    **Output:** 0
    **Explanation:**
    There are no good integers no matter how we flip the cards, so we return 0.
    

**Constraints:**

  * `n == fronts.length == backs.length`
  * `1 <= n <= 1000`
  * `1 <= fronts[i], backs[i] <= 2000`

---

## ☕ Java Solutions

### 💡 Approach 1: Beginner-Friendly And Simple Approach to Solving Flip Game — [`Solution0822_CardFlippingGame_Approach1.java`](./Solution0822_CardFlippingGame_Approach1.java)

#### 📝 Explanation

**Intuition**

The idea is to first find numbers that appear on both the front and back of the same card.
These numbers are invalid because no matter how you flip that card, the number will always be visible, so it can’t be the smallest hidden number.

Once we know the invalid numbers, we remove them from both fronts and backs.
Then we find the smallest number remaining in either array — that’s our answer.
If all numbers are invalid, we return 0.

**Approach**

1. Collect invalid numbers

- You create an array arr to store numbers that are on both sides of the same card.

- You loop through fronts and backs, and whenever fronts[i] == backs[i], you store that number in arr.

2. Mark invalid numbers in both arrays

- For each number in arr, you loop through all cards again.

- If a number in fronts or backs matches an invalid number, you set it to 3000 (a sentinel value meaning “ignore this number”).

3. Find the smallest remaining number

- You find min1 = smallest number in fronts (excluding 3000).

- You find min2 = smallest number in backs (excluding 3000).

4. Return the result

- If both min1 and min2 are 3000, return 0.

- Otherwise, return the smaller of min1 and min2.

**Complexity**

- Time complexity:
     - First loop to collect invalid numbers → O(n)

     - Nested loops to mark invalid numbers → O(n²) in the worst case (because for each invalid number you loop over the entire arrays again).

     - Two loops to find min values → O(n)
     - Total worst case: O(n²)

- Space complexity:
     - You store invalid numbers in an array of fixed size 2000 → O(1) (constant extra space)

     - No dynamic structures used.

_Explanation source: [original post](https://leetcode.com/problems/card-flipping-game/solutions/7070326/)_

```java
import java.util.*;

public class Solution0822_CardFlippingGame_Approach1 {
    public int flipgame(int[] fronts, int[] backs) {
        int arr[]=new int[2000];
        int z=0;
        for(int i=0;i<fronts.length;i++){
            if(fronts[i]==backs[i]){
               arr[z]=fronts[i];
               z++;
            }
        }
        
        for(int j=0;j<arr.length;j++){
        for(int i=0;i<fronts.length;i++){
            if(arr[j]==fronts[i]){
                fronts[i]=3000;
            }
            if(arr[j]==backs[i]){
               backs[i]=3000;
            }
        }
        }

        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;
        for(int i=0;i<fronts.length;i++){
            if(min1>fronts[i]){
                min1=fronts[i];
            }
             if(min2>backs[i]){
                min2=backs[i];
            }
        }

        if(min1==3000 && min2==3000){
         return 0;
        }

        if(min1<min2){
        return min1;
        }else{
            return min2;
        }

       

    }
}
```

### 💡 Approach 2: Card Flipping Game | Simulation — [`Solution0822_CardFlippingGame_Approach2.java`](./Solution0822_CardFlippingGame_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/card-flipping-game/solutions/8646640/)_

```java
import java.util.*;

public class Solution0822_CardFlippingGame_Approach2 {
    public int flipgame(int[] fronts, int[] backs) {
        int m = fronts.length;
        boolean[] map = new boolean[2001];

        for (int i = 0; i < m; i++) {
            int f = fronts[i], g = backs[i];

            if (f == g) map[f] = true;
        } 

        int mn = 2001;

        for (int i = 0; i < m; i++) {
            int f = fronts[i], g = backs[i];

            if (!map[f]) if (f < mn) mn = f;
            if (!map[g]) if (g < mn) mn = g;
        } 

        return mn == 2001 ? 0 : mn;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0822_CardFlippingGame_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0822_card_flipping_game/java/Solution0822_CardFlippingGame_Approach1Test.java)
- [`Solution0822_CardFlippingGame_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0822_card_flipping_game/java/Solution0822_CardFlippingGame_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
