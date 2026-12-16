[← Back to Stacks & Queues](../../README.md)

# 🧩 #1381 — Design a Stack With Increment Operation (Python)

## 📖 Problem Statement

Design a stack that supports increment operations on its elements.

Implement the `CustomStack` class:

  * `CustomStack(int maxSize)` Initializes the object with `maxSize` which is the maximum number of elements in the stack.
  * `void push(int x)` Adds `x` to the top of the stack if the stack has not reached the `maxSize`.
  * `int pop()` Pops and returns the top of the stack or `-1` if the stack is empty.
  * `void inc(int k, int val)` Increments the bottom `k` elements of the stack by `val`. If there are less than `k` elements in the stack, increment all the elements in the stack.



**Example 1:**
    
    
    **Input**
    ["CustomStack","push","push","pop","push","push","push","increment","increment","pop","pop","pop","pop"]
    [[3],[1],[2],[],[2],[3],[4],[5,100],[2,100],[],[],[],[]]
    **Output**
    [null,null,null,2,null,null,null,null,null,103,202,201,-1]
    **Explanation**
    CustomStack stk = new CustomStack(3); // Stack is Empty []
    stk.push(1);                          // stack becomes [1]
    stk.push(2);                          // stack becomes [1, 2]
    stk.pop();                            // return 2 --> Return top of the stack 2, stack becomes [1]
    stk.push(2);                          // stack becomes [1, 2]
    stk.push(3);                          // stack becomes [1, 2, 3]
    stk.push(4);                          // stack still [1, 2, 3], Do not add another elements as size is 4
    stk.increment(5, 100);                // stack becomes [101, 102, 103]
    stk.increment(2, 100);                // stack becomes [201, 202, 103]
    stk.pop();                            // return 103 --> Return top of the stack 103, stack becomes [201, 202]
    stk.pop();                            // return 202 --> Return top of the stack 202, stack becomes [201]
    stk.pop();                            // return 201 --> Return top of the stack 201, stack becomes []
    stk.pop();                            // return -1 --> Stack is empty return -1.
    

**Constraints:**

  * `1 <= maxSize, x, k <= 1000`
  * `0 <= val <= 100`
  * At most `1000` calls will be made to each method of `increment`, `push` and `pop` each separately.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1381_DesignAStackWithIncrementOperation_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1381_design_a_stack_with_increment_operation/Solution1381_DesignAStackWithIncrementOperation_Approach1_test.py) · [`Solution1381_DesignAStackWithIncrementOperation_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1381_design_a_stack_with_increment_operation/Solution1381_DesignAStackWithIncrementOperation_Approach2_test.py) · [`Solution1381_DesignAStackWithIncrementOperation_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1381_design_a_stack_with_increment_operation/Solution1381_DesignAStackWithIncrementOperation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1381_DesignAStackWithIncrementOperation_Approach1.py`](./Solution1381_DesignAStackWithIncrementOperation_Approach1.py)

```python
class CustomStack:
    def __init__(self, max_size: int):
        # Array to store stack elements
        self._stack = []
        # Index of the top element in the stack
        self._max_size = max_size

    def push(self, x: int) -> None:
        if len(self._stack) < self._max_size:
            self._stack.append(x)

    def pop(self) -> int:
        return self._stack.pop() if self._stack else -1

    def increment(self, k: int, val: int) -> None:
        for i in range(min(k, len(self._stack))):
            self._stack[i] += val
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1381_DesignAStackWithIncrementOperation_Approach2.py`](./Solution1381_DesignAStackWithIncrementOperation_Approach2.py)

```python
class CustomStack:
    def __init__(self, maxSize: int):
        # Initialize the stack as a deque for efficient add/remove operations
        self.stack = deque()
        self.max_size = maxSize

    def push(self, x: int) -> None:
        # Add the element to the top of the stack if it hasn't reached max_size
        if len(self.stack) < self.max_size:
            self.stack.append(x)

    def pop(self) -> int:
        # Return -1 if the stack is empty, otherwise remove and return the top element
        return self.stack.pop() if self.stack else -1

    def increment(self, k: int, val: int) -> None:
        # Increment the bottom k elements (or all elements if k > stack size)
        for i, _ in zip(range(k), self.stack):
            self.stack[i] += val
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1381_DesignAStackWithIncrementOperation_Approach3.py`](./Solution1381_DesignAStackWithIncrementOperation_Approach3.py)

```python
class CustomStack:
    def __init__(self, max_size: int):
        # List to store stack elements
        self._stack = [0] * max_size
        # List to store increments for lazy propagation
        self._inc = [0] * max_size
        # Current top index of the stack
        self._top = -1

    def push(self, x: int) -> None:
        if self._top < len(self._stack) - 1:
            self._top += 1
            self._stack[self._top] = x

    def pop(self) -> int:
        if self._top < 0:
            return -1

        # Calculate the actual value with increment
        result = self._stack[self._top] + self._inc[self._top]

        # Propagate the increment to the element below
        if self._top > 0:
            self._inc[self._top - 1] += self._inc[self._top]

        # Reset the increment for this position
        self._inc[self._top] = 0
        self._top -= 1
        return result

    def increment(self, k: int, val: int) -> None:
        if self._top >= 0:
            # Apply increment to the topmost element of the range
            index = min(self._top, k - 1)
            self._inc[index] += val
```
