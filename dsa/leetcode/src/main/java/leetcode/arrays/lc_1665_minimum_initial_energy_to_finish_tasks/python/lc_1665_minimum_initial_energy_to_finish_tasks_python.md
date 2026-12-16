[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1665 — Minimum Initial Energy to Finish Tasks (Python)

## 📖 Problem Statement

You are given an array `tasks` where `tasks[i] = [actual_i, minimum_i]`:

  * `actual_i` is the actual amount of energy you **spend to finish** the `i^th` task.
  * `minimum_i` is the **minimum** amount of energy you **require to begin** the `i^th` task.



For example, if the task is `[10, 12]` and your current energy is 11, you cannot start this task. However, if your current energy is 13, you can complete this task, and your energy will be 3 after finishing it.

You can finish the tasks in **any order** you like.

Return the **minimum** initial amount of energy you will need to finish all the tasks.

**Example 1:**
    
    
    **Input:** tasks = [[1,2],[2,4],[4,8]]
    **Output:** 8
    **Explanation:**
    Starting with 8 energy, we finish the tasks in the following order:
        - 3rd task. Now energy = 8 - 4 = 4.
        - 2nd task. Now energy = 4 - 2 = 2.
        - 1st task. Now energy = 2 - 1 = 1.
    Notice that even though we have leftover energy, starting with 7 energy does not work because we cannot do the 3rd task.

**Example 2:**
    
    
    **Input:** tasks = [[1,3],[2,4],[10,11],[10,12],[8,9]]
    **Output:** 32
    **Explanation:**
    Starting with 32 energy, we finish the tasks in the following order:
        - 1st task. Now energy = 32 - 1 = 31.
        - 2nd task. Now energy = 31 - 2 = 29.
        - 3rd task. Now energy = 29 - 10 = 19.
        - 4th task. Now energy = 19 - 10 = 9.
        - 5th task. Now energy = 9 - 8 = 1.

**Example 3:**
    
    
    **Input:** tasks = [[1,7],[2,8],[3,9],[4,10],[5,11],[6,12]]
    **Output:** 27
    **Explanation:**
    Starting with 27 energy, we finish the tasks in the following order:
        - 5th task. Now energy = 27 - 5 = 22.
        - 2nd task. Now energy = 22 - 2 = 20.
        - 3rd task. Now energy = 20 - 3 = 17.
        - 1st task. Now energy = 17 - 1 = 16.
        - 4th task. Now energy = 16 - 4 = 12.
        - 6th task. Now energy = 12 - 6 = 6.
    

**Constraints:**

  * `1 <= tasks.length <= 10^5`
  * `1 <= actual_​i <= minimum_i <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach1_test.py`](../../../../../../test/python/arrays/lc_1665_minimum_initial_energy_to_finish_tasks/Solution1665_MinimumInitialEnergyToFinishTasks_Approach1_test.py) · [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach2_test.py`](../../../../../../test/python/arrays/lc_1665_minimum_initial_energy_to_finish_tasks/Solution1665_MinimumInitialEnergyToFinishTasks_Approach2_test.py) · [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach3_test.py`](../../../../../../test/python/arrays/lc_1665_minimum_initial_energy_to_finish_tasks/Solution1665_MinimumInitialEnergyToFinishTasks_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach1.py`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach1.py)

```python
class Solution1665_MinimumInitialEnergyToFinishTasks_Approach1:
    def minimumEffort(self, tasks: List[List[int]]) -> int:
        tasks.sort(key=lambda x: x[1] - x[0])
        ans = 0
        for task in tasks:
            ans = max(ans + task[0], task[1])
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach2.py`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach2.py)

```python
class Solution1665_MinimumInitialEnergyToFinishTasks_Approach2:
    def minimumEffort(self, tasks: List[List[int]]) -> int:
        tasks.sort(key=lambda x: x[1] - x[0], reverse=True)
        ans = 0
        remain = 0
        for task in tasks:
            if remain <= task[1]:
                ans += task[1] - remain
            remain = max(task[1] - task[0], remain - task[0])
        return ans
```

### 🐍 Python 3: Simple Logical Explanation | Greedy | Sorting | Binary Search — [`Solution1665_MinimumInitialEnergyToFinishTasks_Approach3.py`](./Solution1665_MinimumInitialEnergyToFinishTasks_Approach3.py)

#### 📝 Explanation

**Minimimum Initial Resouces Problem**

- Given tasks that each require a minimum resource level $before$ they can start and consume resources upon completion:
  -  We determine the smallest initial amount needed at the beginning.

---

Coming up with the solution is not immediately intuitive, even though the implementation of the algorithm itself is simple and straightforward.

To better understand the logic behind this problem, let’s start with a simple real-life analogy.

---

**Scenario: Shopping Errands**

We have a single debit card. Each store has two rules:

- $At~least$ a certain $threshold$ balance to enter the store.
- The $actual$ amount spent in that store drains a fixed amount from the remaining balance.

We want to find the minimum $starting~balance$ to complete all errands in the $optimal~order$ without being turned away at any store.

<div align = center>

</div>

---

**Optimal Order**

To shop in optimal order, we greedily prioritize stores where the potential $leftover~balance$ is high:

$$
\begin{aligned}
(leftover~balance = threshold - actual)
\end{aligned}
$$

- If we exit a store with a high remaining balance:
  - we can go to the next store and still possibly meet its high threshold.
- Thus, visiting the stores in order from high to low $leftover~balance$ is optimal.

<div align = center>

</div>

---

**Runnning the Errand**

We don't know the minimum initial amount needed yet, so let's assume a $starting~balance$ of $0$.

But in order to enter the first store, we must have a starting balance of at least $80$ dollars.

<div align=center>

</div>

---
For the next shop, our current $balance$ is more than enough to meet the threshold.

Thus, we can enter the store:

<div align=center>

</div>

---

If the $leftover~balance$ does not reach the threshold for the next store:
- We make a loan of the exact amount needed to reach the threshold, and enter the store.

<div align=center>

</div>

---

<div align=center>

</div>

---

For the final store, the balance is not enough to enter, so we need to take another loan.

<div align=center>

</div>

---

**Minimum Initial Resource**

If we consolidate the amount from the $assumed~starting~balance$ (required in the first store) and all the $loans$, we can determine the actual $minimum~initial~money$ needed to finish all the store errands:

$$
\begin{aligned}
min &= starting~amount + loan\\
 &= \$80 + \$33\\
min &= \boxed{\$113}\\
\end{aligned}
$$

Next time, if we do  the exact same errand, we can avoid taking any loans by simply starting with this amount.

---

**Binary Search on Answer**

What if we manually try every possible value and test which one gives a valid minimum?

Recall that when the $leftover~balance$ is less than the $current~threshold$, we are forced to take a loan.

<div align=center>

</div>

This means our assumed initial amount is not enough, or $invalid$.

Thus, we will abandon this task and restart with a larger initial value until we find the solution.

---

**Streamlined Code**

As explained in the <a href="https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/editorial/?envType=daily-question&envId=2026-05-12">Editorial</a>:

**Time Complexity:** $O(n \log n)$
**Space Complexity:** $O(1) \rightarrow O(\log n)$

**PLEASE UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/solutions/8196881/)_

```python
class Solution1665_MinimumInitialEnergyToFinishTasks_Approach3:
    def minimumEffort(self, shop: list[list[int]]) -> int:
        shop.sort(key=lambda x: x[1] - x[0], reverse=True)

        def test(bal):
            for cost, thresh in shop:
                if bal < thresh:
                    return False
                bal -= cost
            return True

        return bisect.bisect_left(range(10**9 + 1), True, key=test)
```
