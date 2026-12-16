[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2162 — Minimum Cost to Set Cooking Time (Python)

## 📖 Problem Statement

A generic microwave supports cooking times for:

  * at least `1` second.
  * at most `99` minutes and `99` seconds.



To set the cooking time, you push **at most four digits**. The microwave normalizes what you push as four digits by **prepending zeroes**. It interprets the **first** two digits as the minutes and the **last** two digits as the seconds. It then **adds** them up as the cooking time. For example,

  * You push `9` `5` `4` (three digits). It is normalized as `0954` and interpreted as `9` minutes and `54` seconds.
  * You push `0` `0` `0` `8` (four digits). It is interpreted as `0` minutes and `8` seconds.
  * You push `8` `0` `9` `0`. It is interpreted as `80` minutes and `90` seconds.
  * You push `8` `1` `3` `0`. It is interpreted as `81` minutes and `30` seconds.



You are given integers `startAt`, `moveCost`, `pushCost`, and `targetSeconds`. **Initially** , your finger is on the digit `startAt`. Moving the finger above **any specific digit** costs `moveCost` units of fatigue. Pushing the digit below the finger **once** costs `pushCost` units of fatigue.

There can be multiple ways to set the microwave to cook for `targetSeconds` seconds but you are interested in the way with the minimum cost.

Return _the**minimum cost** to set_ `targetSeconds` _seconds of cooking time_.

Remember that one minute consists of `60` seconds.

**Example 1:**

![](../java/images/lc_2162_minimum_cost_to_set_cooking_time_img1.png)
    
    
    **Input:** startAt = 1, moveCost = 2, pushCost = 1, targetSeconds = 600
    **Output:** 6
    **Explanation:** The following are the possible ways to set the cooking time.
    - 1 0 0 0, interpreted as 10 minutes and 0 seconds.
      The finger is already on digit 1, pushes 1 (with cost 1), moves to 0 (with cost 2), pushes 0 (with cost 1), pushes 0 (with cost 1), and pushes 0 (with cost 1).
      The cost is: 1 + 2 + 1 + 1 + 1 = 6. This is the minimum cost.
    - 0 9 6 0, interpreted as 9 minutes and 60 seconds. That is also 600 seconds.
      The finger moves to 0 (with cost 2), pushes 0 (with cost 1), moves to 9 (with cost 2), pushes 9 (with cost 1), moves to 6 (with cost 2), pushes 6 (with cost 1), moves to 0 (with cost 2), and pushes 0 (with cost 1).
      The cost is: 2 + 1 + 2 + 1 + 2 + 1 + 2 + 1 = 12.
    - 9 6 0, normalized as 0960 and interpreted as 9 minutes and 60 seconds.
      The finger moves to 9 (with cost 2), pushes 9 (with cost 1), moves to 6 (with cost 2), pushes 6 (with cost 1), moves to 0 (with cost 2), and pushes 0 (with cost 1).
      The cost is: 2 + 1 + 2 + 1 + 2 + 1 = 9.
    

**Example 2:**

![](../java/images/lc_2162_minimum_cost_to_set_cooking_time_img2.png)
    
    
    **Input:** startAt = 0, moveCost = 1, pushCost = 2, targetSeconds = 76
    **Output:** 6
    **Explanation:** The optimal way is to push two digits: 7 6, interpreted as 76 seconds.
    The finger moves to 7 (with cost 1), pushes 7 (with cost 2), moves to 6 (with cost 1), and pushes 6 (with cost 2). The total cost is: 1 + 2 + 1 + 2 = 6
    Note other possible ways are 0076, 076, 0116, and 116, but none of them produces the minimum cost.
    

**Constraints:**

  * `0 <= startAt <= 9`
  * `1 <= moveCost, pushCost <= 10^5`
  * `1 <= targetSeconds <= 6039`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2162_MinimumCostToSetCookingTime_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2162_minimum_cost_to_set_cooking_time/Solution2162_MinimumCostToSetCookingTime_Approach1_test.py) · [`Solution2162_MinimumCostToSetCookingTime_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2162_minimum_cost_to_set_cooking_time/Solution2162_MinimumCostToSetCookingTime_Approach2_test.py)

### 🐍 Python 1: Minimum Cost to Set Cooking Time — [`Solution2162_MinimumCostToSetCookingTime_Approach1.py`](./Solution2162_MinimumCostToSetCookingTime_Approach1.py)

#### 📝 Explanation

**Intuition**

A cooking time is represented as `minutes × 60 + seconds`. Since the microwave allows the seconds part to exceed `59` (for example, `9:60` is interpreted as `600` seconds), a target time can have at most two valid representations:
- `(minutes, seconds)`
- `(minutes - 1, seconds + 60)`

For each valid representation, we simulate pressing the required digits while accounting for movement and push costs. The minimum cost among the valid representations is the answer.

**Approach**

1. Convert `targetSeconds` into `(minutes, seconds)` using `divmod`.
2. Generate the normal representation `(minutes, seconds)`.
3. If possible, also generate the alternative representation `(minutes - 1, seconds + 60)`.
4. For each representation:
   - Ensure both minutes and seconds are less than `100`.
   - Format it as a four-digit string (`MMSS`).
   - Remove leading zeros since they do not need to be entered.
   - Simulate typing the digits:
     - If the current finger position is different from the digit, add `moveCost`.
     - Add `pushCost` for every digit pressed.
5. Return the minimum cost among all valid representations.

**Complexity**

- **Time complexity:** `O(1)`
  - At most two representations are checked, and each requires pressing at most four digits.

- **Space complexity:** `O(1)`
  - Only a constant amount of extra space is used.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-set-cooking-time/solutions/8436008/)_

```python
class Solution2162_MinimumCostToSetCookingTime_Approach1:
    def minCostSetTime(self, startAt: int, moveCost: int, pushCost: int, targetSeconds: int) -> int:
        def cost(minutes, seconds):
            if not (0 <= minutes < 100 and 0 <= seconds < 100):
                return float("inf")

            digits = f"{minutes:02}{seconds:02}".lstrip("0")
            if not digits:
                digits = "0"

            pos = startAt
            total = 0

            for ch in digits:
                d = int(ch)
                if pos != d:
                    total += moveCost
                    pos = d
                total += pushCost

            return total

        minutes, seconds = divmod(targetSeconds, 60)

        ans = cost(minutes, seconds)

        if minutes > 0:
            ans = min(ans, cost(minutes - 1, seconds + 60))

        return ans
```

### 🐍 Python 2: [Python] 2 cases. No inf. No nested function — [`Solution2162_MinimumCostToSetCookingTime_Approach2.py`](./Solution2162_MinimumCostToSetCookingTime_Approach2.py)

#### 📝 Explanation

- Time complexity: O(1)
- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-set-cooking-time/solutions/8406349/)_

```python
class Solution2162_MinimumCostToSetCookingTime_Approach2:
    def minCostSetTime(self, startAt: int, moveCost: int, pushCost: int, targetSeconds: int) -> int:        
        min_cost: int | None = None
        minutes = targetSeconds // 60
        seconds = targetSeconds % 60
        for m, s in [(minutes, seconds), (minutes-1, seconds+60)]:
            if m < 0 or m > 99 or s < 0 or s > 99:
                continue
            cost = 0
            cur_d = startAt
            pushed = False
            for d in [m // 10, m % 10, s // 10, s % 10]:
                if d == 0 and not pushed:
                    continue
                if d != cur_d:
                    cost += moveCost
                    cur_d = d
                cost += pushCost
                pushed = True

            if min_cost is None or min_cost > cost:
                min_cost = cost

        return min_cost
```
