<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #914 — X of a Kind in a Deck of Cards

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#914** | 🟢 Easy | Array, Hash Table, Math, Counting, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution0914_XOfAKindInADeckOfCards_Approach1.java`](./Solution0914_XOfAKindInADeckOfCards_Approach1.java) · [`Solution0914_XOfAKindInADeckOfCards_Approach2.java`](./Solution0914_XOfAKindInADeckOfCards_Approach2.java) · [`Solution0914_XOfAKindInADeckOfCards_Approach3.java`](./Solution0914_XOfAKindInADeckOfCards_Approach3.java) | [Open Problem](https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `deck` where `deck[i]` represents the number written on the `i^th` card.

Partition the cards into **one or more groups** such that:

  * Each group has **exactly** `x` cards where `x > 1`, and
  * All the cards in one group have the same integer written on them.



Return `true` _if such partition is possible, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** deck = [1,2,3,4,4,3,2,1]
    **Output:** true
    **Explanation** : Possible partition [1,1],[2,2],[3,3],[4,4].
    

**Example 2:**
    
    
    **Input:** deck = [1,1,1,2,2,2,3,3]
    **Output:** false
    **Explanation** : No possible partition.
    

**Constraints:**

  * `1 <= deck.length <= 10^4`
  * `0 <= deck[i] < 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0914_XOfAKindInADeckOfCards_Approach1.java`](./Solution0914_XOfAKindInADeckOfCards_Approach1.java)

```java
import java.util.*;

public class Solution0914_XOfAKindInADeckOfCards_Approach1 {
    public boolean hasGroupsSizeX(int[] deck) {
        int N = deck.length;
        int[] count = new int[10000];
        for (int c: deck)
            count[c]++;

        List<Integer> values = new ArrayList();
        for (int i = 0; i < 10000; ++i)
            if (count[i] > 0)
                values.add(count[i]);

        search: for (int X = 2; X <= N; ++X)
            if (N % X == 0) {
                for (int v: values)
                    if (v % X != 0)
                        continue search;
                return true;
            }

        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0914_XOfAKindInADeckOfCards_Approach2.java`](./Solution0914_XOfAKindInADeckOfCards_Approach2.java)

```java
import java.util.*;

public class Solution0914_XOfAKindInADeckOfCards_Approach2 {
    public boolean hasGroupsSizeX(int[] deck) {
        int[] count = new int[10000];
        for (int c: deck)
            count[c]++;

        int g = -1;
        for (int i = 0; i < 10000; ++i)
            if (count[i] > 0) {
                if (g == -1)
                    g = count[i];
                else
                    g = gcd(g, count[i]);
            }

        return g >= 2;
    }

    public int gcd(int x, int y) {
        return x == 0 ? y : gcd(y%x, x);
    }
}
```

### 💡 Approach 3: Java✅ || Beats 100% || 1 ms 🚀 — [`Solution0914_XOfAKindInADeckOfCards_Approach3.java`](./Solution0914_XOfAKindInADeckOfCards_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
If we can partition the cards into groups of size X > 1 where each group has the same number,
then the counts of each unique number must all share a common divisor > 1.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Count the frequency of each unique number.

- Compute the GCD of all frequencies.

- If GCD > 1, return true; else false.

Using an array for counting instead of HashMap makes it faster.
**Complexity**

- Time complexity: O(N logn) where N is the length of the deck
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N) for storing in temp array
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/solutions/6949008/)_

```java
import java.util.*;

public class Solution0914_XOfAKindInADeckOfCards_Approach3 {
    public boolean hasGroupsSizeX(int[] deck) {
        // HashMap<Integer,Integer> map  = new HashMap<>();
        // for(int x : deck){
        //     map.put(x,map.getOrDefault(x,0)+1);
        // }
        // int gcd = -1;
        // for(int val : map.values()){
        //     if(gcd==-1){
        //         gcd = val;
        //     }
        //     else{
        //         gcd = getgcd(gcd,val);
        //     }
        // }
        // return gcd>1;

        int[] temp = new int[deck.length+1];
        for(int x : deck){
            temp[x]++;
        }
        int gcd = -1;
        for(int val : temp){
            if(val>0){
                if(gcd==-1){
                    gcd = val;
                }
                else{
                    gcd = getgcd(gcd,val);
                }
            }
        }
        return gcd>1;
    }
    public static int getgcd(int a, int b){
        if(b==0){
            return a;
        }
        return getgcd(b,a%b);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0914_XOfAKindInADeckOfCards_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0914_x_of_a_kind_in_a_deck_of_cards/java/Solution0914_XOfAKindInADeckOfCards_Approach1Test.java)
- [`Solution0914_XOfAKindInADeckOfCards_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0914_x_of_a_kind_in_a_deck_of_cards/java/Solution0914_XOfAKindInADeckOfCards_Approach2Test.java)
- [`Solution0914_XOfAKindInADeckOfCards_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0914_x_of_a_kind_in_a_deck_of_cards/java/Solution0914_XOfAKindInADeckOfCards_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
