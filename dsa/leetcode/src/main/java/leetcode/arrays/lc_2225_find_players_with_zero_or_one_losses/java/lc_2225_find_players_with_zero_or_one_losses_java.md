<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2225 — Find Players With Zero or One Losses

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2225** | 🟡 Medium | Array, Hash Table, Sorting, Counting | [`Solution2225_FindPlayersWithZeroOrOneLosses.java`](./Solution2225_FindPlayersWithZeroOrOneLosses.java) | [Open Problem](https://leetcode.com/problems/find-players-with-zero-or-one-losses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `matches` where `matches[i] = [winner_i, loser_i]` indicates that the player `winner_i` defeated player `loser_i` in a match.

Return _a list_`answer` _of size_`2` _where:_

  * `answer[0]` is a list of all players that have **not** lost any matches.
  * `answer[1]` is a list of all players that have lost exactly **one** match.



The values in the two lists should be returned in **increasing** order.

**Note:**

  * You should only consider the players that have played **at least one** match.
  * The testcases will be generated such that **no** two matches will have the **same** outcome.



**Example 1:**
    
    
    **Input:** matches = [[1,3],[2,3],[3,6],[5,6],[5,7],[4,5],[4,8],[4,9],[10,4],[10,9]]
    **Output:** [[1,2,10],[4,5,7,8]]
    **Explanation:**
    Players 1, 2, and 10 have not lost any matches.
    Players 4, 5, 7, and 8 each have lost one match.
    Players 3, 6, and 9 each have lost two matches.
    Thus, answer[0] = [1,2,10] and answer[1] = [4,5,7,8].
    

**Example 2:**
    
    
    **Input:** matches = [[2,3],[1,3],[5,4],[6,4]]
    **Output:** [[1,2,5,6],[]]
    **Explanation:**
    Players 1, 2, 5, and 6 have not lost any matches.
    Players 3 and 4 each have lost two matches.
    Thus, answer[0] = [1,2,5,6] and answer[1] = [].
    

**Constraints:**

  * `1 <= matches.length <= 10^5`
  * `matches[i].length == 2`
  * `1 <= winner_i, loser_i <= 10^5`
  * `winner_i != loser_i`
  * All `matches[i]` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2225_FindPlayersWithZeroOrOneLosses.java`](./Solution2225_FindPlayersWithZeroOrOneLosses.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves tracking the outcomes of matches and categorizing players based on their losses. The task is to identify players who have not lost any matches and those who have lost exactly one match.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Utilize an array `losses` to keep track of the number of losses for each player.
- Iterate through the `matches` array and update the `losses` array accordingly.
- Create two lists, `zeroLoss` and `oneLoss`, to store players with zero and one loss, respectively.
- Populate these lists based on the information in the `losses` array.
- Return a list containing `zeroLoss` and `oneLoss`.

**Complexity**

- Time complexity: The time complexity is `O(N)`, where N is the length of the `matches` array, as we iterate through the matches once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The space complexity is `O(M)`, where M is the number of players (limited to 100,001), for storing the `losses` array and result lists.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-players-with-zero-or-one-losses/solutions/4567095/)_

```java
import java.util.*;

public class Solution2225_FindPlayersWithZeroOrOneLosses {
    public List<List<Integer>> findWinners(int[][] matches) {
        Map<Integer, Integer> map = new TreeMap<>(); // Store player as key and loses as value
        for(int[] arr: matches){
            int winner = arr[0], loser = arr[1];
            map.put(winner, map.getOrDefault(winner, 0));
            map.put(loser, map.getOrDefault(loser, 0) + 1);     
        }

        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        res.add(new ArrayList<>());
        for(int player: map.keySet()){
            int loses = map.get(player);
            if(loses == 0)
                res.get(0).add(player);
            else if(loses == 1)
                res.get(1).add(player);    
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2225_FindPlayersWithZeroOrOneLossesTest.java`](../../../../../../test/java/leetcode/arrays/lc_2225_find_players_with_zero_or_one_losses/java/Solution2225_FindPlayersWithZeroOrOneLossesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
