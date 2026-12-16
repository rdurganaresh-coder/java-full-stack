<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2491 — Divide Players Into Teams of Equal Skill

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2491** | 🟡 Medium | Array, Hash Table, Two Pointers, Sorting | [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1.java`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1.java) · [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2.java`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2.java) · [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3.java`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-players-into-teams-of-equal-skill/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer array `skill` of **even** length `n` where `skill[i]` denotes the skill of the `i^th` player. Divide the players into `n / 2` teams of size `2` such that the total skill of each team is **equal**.

The **chemistry** of a team is equal to the **product** of the skills of the players on that team.

Return _the sum of the**chemistry** of all the teams, or return _`-1` _if there is no way to divide the players into teams such that the total skill of each team is equal._

**Example 1:**
    
    
    **Input:** skill = [3,2,5,1,3,4]
    **Output:** 22
    **Explanation:** 
    Divide the players into the following teams: (1, 5), (2, 4), (3, 3), where each team has a total skill of 6.
    The sum of the chemistry of all the teams is: 1 * 5 + 2 * 4 + 3 * 3 = 5 + 8 + 9 = 22.
    

**Example 2:**
    
    
    **Input:** skill = [3,4]
    **Output:** 12
    **Explanation:** 
    The two players form a team with a total skill of 7.
    The chemistry of the team is 3 * 4 = 12.
    

**Example 3:**
    
    
    **Input:** skill = [1,1,2,3]
    **Output:** -1
    **Explanation:** 
    There is no way to divide the players into teams such that the total skill of each team is equal.
    

**Constraints:**

  * `2 <= skill.length <= 10^5`
  * `skill.length` is even.
  * `1 <= skill[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1.java`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Explore a collection of solutions to LeetCode problems in multiple programming languages. Each solution includes a detailed explanation and step-by-step approach to solving the problem efficiently. Whether you\'re a beginner looking to learn or an experienced coder seeking optimized solutions, this repository aims to provide clear and insightful approaches to tackling challenging LeetCode problems.

**Access daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

<!-- Describe your initial thoughts and strategy to solve this problem. -->

We are given an array of players\' skills, and we need to form teams of two players such that:
- All teams have the same total skill.
- The chemistry of each team (product of skills) is maximized.

The challenge is to check if it\'s possible to form such teams and then calculate the total chemistry.

**Key observations**

- Sorting the array will help us form teams easily.
- Pair the smallest player with the largest player.
- Check if the sum of skills in each pair is the same.

---

**Approach**

<!-- Detail the specific method and steps you used to solve the problem. -->

1. **Sort the array**: Sorting the skills helps in easily forming valid pairs.
2. **Two-pointer approach**: Use two pointers\u2014one from the start and one from the end\u2014to pair players. Each pair must have the same total skill.
3. **Check for consistency**: If any pair\'s skill sum differs from the others, return `-1`.
4. **Calculate chemistry**: For valid pairs, calculate the chemistry as the product of the players\' skills.

---

**Complexity**

- **Time complexity**:
  The main operation is sorting the array, which takes \\(O(n \\log n)\\), where \\(n\\) is the length of the array.

- **Space complexity**:
  The space complexity is \\(O(1)\\), excluding the input array, as we are sorting the array in place and using a constant amount of extra space.

---

**Step-by-Step Detailed Explanation**

1. **Sorting the array**:
   We sort the `skill[]` array to ensure that the smallest player can be paired with the largest player. Sorting helps us form pairs that are easy to check for total skill consistency.

2. **Two-pointer pairing**:
   We initialize two pointers:
   - One (`i`) starts from the beginning of the array.
   - The other (`j`) starts from the end of the array.

   These two pointers move toward each other, forming pairs of players.

3. **Checking pair consistency**:
   For each pair of players, we check if their total skill equals the required sum (the total skill of the first and last player). If any pair fails this check, it is impossible to divide the players into valid teams, and we return `-1`.

4. **Calculating chemistry**:
   If all pairs are valid, we compute the "chemistry" of each team as the product of the players\' skills. We sum up these chemistry values to get the final result.

5. **Returning the result**:
   If we successfully form all the teams, we return the sum of the chemistry. If not, we return `-1`.

---

**Visualization**

Suppose we are given the following `skill` array:

**Step 1: Sort the array**

We begin by sorting the array to simplify pairing the smallest with the largest:

**Step 2: Form teams**

We use two pointers:
- One pointer starts at the beginning of the array (`i` = 0),
- The other starts at the end (`j` = length - 1).

We form pairs as follows:

| Pair # | Player 1 (Left Pointer `i`) | Player 2 (Right Pointer `j`) | Total Skill |
|--------|-----------------------------|------------------------------|-------------|
| 1      | 1                           | 5                            | 6           |
| 2      | 2                           | 4                            | 6           |
| 3      | 3                           | 3                            | 6           |

**Step 3: Verify skill sum**

The total skill for each pair is `6`, which is consistent across all pairs. This confirms that we can divide the players into valid teams.

**Step 4: Chemistry calculation**

The "chemistry" of each team is the product of the players\' skills. Let\'s calculate the chemistry for each pair:

| Pair # | Player 1 | Player 2 | Chemistry (Product) |
|--------|----------|----------|---------------------|
| 1      | 1        | 5        | 1 * 5 = 5           |
| 2      | 2        | 4        | 2 * 4 = 8           |
| 3      | 3        | 3        | 3 * 3 = 9           |

The total chemistry sum is:

---

**Visual Representation**

**Invalid Example**

For the array:

After sorting:

We try to form pairs:

| Pair # | Player 1 | Player 2 | Total Skill |
|--------|----------|----------|-------------|
| 1      | 1        | 3        | 4           |
| 2      | 1        | 2        | 3           |

The total skill for the first pair is `4` and for the second pair is `3`. Since the total skill differs, it is **impossible** to form valid teams. Hence, we return `-1`.

---

_Explanation source: [original post](https://leetcode.com/problems/divide-players-into-teams-of-equal-skill/solutions/5866469/)_

```java
import java.util.*;

public class Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1 {

    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);

        int n = skill.length;
        long totalChemistry = 0;

        // Calculate the target sum
        int targetTeamSkill = skill[0] + skill[n - 1];

        // Iterate through half of the array, pairing players from both ends
        for (int i = 0; i < n / 2; i++) {
            int currentTeamSkill = skill[i] + skill[n - i - 1];

            // If any team's skill doesn't match the target, return -1
            if (currentTeamSkill != targetTeamSkill) {
                return -1;
            }

            // Calculate and add the chemistry of the current team
            totalChemistry += (long) skill[i] * (long) skill[n - i - 1];
        }

        return totalChemistry;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2.java`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2.java)

```java
import java.util.*;

public class Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2 {

    public long dividePlayers(int[] skill) {
        int n = skill.length;
        int totalSkill = 0;
        int[] skillFrequency = new int[2001];

        // Calculate total skill and skill frequency
        for (int playerSkill : skill) {
            totalSkill += playerSkill;
            skillFrequency[playerSkill]++;
        }

        // Check if total skill can be evenly distributed among teams
        if (totalSkill % (n / 2) != 0) {
            return -1;
        }

        int targetTeamSkill = totalSkill / (n / 2);
        long totalChemistry = 0;

        // Calculate total chemistry while verifying valid team formations
        for (int playerSkill : skill) {
            int partnerSkill = targetTeamSkill - playerSkill;

            // Check if a valid partner exists
            if (skillFrequency[partnerSkill] == 0) {
                return -1;
            }

            totalChemistry += (long) playerSkill * (long) partnerSkill;
            skillFrequency[partnerSkill]--;
        }

        // Return half of totalChemistry as each pair is counted twice
        return totalChemistry / 2;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3.java`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3.java)

```java
import java.util.*;

public class Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3 {

    public long dividePlayers(int[] skill) {
        int n = skill.length;
        int totalSkill = 0;
        Map<Integer, Integer> skillMap = new HashMap<>();

        // Calculate total skill and build frequency map
        for (int s : skill) {
            totalSkill += s;
            skillMap.put(s, skillMap.getOrDefault(s, 0) + 1);
        }

        // Check if total skill can be evenly distributed among teams
        if (totalSkill % (n / 2) != 0) {
            return -1;
        }

        int targetSkill = totalSkill / (n / 2);
        long totalChemistry = 0;

        // Iterate through unique skill values
        for (int currSkill : skillMap.keySet()) {
            int currFreq = skillMap.get(currSkill);
            int partnerSkill = targetSkill - currSkill;

            // Check if valid partner skill exists with matching frequency
            if (
                !skillMap.containsKey(partnerSkill) ||
                currFreq != skillMap.get(partnerSkill)
            ) {
                return -1;
            }

            // Calculate chemistry for all pairs with this skill
            totalChemistry +=
            (long) currSkill * (long) partnerSkill * (long) currFreq;
        }

        // Return half of total chemistry (as each pair is counted twice)
        return totalChemistry / 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2491_divide_players_into_teams_of_equal_skill/java/Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1Test.java)
- [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2491_divide_players_into_teams_of_equal_skill/java/Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2Test.java)
- [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2491_divide_players_into_teams_of_equal_skill/java/Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
