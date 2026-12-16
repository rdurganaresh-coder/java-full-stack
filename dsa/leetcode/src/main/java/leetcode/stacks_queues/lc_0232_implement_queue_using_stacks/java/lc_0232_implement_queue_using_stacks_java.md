<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #232 — Implement Queue using Stacks

### *Stacks & Queues · Stack, Design, Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#232** | 🟢 Easy | Stack, Design, Queue | [`Solution0232_ImplementQueueUsingStacks_Approach1.java`](./Solution0232_ImplementQueueUsingStacks_Approach1.java) · [`Solution0232_ImplementQueueUsingStacks_Approach2.java`](./Solution0232_ImplementQueueUsingStacks_Approach2.java) · [`Solution0232_ImplementQueueUsingStacks_Approach3.java`](./Solution0232_ImplementQueueUsingStacks_Approach3.java) | [Open Problem](https://leetcode.com/problems/implement-queue-using-stacks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0232_ImplementQueueUsingStacks_Approach1.java`](./Solution0232_ImplementQueueUsingStacks_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I have one input stack, onto which I push the incoming elements, and one output stack, from which I peek/pop. I move elements from input stack to output stack when needed, i.e., when I need to peek/pop but the output stack is empty. When that happens, I move all elements from input to output stack, thereby reversing the order so it's the correct order for peek/pop.

The loop in `peek` does the moving from input to output stack. Each element only ever gets moved like that once, though, and only after we already spent time pushing it, so the overall amortized cost for each operation is O(1).

**Ruby**

    class Queue
        def initialize
            @in, @out = [], []
        end

        def push(x)
            @in << x
        end

        def pop
            peek
            @out.pop
        end

        def peek
            @out << @in.pop until @in.empty? if @out.empty?
            @out.last
        end

        def empty
            @in.empty? && @out.empty?
        end
    end

**Java**

    class MyQueue {

        Stack<Integer> input = new Stack();
        Stack<Integer> output = new Stack();

        public void push(int x) {
            input.push(x);
        }

        public void pop() {
            peek();
            output.pop();
        }

        public int peek() {
            if (output.empty())
                while (!input.empty())
                    output.push(input.pop());
            return output.peek();
        }

        public boolean empty() {
            return input.empty() && output.empty();
        }
    }

**C++**

    class Queue {
        stack<int> input, output;
    public:

        void push(int x) {
            input.push(x);
        }

        void pop(void) {
            peek();
            output.pop();
        }

        int peek(void) {
            if (output.empty())
                while (input.size())
                    output.push(input.top()), input.pop();
            return output.top();
        }

        bool empty(void) {
            return input.empty() && output.empty();
        }
    };

_Explanation source: [original post](https://leetcode.com/problems/implement-queue-using-stacks/solutions/64206/)_

```java
import java.util.*;

public class Solution0232_ImplementQueueUsingStacks_Approach1 {
    private int front;
    
    public void push(int x) {
        if (s1.empty())
            front = x;
        while (!s1.isEmpty())
            s2.push(s1.pop());
        s2.push(x);
        while (!s2.isEmpty())
            s1.push(s2.pop());
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0232_ImplementQueueUsingStacks_Approach2.java`](./Solution0232_ImplementQueueUsingStacks_Approach2.java)

```java
import java.util.*;

public class Solution0232_ImplementQueueUsingStacks_Approach2 {
    public int pop() {
        int res = s1.pop();
        if (!s1.empty())
            front = s1.peek();
        return res;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0232_ImplementQueueUsingStacks_Approach3.java`](./Solution0232_ImplementQueueUsingStacks_Approach3.java)

```java
import java.util.*;

public class Solution0232_ImplementQueueUsingStacks_Approach3 {
    // Return whether the queue is empty.
    public boolean empty() {
        return s1.isEmpty();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0232_ImplementQueueUsingStacks_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0232_implement_queue_using_stacks/java/Solution0232_ImplementQueueUsingStacks_Approach1Test.java)
- [`Solution0232_ImplementQueueUsingStacks_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0232_implement_queue_using_stacks/java/Solution0232_ImplementQueueUsingStacks_Approach2Test.java)
- [`Solution0232_ImplementQueueUsingStacks_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0232_implement_queue_using_stacks/java/Solution0232_ImplementQueueUsingStacks_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
