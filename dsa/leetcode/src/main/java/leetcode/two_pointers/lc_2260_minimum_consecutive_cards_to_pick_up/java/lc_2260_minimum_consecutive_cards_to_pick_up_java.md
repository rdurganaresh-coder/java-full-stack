<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2260 — Minimum Consecutive Cards to Pick Up

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2260** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2260_MinimumConsecutiveCardsToPickUp_Approach1.java`](./Solution2260_MinimumConsecutiveCardsToPickUp_Approach1.java) · [`Solution2260_MinimumConsecutiveCardsToPickUp_Approach2.java`](./Solution2260_MinimumConsecutiveCardsToPickUp_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-consecutive-cards-to-pick-up/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `cards` where `cards[i]` represents the **value** of the `i^th` card. A pair of cards are **matching** if the cards have the **same** value.

Return _the**minimum** number of **consecutive** cards you have to pick up to have a pair of **matching** cards among the picked cards._ If it is impossible to have matching cards, return `-1`.

**Example 1:**
    
    
    **Input:** cards = [3,4,2,3,4,7]
    **Output:** 4
    **Explanation:** We can pick up the cards [3,4,2,3] which contain a matching pair of cards with value 3. Note that picking up the cards [4,2,3,4] is also optimal.
    

**Example 2:**
    
    
    **Input:** cards = [1,0,5,3]
    **Output:** -1
    **Explanation:** There is no way to pick up a set of consecutive cards that contain a pair of matching cards.
    

**Constraints:**

  * `1 <= cards.length <= 10^5`
  * `0 <= cards[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 96% , solution using concept of sliding window || java — [`Solution2260_MinimumConsecutiveCardsToPickUp_Approach1.java`](./Solution2260_MinimumConsecutiveCardsToPickUp_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(2*n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-consecutive-cards-to-pick-up/solutions/7068737/)_

```java
import java.util.*;

public class Solution2260_MinimumConsecutiveCardsToPickUp_Approach1 {
    public int minimumCardPickup(int[] cards) {
        int l=0;
        int r=0;
        int minLen = cards.length+1;
        HashSet<Integer> set = new HashSet<>();
        while(r<cards.length){
            if(set.contains(cards[r])){
                while(cards[l]!= cards[r]){
                    set.remove(cards[l]);
                    l++;
                    
                }

                minLen = Math.min(minLen , r-l+1);
                l++;
            }else{
                set.add(cards[r]);
            }
            r++;
        }
        if(minLen == cards.length+1){
            return -1;
        }else{
            return minLen;
        }

    }
}
```

### 💡 Approach 2: My Thoughts ;) — [`Solution2260_MinimumConsecutiveCardsToPickUp_Approach2.java`](./Solution2260_MinimumConsecutiveCardsToPickUp_Approach2.java)

#### 📝 Explanation

**Intuition**

We need find **Minimum Distance** between two cards!

**Approach**

1. Store last occurence of card  in Map

2. If Same Elemnt found Calculate the distance and Compare previous Min Distance

3. Check if Min Distance found return distance or return -1(not found)

**Complexity**

- Time complexity:  $$O(n)$$

- Space complexity:  $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-consecutive-cards-to-pick-up/solutions/6890876/)_

```java
import java.util.*;

public class Solution2260_MinimumConsecutiveCardsToPickUp_Approach2 {
    public int minimumCardPickup(int[] cards) {
        final var map = new HashMap<Integer, Integer>();
        
        int min = Integer.MAX_VALUE;

        for(int i=0; i < cards.length; i++) {
            if (map.containsKey(cards[i])) {
                min = Math.min((i-map.get(cards[i])+1), min);
                map.put(cards[i], i);
            } else {
                map.put(cards[i], i);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2260_MinimumConsecutiveCardsToPickUp_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2260_minimum_consecutive_cards_to_pick_up/java/Solution2260_MinimumConsecutiveCardsToPickUp_Approach1Test.java)
- [`Solution2260_MinimumConsecutiveCardsToPickUp_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2260_minimum_consecutive_cards_to_pick_up/java/Solution2260_MinimumConsecutiveCardsToPickUp_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
