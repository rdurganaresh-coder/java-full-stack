[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1103 — Distribute Candies to People (Python)

## 📖 Problem Statement

We distribute some number of `candies`, to a row of **`n = num_people`** people in the following way:

We then give 1 candy to the first person, 2 candies to the second person, and so on until we give `n` candies to the last person.

Then, we go back to the start of the row, giving `n + 1` candies to the first person, `n + 2` candies to the second person, and so on until we give `2 * n` candies to the last person.

This process repeats (with us giving one more candy each time, and moving to the start of the row after we reach the end) until we run out of candies. The last person will receive all of our remaining candies (not necessarily one more than the previous gift).

Return an array (of length `num_people` and sum `candies`) that represents the final distribution of candies.

**Example 1:**
    
    
    **Input:** candies = 7, num_people = 4
    **Output:** [1,2,3,1]
    **Explanation:**
    On the first turn, ans[0] += 1, and the array is [1,0,0,0].
    On the second turn, ans[1] += 2, and the array is [1,2,0,0].
    On the third turn, ans[2] += 3, and the array is [1,2,3,0].
    On the fourth turn, ans[3] += 1 (because there is only one candy left), and the final array is [1,2,3,1].
    

**Example 2:**
    
    
    **Input:** candies = 10, num_people = 3
    **Output:** [5,2,3]
    **Explanation:**
    On the first turn, ans[0] += 1, and the array is [1,0,0].
    On the second turn, ans[1] += 2, and the array is [1,2,0].
    On the third turn, ans[2] += 3, and the array is [1,2,3].
    On the fourth turn, ans[0] += 4, and the final array is [5,2,3].
    

**Constraints:**

  * 1 <= candies <= 10^9
  * 1 <= num_people <= 1000

---

## 🐍 Python Solutions

**Python tests:** [`Solution1103_DistributeCandiesToPeople_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1103_distribute_candies_to_people/Solution1103_DistributeCandiesToPeople_Approach1_test.py) · [`Solution1103_DistributeCandiesToPeople_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1103_distribute_candies_to_people/Solution1103_DistributeCandiesToPeople_Approach2_test.py)

### 🐍 Python 1: Beats 100% | Closed-Form Triangular Decomposition and Vectorized Arithmetic Progression — [`Solution1103_DistributeCandiesToPeople_Approach1.py`](./Solution1103_DistributeCandiesToPeople_Approach1.py)

#### 📝 Explanation

**Intuition**

In LeetCode 1103 (Distribute Candies to People), candies are distributed sequentially as $1, 2, 3, \dots$ across $n = \text{num\_people}$ positions until the supply $C = \text{candies}$ is exhausted.

Simulating the distribution turn by turn requires $\mathcal{O}(\sqrt{C})$ iterations. Instead, we can decouple the total gift count into complete arithmetic progression rounds plus a single partial round using closed-form integer arithmetic and vectorized array evaluation:

1. **Triangular Bound**: Solve $\frac{k(k+1)}{2} \le C$ via exact integer square root (`math.isqrt`) to find the total number of full steps $k$ and the exact leftover candies $R$.
2. **Complete Rounds as an Arithmetic Series**: Across $q = \lfloor k / n \rfloor$ complete passes, each person's gifts form an arithmetic progression with common difference $d = n$.
3. **Partial Round Correction**: Add one additional progression term to the first $r = k \bmod n$ people and assign the remainder $R$ to position $r$.

**Mathematical Formulation**

**Complete Steps ($k$) and Remainder ($R$)**

The sum of the first $k$ positive integers is the $k$-th triangular number $T_k = \frac{k(k + 1)}{2}$. Finding the largest integer $k$ such that $T_k \le C$ corresponds to solving $k^2 + k - 2C \le 0$:

$$
\begin{aligned}
k = \left\lfloor \frac{-1 + \sqrt{1 + 8C}}{2} \right\rfloor, \qquad R = C - \frac{k(k + 1)}{2}
\end{aligned}
$$

Using `math.isqrt(1 + 8 * candies)` computes $k$ in $\mathcal{O}(1)$ with exact integer precision—avoiding floating-point rounding errors for $C \le 10^9$.

**Vectorized Arithmetic Series for Full Rounds**

Decompose $k = q \cdot n + r$ with $0 \le r < n$. During the $q$ full rounds, person $i \in \{0, 1, \dots, n-1\}$ receives gifts $(i + 1), (i + 1 + n), \dots, (i + 1 + (q - 1)n)$. Summing this $q$-term arithmetic progression gives:

$$
\begin{aligned}
\text{Base}_i = q(i + 1) + n \frac{q(q - 1)}{2}
\end{aligned}
$$

**Partial $(q + 1)$-th Round**

For the remaining $r$ complete gifts and leftover $R$:

- Indices $0 \le i < r$: Receive the next progression term $q \cdot n + (i + 1)$.
- Index $i = r$: Receives the remaining $R$ candies (when $R > 0$).
- Indices $i > r$: Receive $0$ additional candies.

**Complexity**

- **Time complexity**: $\mathcal{O}(n)$, where $n = \text{num\_people} \le 1000$. Computing $k$, $R$, $q$, and $r$ takes $\mathcal{O}(1)$ time, and evaluating the distribution across the output array requires a single vectorized pass of length $n$—completely independent of candies ($C \le 10^9$).

- **Space complexity**: $\mathcal{O}(n)$ for the index and output arrays ($\mathcal{O}(1)$ auxiliary space beyond the required output).

_Explanation source: [original post](https://leetcode.com/problems/distribute-candies-to-people/solutions/8631360/)_

```python
import math
from typing import List
import numpy as np

class Solution1103_DistributeCandiesToPeople_Approach1:
    def distributeCandies(self, candies: int, num_people: int) -> list[int]:
        k = (math.isqrt(1 + 8 * candies) - 1) // 2
        remainder = candies - k * (k + 1) // 2
        q, r = divmod(k, num_people)

        idx = np.arange(1, num_people + 1, dtype=np.int64)
        ans = q * idx + num_people * q * (q - 1) // 2

        if r > 0:
            ans[:r] += q * num_people + idx[:r]
        if remainder > 0:
            ans[r] += remainder

        return ans.tolist()
```

### 🐍 Python 2: python3 — [`Solution1103_DistributeCandiesToPeople_Approach2.py`](./Solution1103_DistributeCandiesToPeople_Approach2.py)

```python
class Solution1103_DistributeCandiesToPeople_Approach2:
    def distributeCandies(self, candies: int, num_people: int) -> List[int]:
        # create an array of size num_people and initialize it with 0
        list_people = [0] * num_people

        # starting value
        index = 1

        # iterate until the number of candies are more than 0
        while candies > 0:

            # if candies are more than index value, add the index value to the location 
            if candies > index:
                # we are using mod operation by the num_people to locate the index of the array
                # we are subtracting by 1 because the array index starts at 0
                list_people[(index - 1) % num_people] += index
            else:
                # if candies are less than index value, add all remaining candies to location
                list_people[(index - 1) % num_people] += candies

            # subtract the candies with index values
            candies -= index

            # increment the index values
            index += 1

        # return the resultant array
        return(list_people)
```
