[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2303 — Calculate Amount Paid in Taxes (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `brackets` where `brackets[i] = [upper_i, percent_i]` means that the `i^th` tax bracket has an upper bound of `upper_i` and is taxed at a rate of `percent_i`. The brackets are **sorted** by upper bound (i.e. `upper_i-1 < upper_i` for `0 < i < brackets.length`).

Tax is calculated as follows:

  * The first `upper_0` dollars earned are taxed at a rate of `percent_0`.
  * The next `upper_1 - upper_0` dollars earned are taxed at a rate of `percent_1`.
  * The next `upper_2 - upper_1` dollars earned are taxed at a rate of `percent_2`.
  * And so on.



You are given an integer `income` representing the amount of money you earned. Return _the amount of money that you have to pay in taxes._ Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** brackets = [[3,50],[7,10],[12,25]], income = 10
    **Output:** 2.65000
    **Explanation:**
    Based on your income, you have 3 dollars in the 1^st tax bracket, 4 dollars in the 2^nd tax bracket, and 3 dollars in the 3^rd tax bracket.
    The tax rate for the three tax brackets is 50%, 10%, and 25%, respectively.
    In total, you pay $3 * 50% + $4 * 10% + $3 * 25% = $2.65 in taxes.
    

**Example 2:**
    
    
    **Input:** brackets = [[1,0],[4,25],[5,50]], income = 2
    **Output:** 0.25000
    **Explanation:**
    Based on your income, you have 1 dollar in the 1^st tax bracket and 1 dollar in the 2^nd tax bracket.
    The tax rate for the two tax brackets is 0% and 25%, respectively.
    In total, you pay $1 * 0% + $1 * 25% = $0.25 in taxes.
    

**Example 3:**
    
    
    **Input:** brackets = [[2,50]], income = 0
    **Output:** 0.00000
    **Explanation:**
    You have no income to tax, so you have to pay a total of $0 in taxes.
    

**Constraints:**

  * `1 <= brackets.length <= 100`
  * `1 <= upper_i <= 1000`
  * `0 <= percent_i <= 100`
  * `0 <= income <= 1000`
  * `upper_i` is sorted in ascending order.
  * All the values of `upper_i` are **unique**.
  * The upper bound of the last tax bracket is greater than or equal to `income`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2303_CalculateAmountPaidInTaxes_Approach1_test.py`](../../../../../../test/python/arrays/lc_2303_calculate_amount_paid_in_taxes/Solution2303_CalculateAmountPaidInTaxes_Approach1_test.py) · [`Solution2303_CalculateAmountPaidInTaxes_Approach2_test.py`](../../../../../../test/python/arrays/lc_2303_calculate_amount_paid_in_taxes/Solution2303_CalculateAmountPaidInTaxes_Approach2_test.py) · [`Solution2303_CalculateAmountPaidInTaxes_Approach3_test.py`](../../../../../../test/python/arrays/lc_2303_calculate_amount_paid_in_taxes/Solution2303_CalculateAmountPaidInTaxes_Approach3_test.py)

### 🐍 Python 1: Tax Each Slice Between Bounds | C++ Java Python JS — [`Solution2303_CalculateAmountPaidInTaxes_Approach1.py`](./Solution2303_CalculateAmountPaidInTaxes_Approach1.py)

#### 📝 Explanation

**Intuition**

**Each bracket taxes only the slice of income between the previous bound and its own bound.** So the tax is a sum of `slice size x rate`, and the slices stop once the income is used up.

**Approach**

`x` is the previous upper bound (0 at the start) and `t` is the running tax, both `double`. For each bracket `i`:

- If its upper bound is above `income`, overwrite it with `income`, so this is the last slice.
- `sum = bracket[i][0] - x` is the slice size, and `t += sum * bracket[i][1] / 100`.
- If the bound now equals `income`, `break`; otherwise `x = bracket[i][0]`.

For `[[3,50],[7,10],[12,25]]` and `income = 10`: `3 * 50% = 1.5`, then `4 * 10% = 0.4`, then the bound 12 is capped to 10 and `3 * 25% = 0.75`. The total is **2.65**.

*Does the loop always stop on time?* Yes. The last upper bound is at least `income`, so either an earlier bound equals `income` or the last one is capped to it, and either way the `break` fires.

*What if `income` is 0?* Every upper bound is at least 1, so the first bound is capped to 0, the slice is 0, and the loop breaks with `t = 0`.

**Complexity**

- Time complexity: $O(n)$ -- one pass over at most 100 brackets
- Space complexity: $O(1)$ -- a few doubles; the input array is edited in place

_Explanation source: [original post](https://leetcode.com/problems/calculate-amount-paid-in-taxes/solutions/8605215/)_

```python
class Solution2303_CalculateAmountPaidInTaxes_Approach1:
    def calculateTax(self, brackets: List[List[int]], income: int) -> float:
        n = len(brackets)
        t = 0.0
        x = 0.0
        for i in range(n):
            if brackets[i][0] > income:
                brackets[i][0] = income
            total = brackets[i][0] - x
            t += (total * brackets[i][1]) / 100
            if brackets[i][0] == income:
                break
            x = brackets[i][0]
        return t
```

### 🐍 Python 2: Linear Solution — [`Solution2303_CalculateAmountPaidInTaxes_Approach2.py`](./Solution2303_CalculateAmountPaidInTaxes_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/calculate-amount-paid-in-taxes/solutions/7417552/)_

```python
class Solution2303_CalculateAmountPaidInTaxes_Approach2:
    def calculateTax(self, brackets: List[List[int]], income: int) -> float:
        res = prev = 0
        for upper, precent in brackets:
            curr = min(income, upper) - prev
            res += curr * precent / 100
            prev += curr
            if prev >= income:
                break
        return res
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution2303_CalculateAmountPaidInTaxes_Approach3.py`](./Solution2303_CalculateAmountPaidInTaxes_Approach3.py)

```python
class Solution2303_CalculateAmountPaidInTaxes_Approach3:
    def calculateTax(self, brackets: list[list[int]], income: int) -> float:
        taxes = 0
        start = 0
        for brak in brackets:
            toTax = min(income, brak[0])- start
            taxes += toTax*brak[1]/100
            start = brak[0]
            if start >= income:
                break
        return taxes
```
