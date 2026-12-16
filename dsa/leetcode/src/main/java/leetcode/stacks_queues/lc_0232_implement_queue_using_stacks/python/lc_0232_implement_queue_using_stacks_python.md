[← Back to Stacks & Queues](../../README.md)

# 🧩 #232 — Implement Queue using Stacks (Python)

## 📖 Problem Statement

Implement a first in first out (FIFO) queue using only two stacks. The implemented queue should support all the functions of a normal queue (`push`, `peek`, `pop`, and `empty`).

Implement the `MyQueue` class:

  * `void push(int x)` Pushes element x to the back of the queue.
  * `int pop()` Removes the element from the front of the queue and returns it.
  * `int peek()` Returns the element at the front of the queue.
  * `boolean empty()` Returns `true` if the queue is empty, `false` otherwise.



**Notes:**

  * You must use **only** standard operations of a stack, which means only `push to top`, `peek/pop from top`, `size`, and `is empty` operations are valid.
  * Depending on your language, the stack may not be supported natively. You may simulate a stack using a list or deque (double-ended queue) as long as you use only a stack's standard operations.



**Example 1:**
    
    
    **Input**
    ["MyQueue", "push", "push", "peek", "pop", "empty"]
    [[], [1], [2], [], [], []]
    **Output**
    [null, null, null, 1, 1, false]
    
    **Explanation**
    MyQueue myQueue = new MyQueue();
    myQueue.push(1); // queue is: [1]
    myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
    myQueue.peek(); // return 1
    myQueue.pop(); // return 1, queue is [2]
    myQueue.empty(); // return false
    

**Constraints:**

  * `1 <= x <= 9`
  * At most `100` calls will be made to `push`, `pop`, `peek`, and `empty`.
  * All the calls to `pop` and `peek` are valid.



**Follow-up:** Can you implement the queue such that each operation is **[amortized](https://en.wikipedia.org/wiki/Amortized_analysis)** `O(1)` time complexity? In other words, performing `n` operations will take overall `O(n)` time even if one of those operations may take longer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0232_ImplementQueueUsingStacks_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0232_implement_queue_using_stacks/Solution0232_ImplementQueueUsingStacks_Approach1_test.py) · [`Solution0232_ImplementQueueUsingStacks_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0232_implement_queue_using_stacks/Solution0232_ImplementQueueUsingStacks_Approach2_test.py) · [`Solution0232_ImplementQueueUsingStacks_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0232_implement_queue_using_stacks/Solution0232_ImplementQueueUsingStacks_Approach3_test.py)

### 🐍 Python 1: 【Video】Simple Solution — [`Solution0232_ImplementQueueUsingStacks_Approach1.py`](./Solution0232_ImplementQueueUsingStacks_Approach1.py)

#### 📝 Explanation

**Implementing a Queue Using Two Stacks: Intuition and Explanation**

Queues are a fundamental data structure that operates on a **First In, First Out (FIFO)** principle. In this article, we will explore how to implement a queue using two stacks. We'll dive into the intuition, break down the code, and visualize the operations to make the concept clear and accessible.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Problem Statement**

A queue supports three primary operations:
1. **Push**: Add an element to the back of the queue.
2. **Pop**: Remove and return the element from the front of the queue.
3. **Peek**: Retrieve the element at the front without removing it.
4. **Empty**: Check if the queue is empty.

How can we implement this behavior using two stacks?

---

**Intuition Behind the Solution**

Stacks operate on a **Last In, First Out (LIFO)** principle, which is the opposite of a queue. To simulate a queue using two stacks, we use the following approach:

- **Input stack**: Stores elements as they are added.
- **Output stack**: Reverses the order of elements from the input stack, allowing us to access the front of the queue.

The key idea is to transfer elements from the input stack to the output stack when we need to access the front of the queue. This transfer reverses the order, making the oldest element (FIFO) accessible.

---

**Code Explanation**

---

---

**Key Operations**

1. **Initialization**:
   - `self.input` and `self.output` are two stacks represented as lists.

2. **Push Operation**:
   - Simply append the element to the `input` stack. This operation is `O(1)`.

3. **Pop Operation**:
   - If the `output` stack is empty, call `peek()` to transfer elements from `input` to `output`.
   - Pop the top element from the `output` stack. This operation is amortized `O(1)`.

4. **Peek Operation**:
   - If the `output` stack is empty, transfer all elements from `input` to `output`.
   - Return the top element of the `output` stack. This operation is amortized `O(1)`.

5. **Empty Operation**:
   - Return `True` if both stacks are empty. This operation is `O(1)`.

---

**Visualizing the Operations**

**Example Walkthrough**

**Initial State**

**Push Operations**

After pushing:

**Peek Operation**

1. Transfer elements from `input` to `output`:

2. Peek the top of `output`:

**Pop Operation**

1. Remove the top of the `output` stack:

**Empty Check**

Both stacks are not empty, so the queue is not empty.

---

**Complexity Analysis**

- **Push**: Each push operation is `O(1)`.
- **Pop and Peek**: The cost of transferring elements from `input` to `output` is `O(n)` but happens only when `output` is empty. Therefore, the amortized cost is `O(1)` per operation.
- **Empty**: This operation is `O(1)`.

**Space Complexity**: `O(n)` to store elements in the two stacks.

---

**Conclusion**

By leveraging two stacks, we can efficiently implement a queue with amortized `O(1)` time complexity for `pop` and `peek` operations. This approach demonstrates the power of combining simple data structures to achieve desired functionalities. With a clear understanding of the transfer mechanism and its implications, you can confidently use this technique in various coding challenges or real-world scenarios.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/implement-queue-using-stacks/solutions/6750684/)_

```python
class MyQueue:

    def __init__(self):
        self.input = []
        self.output = []

    def push(self, x: int) -> None:
        self.input.append(x)

    def pop(self) -> int:
        self.peek()  # Ensure output stack has the current front
        return self.output.pop()

    def peek(self) -> int:
        if not self.output:  # Transfer elements if output stack is empty
            while self.input:
                self.output.append(self.input.pop())
        return self.output[-1]

    def empty(self) -> bool:
        return not self.input and not self.output
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0232_ImplementQueueUsingStacks_Approach2.py`](./Solution0232_ImplementQueueUsingStacks_Approach2.py)

#### 📝 Explanation

**Intuition**

To implement a queue using two stacks, we need to simulate the **FIFO (First In, First Out)** behavior using the **LIFO (Last In, First Out)** property of stacks. We can achieve this by splitting the responsibilities across two stacks:
1. **Stack `in_stack`**: Handles incoming elements.
2. **Stack `out_stack`**: Handles outgoing elements, reversing the order from `in_stack`.

**Idea**

- **Push**: Directly push to `in_stack`.
- **Pop / Peek**: If `out_stack` is empty, transfer all elements from `in_stack` to `out_stack`. Then pop/peek from `out_stack`.
- **Empty**: Check if both stacks are empty.

---

**Algorithm**

1. **Initialization**:
   - Create two stacks: `in_stack` and `out_stack`.

2. **Push Operation**:
   - Add the element to `in_stack`.

3. **Pop Operation**:
   - If `out_stack` is empty, move all elements from `in_stack` to `out_stack`.
   - Pop the top element from `out_stack`.

4. **Peek Operation**:
   - If `out_stack` is empty, move all elements from `in_stack` to `out_stack`.
   - Return the top element from `out_stack`.

5. **Empty Operation**:
   - Return `true` if both `in_stack` and `out_stack` are empty; otherwise, return `false`.

---

**Code** Bro**

**C++**

---

**Java**

---

**Python**

---

**Complexity Analysis**

- **Time Complexity**:
  - **Push**:  O(1)  — We simply add an element to `in_stack`.
  - **Pop**:  O(1)  amortized — Elements are transferred only when `out_stack` is empty, making each element move at most once.
  - **Peek**:  O(1)  amortized — Same reasoning as `pop()`.
  - **Empty**:  O(1)  — Simple check on both stacks.

- **Space Complexity**:  O(n)  — We use two stacks to store all elements of the queue.

---

_Explanation source: [original post](https://leetcode.com/problems/implement-queue-using-stacks/solutions/6116162/)_

```python
class MyQueue:
    def __init__(self):
        self.in_stack = []
        self.out_stack = []

    def transfer(self):
        while self.in_stack:
            self.out_stack.append(self.in_stack.pop())

    def push(self, x: int) -> None:
        self.in_stack.append(x)

    def pop(self) -> int:
        if not self.out_stack:
            self.transfer()
        return self.out_stack.pop()

    def peek(self) -> int:
        if not self.out_stack:
            self.transfer()
        return self.out_stack[-1]

    def empty(self) -> bool:
        return not self.in_stack and not self.out_stack
```

### 🐍 Python 3: NeetCode Python — [`Solution0232_ImplementQueueUsingStacks_Approach3.py`](./Solution0232_ImplementQueueUsingStacks_Approach3.py)

```python
class MyQueue:
    
    def __init__(self):
        self.append_stack = []
        self.inverted_stack = []

    def push(self, x: int) -> None:
        self.append_stack.append(x)

    def pop(self) -> int:
        if not self.inverted_stack:
            while self.append_stack:
                self.inverted_stack.append(self.append_stack.pop())
        return self.inverted_stack.pop()

    def peek(self) -> int:
        if not self.inverted_stack:
            while self.append_stack:
                self.inverted_stack.append(self.append_stack.pop())
        return self.inverted_stack[-1]

    def empty(self) -> bool:
        return not (self.append_stack or self.inverted_stack)
```
