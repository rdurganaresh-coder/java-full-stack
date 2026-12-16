[← Back to Stacks & Queues](../../README.md)

# 🧩 #385 — Mini Parser (Python)

## 📖 Problem Statement

Given a string s represents the serialization of a nested list, implement a parser to deserialize it and return _the deserialized_ `NestedInteger`.

Each element is either an integer or a list whose elements may also be integers or other lists.

**Example 1:**
    
    
    **Input:** s = "324"
    **Output:** 324
    **Explanation:** You should return a NestedInteger object which contains a single integer 324.
    

**Example 2:**
    
    
    **Input:** s = "[123,[456,[789]]]"
    **Output:** [123,[456,[789]]]
    **Explanation:** Return a NestedInteger object containing a nested list with 2 elements:
    1. An integer containing value 123.
    2. A nested list containing two elements:
        i.  An integer containing value 456.
        ii. A nested list with one element:
             a. An integer containing value 789
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `s` consists of digits, square brackets `"[]"`, negative sign `'-'`, and commas `','`.
  * `s` is the serialization of valid `NestedInteger`.
  * All the values in the input are in the range `[-10^6, 10^6]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0385_MiniParser_test.py`](../../../../../../test/python/stacks_queues/lc_0385_mini_parser/Solution0385_MiniParser_test.py)

### 🐍 Python 1: Stop Overthinking Mini Parser — Here's the Simple Stack Approach — [`Solution0385_MiniParser.py`](./Solution0385_MiniParser.py)

#### 📝 Explanation

**Intuition**

The string can either represent a single integer or a nested list of integers. Since nested lists can contain other nested lists, we need a way to keep track of the current list being built. A stack is a natural choice for handling nested structures. Whenever we encounter `'['`, we start a new nested list, and whenever we encounter `']'`, we complete the current list and attach it to its parent.

**Approach**

- If the string does not start with `'['`, it represents a single integer, so directly return a `NestedInteger` containing that value.
- Use a stack to keep track of nested lists currently being processed.
- Traverse the string character by character:
  - When encountering `'['`, create a new empty `NestedInteger` and push it onto the stack.
  - When encountering digits or `'-'`, build the current number string.
  - When encountering `','`, if a number has been collected, convert it to an integer and add it to the current nested list.
  - When encountering `']'`, first add any pending number to the current nested list, then pop the completed nested list from the stack.
    - If the stack is not empty, add the completed nested list to its parent.
    - Otherwise, this nested list is the final result.
- Return the constructed `NestedInteger`.

**Complexity**

- Time complexity:
  - $$O(n)$$

- Space complexity:
  - $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/mini-parser/solutions/8314583/)_

```python
class Solution0385_MiniParser:
    def deserialize(self, s: str) -> NestedInteger:
        if s[0] != "[":
            return NestedInteger(int(s))

        stack = []
        num = ""

        for ch in s:
            if ch == "[":
                stack.append(NestedInteger())

            elif ch == ",":
                if num:
                    stack[-1].add(NestedInteger(int(num)))
                    num = ""

            elif ch == "]":
                if num:
                    stack[-1].add(NestedInteger(int(num)))
                    num = ""

                temp = stack.pop()
                result = temp

                if stack:
                    stack[-1].add(temp)

            else:
                num += ch

        return result
```
