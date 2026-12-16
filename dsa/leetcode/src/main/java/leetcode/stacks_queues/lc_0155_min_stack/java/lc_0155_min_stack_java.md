<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #155 — Min Stack

### *Stacks & Queues · Stack, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#155** | 🟡 Medium | Stack, Design | [`Solution0155_MinStack_Approach1.java`](./Solution0155_MinStack_Approach1.java) · [`Solution0155_MinStack_Approach2.java`](./Solution0155_MinStack_Approach2.java) | [Open Problem](https://leetcode.com/problems/min-stack/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.

Implement the `MinStack` class:

  * `MinStack()` initializes the stack object.
  * `void push(int value)` pushes the element `value` onto the stack.
  * `void pop()` removes the element on the top of the stack.
  * `int top()` gets the top element of the stack.
  * `int getMin()` retrieves the minimum element in the stack.



You must implement a solution with `O(1)` time complexity for each function.

**Example 1:**
    
    
    **Input**
    ["MinStack","push","push","push","getMin","pop","top","getMin"]
    [[],[-2],[0],[-3],[],[],[],[]]
    
    **Output**
    [null,null,null,null,-3,null,0,-2]
    
    **Explanation**
    MinStack minStack = new MinStack();
    minStack.push(-2);
    minStack.push(0);
    minStack.push(-3);
    minStack.getMin(); // return -3
    minStack.pop();
    minStack.top();    // return 0
    minStack.getMin(); // return -2
    

**Constraints:**

  * `-2^31 <= val <= 2^31 - 1`
  * Methods `pop`, `top` and `getMin` operations will always be called on **non-empty** stacks.
  * At most `3 * 10^4` calls will be made to `push`, `pop`, `top`, and `getMin`.

---

## ☕ Java Solutions

### 💡 Approach 1: 2 Approaches - O(1) Space 🎯| Clean Code and Easy Explanation🧠 | Java, Javascript, Python, C++ 🔥 — [`Solution0155_MinStack_Approach1.java`](./Solution0155_MinStack_Approach1.java)

#### 📝 Explanation

**🧮 Min Stack – Get Minimum in O(1)**

---

**Approach 1 – Two Stacks (O(n) Space)** 📦📦**

**Idea:**
- Use two stacks:
  - `s` → all values.
  - `st` → track minimums.

**Steps:**
- **push(val):** Push to `s`. If `st` empty or `val ≤ st.top()`, push to `st`.
- **pop():** Pop from `s`. If popped == `st.top()`, pop from `st`.
- **top():** Return `s.top()`.
- **getMin():** Return `st.top()`.

**Complexity:**
- **Time:** `O(1)` for all ops
- **Space:** `O(n)` worst case

**Approach 2 – Encoded Values (O(1) Space)** 🪄**

**Idea:**

* Use one stack and `minEle` to store the minimum.
* If pushing a smaller value, store encoded value = `2*val - minEle`.
* Decode when popping.

**Complexity:**

* **Time:** `O(1)`
* **Space:** `O(1)` extra

**🆙 Upvote**

_Explanation source: [original post](https://leetcode.com/problems/min-stack/solutions/7067545/)_

```java
import java.util.*;

public class Solution0155_MinStack_Approach1 {
    class MinStack {
        Stack<Integer> s = new Stack<>(), st = new Stack<>();
        public void push(int val) {
            s.push(val);
            if (st.isEmpty() || val <= st.peek()) st.push(val);
        }
        public void pop() {
            if (s.peek().equals(st.peek())) st.pop();
            s.pop();
        }
        public int top() { return s.isEmpty() ? -1 : s.peek(); }
        public int getMin() { return st.isEmpty() ? -1 : st.peek(); }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0155_MinStack_Approach2.java`](./Solution0155_MinStack_Approach2.java)

```java
import java.util.*;

public class Solution0155_MinStack_Approach2 {
    class MinStack {
    
        private Stack<Integer> stack;
        private Stack<Integer> minStack;
    
        public MinStack() {
            stack = new Stack<>();
            minStack = new Stack<>();
        }
    
        public void push(int val) {
            stack.push(val);
    
            // The min stack may be empty, so we need to check it
            val = Math.min(val, minStack.isEmpty() ? val : minStack.peek());
            minStack.push(val);
        }
    
        public void pop() {
            stack.pop();
            minStack.pop();
        }
    
        public int top() {
            return stack.peek();
        }
    
        public int getMin() {
            return minStack.peek();
        }
    }
    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(val);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.getMin();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0155_MinStack_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0155_min_stack/java/Solution0155_MinStack_Approach1Test.java)
- [`Solution0155_MinStack_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0155_min_stack/java/Solution0155_MinStack_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
