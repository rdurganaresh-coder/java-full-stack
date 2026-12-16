[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3457 — Eat Pizzas! (Python)

## 📖 Problem Statement

You are given an integer array `pizzas` of size `n`, where `pizzas[i]` represents the weight of the `i^th` pizza. Every day, you eat **exactly** 4 pizzas. Due to your incredible metabolism, when you eat pizzas of weights `W`, `X`, `Y`, and `Z`, where `W <= X <= Y <= Z`, you gain the weight of only 1 pizza!

  * On **odd-numbered** days **(1-indexed)** , you gain a weight of `Z`.
  * On **even-numbered** days, you gain a weight of `Y`.



Find the **maximum** total weight you can gain by eating **all** pizzas optimally.

**Note** : It is guaranteed that `n` is a multiple of 4, and each pizza can be eaten only once.

**Example 1:**

**Input:** pizzas = [1,2,3,4,5,6,7,8]

**Output:** 14

**Explanation:**

  * On day 1, you eat pizzas at indices `[1, 2, 4, 7] = [2, 3, 5, 8]`. You gain a weight of 8.
  * On day 2, you eat pizzas at indices `[0, 3, 5, 6] = [1, 4, 6, 7]`. You gain a weight of 6.



The total weight gained after eating all the pizzas is `8 + 6 = 14`.

**Example 2:**

**Input:** pizzas = [2,1,1,1,1,1,1,1]

**Output:** 3

**Explanation:**

  * On day 1, you eat pizzas at indices `[4, 5, 6, 0] = [1, 1, 1, 2]`. You gain a weight of 2.
  * On day 2, you eat pizzas at indices `[1, 2, 3, 7] = [1, 1, 1, 1]`. You gain a weight of 1.



The total weight gained after eating all the pizzas is `2 + 1 = 3.`

**Constraints:**

  * `4 <= n == pizzas.length <= 2 * 10^5`
  * `1 <= pizzas[i] <= 10^5`
  * `n` is a multiple of 4.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3457_EatPizzas_Approach1_test.py`](../../../../../../test/python/arrays/lc_3457_eat_pizzas/Solution3457_EatPizzas_Approach1_test.py) · [`Solution3457_EatPizzas_Approach2_test.py`](../../../../../../test/python/arrays/lc_3457_eat_pizzas/Solution3457_EatPizzas_Approach2_test.py) · [`Solution3457_EatPizzas_Approach3_test.py`](../../../../../../test/python/arrays/lc_3457_eat_pizzas/Solution3457_EatPizzas_Approach3_test.py)

### 🐍 Python 1: Super Simple Approch ✅ | 100% Beats 🔥 | C++ | Java | Python | Js — [`Solution3457_EatPizzas_Approach1.py`](./Solution3457_EatPizzas_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

We need to **maximize** the total weight gained while eating pizzas 🍕 optimally. Since we eat exactly **4 pizzas per day**, we only gain the weight of the **heaviest** (`Z`) on **odd-numbered** days and the **second heaviest** (`Y`) on **even-numbered** days.
Sorting the array 📊 helps us efficiently select the required pizzas.

**🚀 Approach**

1. **🔢 Sort the Array:**
   - Sorting 📊 allows us to easily pick the **heaviest** and **second heaviest** pizzas from each group of four.

2. **📆 Count the Number of Days (`m`):**
   - Since `n` is always a multiple of 4, `m = n / 4` gives the **total number of days**.

3. **📊 Divide Days into Odd and Even Counts:**
   - The number of **odd days** = `(m + 1) / 2`
   - The number of **even days** = `m - odd_days`

4. **🍕 Select Pizzas for Odd and Even Days:**
   - On **odd days**, pick the **heaviest** pizza (`Z`) available.
   - On **even days**, pick the **second heaviest** pizza (`Y`) available.

5. **➕ Compute Maximum Weight Gained:**
   - Iterate through the sorted array from the largest element downward, adding the correct values to the total sum.

**⏳ Complexity**

- **⏱ Time Complexity:**
  - Sorting the array takes **O(n log n)**.
  - Selecting pizzas takes **O(n)**.
  - Overall complexity: **O(n log n)**.

- **💾 Space Complexity:**
  - Since we use only a few extra variables, the space complexity is **O(1)**.

_Explanation source: [original post](https://leetcode.com/problems/eat-pizzas/solutions/6427748/)_

```python
from typing import List

class Solution3457_EatPizzas_Approach1:
    def maxWeight(self, p: List[int]) -> int:
        p.sort()  # 🔢 Sort the pizzas in ascending order 🍕
        n = len(p)
        m = n // 4  # 📆 Total number of days (each day we eat 4 pizzas)
        odd = (m + 1) // 2  # 🔵 Number of odd days
        even = m - odd  # 🟢 Number of even days

        total_weight = 0
        l = n - 1  # 🔙 l points to the last element

        # 🔵 On odd days, we gain the weight of the heaviest pizza in the set of 4
        for _ in range(odd):
            total_weight += p[l]  # 🍕 Pick the largest pizza
            l -= 1  # ⬅ Move left

        # 🟢 On even days, we gain the weight of the second heaviest pizza in the set of 4
        for _ in range(even):
            l -= 1  # ⏩ Skip third largest pizza
            total_weight += p[l]  # 🍕 Gain the weight of the second largest pizza
            l -= 1  # ⬅ Move left again

        return total_weight  # 🔢 Return maximum weight gained 🎯
```

### 🐍 Python 2: Python3 || 9 lines,  odds then evens     || T/S: 78% / 82% — [`Solution3457_EatPizzas_Approach2.py`](./Solution3457_EatPizzas_Approach2.py)

#### 📝 Explanation

[https://leetcode.com/problems/eat-pizzas/submissions/1545295645/](https://leetcode.com/problems/eat-pizzas/submissions/1545295645/)

I could be wrong, but I think that time complexity is *O*(*N* log *N*) and space complexity is *O*(1), in which *N* ~ `len(pizzas)`.

_Explanation source: [original post](https://leetcode.com/problems/eat-pizzas/solutions/6430399/)_

```python
class Solution3457_EatPizzas_Approach2:
    def maxWeight(self, pizzas: List[int]) -> int:

        pizzas.sort()

        n = len(pizzas)
        odds, evens, ans = n//4 - n//8, n//8, 0

        for _ in range(odds): 
            ans+= pizzas.pop()

        for _ in range(evens):
            pizzas.pop()
            ans+= pizzas.pop()

        return ans
```

### 🐍 Python 3: [Python3] somewhat math  — [`Solution3457_EatPizzas_Approach3.py`](./Solution3457_EatPizzas_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/eat-pizzas/solutions/6427695/)_

```python
class Solution3457_EatPizzas_Approach3:
    def maxWeight(self, pizzas: List[int]) -> int:
        pizzas.sort()
        k = len(pizzas)//4
        gap = k//2
        ans = 0 
        for i, x in enumerate(reversed(nlargest(k+gap, pizzas))):  
            if i&1 and gap: gap -= 1
            else: ans += x
        return ans
```
