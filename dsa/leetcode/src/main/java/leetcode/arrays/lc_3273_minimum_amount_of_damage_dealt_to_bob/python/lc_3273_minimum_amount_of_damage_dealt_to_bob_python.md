[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3273 — Minimum Amount of Damage Dealt to Bob (Python)

## 📖 Problem Statement

You are given an integer `power` and two integer arrays `damage` and `health`, both having length `n`.

Bob has `n` enemies, where enemy `i` will deal Bob `damage[i]` **points** of damage per second while they are _alive_ (i.e. `health[i] > 0`).

Every second, **after** the enemies deal damage to Bob, he chooses **one** of the enemies that is still _alive_ and deals `power` points of damage to them.

Determine the **minimum** total amount of damage points that will be dealt to Bob before **all** `n` enemies are _dead_.

**Example 1:**

**Input:** power = 4, damage = [1,2,3,4], health = [4,5,6,8]

**Output:** 39

**Explanation:**

  * Attack enemy 3 in the first two seconds, after which enemy 3 will go down, the number of damage points dealt to Bob is `10 + 10 = 20` points.
  * Attack enemy 2 in the next two seconds, after which enemy 2 will go down, the number of damage points dealt to Bob is `6 + 6 = 12` points.
  * Attack enemy 0 in the next second, after which enemy 0 will go down, the number of damage points dealt to Bob is `3` points.
  * Attack enemy 1 in the next two seconds, after which enemy 1 will go down, the number of damage points dealt to Bob is `2 + 2 = 4` points.



**Example 2:**

**Input:** power = 1, damage = [1,1,1,1], health = [1,2,3,4]

**Output:** 20

**Explanation:**

  * Attack enemy 0 in the first second, after which enemy 0 will go down, the number of damage points dealt to Bob is `4` points.
  * Attack enemy 1 in the next two seconds, after which enemy 1 will go down, the number of damage points dealt to Bob is `3 + 3 = 6` points.
  * Attack enemy 2 in the next three seconds, after which enemy 2 will go down, the number of damage points dealt to Bob is `2 + 2 + 2 = 6` points.
  * Attack enemy 3 in the next four seconds, after which enemy 3 will go down, the number of damage points dealt to Bob is `1 + 1 + 1 + 1 = 4` points.



**Example 3:**

**Input:** power = 8, damage = [40], health = [59]

**Output:** 320

**Constraints:**

  * `1 <= power <= 10^4`
  * `1 <= n == damage.length == health.length <= 10^5`
  * `1 <= damage[i], health[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3273_MinimumAmountOfDamageDealtToBob_test.py`](../../../../../../test/python/arrays/lc_3273_minimum_amount_of_damage_dealt_to_bob/Solution3273_MinimumAmountOfDamageDealtToBob_test.py)

### 🐍 Python 1: [Java/C++/Python] Sorting nlog(n) Solution with Proof — [`Solution3273_MinimumAmountOfDamageDealtToBob.py`](./Solution3273_MinimumAmountOfDamageDealtToBob.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The damage Bob takes is related to the time it takes him to kill each enemy. Let the damage per second dealt by each enemy be represented as $[..., d_i, ..., d_j, ...]$, and the time required to kill each enemy as $[..., t_i, ..., t_j, ...]$.

Consider two scenarios:
* Bob kills the i-th enemy first and the j-th enemy second. The total damage Bob takes in this case is:
$$t_id_i + (t_i + t_j)d_j + others = t_id_i + t_jd_j + others + t_id_j$$
* Bob kills the j-th enemy first and the i-th enemy second. The total damage Bob takes here is:
$$t_jd_j + (t_i + t_j)d_i + others = t_id_i + t_jd_j + others + t_jd_i$$

The only difference between the two scenarios is the last term. If $t_i d_j < t_jd_i$, then Bob should kill the i-th enemy first to minimize the total damege he will take, and vice versa.

**Approach**

<!-- Describe your approach to solving the problem. -->
Convert enemies' `health` into the time it takes Bob to kill them, and sort the indexes by $t_id_j$.

**Complexity**

- Time complexity: $$O(nlog(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Another Approach**

If you move terms of the equation $t_i d_j < t_jd_i$, you will get $\Large\frac {d_j}{t_j} < \frac{d_i}{t_i}$. That's why sorting $\Large\frac {d_i} {t_i}$ in descending order also works.

_Explanation source: [original post](https://leetcode.com/problems/minimum-amount-of-damage-dealt-to-bob/solutions/5715993/)_

```python
class Solution3273_MinimumAmountOfDamageDealtToBob:
    def minDamage(self, power: int, damage: list[int], health: list[int]) -> int:
        n = len(damage)
        for i in range(n):
            health[i] = (health[i] + power - 1) // power
        indexes = sorted(
            range(n),
            key=cmp_to_key(lambda i, j: health[i] * damage[j] - health[j] * damage[i]),
        )
        res = 0
        curTime = 0
        for i in indexes:
            curTime += health[i]
            res += curTime * damage[i]
        return res
```
