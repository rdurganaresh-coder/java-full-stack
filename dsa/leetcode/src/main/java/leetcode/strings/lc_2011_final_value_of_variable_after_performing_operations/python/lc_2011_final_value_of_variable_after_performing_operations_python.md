[← Back to Strings](../../README.md)

# 🧩 #2011 — Final Value of Variable After Performing Operations (Python)

## 📖 Problem Statement

There is a programming language with only **four** operations and **one** variable `X`:

  * `++X` and `X++` **increments** the value of the variable `X` by `1`.
  * `--X` and `X--` **decrements** the value of the variable `X` by `1`.



Initially, the value of `X` is `0`.

Given an array of strings `operations` containing a list of operations, return _the**final** value of _`X` _after performing all the operations_.

**Example 1:**
    
    
    **Input:** operations = ["--X","X++","X++"]
    **Output:** 1
    **Explanation:** The operations are performed as follows:
    Initially, X = 0.
    --X: X is decremented by 1, X =  0 - 1 = -1.
    X++: X is incremented by 1, X = -1 + 1 =  0.
    X++: X is incremented by 1, X =  0 + 1 =  1.
    

**Example 2:**
    
    
    **Input:** operations = ["++X","++X","X++"]
    **Output:** 3
    **Explanation:** The operations are performed as follows:
    Initially, X = 0.
    ++X: X is incremented by 1, X = 0 + 1 = 1.
    ++X: X is incremented by 1, X = 1 + 1 = 2.
    X++: X is incremented by 1, X = 2 + 1 = 3.
    

**Example 3:**
    
    
    **Input:** operations = ["X++","++X","--X","X--"]
    **Output:** 0
    **Explanation:** The operations are performed as follows:
    Initially, X = 0.
    X++: X is incremented by 1, X = 0 + 1 = 1.
    ++X: X is incremented by 1, X = 1 + 1 = 2.
    --X: X is decremented by 1, X = 2 - 1 = 1.
    X--: X is decremented by 1, X = 1 - 1 = 0.
    

**Constraints:**

  * `1 <= operations.length <= 100`
  * `operations[i]` will be either `"++X"`, `"X++"`, `"--X"`, or `"X--"`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1_test.py`](../../../../../../test/python/strings/lc_2011_final_value_of_variable_after_performing_operations/Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1_test.py) · [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2_test.py`](../../../../../../test/python/strings/lc_2011_final_value_of_variable_after_performing_operations/Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2_test.py) · [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3_test.py`](../../../../../../test/python/strings/lc_2011_final_value_of_variable_after_performing_operations/Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1.py`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1.py)

```python
class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach1:
    def finalValueAfterOperations(self, operations: List[str]) -> int:
        return sum(1 if op[1] == "+" else -1 for op in operations)
```

### 🐍 Python 2: Don't downvote any post intensionally — [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2.py`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Again heavy downvotes, not only  against me, but also against others.
Possible intentionally.
It's so bad, & demoralizes many authors to post their good solutions. No one wants the heavy downvotes against himself (herself).
===
Very easy.
Python code is 1-liner
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Set x=0,
2. Use the loop  for op in operations
`x+=(op[1]=='+')?1:-1;`
3. then return x
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code||C++ 0ms**

**Python 1-liner|0ms**

_Explanation source: [original post](https://leetcode.com/problems/final-value-of-variable-after-performing-operations/solutions/7287568/)_

```python
class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach2:
    def finalValueAfterOperations(self, operations: List[str]) -> int:
        return sum(1 if op[1]=='+' else -1 for op in operations)
```

### 🐍 Python 3: Beats 100% | Explained — [`Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3.py`](./Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3.py)

#### 📝 Explanation

**Explanation**

This problem calculates the final value of a variable after performing a sequence of increment or decrement operations.
Each operation is represented as a string in the list operations.
The variable starts at 0, and depending on whether an operation includes '++' or '--', the value is increased or decreased by 1.

**Line 1:** Import List from the typing module to use type hints for the list of strings.

        from typing import List

**Line 2:** Define a class Solution to contain the method.

        class Solution:

**Line 3:** Define the method finalValueAfterOperations that takes a list of strings operations and returns an integer result.

        def finalValueAfterOperations(self, operations: List[str]) -> int:

**Line 4:** Initialize a variable count to 0. This represents the starting value before performing any operations.

        count = 0

**Line 5:** Start a loop that iterates through each string op in the list operations. Each string can be "++X", "X++", "--X", or "X--".

        for op in operations:

**Line 6:** Check if the operation contains a '-' symbol. If it does, that means the operation is a decrement (--X or X--), so decrease the count by 1.

        if "-" in op:
            count -= 1

**Line 7:** Otherwise, if the operation contains '+', increase the count by 1 since it’s an increment (++X or X++).

        else:
            count += 1

**Line 8:** After all operations are processed, return the final value of count.

        return count
___

**Complexity**

- **Time complexity: O(N)** - Each operation in the list is checked once.

- **Space complexity: O(1)** - Only one integer variable count is used, regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/final-value-of-variable-after-performing-operations/solutions/7287148/)_

```python
class Solution2011_FinalValueOfVariableAfterPerformingOperations_Approach3:
    def finalValueAfterOperations(self, operations: List[str]) -> int:
        count = 0
        for op in operations:
            if "-" in op:
                count -= 1
            else:
                count += 1
        return count
```
