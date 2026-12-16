<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #641 — Design Circular Deque

### *Linked Lists · Array, Linked List, Design, Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#641** | 🟡 Medium | Array, Linked List, Design, Queue | [`Solution0641_DesignCircularDeque_Approach1.java`](./Solution0641_DesignCircularDeque_Approach1.java) · [`Solution0641_DesignCircularDeque_Approach2.java`](./Solution0641_DesignCircularDeque_Approach2.java) | [Open Problem](https://leetcode.com/problems/design-circular-deque/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design your implementation of the circular double-ended queue (deque).

Implement the `MyCircularDeque` class:

  * `MyCircularDeque(int k)` Initializes the deque with a maximum size of `k`.
  * `boolean insertFront()` Adds an item at the front of Deque. Returns `true` if the operation is successful, or `false` otherwise.
  * `boolean insertLast()` Adds an item at the rear of Deque. Returns `true` if the operation is successful, or `false` otherwise.
  * `boolean deleteFront()` Deletes an item from the front of Deque. Returns `true` if the operation is successful, or `false` otherwise.
  * `boolean deleteLast()` Deletes an item from the rear of Deque. Returns `true` if the operation is successful, or `false` otherwise.
  * `int getFront()` Returns the front item from the Deque. Returns `-1` if the deque is empty.
  * `int getRear()` Returns the last item from Deque. Returns `-1` if the deque is empty.
  * `boolean isEmpty()` Returns `true` if the deque is empty, or `false` otherwise.
  * `boolean isFull()` Returns `true` if the deque is full, or `false` otherwise.



**Example 1:**
    
    
    **Input**
    ["MyCircularDeque", "insertLast", "insertLast", "insertFront", "insertFront", "getRear", "isFull", "deleteLast", "insertFront", "getFront"]
    [[3], [1], [2], [3], [4], [], [], [], [4], []]
    **Output**
    [null, true, true, true, false, 2, true, true, true, 4]
    
    **Explanation**
    MyCircularDeque myCircularDeque = new MyCircularDeque(3);
    myCircularDeque.insertLast(1);  // return True
    myCircularDeque.insertLast(2);  // return True
    myCircularDeque.insertFront(3); // return True
    myCircularDeque.insertFront(4); // return False, the queue is full.
    myCircularDeque.getRear();      // return 2
    myCircularDeque.isFull();       // return True
    myCircularDeque.deleteLast();   // return True
    myCircularDeque.insertFront(4); // return True
    myCircularDeque.getFront();     // return 4
    

**Constraints:**

  * `1 <= k <= 1000`
  * `0 <= value <= 1000`
  * At most `2000` calls will be made to `insertFront`, `insertLast`, `deleteFront`, `deleteLast`, `getFront`, `getRear`, `isEmpty`, `isFull`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0641_DesignCircularDeque_Approach1.java`](./Solution0641_DesignCircularDeque_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube Explanation**

Edited:
> If Deque nhi pta watch video, You will be like maaza aa gya!

> Just Go on to slides read carefully,
You will Surely get the concept
**Intuition & Approach**

**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/design-circular-deque/solutions/5841935/)_

```java
import java.util.*;

public class Solution0641_DesignCircularDeque_Approach1 {
    class Node {
    
        public int val;
        public Node next;
        public Node prev;
    
        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }
    
    class MyCircularDeque {
    
        Node head;
        Node rear;
        int size;
        int capacity;
    
        public MyCircularDeque(int k) {
            size = 0;
            capacity = k;
        }
    
        public boolean insertFront(int value) {
            if (isFull()) return false;
            if (head == null) {
                // first element in list
                head = new Node(value, null, null);
                rear = head;
            } else {
                // add new head
                Node newHead = new Node(value, head, null);
                head.prev = newHead;
                head = newHead;
            }
            size++;
            return true;
        }
    
        public boolean insertLast(int value) {
            if (isFull()) return false;
            if (head == null) {
                // first element in list
                head = new Node(value, null, null);
                rear = head;
            } else {
                // add new element to end
                rear.next = new Node(value, null, rear);
                rear = rear.next;
            }
            size++;
            return true;
        }
    
        public boolean deleteFront() {
            if (isEmpty()) return false;
            if (size == 1) {
                head = null;
                rear = null;
            } else {
                head = head.next;
            }
            size--;
            return true;
        }
    
        public boolean deleteLast() {
            if (isEmpty()) return false;
            if (size == 1) {
                head = null;
                rear = null;
            } else {
                // update rear to the previous node
                rear = rear.prev;
            }
            size--;
            return true;
        }
    
        public int getFront() {
            if (isEmpty()) return -1;
            return head.val;
        }
    
        public int getRear() {
            if (isEmpty()) return -1;
            return rear.val;
        }
    
        public boolean isEmpty() {
            return size == 0;
        }
    
        public boolean isFull() {
            return size == capacity;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0641_DesignCircularDeque_Approach2.java`](./Solution0641_DesignCircularDeque_Approach2.java)

```java
import java.util.*;

public class Solution0641_DesignCircularDeque_Approach2 {
    class MyCircularDeque {
    
        int[] array;
        int front;
        int rear;
        int size;
        int capacity;
    
        public MyCircularDeque(int k) {
            array = new int[k];
            size = 0;
            capacity = k;
            front = 0;
            rear = k - 1;
        }
    
        public boolean insertFront(int value) {
            if (isFull()) return false;
            front = (front - 1 + capacity) % capacity;
            array[front] = value;
            size++;
            return true;
        }
    
        public boolean insertLast(int value) {
            if (isFull()) return false;
            rear = (rear + 1) % capacity;
            array[rear] = value;
            size++;
            return true;
        }
    
        public boolean deleteFront() {
            if (isEmpty()) return false;
            front = (front + 1) % capacity;
            size--;
            return true;
        }
    
        public boolean deleteLast() {
            if (isEmpty()) return false;
            rear = (rear - 1 + capacity) % capacity;
            size--;
            return true;
        }
    
        public int getFront() {
            if (isEmpty()) return -1;
            return array[front];
        }
    
        public int getRear() {
            if (isEmpty()) return -1;
            return array[rear];
        }
    
        public boolean isEmpty() {
            return size == 0;
        }
    
        public boolean isFull() {
            return size == capacity;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0641_DesignCircularDeque_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0641_design_circular_deque/java/Solution0641_DesignCircularDeque_Approach1Test.java)
- [`Solution0641_DesignCircularDeque_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0641_design_circular_deque/java/Solution0641_DesignCircularDeque_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
