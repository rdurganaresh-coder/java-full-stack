<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1381 — Design a Stack With Increment Operation

### *Stacks & Queues · Array, Stack, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1381** | 🟡 Medium | Array, Stack, Design | [`Solution1381_DesignAStackWithIncrementOperation_Approach1.java`](./Solution1381_DesignAStackWithIncrementOperation_Approach1.java) · [`Solution1381_DesignAStackWithIncrementOperation_Approach2.java`](./Solution1381_DesignAStackWithIncrementOperation_Approach2.java) · [`Solution1381_DesignAStackWithIncrementOperation_Approach3.java`](./Solution1381_DesignAStackWithIncrementOperation_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-a-stack-with-increment-operation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1381_DesignAStackWithIncrementOperation_Approach1.java`](./Solution1381_DesignAStackWithIncrementOperation_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem requires implementing a custom stack with three main operations: `push`, `pop`, and `increment`. The stack should have a fixed size, meaning we can\'t add more than a certain number of elements, and the increment operation should add a specified value to the bottom `k` elements of the stack. A simple array can be used to simulate the stack behavior.

**Approach**

1. **Stack representation**: Use an integer array to simulate the stack with a fixed size.
2. **Push operation**: Add an element to the top of the stack if it hasn\'t exceeded the stack\'s size limit.
3. **Pop operation**: Remove the top element of the stack, or return -1 if the stack is empty.
4. **Increment operation**: Iterate through the first `k` elements and increment their value by `val`, but ensure `k` does not exceed the current stack size.

**Complexity**

- **Time complexity**:
  - `push`: $$O(1)$$, as we just add an element to the top of the stack.
  - `pop`: $$O(1)$$, as we remove the element from the top of the stack.
  - `increment`: $$O(k)$$ where `k` is the number of elements to increment (bounded by the minimum of `k` and the stack\'s size).

- **Space complexity**:
  - $$O(n)$$, where `n` is the maximum stack size, as we are storing elements in an array of fixed size.

**UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/design-a-stack-with-increment-operation/solutions/5849971/)_

```java
import java.util.*;

public class Solution1381_DesignAStackWithIncrementOperation_Approach1 {
    class CustomStack {
    
        // Array to store stack elements
        private int[] stackArray;
        // Index of the top element in the stack
        private int topIndex;
    
        public CustomStack(int maxSize) {
            stackArray = new int[maxSize];
            topIndex = -1;
        }
    
        public void push(int x) {
            if (topIndex < stackArray.length - 1) {
                stackArray[++topIndex] = x;
            }
        }
    
        public int pop() {
            if (topIndex >= 0) {
                return stackArray[topIndex--];
            }
            return -1; // Return -1 if the stack is empty
        }
    
        public void increment(int k, int val) {
            int limit = Math.min(k, topIndex + 1);
            for (int i = 0; i < limit; i++) {
                stackArray[i] += val;
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1381_DesignAStackWithIncrementOperation_Approach2.java`](./Solution1381_DesignAStackWithIncrementOperation_Approach2.java)

```java
import java.util.*;

public class Solution1381_DesignAStackWithIncrementOperation_Approach2 {
    class CustomStack {
    
        private List<Integer> stack;
        private int maxSize;
    
        public CustomStack(int maxSize) {
            // Initialize the stack as a LinkedList for efficient add/remove operations
            stack = new LinkedList<>();
            this.maxSize = maxSize;
        }
    
        public void push(int x) {
            // Add the element to the top of the stack if it hasn't reached maxSize
            if (stack.size() < maxSize) {
                stack.addLast(x);
            }
        }
    
        public int pop() {
            // Return -1 if the stack is empty, otherwise remove and return the top element
            if (stack.isEmpty()) return -1;
            return stack.removeLast();
        }
    
        public void increment(int k, int val) {
            // Create an iterator to traverse the stack from bottom to top
            ListIterator<Integer> iterator = stack.listIterator();
    
            // Increment the bottom k elements (or all elements if k > stack size)
            while (iterator.hasNext() && k > 0) {
                int current = iterator.next();
                iterator.set(current + val);
                k--;
            }
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1381_DesignAStackWithIncrementOperation_Approach3.java`](./Solution1381_DesignAStackWithIncrementOperation_Approach3.java)

```java
import java.util.*;

public class Solution1381_DesignAStackWithIncrementOperation_Approach3 {
    class CustomStack {
    
        // Array to store stack elements
        private int[] stackArray;
    
        // Array to store increments for lazy propagation
        private int[] incrementArray;
    
        // Current top index of the stack
        private int topIndex;
    
        public CustomStack(int maxSize) {
            stackArray = new int[maxSize];
            incrementArray = new int[maxSize];
            topIndex = -1;
        }
    
        public void push(int x) {
            if (topIndex < stackArray.length - 1) {
                stackArray[++topIndex] = x;
            }
        }
    
        public int pop() {
            if (topIndex < 0) {
                return -1;
            }
    
            // Calculate the actual value with increment
            int result = stackArray[topIndex] + incrementArray[topIndex];
    
            // Propagate the increment to the element below
            if (topIndex > 0) {
                incrementArray[topIndex - 1] += incrementArray[topIndex];
            }
    
            // Reset the increment for this position
            incrementArray[topIndex] = 0;
    
            topIndex--;
            return result;
        }
    
        public void increment(int k, int val) {
            if (topIndex >= 0) {
                // Apply increment to the topmost element of the range
                int incrementIndex = Math.min(topIndex, k - 1);
                incrementArray[incrementIndex] += val;
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1381_DesignAStackWithIncrementOperation_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1381_design_a_stack_with_increment_operation/java/Solution1381_DesignAStackWithIncrementOperation_Approach1Test.java)
- [`Solution1381_DesignAStackWithIncrementOperation_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1381_design_a_stack_with_increment_operation/java/Solution1381_DesignAStackWithIncrementOperation_Approach2Test.java)
- [`Solution1381_DesignAStackWithIncrementOperation_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1381_design_a_stack_with_increment_operation/java/Solution1381_DesignAStackWithIncrementOperation_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
