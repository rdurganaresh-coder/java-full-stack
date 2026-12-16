<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #895 — Maximum Frequency Stack

### *Stacks & Queues · Hash Table, Stack, Design, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#895** | 🔴 Hard | Hash Table, Stack, Design, Ordered Set | [`Solution0895_MaximumFrequencyStack.java`](./Solution0895_MaximumFrequencyStack.java) | [Open Problem](https://leetcode.com/problems/maximum-frequency-stack/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a stack-like data structure to push elements to the stack and pop the most frequent element from the stack.

Implement the `FreqStack` class:

  * `FreqStack()` constructs an empty frequency stack.
  * `void push(int val)` pushes an integer `val` onto the top of the stack.
  * `int pop()` removes and returns the most frequent element in the stack. 
    * If there is a tie for the most frequent element, the element closest to the stack's top is removed and returned.



**Example 1:**
    
    
    **Input**
    ["FreqStack", "push", "push", "push", "push", "push", "push", "pop", "pop", "pop", "pop"]
    [[], [5], [7], [5], [7], [4], [5], [], [], [], []]
    **Output**
    [null, null, null, null, null, null, null, 5, 7, 5, 4]
    
    **Explanation**
    FreqStack freqStack = new FreqStack();
    freqStack.push(5); // The stack is [5]
    freqStack.push(7); // The stack is [5,7]
    freqStack.push(5); // The stack is [5,7,5]
    freqStack.push(7); // The stack is [5,7,5,7]
    freqStack.push(4); // The stack is [5,7,5,7,4]
    freqStack.push(5); // The stack is [5,7,5,7,4,5]
    freqStack.pop();   // return 5, as 5 is the most frequent. The stack becomes [5,7,5,7,4].
    freqStack.pop();   // return 7, as 5 and 7 is the most frequent, but 7 is closest to the top. The stack becomes [5,7,5,4].
    freqStack.pop();   // return 5, as 5 is the most frequent. The stack becomes [5,7,4].
    freqStack.pop();   // return 4, as 4, 5 and 7 is the most frequent, but 4 is closest to the top. The stack becomes [5,7].
    

**Constraints:**

  * `0 <= val <= 10^9`
  * At most `2 * 10^4` calls will be made to `push` and `pop`.
  * It is guaranteed that there will be at least one element in the stack before calling `pop`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0895_MaximumFrequencyStack.java`](./Solution0895_MaximumFrequencyStack.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

There are many ways to solve this problem, but the description gives us two clues as to the most efficient way to do so. First, any time the word "frequency" is used, we\'re most likely going to need to make a **frequency map**. Second, they use the word "stack" in the title, so we should look at the possibility of a **stack** solution.

In this instance, we should consider a **2D stack**, with frequency on one side and input order on the other. This **stack** will hold each individual instance of a value (**x**) pushed separately by what the frequency was at the time of insertion.

Frequency will work here because it starts at **1** and will increment from there. If we remember to **pop** off unused frequencies, then the top of the frequency dimension of our **stack** (**stack[stack.length-1]**) will always represent the most frequent element, while the top of the input order dimension will represent the most recently seen value.

Our frequency map (**fmap**) will be used to keep track of the current frequencies of seen elements, so we know where to enter new ones into our stack.

---

**Implementation**

Since our frequencies are **1-indexed** and the **stack** is **0-indexed**, we have to insert a dummy **0-index** for all languages except Javascript, which lets you directly access even undefined array elements by index.

---

**Javascript Code**

The best result for the code below is **280ms / 58.6MB** (beats 100% / 76%).

---

**Python Code**

The best result for the code below is **280ms / MB** (beats 100% / 15%).

---

**Java Code**

The best result for the code below is **23ms / 47.7MB** (beats 98% / 88%).

---

**C++ Code**

The best result for the code below is **152ms / 79.6MB** (beats 98% / 87%).

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-stack/solutions/1086543/)_

```java
import java.util.*;

public class Solution0895_MaximumFrequencyStack {
    class FreqStack {
        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Stack<Integer>> m = new HashMap<>();
        int maxfreq = 0;
    
        public void push(int x) {
            int f = freq.getOrDefault(x, 0) + 1;
            freq.put(x, f);
            maxfreq = Math.max(maxfreq, f);
            if (!m.containsKey(f)) m.put(f, new Stack<Integer>());
            m.get(f).add(x);
        }
    
        public int pop() {
            int x = m.get(maxfreq).pop();
            freq.put(x, maxfreq - 1);
            if (m.get(maxfreq).size() == 0) maxfreq--;
            return x;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0895_MaximumFrequencyStackTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0895_maximum_frequency_stack/java/Solution0895_MaximumFrequencyStackTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
