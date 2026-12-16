[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1414 — Find the Minimum Number of Fibonacci Numbers Whose Sum Is K (Python)

## 📖 Problem Statement

Given an integer `k`, _return the minimum number of Fibonacci numbers whose sum is equal to_`k`. The same Fibonacci number can be used multiple times.

The Fibonacci numbers are defined as:

  * `F_1 = 1`
  * `F_2 = 1`
  * `F_n = F_n-1 + F_n-2` for `n > 2.`

It is guaranteed that for the given constraints we can always find such Fibonacci numbers that sum up to `k`. 

**Example 1:**
    
    
    **Input:** k = 7
    **Output:** 2 
    **Explanation:** The Fibonacci numbers are: 1, 1, 2, 3, 5, 8, 13, ... 
    For k = 7 we can use 2 + 5 = 7.

**Example 2:**
    
    
    **Input:** k = 10
    **Output:** 2 
    **Explanation:** For k = 10 we can use 2 + 8 = 10.
    

**Example 3:**
    
    
    **Input:** k = 19
    **Output:** 3 
    **Explanation:** For k = 19 we can use 1 + 5 + 13 = 19.
    

**Constraints:**

  * `1 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_test.py`](../../../../../../test/python/math_bits/lc_1414_find_the_minimum_number_of_fibonacci_numbers_whose_sum_is_k/Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK_test.py)

### 🐍 Python 1: python3 — [`Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK.py`](./Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK.py)

```python
class Solution1414_FindTheMinimumNumberOfFibonacciNumbersWhoseSumIsK:
    def findMinFibonacciNumbers(self, k: int) -> int:
        if k<2:
            return k
        fib = [1,1]
        while fib[-1]<k:
            fib.append(fib[-1]+fib[-2])
        i=len(fib)-1
        count=0
        while k>0:
            if fib[i]<=k:
                k-=fib[i]
                count+=1
            else:
                i-=1
        return count
```
