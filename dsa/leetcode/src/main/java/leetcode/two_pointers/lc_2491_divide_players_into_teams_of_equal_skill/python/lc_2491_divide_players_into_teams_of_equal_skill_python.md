[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2491 — Divide Players Into Teams of Equal Skill (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2491_divide_players_into_teams_of_equal_skill/Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1_test.py) · [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2491_divide_players_into_teams_of_equal_skill/Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2_test.py) · [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2491_divide_players_into_teams_of_equal_skill/Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1.py`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1.py)

```python
class Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach1:
    def dividePlayers(self, skill: List[int]) -> int:
        skill.sort()
        n = len(skill)
        total_chemistry = 0

        # Calculate the target sum
        target_team_skill = skill[0] + skill[-1]

        # Iterate through half of the array, pairing players from both ends
        for i in range(n // 2):
            # If any team's skill doesn't match the target, return -1
            if skill[i] + skill[-i - 1] != target_team_skill:
                return -1

            # Calculate and add the chemistry of the current team
            total_chemistry += skill[i] * skill[-i - 1]

        return total_chemistry
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2.py`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2.py)

```python
class Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach2:
    def dividePlayers(self, skill: List[int]) -> int:
        n = len(skill)
        total_skill = sum(skill)
        skill_frequency = [0] * 2001

        # Calculate total skill and skill frequency
        for player_skill in skill:
            skill_frequency[player_skill] += 1

        # Check if total skill can be evenly distributed among teams
        if total_skill % (n // 2) != 0:
            return -1

        target_team_skill = total_skill // (n // 2)
        total_chemistry = 0

        # Calculate total chemistry while verifying valid team formations
        for player_skill in skill:
            partner_skill = target_team_skill - player_skill

            # Check if a valid partner exists
            if skill_frequency[partner_skill] == 0:
                return -1

            # Calculate and add chemistry of the current pair
            total_chemistry += player_skill * partner_skill
            skill_frequency[partner_skill] -= 1

        # Return half of total_chemistry as each pair is counted twice
        return total_chemistry // 2
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3.py`](./Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3.py)

```python
class Solution2491_DividePlayersIntoTeamsOfEqualSkill_Approach3:
    def dividePlayers(self, skill: List[int]) -> int:
        n = len(skill)
        total_skill = sum(skill)

        # Check if total skill can be evenly distributed
        if total_skill % (n // 2) != 0:
            return -1

        target_skill = total_skill // (n // 2)
        skill_map = Counter(skill)
        total_chemistry = 0

        # Iterate through unique skill values
        for curr_skill, curr_freq in skill_map.items():
            partner_skill = target_skill - curr_skill

            # Check if valid partner skill exists with matching frequency
            if (
                partner_skill not in skill_map
                or curr_freq != skill_map[partner_skill]
            ):
                return -1

            # Calculate chemistry for all pairs with this skill
            total_chemistry += curr_skill * partner_skill * curr_freq

        # Return half of total chemistry (as each pair is counted twice)
        return total_chemistry // 2
```
