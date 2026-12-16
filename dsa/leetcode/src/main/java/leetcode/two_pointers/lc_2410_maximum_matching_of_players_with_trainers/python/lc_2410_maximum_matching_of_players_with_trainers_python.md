[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2410 — Maximum Matching of Players With Trainers (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `players`, where `players[i]` represents the **ability** of the `i^th` player. You are also given a **0-indexed** integer array `trainers`, where `trainers[j]` represents the **training capacity** of the `j^th` trainer.

The `i^th` player can **match** with the `j^th` trainer if the player's ability is **less than or equal to** the trainer's training capacity. Additionally, the `i^th` player can be matched with at most one trainer, and the `j^th` trainer can be matched with at most one player.

Return _the**maximum** number of matchings between _`players` _and_`trainers` _that satisfy these conditions._

**Example 1:**
    
    
    **Input:** players = [4,7,9], trainers = [8,2,5,8]
    **Output:** 2
    **Explanation:**
    One of the ways we can form two matchings is as follows:
    - players[0] can be matched with trainers[0] since 4 <= 8.
    - players[1] can be matched with trainers[3] since 7 <= 8.
    It can be proven that 2 is the maximum number of matchings that can be formed.
    

**Example 2:**
    
    
    **Input:** players = [1,1,1], trainers = [10]
    **Output:** 1
    **Explanation:**
    The trainer can be matched with any of the 3 players.
    Each player can only be matched with one trainer, so the maximum answer is 1.
    

**Constraints:**

  * `1 <= players.length, trainers.length <= 10^5`
  * `1 <= players[i], trainers[j] <= 10^9`



**Note:** This question is the same as [ 445: Assign Cookies.](https://leetcode.com/problems/assign-cookies/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2410_maximum_matching_of_players_with_trainers/Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1_test.py) · [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2410_maximum_matching_of_players_with_trainers/Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2_test.py) · [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2410_maximum_matching_of_players_with_trainers/Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1.py`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1.py)

```python
class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1:
    def matchPlayersAndTrainers(
        self, players: List[int], trainers: List[int]
    ) -> int:
        players.sort()
        trainers.sort()
        m, n = len(players), len(trainers)
        i = j = count = 0

        while i < m and j < n:
            while j < n and players[i] > trainers[j]:
                j += 1
            if j < n:
                count += 1
            i += 1
            j += 1

        return count
```

### 🐍 Python 2: (Radix) sort +2 pointers vs binary search|C++8ms|Py3|C 100% — [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2.py`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
sort both arrays then use Greedy 2-pointer
For large jump, binary search is used, but with less performance.

If the sorting part is using radix sort, the elapsed time can be reduced to 8ms.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. sort both vector `p` & `t` of length `n`  and `m`; this part can be used other better sorting method.
2. Initialize `match=0`
3. Proceed 2-pointer method to find the `match` as follows

4. return `match`
5. for larger jump `while(j<m && t[j]<pi) j++;` can be replaced by the following one using binary search for which the performance is however not improved

6. Python code is made in the 1st approach
7. Radix sort is applied with 256 buckets which overkills. An array with max=`1e9` needs 4 rounds to do the task for sorting.
8. LC have C and C++ different compilers(C uses GCC compiler). An implementation using radix sort for C code is done which beats 100%
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n+ m\log m)\to O(n+m) $
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|sort|)$
**Code||C++ 24ms beats 90%|Py3 75ms**

**2nd approach add binary search|31ms**

**3rd approach radix sort etc|C++ 8ms|C 15ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/maximum-matching-of-players-with-trainers/solutions/6951224/)_

```python
class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach2:
    def matchPlayersAndTrainers(self, p: List[int], t: List[int]) -> int:
        p.sort()
        t.sort()
        m, match, j=len(t), 0, 0
        for i, pi in enumerate(p):
            while j<m and t[j]<pi: j+=1
            if j<m:
                j+=1
                match+=1
        return match
```

### 🐍 Python 3:  Greedy + Two Pointer Approach || Stack Approach || Threads Hack || Beats 100%  — [`Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3.py`](./Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3.py)

#### 📝 Explanation

---
You are given two 0-indexed integer arrays:

- $players[i]$ representing the ability of the *i-th* player
- $trainers[j]$ representing the training capacity of the *j-th* trainer

Each player can be matched with at most one trainer, and each trainer with at most one player.

A valid match satisfies:

$$
\begin{aligned}
\text{players}[i] ≤ \text{trainers}[j]
\end{aligned}
$$
Return the maximum number of valid matchings.

---

$\textbf{APPROACH 1: GREEDY || TWO-POINTER}$
1. Sort both arrays in ascending order:
   - sorting ensures minimal player abilities are compared with minimal adequate trainer capacities, optimizing match usage.

2. Initialize:
   - $i = 0 →$ index for players
   - $j = 0 →$ index for trainers
   - $count = 0 →$ counter for valid matches

3. Traverse using two pointers:
   - If $players[i] ≤ trainers[j]$: valid match found
     - Increment all: $i$, $j$, and $count$
   - Else:
     - Trainer cannot match this player → move to next: incremaent $j$

4. Terminate loop when either pointer reaches the end of its respective array.

5. Return the counter $count$.

---
Time Complexity $O((n + m) \log(n + m))$

Space Complexity $$O(1)$$

---

$\textbf{SAMPLE RUN:}$

$\text{Input:}$

$\text{Sorting:}$

$\text{Matching:}$

| Player | Trainer | Match? | Explanation     |
|--------|---------|--------|-----------------|
|   4    |    2    |   ❌    | 4 > 2           |
|   4    |    5    |   ✅    | 4 ≤ 5           |
|   7    |    8    |   ✅    | 7 ≤ 8           |
|   9    |    8    |   ❌    | 9 > 8           |

$\text{Total:}$ `2`

---

**BONUS: TO ACHIEVE 100%, HERE IS THE THREADED VERSION**

> I saw this in the submissions. You can do this trick for Java and CPP

---

$\textbf{APPROACH 2: BUILT-IN STACK (INPUT DESTRUCTION)}$

> Only Efficient for languages with builtin stack:

POINTERS CAN BE CONFUSING... SO WHY NOT USE STACKS?

---
Time Complexity $O((n + m) \log(n + m))$

Space Complexity $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-matching-of-players-with-trainers/solutions/6950902/)_

```python
class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3:
    def matchPlayersAndTrainers(self, players: List[int], trainers: List[int]) -> int:
        players.sort()
        trainers.sort()
        i = j = count = 0
        while i < len(players) and j < len(trainers):
            if players[i] <= trainers[j]:
                i += 1
                count += 1
            j += 1
        return count
```
