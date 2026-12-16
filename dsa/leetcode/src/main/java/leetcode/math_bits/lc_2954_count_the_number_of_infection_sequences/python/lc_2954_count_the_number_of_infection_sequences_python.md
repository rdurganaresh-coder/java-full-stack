[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2954 — Count the Number of Infection Sequences (Python)

## 📖 Problem Statement

You are given an integer `n` and an array `sick` sorted in increasing order, representing positions of infected people in a line of `n` people.

At each step, **one** uninfected person **adjacent** to an infected person gets infected. This process continues until everyone is infected.

An **infection sequence** is the order in which uninfected people become infected, excluding those initially infected.

Return the number of different infection sequences possible, modulo `10^9+7`.

**Example 1:**

**Input:** n = 5, sick = [0,4]

**Output:** 4

**Explanation:**

There is a total of 6 different sequences overall.

  * Valid infection sequences are `[1,2,3]`, `[1,3,2]`, `[3,2,1]` and `[3,1,2]`.
  * `[2,3,1]` and `[2,1,3]` are not valid infection sequences because the person at index 2 cannot be infected at the first step.



**Example 2:**

**Input:** n = 4, sick = [1]

**Output:** 3

**Explanation:**

There is a total of 6 different sequences overall.

  * Valid infection sequences are `[0,2,3]`, `[2,0,3]` and `[2,3,0]`.
  * `[3,2,0]`, `[3,0,2]`, and `[0,3,2]` are not valid infection sequences because the infection starts at the person at index 1, then the order of infection is 2, then 3, and hence 3 cannot be infected earlier than 2.



**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= sick.length <= n - 1`
  * `0 <= sick[i] <= n - 1`
  * `sick` is sorted in increasing order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2954_CountTheNumberOfInfectionSequences_test.py`](../../../../../../test/python/math_bits/lc_2954_count_the_number_of_infection_sequences/Solution2954_CountTheNumberOfInfectionSequences_test.py)

### 🐍 Python 1: Clean and easy solution - divide into segments (left, middle, right) — [`Solution2954_CountTheNumberOfInfectionSequences.py`](./Solution2954_CountTheNumberOfInfectionSequences.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
divide into segments
- left segment (where all healthy are to the left of the infected)
- middle segment (where healthy people are between 2 infected)
- right segment (where all healthy are to the right of the infected)

**Approach**

I'm too lazy to explain the approach in detail. Please use AI to explain it to u.
I would suggest using Deepseek, which explain it in a simpler manner.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-infection-sequences/solutions/7291462/)_

```python
class Solution2954_CountTheNumberOfInfectionSequences:
    def numberOfSequence(self, n: int, sick: List[int]) -> int:
        MOD = 10**9 + 7


        '''
        n = 8
        sick = [2, 5]
        0 1 2 3 4 5 6 7

        _ _ I _ _ I _ _ 

        '''

        #factorials
        fact = [1] * (n+1)
        for i in range(1, n+1):
            fact[i] = fact[i-1] * i    % MOD

        #print(fact)

        # n! / (r! * (n-r)!)
        def nCr(n_val, r_val):
            if r_val < 0 or r_val > n_val:
                return 0

            #return fact[n_val] // ( fact[r_val] * fact[n_val - r_val] )
            return fact[n_val] * pow(fact[r_val], MOD-2, MOD) % MOD * pow(fact[n_val - r_val], MOD-2, MOD) % MOD

        # sick.sort() <- it is given that it is already sorted
        res = 1 #number of infec sequences
        total_healthy = n - len(sick)

        # first segment (from o to first sick person)..... only 1 way
        if sick[0] > 0:
            gap = sick[0]
            res = res * nCr(total_healthy, gap)       % MOD
            total_healthy -= gap


        # sick = [2, 5]
        #   i     0. 1
        # middle segment (between 2 sick people)
        for i in range(1, len(sick)):
            gap = sick[i] - sick[i-1] - 1

            if gap > 0:
                res = res * nCr(total_healthy, gap)    % MOD
                res = res * (2**(gap - 1))             % MOD
                total_healthy -= gap


        # last segment (fron last sick to the end)
        if sick[-1] < n - 1:
            gap = n - sick[-1] - 1
            res = res * nCr(total_healthy, gap)          % MOD

        return res
```
