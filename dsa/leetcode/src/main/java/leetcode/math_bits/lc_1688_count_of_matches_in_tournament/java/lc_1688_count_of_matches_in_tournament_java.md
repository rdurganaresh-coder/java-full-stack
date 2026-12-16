<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1688 — Count of Matches in Tournament

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1688** | 🟢 Easy | Math, Simulation | [`Solution1688_CountOfMatchesInTournament_Approach1.java`](./Solution1688_CountOfMatchesInTournament_Approach1.java) · [`Solution1688_CountOfMatchesInTournament_Approach2.java`](./Solution1688_CountOfMatchesInTournament_Approach2.java) · [`Solution1688_CountOfMatchesInTournament_Approach3.java`](./Solution1688_CountOfMatchesInTournament_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-of-matches-in-tournament/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`, the number of teams in a tournament that has strange rules:

  * If the current number of teams is **even** , each team gets paired with another team. A total of `n / 2` matches are played, and `n / 2` teams advance to the next round.
  * If the current number of teams is **odd** , one team randomly advances in the tournament, and the rest gets paired. A total of `(n - 1) / 2` matches are played, and `(n - 1) / 2 + 1` teams advance to the next round.



Return _the number of matches played in the tournament until a winner is decided._

**Example 1:**
    
    
    **Input:** n = 7
    **Output:** 6
    **Explanation:** Details of the tournament: 
    - 1st Round: Teams = 7, Matches = 3, and 4 teams advance.
    - 2nd Round: Teams = 4, Matches = 2, and 2 teams advance.
    - 3rd Round: Teams = 2, Matches = 1, and 1 team is declared the winner.
    Total number of matches = 3 + 2 + 1 = 6.
    

**Example 2:**
    
    
    **Input:** n = 14
    **Output:** 13
    **Explanation:** Details of the tournament:
    - 1st Round: Teams = 14, Matches = 7, and 7 teams advance.
    - 2nd Round: Teams = 7, Matches = 3, and 4 teams advance.
    - 3rd Round: Teams = 4, Matches = 2, and 2 teams advance.
    - 4th Round: Teams = 2, Matches = 1, and 1 team is declared the winner.
    Total number of matches = 7 + 3 + 2 + 1 = 13.
    

**Constraints:**

  * `1 <= n <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1688_CountOfMatchesInTournament_Approach1.java`](./Solution1688_CountOfMatchesInTournament_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

There are `n` teams participating in the tournament.
After each match `1` team is eliminated.
`n-1` teams needs to be eliminated: hence `n-1` matches.

**Complexity**

- Time complexity: O(1)

- Space complexity: O(1)

**ORRRR**

Make `res = 0`
- `res += (n // 2)`
- `n = (n // 2) + 1`   : if `n % 2 == 1`
- `n = (n // 2)`   : if `n % 2 == 0`
- Repeat till `n` > 1
O(log n)

_Explanation source: [original post](https://leetcode.com/problems/count-of-matches-in-tournament/solutions/4363375/)_

```java
import java.util.*;

public class Solution1688_CountOfMatchesInTournament_Approach1 {
    public int numberOfMatches(int n) {
        int ans = 0;
        while (n > 1) {
            if (n % 2 == 0) {
                ans += n / 2;
                n = n / 2;
            } else {
                ans += (n - 1) / 2;
                n = (n - 1) / 2 + 1;
            }
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1688_CountOfMatchesInTournament_Approach2.java`](./Solution1688_CountOfMatchesInTournament_Approach2.java)

```java
import java.util.*;

public class Solution1688_CountOfMatchesInTournament_Approach2 {
    public int numberOfMatches(int n) {
        return n - 1;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1688_CountOfMatchesInTournament_Approach3.java`](./Solution1688_CountOfMatchesInTournament_Approach3.java)

```java
import java.util.*;

/*------------------------------
  Time Complexity: O(log(n))
  Space Complexity: O(1)
-------------------------------*/  
public class Solution1688_CountOfMatchesInTournament_Approach3 {
    public int numberOfMatches(int n) {
        int res = 0;

        while(n > 1){
            if(n % 2 == 0){
                res += n/2;
                n /= 2;
            } 
            else{
                res += (n - 1)/2;
                n = (n - 1)/2 + 1;
            }
        }
        return res;
    }
}

/*------------------------------
  Time Complexity: O(1)
  Space Complexity: O(1)
-------------------------------*/  
class Solution {
    public int numberOfMatches(int n) {
        return n - 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1688_CountOfMatchesInTournament_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1688_count_of_matches_in_tournament/java/Solution1688_CountOfMatchesInTournament_Approach1Test.java)
- [`Solution1688_CountOfMatchesInTournament_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1688_count_of_matches_in_tournament/java/Solution1688_CountOfMatchesInTournament_Approach2Test.java)
- [`Solution1688_CountOfMatchesInTournament_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1688_count_of_matches_in_tournament/java/Solution1688_CountOfMatchesInTournament_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
