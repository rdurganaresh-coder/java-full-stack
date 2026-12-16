[← Back to Dynamic Programming](../../README.md)

# 🧩 #509 — Fibonacci Number (Python)

## 📖 Problem Statement

The **Fibonacci numbers** , commonly denoted `F(n)` form a sequence, called the **Fibonacci sequence** , such that each number is the sum of the two preceding ones, starting from `0` and `1`. That is,
    
    
    F(0) = 0, F(1) = 1
    F(n) = F(n - 1) + F(n - 2), for n > 1.
    

Given `n`, calculate `F(n)`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 1
    **Explanation:** F(2) = F(1) + F(0) = 1 + 0 = 1.
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 2
    **Explanation:** F(3) = F(2) + F(1) = 1 + 1 = 2.
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** 3
    **Explanation:** F(4) = F(3) + F(2) = 2 + 1 = 3.
    

**Constraints:**

  * `0 <= n <= 30`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0509_FibonacciNumber_Approach1_test.py`](../../../../../../test/python/dp/lc_0509_fibonacci_number/Solution0509_FibonacciNumber_Approach1_test.py) · [`Solution0509_FibonacciNumber_Approach2_test.py`](../../../../../../test/python/dp/lc_0509_fibonacci_number/Solution0509_FibonacciNumber_Approach2_test.py)

### 🐍 Python 1: 5 Different Approach 🚀 || Full explained💯 ➡️ [Java/C++/C/Python3/Rust/JavaScript] — [`Solution0509_FibonacciNumber_Approach1.py`](./Solution0509_FibonacciNumber_Approach1.py)

#### 📝 Explanation

**Intuition**

1. Basic OOPS concept and the knowledge of signed and Unsigned Integer.
<!-- Describe your first thoughts on how to solve this problem. -->

**1. Fastest Approach**

**Works for only 32 bit signed Integer, as Fibonacci sequence grows exponentially.**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**2. Recursive Approach**

1. We know that in Fibonacci series, nth number is sum of previous two number i.e (n-1)+(n-2).
2. We are calling the function again and again by (n-1) and (n-2).
3. Base case will be `n==0` means 0th number which is `0` and `n==1` will be 1.

**Recursive Tree**

**Complexity**

- Time complexity: $$O(2^n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**3. Dynamic Programming Tabulation**

We can avoid the repeated work done in Recursion solution by storing the Fibonacci numbers calculated so far.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**4. Dynamic Programming Memoization(Top-Down)**

We can avoid the repeated work done in Approach 2 Recursion by storing the Fibonacci numbers calculated so far. We just need to store all the values in an array.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**5. Best Approach Using Math Formula**

1. Concept of Differential Equation has been used in this formula.
2. It's better to cram this formula, you can use this in competetive programming, but nor recommended to use in interview.

---

---

_Explanation source: [original post](https://leetcode.com/problems/fibonacci-number/solutions/4586217/)_

```python
class Solution0509_FibonacciNumber_Approach1:
    fib_nums = [
        0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181,
        6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040,
        1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986,
        102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903
    ]

    def fib(self, n):
        return self.fib_nums[n]
```

### 🐍 Python 2: NeetCode Python — [`Solution0509_FibonacciNumber_Approach2.py`](./Solution0509_FibonacciNumber_Approach2.py)

```python
class Solution0509_FibonacciNumber_Approach2:
    Memo = {}

    def fib(self, n: int):
        if n in self.Memo:
            return self.Memo[n]
        if n == 0:
            return 0
        if n == 1:
            return 1
        self.Memo[n] = self.fib(n - 1) + self.fib(n - 2)
        return self.Memo[n]
```
