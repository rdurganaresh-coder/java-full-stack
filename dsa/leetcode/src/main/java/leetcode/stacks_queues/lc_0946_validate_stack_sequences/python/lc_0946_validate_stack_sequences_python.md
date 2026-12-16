[← Back to Stacks & Queues](../../README.md)

# 🧩 #946 — Validate Stack Sequences (Python)

## 📖 Problem Statement

Given two integer arrays `pushed` and `popped` each with distinct values, return `true` _if this could have been the result of a sequence of push and pop operations on an initially empty stack, or_`false` _otherwise._

**Example 1:**
    
    
    **Input:** pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
    **Output:** true
    **Explanation:** We might do the following sequence:
    push(1), push(2), push(3), push(4),
    pop() -> 4,
    push(5),
    pop() -> 5, pop() -> 3, pop() -> 2, pop() -> 1
    

**Example 2:**
    
    
    **Input:** pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
    **Output:** false
    **Explanation:** 1 cannot be popped before 2.
    

**Constraints:**

  * `1 <= pushed.length <= 1000`
  * `0 <= pushed[i] <= 1000`
  * All the elements of `pushed` are **unique**.
  * `popped.length == pushed.length`
  * `popped` is a permutation of `pushed`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0946_ValidateStackSequences_test.py`](../../../../../../test/python/stacks_queues/lc_0946_validate_stack_sequences/Solution0946_ValidateStackSequences_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0946_ValidateStackSequences.py`](./Solution0946_ValidateStackSequences.py)

```python
class Solution0946_ValidateStackSequences(object):
    def validateStackSequences(self, pushed, popped):
        i = 0
        stack = []
        for n in pushed:
            stack.append(n)
            while i < len(popped) and stack and popped[i] == stack[-1]:
                stack.pop()
                i += 1

        return not stack
```
