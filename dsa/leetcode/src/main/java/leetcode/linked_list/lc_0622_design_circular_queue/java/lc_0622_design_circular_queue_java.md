<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #622 — Design Circular Queue

### *Linked Lists · Array, Linked List, Design, Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#622** | 🟡 Medium | Array, Linked List, Design, Queue | [`Solution0622_DesignCircularQueue_Approach1.java`](./Solution0622_DesignCircularQueue_Approach1.java) · [`Solution0622_DesignCircularQueue_Approach2.java`](./Solution0622_DesignCircularQueue_Approach2.java) · [`Solution0622_DesignCircularQueue_Approach3.java`](./Solution0622_DesignCircularQueue_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-circular-queue/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design your implementation of the circular queue. The circular queue is a linear data structure in which the operations are performed based on FIFO (First In First Out) principle, and the last position is connected back to the first position to make a circle. It is also called "Ring Buffer".

One of the benefits of the circular queue is that we can make use of the spaces in front of the queue. In a normal queue, once the queue becomes full, we cannot insert the next element even if there is a space in front of the queue. But using the circular queue, we can use the space to store new values.

Implement the `MyCircularQueue` class:

  * `MyCircularQueue(k)` Initializes the object with the size of the queue to be `k`.
  * `int Front()` Gets the front item from the queue. If the queue is empty, return `-1`.
  * `int Rear()` Gets the last item from the queue. If the queue is empty, return `-1`.
  * `boolean enQueue(int value)` Inserts an element into the circular queue. Return `true` if the operation is successful.
  * `boolean deQueue()` Deletes an element from the circular queue. Return `true` if the operation is successful.
  * `boolean isEmpty()` Checks whether the circular queue is empty or not.
  * `boolean isFull()` Checks whether the circular queue is full or not.



You must solve the problem without using the built-in queue data structure in your programming language. 

**Example 1:**
    
    
    **Input**
    ["MyCircularQueue", "enQueue", "enQueue", "enQueue", "enQueue", "Rear", "isFull", "deQueue", "enQueue", "Rear"]
    [[3], [1], [2], [3], [4], [], [], [], [4], []]
    **Output**
    [null, true, true, true, false, 3, true, true, true, 4]
    
    **Explanation**
    MyCircularQueue myCircularQueue = new MyCircularQueue(3);
    myCircularQueue.enQueue(1); // return True
    myCircularQueue.enQueue(2); // return True
    myCircularQueue.enQueue(3); // return True
    myCircularQueue.enQueue(4); // return False
    myCircularQueue.Rear();     // return 3
    myCircularQueue.isFull();   // return True
    myCircularQueue.deQueue();  // return True
    myCircularQueue.enQueue(4); // return True
    myCircularQueue.Rear();     // return 4
    

**Constraints:**

  * `1 <= k <= 1000`
  * `0 <= value <= 1000`
  * At most `3000` calls will be made to `enQueue`, `deQueue`, `Front`, `Rear`, `isEmpty`, and `isFull`.

---

## ☕ Java Solutions

### 💡 Approach 1: Cpp / Java ||🫅Array ||👍100% beats || Easy to understand  — [`Solution0622_DesignCircularQueue_Approach1.java`](./Solution0622_DesignCircularQueue_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

We use a fixed-size array with two pointers (`front` and `rear`) to simulate a circular queue. To avoid ambiguity between full and empty states, we allocate an extra space (`k + 1` instead of `k`).

---
**🔍 Approach**

- Maintain an array of size `k + 1`
- Track positions using:
  - `front` → index of the front element
  - `rear` → index where the next element will be inserted
- **Empty condition**: `front == rear`
- **Full condition**: `(rear + 1) % size == front`

---
**⏱ Complexity**

- **Time Complexity**:
  All operations (`enQueue`, `deQueue`, `Front`, `Rear`, `isEmpty`, `isFull`) are **O(1)**.

- **Space Complexity**:
  **O(k)** for the internal array of size `k + 1`.

---

---

_Explanation source: [original post](https://leetcode.com/problems/design-circular-queue/solutions/6741218/)_

```java
import java.util.*;

public class Solution0622_DesignCircularQueue_Approach1 {
    class MyCircularQueue {
        private int[] queue;
        private int front;
        private int rear;
        private int size;
    
        public MyCircularQueue(int k) {
            queue = new int[k + 1]; 
            size = k + 1;
            front = 0;
            rear = 0;
        }
    
        public boolean enQueue(int value) {
            if (isFull()) return false;
            queue[rear] = value;
            rear = (rear + 1) % size;
            return true;
        }
    
        public boolean deQueue() {
            if (isEmpty()) return false;
            front = (front + 1) % size;
            return true;
        }
    
        public int Front() {
            if (isEmpty()) return -1;
            return queue[front];
        }
    
        public int Rear() {
            if (isEmpty()) return -1;
            return queue[(rear - 1 + size) % size];
        }
    
        public boolean isEmpty() {
            return front == rear;
        }
    
        public boolean isFull() {
            return (rear + 1) % size == front;
        }
    }
}
```

### 💡 Approach 2: [Beats 100%🔥] Queue Using Array | Beginner Friendly Implementation 🚀 — [`Solution0622_DesignCircularQueue_Approach2.java`](./Solution0622_DesignCircularQueue_Approach2.java)

#### 📝 Explanation

**Intuition**

A **circular queue** is an optimized version of a standard queue that uses a fixed-size array. Instead of shifting elements on insertion or deletion, we use **modular arithmetic** to efficiently move `front` and `rear` pointers in a circular manner.

To come up with this approach:
1. **Avoid shifting elements:** In a regular queue, `deQueue()` requires shifting elements, making it $$O(n)$$. Instead, maintaining `front` and `rear` pointers allows constant-time operations.
2. **Wrap around:** When inserting at the last position, the next insertion should go to index `0` if there's space left.
3. **Track size:** A simple counter helps differentiate between an empty and a full queue, avoiding ambiguity when `front == rear`.

**Approach**

1. **Array-based storage:** Maintain a `data[]` array of size `k` to store elements.
2. **Front & Rear pointers:**
   - `front`: Points to the first element.
   - `rear`: Points to the last inserted element.
   - Both move in a circular manner using `(index + 1) % k`.
3. **Operations:**
   - **`enQueue(value)`**: Insert `value` at `(rear + 1) % k`, update `rear`, and increment `size`.
   - **`deQueue()`**: Move `front` to `(front + 1) % k`, decrement `size`.
   - **`Front()` & `Rear()`**: Return values at `front` and `rear`.
   - **`isEmpty()` & `isFull()`**: Check `size` against `0` and `k`.

**Complexity**

- **Enqueue (`enQueue`)**: $$O(1)$$
- **Dequeue (`deQueue`)**: $$O(1)$$
- **Front & Rear retrieval**: $$O(1)$$
- **Space Complexity**: $$O(n)$$ (Fixed-size array)

_Explanation source: [original post](https://leetcode.com/problems/design-circular-queue/solutions/6465798/)_

```java
import java.util.*;

public class Solution0622_DesignCircularQueue_Approach2 {
    class MyCircularQueue {
        int[] data;
        int front = 0;  // Points to the first element
        int rear = -1;  // Points to the last element
        int size = 0;   // Tracks the number of elements
    
        public MyCircularQueue(int k) {
            data = new int[k];
        }
    
        public boolean enQueue(int value) {
            if (size == data.length) return false; // Queue is full
            rear = (rear + 1) % data.length;  // Move rear circularly
            data[rear] = value;
            size++;
            return true;
        }
    
        public boolean deQueue() {
            if (size == 0) return false; // Queue is empty
            front = (front + 1) % data.length; // Move front circularly
            size--;
            return true;
        }
    
        public int Front() {
            return size == 0 ? -1 : data[front]; // Return front element
        }
    
        public int Rear() {
            return size == 0 ? -1 : data[rear]; // Return rear element
        }
    
        public boolean isEmpty() {
            return size == 0;
        }
    
        public boolean isFull() {
            return size == data.length;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0622_DesignCircularQueue_Approach3.java`](./Solution0622_DesignCircularQueue_Approach3.java)

```java
import java.util.*;

public class Solution0622_DesignCircularQueue_Approach3 {
    class MyCircularQueue {
        Node head=null;
        Node tail=null;
    
        int currentLength=0;
        int totalLength=0;
        public MyCircularQueue(int k) {
            head=new Node(-1);
            tail=new Node(-1);
    
            head.next=tail;
            head.prev=tail;
    
            tail.next=head;
            tail.prev =head;
    
            totalLength=k;
        }
        
        public boolean enQueue(int value) {
            if(isFull()){
                return false;
            }
    
            Node left = head.prev;
            Node right= head;
    
            Node temp = new Node(value);
    
            temp.next= right;
    
            right.prev = temp;
    
            left.next=temp;
    
            temp.prev=left;
    
            currentLength++;
    
            
    
            return true;
        }
        
        public boolean deQueue() {
            if(isEmpty()){
                return false;
            }
    
            Node left = tail;
            Node right= tail.next.next;
     
           left.next = right;
    
           right.prev = left;
    
    
            currentLength--;
    
            return true;
        }
        
        public int Front() {
            if(currentLength<=0){
                return -1;
            }
    
            return tail.next.val;
        }
        
        public int Rear() {
            if(currentLength<=0){
                return -1;
            }
    
            return head.prev.val;
        }
        
        public boolean isEmpty() {
            return currentLength==0 ? true : false;
        }
        
        public boolean isFull() {
            return currentLength==totalLength ? true : false;
        }
    
    }
    
    class Node{
        int val;
        Node next=null;
        Node prev=null;
    
        Node(int val){
            this.val=val;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0622_DesignCircularQueue_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0622_design_circular_queue/java/Solution0622_DesignCircularQueue_Approach1Test.java)
- [`Solution0622_DesignCircularQueue_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0622_design_circular_queue/java/Solution0622_DesignCircularQueue_Approach2Test.java)
- [`Solution0622_DesignCircularQueue_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0622_design_circular_queue/java/Solution0622_DesignCircularQueue_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
