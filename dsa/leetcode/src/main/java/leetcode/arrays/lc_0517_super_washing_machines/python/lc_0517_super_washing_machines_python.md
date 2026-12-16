[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #517 — Super Washing Machines (Python)

## 📖 Problem Statement

You have `n` super washing machines on a line. Initially, each washing machine has some dresses or is empty.

For each move, you could choose any `m` (`1 <= m <= n`) washing machines, and pass one dress of each washing machine to one of its adjacent washing machines at the same time.

Given an integer array `machines` representing the number of dresses in each washing machine from left to right on the line, return _the minimum number of moves to make all the washing machines have the same number of dresses_. If it is not possible to do it, return `-1`.

**Example 1:**
    
    
    **Input:** machines = [1,0,5]
    **Output:** 3
    **Explanation:**
    1st move:    1     0 <-- 5    =>    1     1     4
    2nd move:    1 <-- 1 <-- 4    =>    2     1     3
    3rd move:    2     1 <-- 3    =>    2     2     2
    

**Example 2:**
    
    
    **Input:** machines = [0,3,0]
    **Output:** 2
    **Explanation:**
    1st move:    0 <-- 3     0    =>    1     2     0
    2nd move:    1     2 --> 0    =>    1     1     1
    

**Example 3:**
    
    
    **Input:** machines = [0,2,0]
    **Output:** -1
    **Explanation:**
    It's impossible to make all three washing machines have the same number of dresses.
    

**Constraints:**

  * `n == machines.length`
  * `1 <= n <= 10^4`
  * `0 <= machines[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0517_SuperWashingMachines_Approach1_test.py`](../../../../../../test/python/arrays/lc_0517_super_washing_machines/Solution0517_SuperWashingMachines_Approach1_test.py) · [`Solution0517_SuperWashingMachines_Approach2_test.py`](../../../../../../test/python/arrays/lc_0517_super_washing_machines/Solution0517_SuperWashingMachines_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   divmod and accumulate   ||   T/S: 99% / 89% — [`Solution0517_SuperWashingMachines_Approach1.py`](./Solution0517_SuperWashingMachines_Approach1.py)

#### 📝 Explanation

Here's the plan:
1. We can arrive at the final state `arr = [n,n,n..,n]` (where`n`is the average of the elements of`machine`) if and only if`n*len(arr) == sum(machines)`). If not, we return -1.
2. If so, we revise the problem to a simpler, equivalent probem by decrementing each element in`machines`by`n`, which means the final state we seek becomes`arr = [0,0,0..,0]`. Now, one of two conditions will determine the minimum number of moves.
3. The first condition is to determine `max(machines)`. (Think about how many dresses must be removed from this machine to empty the machine, one per move.)
4. The second condtion is the greatest absolute value of any element of the prefix sum of`machines`. The number of moves to the right or left must exceed or equal num or -num, respectively. (Think about how many dresses must pass through this machine, one per move.)

Here's the code:

[https://leetcode.com/problems/super-washing-machines/submissions/1620441000/](https://leetcode.com/problems/super-washing-machines/submissions/1620441000/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*).

_Explanation source: [original post](https://leetcode.com/problems/super-washing-machines/solutions/3367678/)_

```python
class Solution0517_SuperWashingMachines_Approach1:
    def findMinMoves(self, machines: List[int]) -> int:

        ave, rem = divmod(sum(machines),len(machines))    # <– 1.
        if rem: return -1                                 #

        machines = [m - ave for m in machines]            # <– 2.

        return max(max(machines),                         # <– 3.
                   max(map(abs,(accumulate(machines)))))  # <– 4.
```

### 🐍 Python 2: Proof of the Optimal Solution — [`Solution0517_SuperWashingMachines_Approach2.py`](./Solution0517_SuperWashingMachines_Approach2.py)

#### 📝 Explanation

**Intuition**

This post is only concerned about the proof for the optimal solution. It is quite complex and comprised of several parts, but I have tried my best to break it down as simply as possible. I have also attached the optimal solution. This solution was inspired by: https://leetcode.com/problems/super-washing-machines/solutions/654317/explanation-proof-of-why-the-solution-wo-js8y/. I felt that solution skipped some crucial steps/left too many exercises for the reader. Gemini Pro was also used to organize the structure of the proof (naming variables, etc.)

---
**Proof**

**1. Definitions and Notation**

Let $N$ be the total number of machines. If the total number of dresses is not divisible by $N$, it is impossible to balance them, and we return -1. Otherwise, let $\text{avg}$ be the target number of dresses per machine.

**Imbalance ($\text{imbalance}[i]$)**

Let $\text{imbalance}[i] = \text{machines}[i] - \text{avg}$.

- If $\text{imbalance}[i] > 0$, machine $i$ has a **positive imbalance** and must eventually give away $\text{imbalance}[i]$ dresses.
- If $\text{imbalance}[i] < 0$, machine $i$ has a **negative imbalance** and must eventually receive $|\text{imbalance}[i]|$ dresses.

**Demarcation Lines / Boundaries ($D[i]$)**

Let $D[i]$ represent the net number of dresses that must pass across the boundary separating the left group (machines $0$ to $i$) and the right group (machines $i+1$ to $N-1$).

$$D[i] = \sum_{j=0}^{i} \text{imbalance}[j]$$

This is the prefix sum of the imbalance values.

- If $D[i] > 0$, exactly $D[i]$ dresses must cross this boundary **from left to right**.
- If $D[i] < 0$, exactly $|D[i]|$ dresses must cross **from right to left**.

**Directional Transfers ($L[i]$ and $R[i]$)**

- Let $L[i]$ be the net number of dresses machine $i$ must send to its **left** neighbor: $L[i] = -D[i-1]$
- Let $R[i]$ be the net number of dresses machine $i$ must send to its **right** neighbor: $R[i] = D[i]$

---

**2. The Target Lower Bound**

Let the maximum bottleneck be defined as the maximum of either a single machine's imbalance or a boundary's transfer requirement:

$$M = \max\left(\max_i \text{imbalance}[i],\ \max_i |D[i]|\right)$$

We claim that $M$ is the **exact minimum** number of moves required to balance all machines.

- Because a machine can only pass one dress at a time, an imbalance of $\text{imbalance}[i]$ requires at least $\text{imbalance}[i]$ steps.
- Because only one dress can pass across a specific boundary $D[i]$ at a time, crossing it requires at least $|D[i]|$ steps.

Therefore, $M$ is trivially the lower bound. To prove that $M$ is exactly the minimum (i.e., the lower bound is perfectly reachable), we must show that at each optimal time step, the overall bottleneck $M$ decreases by exactly 1.

---

**3. The Greedy Movement Policy**

At each time step, every machine with non-negative imbalance that has a pending transfer attempts to pass one dress in the required direction. This policy demonstrates that the lower bound $M$ is satisfiable — meaning it is always achievable in exactly $M$ steps.

**Algorithm for each time step:**

---

**4. Lemmas for Reachability**

**Lemma 1: The Imbalance Equality**

For every machine $i$, its imbalance is equal to the sum of its directional transfers:

$$\text{imbalance}[i] = L[i] + R[i]$$

**Proof:** Using the prefix sum definitions:

$$L[i] + R[i] = -D[i-1] + D[i] = -\sum_{j=0}^{i-1} \text{imbalance}[j] + \sum_{j=0}^{i} \text{imbalance}[j] = \text{imbalance}[i] \qquad \blacksquare$$

---

**Lemma 2: Imbalance Bottleneck Reduction**

If there is a machine where $\text{imbalance}[i] = M$, then its imbalance will strictly decrease by 1 in the current time step.

**Proof:** Let $\text{imbalance}[i] = M$. By Lemma 1, we establish that $M = L[i] + R[i]$.

First, we must prove that $L[i] \ge 0$ and $R[i] \ge 0$. Suppose, for the sake of contradiction, that $L[i] < 0$. This implies that $R[i] = M - L[i] > M$. Because $R[i] = D[i]$, this means $D[i] > M$, which directly contradicts our definition of $M$ as the absolute maximum of all boundaries and imbalances. The exact same contradiction arises if we assume $R[i] < 0$.

Therefore, it must be true that $L[i] \ge 0$ and $R[i] \ge 0$.

Because both directional requirements are non-negative and M > 0 (else all machines would be balanced), machine $i$ is not required to accept any net inflow from either side. By the greedy movement policy, machine $i$ will successfully pass a dress outward without receiving a new one. Consequently, its imbalance $\text{imbalance}[i]$ decreases by 1. $\blacksquare$

---

**Lemma 3: Alternating Signs Across Boundaries**

Suppose $|D[i]| = M$. Let $x \le i$ be the index of the nearest non-zero imbalance value to the left of the boundary, and $y > i$ be the index of the nearest non-zero imbalance value to the right. Then $\text{imbalance}[x]$ and $\text{imbalance}[y]$ must have alternating signs:

- If $D[i] > 0$: $\text{imbalance}[x] > 0$ and $\text{imbalance}[y] < 0$
- If $D[i] < 0$: $\text{imbalance}[x] < 0$ and $\text{imbalance}[y] > 0$

**Proof:** Assume for contradiction that $D[i] > 0$ and $\text{imbalance}[x] < 0$. Because $x$ is the nearest non-zero machine to the left, the boundary just before it, $D[x-1]$, would have to be strictly greater than $D[i]$. This contradicts the premise that $D[i]$ is the maximum boundary. The same logical contradiction applies to the right side. $\blacksquare$

---

**Lemma 4: Boundary Bottleneck Reduction**

If $|D[i]| = M$, the net transfer across boundary $i$ will decrease by 1 in the current time step.

**Proof:** Lemma 3 guarantees that the maximum boundary sits directly between a machine with positive imbalance (which needs to give) and a machine with negative imbalance (which needs to receive). Because the greedy movement policy directs the machine with positive imbalance to push a dress toward the machine with negative imbalance across this specific boundary, one dress will cross boundary $i$, and $|D[i]|$ will decrease by 1.

> **Note:** Any machines between $x$ and $y$ with $\text{imbalance}[i] = 0$ are still capable of passing a dress along. An imbalance value of 0 means the machine currently holds exactly $\text{avg}$ dresses, meaning it physically has at least one dress available to transfer.

**Ruling out the Troublesome Configuration:**
You may have just now thought of a configuration that may prevent us from reducing $|D[i]| = M$. This configuration occurs when a single machine simultaneously feeds two maximum boundaries. Such a configuration would look like this:

Suppose $D[i-1] = -M$ and $D[i] = M$ for some machine $i$. By Lemma 1:

$$\text{imbalance}[i] = L[i] + R[i] = -D[i-1] + D[i] = M + M = 2M$$

Since $2M > M$ (for $M > 0$), the imbalance of machine $i$ strictly exceeds the maximum boundary $M$. This directly contradicts the definition $M = \max(\max_i \text{imbalance}[i],\ \max_i |D[i]|)$.

Therefore, this troublesome configuration is mathematically impossible. We are always guaranteed to reduce the absolute maximum boundary by 1 in the current time step, even if there are multiple such boundaries. $\blacksquare$

---

**5. Conclusion**

We have shown that:

- If the bottleneck $M$ is driven by a machine's positive imbalance ($\text{imbalance}[i] = M$), **Lemma 2** guarantees $\text{imbalance}[i]$ decreases by 1.
- If the bottleneck is driven by a boundary transfer ($|D[i]| = M$), **Lemma 4** guarantees a dress crosses that boundary, decreasing the requirement by 1.

Since the maximum bottleneck is logically guaranteed to drop by exactly 1 at every valid time step, the lower bound $M$ is fully reachable. Therefore, the minimum number of moves to balance all machines is exactly:

$$\boxed{M = \max\left(\max_i \text{imbalance}[i],\ \max_i |D[i]|\right)}$$

_Explanation source: [original post](https://leetcode.com/problems/super-washing-machines/solutions/7636297/)_

```python
class Solution0517_SuperWashingMachines_Approach2:
    def findMinMoves(self, machines: List[int]) -> int:
        N = len(machines)
        total_sum = sum(machines)
        avg = total_sum // N

        if total_sum % N != 0:
            return -1

        imbalances = [machines[i] - avg for i in range(N)]

        res = float('-inf')
        D_i = 0
        for i in range(N):
            # account for the current boundary
            res = max(res, abs(D_i))

            # account for the current imbalance
            res = max(res, imbalances[i])

            # get the next boundary
            D_i += imbalances[i]

        return res
```
