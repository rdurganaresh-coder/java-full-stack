[← Back to Stacks & Queues](../../README.md)

# 🧩 #682 — Baseball Game (Python)

## 📖 Problem Statement

You are keeping the scores for a baseball game with strange rules. At the beginning of the game, you start with an empty record.

You are given a list of strings `operations`, where `operations[i]` is the `i^th` operation you must apply to the record and is one of the following:

  * An integer `x`. 
    * Record a new score of `x`.
  * `'+'`. 
    * Record a new score that is the sum of the previous two scores.
  * `'D'`. 
    * Record a new score that is the double of the previous score.
  * `'C'`. 
    * Invalidate the previous score, removing it from the record.



Return _the sum of all the scores on the record after applying all the operations_.

The test cases are generated such that the answer and all intermediate calculations fit in a **32-bit** integer and that all operations are valid.

**Example 1:**
    
    
    **Input:** ops = ["5","2","C","D","+"]
    **Output:** 30
    **Explanation:**
    "5" - Add 5 to the record, record is now [5].
    "2" - Add 2 to the record, record is now [5, 2].
    "C" - Invalidate and remove the previous score, record is now [5].
    "D" - Add 2 * 5 = 10 to the record, record is now [5, 10].
    "+" - Add 5 + 10 = 15 to the record, record is now [5, 10, 15].
    The total sum is 5 + 10 + 15 = 30.
    

**Example 2:**
    
    
    **Input:** ops = ["5","-2","4","C","D","9","+","+"]
    **Output:** 27
    **Explanation:**
    "5" - Add 5 to the record, record is now [5].
    "-2" - Add -2 to the record, record is now [5, -2].
    "4" - Add 4 to the record, record is now [5, -2, 4].
    "C" - Invalidate and remove the previous score, record is now [5, -2].
    "D" - Add 2 * -2 = -4 to the record, record is now [5, -2, -4].
    "9" - Add 9 to the record, record is now [5, -2, -4, 9].
    "+" - Add -4 + 9 = 5 to the record, record is now [5, -2, -4, 9, 5].
    "+" - Add 9 + 5 = 14 to the record, record is now [5, -2, -4, 9, 5, 14].
    The total sum is 5 + -2 + -4 + 9 + 5 + 14 = 27.
    

**Example 3:**
    
    
    **Input:** ops = ["1","C"]
    **Output:** 0
    **Explanation:**
    "1" - Add 1 to the record, record is now [1].
    "C" - Invalidate and remove the previous score, record is now [].
    Since the record is empty, the total sum is 0.
    

**Constraints:**

  * `1 <= operations.length <= 1000`
  * `operations[i]` is `"C"`, `"D"`, `"+"`, or a string representing an integer in the range `[-3 * 10^4, 3 * 10^4]`.
  * For operation `"+"`, there will always be at least two previous scores on the record.
  * For operations `"C"` and `"D"`, there will always be at least one previous score on the record.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0682_BaseballGame_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0682_baseball_game/Solution0682_BaseballGame_Approach1_test.py) · [`Solution0682_BaseballGame_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0682_baseball_game/Solution0682_BaseballGame_Approach2_test.py) · [`Solution0682_BaseballGame_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0682_baseball_game/Solution0682_BaseballGame_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0682_BaseballGame_Approach1.py`](./Solution0682_BaseballGame_Approach1.py)

```python
class Solution0682_BaseballGame_Approach1(object):
    def calPoints(self, ops):
        stack = []
        for op in ops:
            if op == '+':
                stack.append(stack[-1] + stack[-2])
            elif op == 'C':
                stack.pop()
            elif op == 'D':
                stack.append(2 * stack[-1])
            else:
                stack.append(int(op))

        return sum(stack)
```

### 🐍 Python 2: Python O(N) time and space complexity, Baseball game.  — [`Solution0682_BaseballGame_Approach2.py`](./Solution0682_BaseballGame_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
You are keeping the scores for a baseball game with strange rules. At the beginning of the game, you start with an empty record.

You are given a list of strings operations, where operations[i] is the ith operation you must apply to the record and is one of the following:

An integer x.
Record a new score of x.
'+'.
Record a new score that is the sum of the previous two scores.
'D'.
Record a new score that is the double of the previous score.
'C'.
Invalidate the previous score, removing it from the record.
Return the sum of all the scores on the record after applying all the operations.
**Approach**

<!-- Describe your approach to solving the problem. -->

The most difficult part of this question is dealing with negative numbers, as there isn't a built-in function that can verify a negative number; the built-in function .isnumeric() doesn't work here. So as alternative, we use a try and except to check if it's an integer.

When it comes to choosing between pop() or del for when the operation is C, pop is ideal here because it is O(1) time complexity when dealing with the last value of the list.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

_Explanation source: [original post](https://leetcode.com/problems/baseball-game/solutions/6979760/)_

```python
class Solution0682_BaseballGame_Approach2:
    def calPoints(self, operations: List[str]) -> int:
        res = []
        for i in range(len(operations)):
            try:
                res.append(int(operations[i]))
            except ValueError:
                if operations[i] == "+":
                    res.append(res[-2] + res[-1])
                elif operations[i] == "D":
                    res.append(res[-1] * 2)
                elif operations[i] == "C":
                    res.pop()  # pop is way quicker here than del
        return sum(res)
```

### 🐍 Python 3: NeetCode Python — [`Solution0682_BaseballGame_Approach3.py`](./Solution0682_BaseballGame_Approach3.py)

```python
class Solution0682_BaseballGame_Approach3:
    def calPoints(self, operations: List[str]) -> int:
        
        score_stack = []
        
        for o in operations:
            
            # it is +, D, or C
            # if stack isn't of sufficient length, then operation is voided
            if o == "+" and len(score_stack) >= 2:
                summed = score_stack[-2] + score_stack[-1]
                score_stack.append(summed)
                
            elif o == "D" and len(score_stack) >= 1:
                doubled = score_stack[-1] * 2
                score_stack.append(doubled)
                
            elif o == "C" and len(score_stack) >= 1:
                score_stack.pop() 
                
            else: 
                score_stack.append(int(o))

        return sum(score_stack)
```
