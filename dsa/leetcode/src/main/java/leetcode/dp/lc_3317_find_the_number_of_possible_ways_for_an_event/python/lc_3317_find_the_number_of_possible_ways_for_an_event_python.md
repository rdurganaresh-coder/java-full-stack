[← Back to Dynamic Programming](../../README.md)

# 🧩 #3317 — Find the Number of Possible Ways for an Event (Python)

## 📖 Problem Statement

You are given three integers `n`, `x`, and `y`.

An event is being held for `n` performers. When a performer arrives, they are **assigned** to one of the `x` stages. All performers assigned to the **same** stage will perform together as a band, though some stages _might_ remain **empty**.

After all performances are completed, the jury will **award** each band a score in the range `[1, y]`.

Return the **total** number of possible ways the event can take place.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Note** that two events are considered to have been held **differently** if **either** of the following conditions is satisfied:

  * **Any** performer is _assigned_ a different stage.
  * **Any** band is _awarded_ a different score.



**Example 1:**

**Input:** n = 1, x = 2, y = 3

**Output:** 6

**Explanation:**

  * There are 2 ways to assign a stage to the performer.
  * The jury can award a score of either 1, 2, or 3 to the only band.



**Example 2:**

**Input:** n = 5, x = 2, y = 1

**Output:** 32

**Explanation:**

  * Each performer will be assigned either stage 1 or stage 2.
  * All bands will be awarded a score of 1.



**Example 3:**

**Input:** n = 3, x = 3, y = 4

**Output:** 684

**Constraints:**

  * `1 <= n, x, y <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1_test.py`](../../../../../../test/python/dp/lc_3317_find_the_number_of_possible_ways_for_an_event/Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1_test.py) · [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach2_test.py`](../../../../../../test/python/dp/lc_3317_find_the_number_of_possible_ways_for_an_event/Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach2_test.py) · [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach3_test.py`](../../../../../../test/python/dp/lc_3317_find_the_number_of_possible_ways_for_an_event/Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach3_test.py)

### 🐍 Python 1: [Python3] Sharing My Thought Process: From Brute Force to DP — [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1.py`](./Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1.py)

#### 📝 Explanation

I didn’t manage to get an AC within the time limit. After the competition ended, I checked the solution discussion and saw many solutions involving Stirling numbers. At that moment, I felt both confused and frustrated because I had never heard of Stirling numbers before (yet another new thing to learn...). However, my intuition told me that a straightforward DP approach should work. So here, I’d like to share my thought process—from my initial approach to how I gradually optimized my solution and eventually achieved an AC. I hope this can help other beginners like me.

---

**Approach 1 - Brute Force (TLE)**

When I first saw the problem, I had no idea where to start. My initial thought was to use a brute force approach, which was essentially a DFS that exhaustively explores every possible combination and calculates the number of possible events for each combination.

1. Build a function that takes two arguments: `performer` and `stages`.
	- `performer` is an `int` representing the current performer.
	- `stages` is a `set` containing the stages that already have performers.
2.	For each performer, assign the performer to possible stages and maintain the `stages` set correctly.
3.	At the end of the function (i.e., when `performer == n`), return `y ** len(stages)` (each stage can have `y` possible outcomes, and there are `len(stages)` stages).

**Complexity**

- Time complexity: $$O(x^n)$$

- Space complexity: $$O(n+x)$$

**Approach 2 - Recursive + Memo (MLE)**

> Update: Thanks @xmky for sharing `cache_clear()`, this solution works after adding this line before returning the result (see @xmky's comment below)

During the competition, I only managed to implement the above brute-force solution. After the contest ended, my first thought was to improve how I stored the states of the stages. This was crucial for enabling recursive + memoization techniques to save time. In fact, with a bit more thought, I realized that *which* stage has performers isn’t actually important; what matters is simply *how many* stages have performers. In the end, I only needed to multiply by the number of possible configurations.

1.	Build a function that takes two arguments: `performer` and `occupied_stages`.
	- `performer` is an `int` representing the current performer.
	- `occupied_stages` is an `int` representing the number of stages that already have a performer.
2.	For each performer, there are two possible options:
	1.	Assign the performer to an occupied stage. There are `occupied_stages` different stages to which the performer can be assigned, so the result is `recur(performer + 1, occupied_stages) * occupied_stages`.
	2.	Assign the performer to an empty stage. There are `x - occupied_stages` different stages available, so the result is `recur(performer + 1, occupied_stages + 1) * (x - occupied_stages)`.
3. Add these two posible options as the final result of the function.
4. Same as above, return `y ** len(stages)`.

**Complexity**

- Time complexity: $$O(n \times x)$$

- Space complexity: $$O(n \times x)$$

**Approach 3 - DP (Accepted)**

The recursive + memoization approach somehow resulted in MLE, which forced me to go a step further and write a DP solution. Fortunately, the state transition formula is easy to derive from the recursive solution, which helped in constructing the DP approach.

From the recursive solution, we can see that with each additional performer, the number of possibilities increases as follows:
`recur(performer + 1, occupied_stages) * occupied_stages + recur(performer + 1, occupied_stages + 1) * (x - occupied_stages)`.
This represents assigning the performer to an occupied stage plus assigning the performer to an empty stage.

To convert this into a common DP equation, we can define dp[p][s] as the number of ways to assign `p` performers with `s` occupied stages. Then, the state transition equation based on the recursive solution becomes:

$$dp[p][s] = dp[p - 1][s] \times s + dp[p - 1][s - 1] \times (x - (s - 1))$$

**Complexity**

- Time complexity: $$O(n \times x)$$

- Space complexity: $$O(n \times x)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/solutions/5904855/)_

```python
class Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1:
    def numberOfWays(self, n: int, x: int, y: int) -> int:
        MOD = 10 ** 9 + 7
        def bf(performer, stages):
            if performer == n:
                return y ** len(stages)
            res = 0
            for stage in range(x):
                if stage not in stages:
                    stages.add(stage)
                    res += bf(performer + 1, stages)
                    stages.remove(stage)
                else:
                    res += bf(performer + 1, stages)
            return res % MOD
        return bf(0, set())
```

### 🐍 Python 2: Factorial | Pseudocode | Readable — [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach2.py`](./Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach2.py)

#### 📝 Explanation

**Intuition**

To solve this problem, I used a dynamic programming approach with pre-computed factorials to handle large values. The idea is to calculate how performers can be grouped across available stages, while keeping track of scores using modular arithmetic to avoid overflow issues.

**Pseudocode**

**Complexity**

- Time complexity: Pre-computing factorials takes $$O(1000)$$, and filling the DP table takes $$O(performers * totalStages)$$. The overall complexity is manageable even for large inputs.

- Space complexity: The DP table requires $$O(performers * totalStages)$$ space.

**Concise**

**Performing Modular Arithmetic Where Necessary**

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/solutions/5960854/)_

```python
class Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach2:
    def __init__(self):
        # pre-computed factorial list
        self.factorial = [1]
        for i in range(1, 1000 + 1):
            self.factorial.append(self.factorial[i - 1] * i)

    def numberOfWays(self, performers: int, totalStages: int, scores: int) -> int:
        MOD = 1000000007

        groupings = [[0] * (totalStages + 1) for _ in range(performers + 1)]
        groupings[0][0] = 1
        for n in range(1, performers + 1):
            for i in range(1, totalStages + 1):
                # i denotes availableStages
                alone = groupings[n - 1][i - 1]
                notAlone = groupings[n - 1][i] * i
                groupings[n][i] = alone + notAlone

        events = 0
        for nonEmptyStages in range(1, totalStages + 1):
            combinations = comb(totalStages, nonEmptyStages)
            possibleScores = pow(scores, nonEmptyStages, MOD)
            peopleDivisions = groupings[performers][nonEmptyStages]
            events += (
                combinations
                * possibleScores
                * peopleDivisions
                * self.factorial[nonEmptyStages]
            )

        return events % MOD
```

### 🐍 Python 3: combinatorics — [`Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach3.py`](./Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/solutions/6510607/)_

```python
class Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach3:

    def __init__(self):
        self.tab = {}
        self.combs = {}

    def range_prod(self, i, j):
        if i == j:
            return i
        if (i, j) in self.combs:
            return self.combs[(i, j)]
        k = (i + j) >> 1
        q = self.range_prod(i, k)
        p = self.range_prod(k + 1, j)
        self.combs[(i, j)] = p * q
        return p * q 

    def binCoeff(self, n, k):
        if k > n // 2:
            k = n - k
        if k == 0:
            return 1
        if n < k or n < 0:
            return 0
        if k == 1:
            return n
        a = self.range_prod(n - k + 1, n)
        b = self.range_prod(1, k) 
        return (a // b) % (10 ** 9 + 7)

    def stirling(self, n: int, k: int) -> int:
        if k < 1 or n < 1:
            return 0
        if k == 1:
            return 1
        if (n, k) in self.tab:
            return self.tab[(n, k)]
        ans = self.stirling(n - 1, k - 1) + k * self.stirling(n - 1, k)
        ans %= (10 ** 9 + 7)
        self.tab[(n, k)] = ans
        return ans

    def numberOfWays(self, n: int, x: int, y: int) -> int:
        m = min(n, x)
        ans = 0
        for i in range(1, m + 1):
            a = (y ** i) % (10 ** 9 + 7)
            b = self.binCoeff(x, i)
            c = self.stirling(n, i)
            d = self.range_prod(1, i) % (10 ** 9 + 7)
            ans += a * b * c * d
            ans %= (10 ** 9 + 7)
        return ans
```
