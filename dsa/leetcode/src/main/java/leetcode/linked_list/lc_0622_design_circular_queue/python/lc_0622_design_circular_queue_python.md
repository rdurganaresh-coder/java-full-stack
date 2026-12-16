[← Back to Linked Lists](../../README.md)

# 🧩 #622 — Design Circular Queue (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0622_DesignCircularQueue_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0622_design_circular_queue/Solution0622_DesignCircularQueue_Approach1_test.py) · [`Solution0622_DesignCircularQueue_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0622_design_circular_queue/Solution0622_DesignCircularQueue_Approach2_test.py)

### 🐍 Python 1: Easy Implementation — [`Solution0622_DesignCircularQueue_Approach1.py`](./Solution0622_DesignCircularQueue_Approach1.py)

#### 📝 Explanation

**Intuition**

Using k for doing all the process, initializing k and using inside different function for enqueue,deque and full operations. Using ordinaru q.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

First initalize the queue and the k variable for every enqueue operation decrement k and for every deque operation increment k and if k==0 declare that the queue is full.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/design-circular-queue/solutions/6545462/)_

```python
class MyCircularQueue:

    def __init__(self, k: int):
        self.q=[]
        self.k=k

    def enQueue(self, value: int) -> bool:
        if self.k>0:
            self.q.append(value)
            self.k-=1
            return True
        return False

    def deQueue(self) -> bool:
        if self.q:
            self.q.pop(0)
            self.k+=1
            return True
        return False

    def Front(self) -> int:
        if self.q:
            return self.q[0]
        return -1

    def Rear(self) -> int:
        if self.q:
            return self.q[-1]
        return -1

    def isEmpty(self) -> bool:
        if not self.q:
            return True
        return False

    def isFull(self) -> bool:
        if self.k==0:
            return True
        return False


# Your MyCircularQueue object will be instantiated and called as such:
# obj = MyCircularQueue(k)
# param_1 = obj.enQueue(value)
# param_2 = obj.deQueue()
# param_3 = obj.Front()
# param_4 = obj.Rear()
# param_5 = obj.isEmpty()
# param_6 = obj.isFull()
```

### 🐍 Python 2: NeetCode Python — [`Solution0622_DesignCircularQueue_Approach2.py`](./Solution0622_DesignCircularQueue_Approach2.py)

```python
class Node:
    def __init__(self, val: int):
        self.val = val
        self.next = None


class MyCircularQueue:

    def __init__(self, k: int):
        self.head = self.tail = None
        self.capacity = k
        self.size = 0


    def enQueue(self, value: int) -> bool:
        if self.isFull():
            return False

        node = Node(value)
        if self.size == 0:
            self.head = self.tail = node
        else:
            self.tail.next = self.tail = node

        self.size += 1

        return True


    def deQueue(self) -> bool:
        if self.isEmpty():
            return False

        self.head = self.head.next
        self.size -= 1

        return True


    def Front(self) -> int:
        return -1 if self.isEmpty() else self.head.val


    def Rear(self) -> int:
        return -1 if self.isEmpty() else self.tail.val


    def isEmpty(self) -> bool:
        return self.size == 0


    def isFull(self) -> bool:
        return self.capacity == self.size
```
