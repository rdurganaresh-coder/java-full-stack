[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2383 — Minimum Hours of Training to Win a Competition (Python)

## 📖 Problem Statement

You are entering a competition, and are given two **positive** integers `initialEnergy` and `initialExperience` denoting your initial energy and initial experience respectively.

You are also given two **0-indexed** integer arrays `energy` and `experience`, both of length `n`.

You will face `n` opponents **in order**. The energy and experience of the `i^th` opponent is denoted by `energy[i]` and `experience[i]` respectively. When you face an opponent, you need to have both **strictly** greater experience and energy to defeat them and move to the next opponent if available.

Defeating the `i^th` opponent **increases** your experience by `experience[i]`, but **decreases** your energy by `energy[i]`.

Before starting the competition, you can train for some number of hours. After each hour of training, you can **either** choose to increase your initial experience by one, or increase your initial energy by one.

Return _the**minimum** number of training hours required to defeat all _`n` _opponents_.

**Example 1:**
    
    
    **Input:** initialEnergy = 5, initialExperience = 3, energy = [1,4,3,2], experience = [2,6,3,1]
    **Output:** 8
    **Explanation:** You can increase your energy to 11 after 6 hours of training, and your experience to 5 after 2 hours of training.
    You face the opponents in the following order:
    - You have more energy and experience than the 0^th opponent so you win.
      Your energy becomes 11 - 1 = 10, and your experience becomes 5 + 2 = 7.
    - You have more energy and experience than the 1^st opponent so you win.
      Your energy becomes 10 - 4 = 6, and your experience becomes 7 + 6 = 13.
    - You have more energy and experience than the 2^nd opponent so you win.
      Your energy becomes 6 - 3 = 3, and your experience becomes 13 + 3 = 16.
    - You have more energy and experience than the 3^rd opponent so you win.
      Your energy becomes 3 - 2 = 1, and your experience becomes 16 + 1 = 17.
    You did a total of 6 + 2 = 8 hours of training before the competition, so we return 8.
    It can be proven that no smaller answer exists.
    

**Example 2:**
    
    
    **Input:** initialEnergy = 2, initialExperience = 4, energy = [1], experience = [3]
    **Output:** 0
    **Explanation:** You do not need any additional energy or experience to win the competition, so we return 0.
    

**Constraints:**

  * `n == energy.length == experience.length`
  * `1 <= n <= 100`
  * `1 <= initialEnergy, initialExperience, energy[i], experience[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach1_test.py`](../../../../../../test/python/arrays/lc_2383_minimum_hours_of_training_to_win_a_competition/Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach1_test.py) · [`Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2_test.py`](../../../../../../test/python/arrays/lc_2383_minimum_hours_of_training_to_win_a_competition/Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2_test.py) · [`Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach3_test.py`](../../../../../../test/python/arrays/lc_2383_minimum_hours_of_training_to_win_a_competition/Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach3_test.py)

### 🐍 Python 1: 2383. Minimum Hours of Training to Win a C... Time complexity: O(N + M), Space complexity: O(1) — [`Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach1.py`](./Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N + M)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/solutions/6171607/)_

```python
class Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach1:
    def minNumberOfHours(self, initial_energy, initial_experience, opponent_energies, opponent_experiences):
        last_opponent_energy = opponent_energies[-1]
        ret_val = last_opponent_energy + 1
        last_opponent_energy_index = len(opponent_energies) - 1
        i = last_opponent_energy_index - 1
        while (i >= 0):
            ret_val += opponent_energies[i]
            i -= 1
        ret_val -= initial_energy
        if (ret_val < 0):
            ret_val = 0

        curr_experience = initial_experience
        for i, opponent_experience in enumerate(opponent_experiences):
            if opponent_experience>=curr_experience:
                ret_val+=opponent_experience - curr_experience + 1
                curr_experience += opponent_experience - curr_experience + 1
            curr_experience += opponent_experience

        return ret_val
```

### 🐍 Python 2: Beats 100% — [`Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2.py`](./Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
find minimum energy required . then traverse experience array if experience required take minimum time as much as possible to gain sufficient experience
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(N)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/solutions/8412640/)_

```python
class Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach2:
    def minNumberOfHours(self, initialEnergy: int, initialExperience: int, energy: List[int], experience: List[int]) -> int:
        res=0
        val=sum(energy)+1-initialEnergy #find minimum energy that we required
        if val>0:
            res+=val

        for i in experience: #now calculate experience
            if i>=initialExperience: #if don't have sufficent experience take time for gain experience
                val=i-(initialExperience-1)
                res+=val
                initialExperience+=val
            initialExperience+=i

        return res
```

### 🐍 Python 3: Clean Linear Solution — [`Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach3.py`](./Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach3.py)

#### 📝 Explanation

**Shorter Version**

**Complexity**

- Time: $$O(n)$$
- Space: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/solutions/8356618/)_

```python
class Solution2383_MinimumHoursOfTrainingToWinACompetition_Approach3:
    def minNumberOfHours(self, myEn: int, myXp: int, opEn: List[int], opXp: List[int]) -> int:
        neededEn = neededXp = 0
        for i in range(len(opEn)):
            if myEn <= opEn[i]:
                neededEn += opEn[i] - myEn + 1
                myEn = opEn[i] + 1
            myEn -= opEn[i]
            if myXp <= opXp[i]:
                neededXp += opXp[i] - myXp + 1
                myXp = opXp[i] + 1
            myXp += opXp[i]
        return neededEn + neededXp
```
