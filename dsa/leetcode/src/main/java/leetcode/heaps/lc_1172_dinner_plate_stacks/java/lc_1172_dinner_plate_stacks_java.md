<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1172 — Dinner Plate Stacks

### *Heaps & Priority Queues · Hash Table, Stack, Design, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1172** | 🔴 Hard | Hash Table, Stack, Design, Heap (Priority Queue) | [`Solution1172_DinnerPlateStacks.java`](./Solution1172_DinnerPlateStacks.java) | [Open Problem](https://leetcode.com/problems/dinner-plate-stacks/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have an infinite number of stacks arranged in a row and numbered (left to right) from `0`, each of the stacks has the same maximum capacity.

Implement the `DinnerPlates` class:

  * `DinnerPlates(int capacity)` Initializes the object with the maximum capacity of the stacks `capacity`.
  * `void push(int val)` Pushes the given integer `val` into the leftmost stack with a size less than `capacity`.
  * `int pop()` Returns the value at the top of the rightmost non-empty stack and removes it from that stack, and returns `-1` if all the stacks are empty.
  * `int popAtStack(int index)` Returns the value at the top of the stack with the given index `index` and removes it from that stack or returns `-1` if the stack with that given index is empty.



**Example 1:**
    
    
    **Input**
    ["DinnerPlates", "push", "push", "push", "push", "push", "popAtStack", "push", "push", "popAtStack", "popAtStack", "pop", "pop", "pop", "pop", "pop"]
    [[2], [1], [2], [3], [4], [5], [0], [20], [21], [0], [2], [], [], [], [], []]
    **Output**
    [null, null, null, null, null, null, 2, null, null, 20, 21, 5, 4, 3, 1, -1]
    
    **Explanation:** 
    DinnerPlates D = DinnerPlates(2);  // Initialize with capacity = 2
    D.push(1);
    D.push(2);
    D.push(3);
    D.push(4);
    D.push(5);         // The stacks are now:  2  4
                                               1  3  5
                                               ﹈ ﹈ ﹈
    D.popAtStack(0);   // Returns 2.  The stacks are now:     4
                                                           1  3  5
                                                           ﹈ ﹈ ﹈
    D.push(20);        // The stacks are now: 20  4
                                               1  3  5
                                               ﹈ ﹈ ﹈
    D.push(21);        // The stacks are now: 20  4 21
                                               1  3  5
                                               ﹈ ﹈ ﹈
    D.popAtStack(0);   // Returns 20.  The stacks are now:     4 21
                                                            1  3  5
                                                            ﹈ ﹈ ﹈
    D.popAtStack(2);   // Returns 21.  The stacks are now:     4
                                                            1  3  5
                                                            ﹈ ﹈ ﹈ 
    D.pop()            // Returns 5.  The stacks are now:      4
                                                            1  3 
                                                            ﹈ ﹈  
    D.pop()            // Returns 4.  The stacks are now:   1  3 
                                                            ﹈ ﹈   
    D.pop()            // Returns 3.  The stacks are now:   1 
                                                            ﹈   
    D.pop()            // Returns 1.  There are no stacks.
    D.pop()            // Returns -1.  There are still no stacks.
    

**Constraints:**

  * `1 <= capacity <= 2 * 10^4`
  * `1 <= val <= 2 * 10^4`
  * `0 <= index <= 10^5`
  * At most `2 * 10^5` calls will be made to `push`, `pop`, and `popAtStack`.

---

## ☕ Java Solutions

### 💡 Approach 1: TreeSet + ArrayList + Stack | Efficient Push & PopAtStack Handling — [`Solution1172_DinnerPlateStacks.java`](./Solution1172_DinnerPlateStacks.java)

#### 📝 Explanation

**Intuition**

The problem simulates a set of stacks (like a stack of dinner plates) with a fixed **capacity**.
- When a plate (value) is pushed, it should go to the **leftmost stack** that is not yet full.
- When popping, we remove from the **rightmost non-empty stack**.
- Additionally, we can pop from a **specific stack index** directly.

The challenge lies in efficiently managing **insertion and removal** while tracking which stacks are available for pushes and pops.

**Approach**

1. **Data Structures Used:**
   - A `List<Stack<Integer>>` to maintain multiple stacks.
   - A `TreeSet<Integer>` to track the indices of stacks that have available space (not full).

2. **Push Operation:**
   - Remove invalid indices from `TreeSet` (those >= list size).
   - If no valid index exists, create a new stack and add its index to `TreeSet`.
   - Push the element into the stack at the smallest index (leftmost available stack).
   - If the stack becomes full, remove that index from `TreeSet`.

3. **Pop Operation:**
   - Remove empty stacks from the end of the list.
   - If no stacks exist, return `-1`.
   - Pop from the last non-empty stack.
   - Add its index to `TreeSet` since it now has available space.
   - Again, clean up trailing empty stacks.

4. **PopAtStack Operation:**
   - If the stack index is invalid or empty, return `-1`.
   - Otherwise, pop from that specific stack and mark it as available by adding the index to `TreeSet`.

5. **Key Idea:**
   - `TreeSet` helps efficiently find the smallest available index for insertion.
   - The cleanup process ensures that the structure remains compact without unused empty stacks.

**🔗 Join the DSA Group**

Guys, you can join the group for any doubts and connect with other coders.
Discuss problems, share solutions, and grow together.

👉 [Join the WhatsApp Group Now](https://chat.whatsapp.com/Bq2L17JF1cdDsYv1LYCXMH)

**Complexity**

- **Time Complexity:**
  - `push()`: O(log n) (due to `TreeSet` operations)
  - `pop()`: O(log n) (for cleanup and updating set)
  - `popAtStack()`: O(log n)
- **Space Complexity:** O(n × capacity) — For storing stacks and the `TreeSet`.

_Explanation source: [original post](https://leetcode.com/problems/dinner-plate-stacks/solutions/7332398/)_

```java
import java.util.*;

public class Solution1172_DinnerPlateStacks {
    class DinnerPlates {
    
        List<Stack<Integer>> lt;
        TreeSet<Integer> set;
        int capacity;
    
        public DinnerPlates(int capacity) {
            set = new TreeSet<>();
            this.capacity = capacity;
            lt = new ArrayList<>();
        }
    
        public void push(int val) {
            while (!set.isEmpty() && set.first() >= lt.size()) {
                set.pollFirst();
            }
            if (set.isEmpty()) {
                lt.add(new Stack<>());
                set.add(lt.size() - 1);
            }
    
            int idx = set.first();
            Stack<Integer> st = lt.get(idx);
            st.push(val);
    
            if (st.size() == capacity) {
                set.remove(idx);
            }
        }
    
        public int pop() {
            while (!lt.isEmpty() && lt.get(lt.size() - 1).isEmpty()) {
                lt.remove(lt.size() - 1);
            }
    
            if (lt.isEmpty()) return -1;
    
            int idx = lt.size() - 1;
            Stack<Integer> st = lt.get(idx);
            int val = st.pop();
    
            set.add(idx);
    
            while (!lt.isEmpty() && lt.get(lt.size() - 1).isEmpty()) {
                set.remove(lt.size() - 1);
                lt.remove(lt.size() - 1);
            }
    
            return val;
        }
    
        public int popAtStack(int index) {
            if (index >= lt.size() || lt.get(index).isEmpty()) return -1;
            int ele = lt.get(index).pop();
            set.add(index);
            return ele;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1172_DinnerPlateStacksTest.java`](../../../../../../test/java/leetcode/heaps/lc_1172_dinner_plate_stacks/java/Solution1172_DinnerPlateStacksTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
