[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1342 — Number of Steps to Reduce a Number to Zero (Python)

## 📖 Problem Statement

Given an integer `num`, return _the number of steps to reduce it to zero_.

In one step, if the current number is even, you have to divide it by `2`, otherwise, you have to subtract `1` from it.

**Example 1:**
    
    
    **Input:** num = 14
    **Output:** 6
    **Explanation:** 
    Step 1) 14 is even; divide by 2 and obtain 7. 
    Step 2) 7 is odd; subtract 1 and obtain 6.
    Step 3) 6 is even; divide by 2 and obtain 3. 
    Step 4) 3 is odd; subtract 1 and obtain 2. 
    Step 5) 2 is even; divide by 2 and obtain 1. 
    Step 6) 1 is odd; subtract 1 and obtain 0.
    

**Example 2:**
    
    
    **Input:** num = 8
    **Output:** 4
    **Explanation:** 
    Step 1) 8 is even; divide by 2 and obtain 4. 
    Step 2) 4 is even; divide by 2 and obtain 2. 
    Step 3) 2 is even; divide by 2 and obtain 1. 
    Step 4) 1 is odd; subtract 1 and obtain 0.
    

**Example 3:**
    
    
    **Input:** num = 123
    **Output:** 12
    

**Constraints:**

  * `0 <= num <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1342_number_of_steps_to_reduce_a_number_to_zero/Solution1342_NumberOfStepsToReduceANumberToZero_Approach1_test.py) · [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1342_number_of_steps_to_reduce_a_number_to_zero/Solution1342_NumberOfStepsToReduceANumberToZero_Approach2_test.py) · [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1342_number_of_steps_to_reduce_a_number_to_zero/Solution1342_NumberOfStepsToReduceANumberToZero_Approach3_test.py)

### 🐍 Python 1: Python Elegant & Short | O(1) | Recursive / Iterative / Bit Manipulation — [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach1.py`](./Solution1342_NumberOfStepsToReduceANumberToZero_Approach1.py)

#### 📝 Explanation

**Recursive**

- Time complexity: $$O(\log_2 {n})$$
- Space complexity: $$O(\log_2 {n})$$

**Iterative**

- Time complexity: $$O(\log_2 {n})$$
- Space complexity: $$O(1)$$

**Bit Manipulation**

- Time complexity: $$O(1)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/solutions/2738381/)_

```python
class Solution1342_NumberOfStepsToReduceANumberToZero_Approach1:
    def numberOfSteps(self, num: int) -> int:
        if num == 0:
            return 0
        return 1 + self.numberOfSteps(num - 1 if num & 1 else num >> 1)
```

### 🐍 Python 2: Simple & Clean | Beats 100% | Straingtforward | Easy Explanation | Super Efficient — [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach2.py`](./Solution1342_NumberOfStepsToReduceANumberToZero_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many steps it takes to reduce a number to zero using two operations: divide by 2 (if even) or subtract 1 (if odd). We simulate this process step by step, applying the appropriate operation based on the number's parity and counting each operation until we reach zero.

**Approach**

We'll use a simulation approach with conditional operations:
1. **Loop until zero**: Continue operations while the number is greater than 0
2. **Parity check**: Use modulo operation to determine if number is even or odd
3. **Even case**: Divide by 2 using integer division (equivalent to right bit shift)
4. **Odd case**: Subtract 1 to make the number even for the next iteration
5. **Step counting**: Increment counter for each operation performed
6. **Termination**: Return total steps when number reaches 0

This approach directly simulates the reduction process, making it easy to understand and verify.

**Complexity**

- Time complexity: $$O(\log n)$$
  Each division by 2 reduces the number significantly, and subtracting 1 from odd numbers is followed by division, so we get logarithmic behavior.

- Space complexity: $$O(1)$$
  We only use constant extra space for the counter and loop variables.

_Explanation source: [original post](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/solutions/7223064/)_

```python
class Solution1342_NumberOfStepsToReduceANumberToZero_Approach2(object):
    def numberOfSteps(self, num):
        count  = 0
        while num > 0:
            if num % 2 == 0:
                num //= 2
                count += 1
            else:
                num -= 1
                count += 1
        return count
```

### 🐍 Python 3: [Beats 100%🔥] | Using Recursion for Beginners🚀 | C++, Java, Python3, JavaScript — [`Solution1342_NumberOfStepsToReduceANumberToZero_Approach3.py`](./Solution1342_NumberOfStepsToReduceANumberToZero_Approach3.py)

#### 📝 Explanation

---

**🧠 Intuition**

The goal is to reduce a number to 0 using two operations:

* If it's even, divide it by 2
* If it's odd, subtract 1

The recursive approach counts the steps taken to reduce the number by applying these operations repeatedly. At each step, we reduce the problem size and increment a counter to track steps.

---

**🛠️ Approach**

We define a recursive helper that receives two arguments:

* `num`: the current number
* `count`: the number of steps taken so far

At each recursive call:

* If `num == 0`, return the total steps taken (`count`).
* If `num` is even, divide it by 2 and recurse with `count + 1`.
* If `num` is odd, subtract 1 and recurse with `count + 1`.

This continues until the number is reduced to 0.
Using recursion mimics the sequence of transformations cleanly and keeps track of progress with an accumulating counter.

---

**⏱️ Complexity**

* **Time Complexity:** $O(\log n)$ — each even division cuts the number in half, and odd steps reduce it by 1, so at most 2×log(n) steps.
* **Space Complexity:** $O(\log n)$ — due to recursion stack.

---

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-steps-to-reduce-a-number-to-zero/solutions/6743989/)_

```python
class Solution1342_NumberOfStepsToReduceANumberToZero_Approach3:
    def numberOfSteps(self, num: int) -> int:
        def helper(n, count):
            if n == 0:
                return count
            if n % 2 == 0:
                return helper(n // 2, count + 1)
            else:
                return helper(n - 1, count + 1)

        return helper(num, 0)
```
