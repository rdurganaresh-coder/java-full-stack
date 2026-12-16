[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1276 — Number of Burgers with No Waste of Ingredients (Python)

## 📖 Problem Statement

Given two integers `tomatoSlices` and `cheeseSlices`. The ingredients of different burgers are as follows:

  * **Jumbo Burger:** `4` tomato slices and `1` cheese slice.
  * **Small Burger:** `2` Tomato slices and `1` cheese slice.



Return `[total_jumbo, total_small]` so that the number of remaining `tomatoSlices` equal to `0` and the number of remaining `cheeseSlices` equal to `0`. If it is not possible to make the remaining `tomatoSlices` and `cheeseSlices` equal to `0` return `[]`.

**Example 1:**
    
    
    **Input:** tomatoSlices = 16, cheeseSlices = 7
    **Output:** [1,6]
    **Explantion:** To make one jumbo burger and 6 small burgers we need 4*1 + 2*6 = 16 tomato and 1 + 6 = 7 cheese.
    There will be no remaining ingredients.
    

**Example 2:**
    
    
    **Input:** tomatoSlices = 17, cheeseSlices = 4
    **Output:** []
    **Explantion:** There will be no way to use all ingredients to make small and jumbo burgers.
    

**Example 3:**
    
    
    **Input:** tomatoSlices = 4, cheeseSlices = 17
    **Output:** []
    **Explantion:** Making 1 jumbo burger there will be 16 cheese remaining and making 2 small burgers there will be 15 cheese remaining.
    

**Constraints:**

  * `0 <= tomatoSlices, cheeseSlices <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1276_NumberOfBurgersWithNoWasteOfIngredients_test.py`](../../../../../../test/python/math_bits/lc_1276_number_of_burgers_with_no_waste_of_ingredients/Solution1276_NumberOfBurgersWithNoWasteOfIngredients_test.py)

### 🐍 Python 1: python3 — [`Solution1276_NumberOfBurgersWithNoWasteOfIngredients.py`](./Solution1276_NumberOfBurgersWithNoWasteOfIngredients.py)

```python
class Solution1276_NumberOfBurgersWithNoWasteOfIngredients:
    def numOfBurgers(self, tomatoSlices, cheeseSlices):
        val1 = tomatoSlices - 2 * cheeseSlices
        val2 = 4 * cheeseSlices - tomatoSlices

        if val1 < 0 or val1 % 2 != 0 or val2 < 0 or val2 % 2 != 0:
            return []

        jumbo = val1 // 2
        small = val2 // 2
        return [jumbo, small]
```
