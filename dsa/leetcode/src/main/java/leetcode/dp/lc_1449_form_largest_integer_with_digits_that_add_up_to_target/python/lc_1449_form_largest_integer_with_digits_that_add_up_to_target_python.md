[← Back to Dynamic Programming](../../README.md)

# 🧩 #1449 — Form Largest Integer With Digits That Add up to Target (Python)

## 📖 Problem Statement

Given an array of integers `cost` and an integer `target`, return _the**maximum** integer you can paint under the following rules_:

  * The cost of painting a digit `(i + 1)` is given by `cost[i]` (**0-indexed**).
  * The total cost used must be equal to `target`.
  * The integer does not have `0` digits.



Since the answer may be very large, return it as a string. If there is no way to paint any integer given the condition, return `"0"`.

**Example 1:**
    
    
    **Input:** cost = [4,3,2,5,6,7,2,5,5], target = 9
    **Output:** "7772"
    **Explanation:** The cost to paint the digit '7' is 2, and the digit '2' is 3. Then cost("7772") = 2*3+ 3*1 = 9. You could also paint "977", but "7772" is the largest number.
    **Digit    cost**
      1  ->   4
      2  ->   3
      3  ->   2
      4  ->   5
      5  ->   6
      6  ->   7
      7  ->   2
      8  ->   5
      9  ->   5
    

**Example 2:**
    
    
    **Input:** cost = [7,6,5,5,5,6,8,7,8], target = 12
    **Output:** "85"
    **Explanation:** The cost to paint the digit '8' is 7, and the digit '5' is 5. Then cost("85") = 7 + 5 = 12.
    

**Example 3:**
    
    
    **Input:** cost = [2,4,6,2,4,6,4,4,4], target = 5
    **Output:** "0"
    **Explanation:** It is impossible to paint any integer with total cost equal to target.
    

**Constraints:**

  * `cost.length == 9`
  * `1 <= cost[i], target <= 5000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1_test.py`](../../../../../../test/python/dp/lc_1449_form_largest_integer_with_digits_that_add_up_to_target/Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1_test.py) · [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2_test.py`](../../../../../../test/python/dp/lc_1449_form_largest_integer_with_digits_that_add_up_to_target/Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2_test.py) · [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3_test.py`](../../../../../../test/python/dp/lc_1449_form_largest_integer_with_digits_that_add_up_to_target/Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3_test.py)

### 🐍 Python 1: Form Largest Integer With Digits That Add up to Target — DP & Greedy Construction Optimization. — [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1.py`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/solutions/7975243/)_

```python
class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach1:
    def largestNumber(self, cost: List[int], target: int) -> str:
        N = len(cost)
        s = ""
        @cache
        def helper(i,c):
            if c==0:
                return 0
            if i==N or c<0:
                return -float('inf')
            return max(helper(i+1,c),
            1 + helper(i,c-cost[i]))
        e =helper(0,target)
        if e== -float('inf'):
            return "0"
        for i in range(e):
            for j in reversed(range(1,10)):
                if cost[j-1]<=target and helper(0,target-cost[j-1])==e-i-1:
                    target-= cost[j-1]
                    s+=str(j)
        return s
```

### 🐍 Python 2: Python (Simple DP) — [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2.py`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/solutions/7480561/)_

```python
class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach2:
    def largestNumber(self, cost, target):
        import sys 

        sys.set_int_max_str_digits(10000)

        @lru_cache(None)
        def function(target):
            if target == 0:
                return 0

            max_val = float("-inf")

            for i in range(9):
                if target-cost[i] >= 0:
                    max_val = max(max_val,i+1+function(target-cost[i])*10)

            return max_val 

        val = function(target)

        if val == float("-inf"):
            return "0"

        return str(val)
```

### 🐍 Python 3: Backtrack exhaustive beats 12% in Python — [`Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3.py`](./Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/form-largest-integer-with-digits-that-add-up-to-target/solutions/6232246/)_

```python
class Solution1449_FormLargestIntegerWithDigitsThatAddUpToTarget_Approach3:
    def largestNumber(self, cost: List[int], target: int) -> str:
        # largest number of digits to be put
        minCostDigit, minCost = min(reversed(list(enumerate(cost))), key=operator.itemgetter(1))
        # print(minCostDigit, minCost)
        # From largest digit, try to fit it in to the bucket until the target number is matched / exceeded. 
        for m in range(math.floor(target / minCost), 0, -1):
            # when curDigits == m, all minCost digits are replaced and should stop
            # print(m)
            digits = self.dfs(cost, target - m * minCost, minCost, len(cost) - 1, m, minCostDigit + 1)
            if digits:
                return ''.join(str(x) for x in sorted(digits, reverse=True))
        return '0'


    def dfs(self, cost, leftover, minCost, cur, curNumDigits, minCostDigit): # return a list of numbers selected
        if cur < 0 or curNumDigits <= 0:
            return []

        if cost[cur] - minCost > leftover:
            return self.dfs(cost, leftover, minCost, cur - 1, curNumDigits, minCostDigit)

        # print(leftover, minCost, cur, curNumDigits)
        num = math.floor(leftover / (cost[cur] - minCost)) if cost[cur] != minCost else curNumDigits
        if num <= curNumDigits and leftover == num * (cost[cur] - minCost):
            return [cur + 1] * num + [minCostDigit] * (curNumDigits - num) 
        for i in range(num, -1, -1):
            result = self.dfs(cost, leftover - i * (cost[cur] - minCost), minCost, cur - 1, curNumDigits - i, minCostDigit)
            if result:
                return i * [cur + 1] + result
```
