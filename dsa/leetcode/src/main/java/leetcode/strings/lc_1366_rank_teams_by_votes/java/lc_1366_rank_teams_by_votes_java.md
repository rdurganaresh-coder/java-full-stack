<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1366 — Rank Teams by Votes

### *Strings · Array, Hash Table, String, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1366** | 🟡 Medium | Array, Hash Table, String, Sorting, Counting | [`Solution1366_RankTeamsByVotes.java`](./Solution1366_RankTeamsByVotes.java) | [Open Problem](https://leetcode.com/problems/rank-teams-by-votes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a special ranking system, each voter gives a rank from highest to lowest to all teams participating in the competition.

The ordering of teams is decided by who received the most position-one votes. If two or more teams tie in the first position, we consider the second position to resolve the conflict, if they tie again, we continue this process until the ties are resolved. If two or more teams are still tied after considering all positions, we rank them alphabetically based on their team letter.

You are given an array of strings `votes` which is the votes of all voters in the ranking systems. Sort all teams according to the ranking system described above.

Return _a string of all teams**sorted** by the ranking system_.

**Example 1:**
    
    
    **Input:** votes = ["ABC","ACB","ABC","ACB","ACB"]
    **Output:** "ACB"
    **Explanation:** 
    Team A was ranked first place by 5 voters. No other team was voted as first place, so team A is the first team.
    Team B was ranked second by 2 voters and ranked third by 3 voters.
    Team C was ranked second by 3 voters and ranked third by 2 voters.
    As most of the voters ranked C second, team C is the second team, and team B is the third.
    

**Example 2:**
    
    
    **Input:** votes = ["WXYZ","XYZW"]
    **Output:** "XWYZ"
    **Explanation:**
    X is the winner due to the tie-breaking rule. X has the same votes as W for the first position, but X has one vote in the second position, while W does not have any votes in the second position. 
    

**Example 3:**
    
    
    **Input:** votes = ["ZMNAGUEDSJYLBOPHRQICWFXTVK"]
    **Output:** "ZMNAGUEDSJYLBOPHRQICWFXTVK"
    **Explanation:** Only one voter, so their votes are used for the ranking.
    

**Constraints:**

  * `1 <= votes.length <= 1000`
  * `1 <= votes[i].length <= 26`
  * `votes[i].length == votes[j].length` for `0 <= i, j < votes.length`.
  * `votes[i][j]` is an English **uppercase** letter.
  * All characters of `votes[i]` are unique.
  * All the characters that occur in `votes[0]` **also occur** in `votes[j]` where `1 <= j < votes.length`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1366_RankTeamsByVotes.java`](./Solution1366_RankTeamsByVotes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I want to use example1 to explain this solution.
we have candidates A, B, C. So we can record the number of votes in every position for each candidate.
A: 5, 0, 0
B: 0, 2, 3
C: 0, 3, 2
we imagine it is a 2D array. we try to sort the array. After sorting, we should make the array like this:
A: 5, 0, 0
C: 0, 3, 2
B: 0, 2, 3
Obviously, ACB is the result we want.

Now, we just need to use coding to realizing it.
1. we define an array, every row denote a candidate, every column denotes a position.
2. we add an extra column to identify which candidate the row is.
3. we record the number of votes in every position for each candidate by using for-loop
4. sort the array. we define a method to compare candidates.
5. after sorting, build string.

The time complexity: O(26 + n * c  + 26 * log 26 * c + c) = O(n).
c is a constant number, and c <= 26.

_Explanation source: [original post](https://leetcode.com/problems/rank-teams-by-votes/solutions/619556/)_

```java
import java.util.*;

public class Solution1366_RankTeamsByVotes {
    public String rankTeams(String[] votes) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1366_RankTeamsByVotesTest.java`](../../../../../../test/java/leetcode/strings/lc_1366_rank_teams_by_votes/java/Solution1366_RankTeamsByVotesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
