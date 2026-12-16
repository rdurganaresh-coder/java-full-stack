[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3494 — Find the Minimum Amount of Time to Brew Potions (Python)

## 📖 Problem Statement

You are given two integer arrays, `skill` and `mana`, of length `n` and `m`, respectively.

In a laboratory, `n` wizards must brew `m` potions _in order_. Each potion has a mana capacity `mana[j]` and **must** pass through **all** the wizards sequentially to be brewed properly. The time taken by the `i^th` wizard on the `j^th` potion is `time_ij = skill[i] * mana[j]`.

Since the brewing process is delicate, a potion **must** be passed to the next wizard immediately after the current wizard completes their work. This means the timing must be _synchronized_ so that each wizard begins working on a potion **exactly** when it arrives. ​

Return the **minimum** amount of time required for the potions to be brewed properly.

**Example 1:**

**Input:** skill = [1,5,2,4], mana = [5,1,4,2]

**Output:** 110

**Explanation:**

Potion Number | Start time | Wizard 0 done by | Wizard 1 done by | Wizard 2 done by | Wizard 3 done by  
---|---|---|---|---|---  
0 | 0 | 5 | 30 | 40 | 60  
1 | 52 | 53 | 58 | 60 | 64  
2 | 54 | 58 | 78 | 86 | 102  
3 | 86 | 88 | 98 | 102 | 110  
  
As an example for why wizard 0 cannot start working on the 1^st potion before time `t = 52`, consider the case where the wizards started preparing the 1^st potion at time `t = 50`. At time `t = 58`, wizard 2 is done with the 1^st potion, but wizard 3 will still be working on the 0^th potion till time `t = 60`.

**Example 2:**

**Input:** skill = [1,1,1], mana = [1,1,1]

**Output:** 5

**Explanation:**

  1. Preparation of the 0^th potion begins at time `t = 0`, and is completed by time `t = 3`.
  2. Preparation of the 1^st potion begins at time `t = 1`, and is completed by time `t = 4`.
  3. Preparation of the 2^nd potion begins at time `t = 2`, and is completed by time `t = 5`.



**Example 3:**

**Input:** skill = [1,2,3,4], mana = [1,2]

**Output:** 21

**Constraints:**

  * `n == skill.length`
  * `m == mana.length`
  * `1 <= n, m <= 5000`
  * `1 <= mana[i], skill[i] <= 5000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1_test.py`](../../../../../../test/python/arrays/lc_3494_find_the_minimum_amount_of_time_to_brew_potions/Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1_test.py) · [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2_test.py`](../../../../../../test/python/arrays/lc_3494_find_the_minimum_amount_of_time_to_brew_potions/Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2_test.py) · [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3_test.py`](../../../../../../test/python/arrays/lc_3494_find_the_minimum_amount_of_time_to_brew_potions/Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1.py`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1.py)

```python
class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1:
    def minTime(self, skill: List[int], mana: List[int]) -> int:
        n, m = len(skill), len(mana)
        times = [0] * n
        for j in range(m):
            cur_time = 0
            for i in range(n):
                cur_time = max(cur_time, times[i]) + skill[i] * mana[j]
            times[n - 1] = cur_time
            for i in range(n - 2, -1, -1):
                times[i] = times[i + 1] - skill[i + 1] * mana[j]
        return times[n - 1]
```

### 🐍 Python 2: Minimum Amount of Time Brew Potions | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2.py`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Each potion must pass through all wizards in order, and each wizard takes skill [ i ]  *  mana [ j ] time for potion j.
- Because potions must move synchronously through wizards.
- We simulate the process while ensuring that each wizard starts only when both they and the potion are ready.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Maintain an array done [ i ] where done [ i ] represents the time when wizard i finishes the last potion processed so far.
- For each potion j (from 0 to m-1):
  - Update the time for each wizard sequentially using:
     - done [ i + 1 ] = max ( done [ i + 1 ], done [ i ] ) + skill [ i ]  *  mana [ j ]
  - This ensures wizard i+1 starts only when both the previous wizard and potion are ready.
  - Then adjust backward to synchronize potion passing between wizards.
 - After processing all potions, done[n] gives the total minimum time required.
**Complexity**

- Time complexity: O (N*M)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/solutions/7260348/)_

```python
class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2:
    def minTime(self, skill: List[int], mana: List[int]) -> int:
        n, m = len(skill), len(mana)
        done = [0] * (n + 1)

        for j in range(m):
            for i in range(n):
                done[i + 1] = max(done[i + 1], done[i]) + mana[j] * skill[i]
            for i in range(n - 1, 0, -1):
                done[i] = done[i + 1] - mana[j] * skill[i]

        return done[n]
```

### 🐍 Python 3: Very Easy Intuitive Approach✅✅ || C++ || Java || Python — [`Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3.py`](./Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem can be visualized as a pipeline or an assembly line where `m` potions must be processed sequentially by `n` wizards. The completion time for any given step (wizard `i` finishing potion `j`) depends on two factors:
1.  When the wizard becomes free (after finishing potion `j-1`).
2.  When the potion arrives (after being finished by wizard `i-1`).

The wizard can only start at the later of these two times. This structure suggests a dynamic programming approach, where we build up the solution by calculating the completion time for each wizard-potion pair based on previous results.

**Approach**

This solution uses a space-optimized dynamic programming approach with a 1D vector `time` of size `n`, where `time[i]` stores the completion time for wizard `i`.

The algorithm iterates through each potion (`x` from the `mana` vector) and updates the `time` vector in two passes for each potion:

1.  **Forward Pass:** This pass calculates the finish times.
    * First, it updates the finish time for the first wizard (`time[0]`).
    * Then, it iterates from wizard `i = 1` to `n-1`. For each wizard, it calculates their finish time for the current potion. The start time is `max(time[i], time[i-1])`, which is the maximum of when the wizard is free (their finish time from the previous potion, `time[i]`) and when the current potion arrives (the finish time of the previous wizard for this potion, `time[i-1]`). The new finish time is this start time plus the work time `skill[i] * x`.

2.  **Backward Pass:** This pass is unconventional. It iterates backward from wizard `i = n-2` down to `0`.
    * It updates `time[i]` using the value of `time[i+1]` from the same forward pass. The operation `time[i] = time[i + 1] - skill[i + 1] * x` effectively calculates the start time of wizard `i+1` and stores it in `time[i]`. This overwrites the finish times calculated in the forward pass.

After iterating through all potions, the value in `time[n-1]` holds the final result.

**Complexity**

- Time complexity:
$$O(n \cdot m)$$
Where `n` is the number of wizards (`skill.size()`) and `m` is the number of potions (`mana.size()`). This is because we loop through `m` potions, and for each potion, we perform two passes of size `n`.

- Space complexity:
$$O(n)$$
We use one vector of size `n` to store the intermediate times.

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/solutions/7260640/)_

```python
class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3:
    def minTime(self, skill: list[int], mana: list[int]) -> int:
        n = len(skill)
        time = [0] * n

        for x in mana:
            time[0] = time[0] + skill[0] * x
            for i in range(1, n):
                time[i] = max(time[i], time[i - 1]) + skill[i] * x
            for i in range(n - 2, -1, -1):
                time[i] = time[i + 1] - skill[i + 1] * x

        return time[-1]
```
