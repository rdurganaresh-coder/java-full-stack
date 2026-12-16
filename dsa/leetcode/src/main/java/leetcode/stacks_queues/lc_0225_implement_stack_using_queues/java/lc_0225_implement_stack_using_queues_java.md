<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #225 — Implement Stack using Queues

### *Stacks & Queues · Stack, Design, Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#225** | 🟢 Easy | Stack, Design, Queue | [`Solution0225_ImplementStackUsingQueues_Approach1.java`](./Solution0225_ImplementStackUsingQueues_Approach1.java) · [`Solution0225_ImplementStackUsingQueues_Approach2.java`](./Solution0225_ImplementStackUsingQueues_Approach2.java) | [Open Problem](https://leetcode.com/problems/implement-stack-using-queues/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 【Video】one queue and two queue solution — [`Solution0225_ImplementStackUsingQueues_Approach1.java`](./Solution0225_ImplementStackUsingQueues_Approach1.java)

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

```java
import java.util.*;

public class Solution0225_ImplementStackUsingQueues_Approach1 {
    class MyStack {
    
        private Queue<Integer> q;
    
        public MyStack() {
            q = new LinkedList<>();
        }
    
        public void push(int x) {
            q.add(x);
            for (int i = 0; i < q.size() - 1; i++) {
                q.add(q.poll());
            }
        }
    
        public int pop() {
            return q.poll();
        }
    
        public int top() {
            return q.peek();
        }
    
        public boolean empty() {
            return q.isEmpty();
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0225_ImplementStackUsingQueues_Approach2.java`](./Solution0225_ImplementStackUsingQueues_Approach2.java)

```java
import java.util.*;

public class Solution0225_ImplementStackUsingQueues_Approach2 {
    class MyStack {
        Deque<Integer> q;
        public MyStack() {
           this.q = new ArrayDeque<>(); 
        }
        
        public void push(int x) {
            this.q.addLast(x);
        }
        
        public int pop() {
            int size = this.q.size();
            for(int i = 0; i < size - 1; i++)
                this.push(this.q.pollFirst());
            return this.q.pollFirst();
        }
        
        public int top() {
            int size = q.size();
            for(int i = 0; i < size - 1; i++)
                this.push(this.q.pollFirst());
            
            int res = this.q.peekFirst();
            this.push(this.q.pollFirst());
            return res;
        }
        
        public boolean empty() {
            return this.q.size() == 0;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0225_ImplementStackUsingQueues_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0225_implement_stack_using_queues/java/Solution0225_ImplementStackUsingQueues_Approach1Test.java)
- [`Solution0225_ImplementStackUsingQueues_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0225_implement_stack_using_queues/java/Solution0225_ImplementStackUsingQueues_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
