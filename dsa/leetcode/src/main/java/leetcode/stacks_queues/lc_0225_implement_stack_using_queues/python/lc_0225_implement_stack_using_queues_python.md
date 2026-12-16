[← Back to Stacks & Queues](../../README.md)

# 🧩 #225 — Implement Stack using Queues (Python)

## 📖 Problem Statement

Implement a last-in-first-out (LIFO) stack using only two queues. The implemented stack should support all the functions of a normal stack (`push`, `top`, `pop`, and `empty`).

Implement the `MyStack` class:

  * `void push(int x)` Pushes element x to the top of the stack.
  * `int pop()` Removes the element on the top of the stack and returns it.
  * `int top()` Returns the element on the top of the stack.
  * `boolean empty()` Returns `true` if the stack is empty, `false` otherwise.



**Notes:**

  * You must use **only** standard operations of a queue, which means that only `push to back`, `peek/pop from front`, `size` and `is empty` operations are valid.
  * Depending on your language, the queue may not be supported natively. You may simulate a queue using a list or deque (double-ended queue) as long as you use only a queue's standard operations.



**Example 1:**
    
    
    **Input**
    ["MyStack", "push", "push", "top", "pop", "empty"]
    [[], [1], [2], [], [], []]
    **Output**
    [null, null, null, 2, 2, false]
    
    **Explanation**
    MyStack myStack = new MyStack();
    myStack.push(1);
    myStack.push(2);
    myStack.top(); // return 2
    myStack.pop(); // return 2
    myStack.empty(); // return False
    

**Constraints:**

  * `1 <= x <= 9`
  * At most `100` calls will be made to `push`, `pop`, `top`, and `empty`.
  * All the calls to `pop` and `top` are valid.



**Follow-up:** Can you implement the stack using only one queue?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0225_ImplementStackUsingQueues_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0225_implement_stack_using_queues/Solution0225_ImplementStackUsingQueues_Approach1_test.py) · [`Solution0225_ImplementStackUsingQueues_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0225_implement_stack_using_queues/Solution0225_ImplementStackUsingQueues_Approach2_test.py)

### 🐍 Python 1: 【Video】one queue and two queue solution — [`Solution0225_ImplementStackUsingQueues_Approach1.py`](./Solution0225_ImplementStackUsingQueues_Approach1.py)

#### 📝 Explanation

**Intuition**

In my opinion, solution with two queues is more complicated than solution with one queue.

---

**Solution Video Link**

**[⭐️ Implement Stack using Queue video is available from here](https://youtu.be/wWnUeY1XkQg)**

Thank you for your support!

---

**Approach with one queue**

This is based on Python. Other might be different a bit.

**`__init__` Method:**

- Initialize a new instance of the `MyStack` class.
- Create an empty deque named `q` to store the stack elements.

**`push` Method:**

- Accept an integer `x` as input.
- Append the input integer `x` to the right end of the deque `q`.
- Loop for the number of times equal to the length of the deque minus one (length - 1).
  - In each iteration, remove an element from the left end of the deque (`popleft`) and immediately append it back to the right end.
- This loop ensures that the last added element is at the front of the deque, simulating the behavior of a stack.

**`pop` Method:**

- Remove and return the element from the left end of the deque `q`.
- This operation effectively mimics the behavior of popping an element off the stack.

**`top` Method:**

- Return the element at the left end of the deque `q` without removing it.
- This operation provides the top element of the stack without altering the stack itself.

**`empty` Method:**

- Check if the length of the deque `q` is equal to 0.
- If the length is 0, the stack is empty, so return `True`; otherwise, return `False`.

**Complexity**

- Time complexity:
pop, top and empty are O(1), push is O(n)

- Space complexity: O(n)

---

---

**Approach with two queues**

Certainly! Here's the step-by-step algorithmic explanation for each method in the given Python code:

**`__init__` Method:**

- Initialize a new instance of the `MyStack` class.
- Create two empty deques: `q1` and `q2` to store the stack elements and assist in simulating stack operations.

**`push` Method:**

- Accept an integer `x` as input.
- Append the input integer `x` to the right end of the deque `q1`.

**`pop` Method:**

- While the length of `q1` is greater than 1:
  - Remove an element from the left end of the deque `q1` (popleft operation).
  - Append the removed element to the right end of the deque `q2`.
- Remove and return the leftmost (front) element of the deque `q1`, which effectively simulates popping an element from the stack.
- Swap the contents of `q1` and `q2`, making `q2` ready for future operations.

**`top` Method:**

- While the length of `q1` is greater than 1:
  - Remove an element from the left end of the deque `q1` (popleft operation).
  - Append the removed element to the right end of the deque `q2`.
- Retrieve and store the leftmost (front) element of the deque `q1`, which corresponds to the top element of the stack.
- Remove the top element from `q1` and immediately append it to the right end of `q2`.
- Swap the contents of `q1` and `q2`, restoring the original state of the deques.

**`empty` Method:**

- Check if the length of the deque `q1` is equal to 0.
- If the length is 0, the stack is empty, so return `True`; otherwise, return `False`.

**Complexity**

- Time complexity:
push and empty are O(1), pop and top are O(n)

- Space complexity: O(n)

---

Thank you for reading my post.

**[⭐️ Implement Queue Using Stack video is available from here](https://youtu.be/2bdb7UcFvWs)**

_Explanation source: [original post](https://leetcode.com/problems/implement-stack-using-queues/solutions/6750831/)_

```python
class MyStack:

    def __init__(self):
        self.q = deque()

    def push(self, x: int) -> None:
        self.q.append(x)
        for _ in range(len(self.q) - 1):
            self.q.append(self.q.popleft())

    def pop(self) -> int:
        return self.q.popleft()

    def top(self) -> int:
        return self.q[0]

    def empty(self) -> bool:
        return len(self.q) == 0
```

### 🐍 Python 2: simple solution — [`Solution0225_ImplementStackUsingQueues_Approach2.py`](./Solution0225_ImplementStackUsingQueues_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The idea is to simulate LIFO (Last In First Out) behavior using FIFO (First In First Out) queues.

**Approach**

<!-- Describe your approach to solving the problem. -->
So our approach is simple we have the change while inserting the element.

in stack we insert the element on the top which causes last in first out but whereas in the stack implementation we have to insert the element from the last and removes from the front.

while inserting the element we would we doing like this:-
for instance we do have 3->2->1
and we have to insert the element 4, now according to queues we have to insert it from the left which would be 3->2->1->4 but as we are implementing the stacks here so we should get like 4->3->2->1.

for which we write a code here. we insert the 4 at the end and all the elements which are front would be removed and added after the 4.

**Complexity**

- Time complexity: for push (x) we have O(n) Because after inserting x, we rotate the queue to make the last element the first. That takes n operations where n is the size of the queue.
Rest all are of O(1).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/implement-stack-using-queues/solutions/7005765/)_

```python
class MyStack:
    def __init__(self):
        self.q = deque()

    def push(self, x: int) -> None:
        self.q.append(x)
        for _ in range(len(self.q) - 1):
            self.q.append(self.q.popleft())

    def pop(self) -> int:
        return self.q.popleft()

    def top(self) -> int:
        return self.q[0]

    def empty(self) -> bool:
        return not self.q
```
