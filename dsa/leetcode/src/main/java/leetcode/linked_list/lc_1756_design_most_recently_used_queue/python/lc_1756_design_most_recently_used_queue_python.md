[← Back to Linked Lists](../../README.md)

# 🧩 #1756 — Design Most Recently Used Queue (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/design-most-recently-used-queue/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1756_DesignMostRecentlyUsedQueue_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1756_design_most_recently_used_queue/Solution1756_DesignMostRecentlyUsedQueue_Approach1_test.py) · [`Solution1756_DesignMostRecentlyUsedQueue_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1756_design_most_recently_used_queue/Solution1756_DesignMostRecentlyUsedQueue_Approach2_test.py) · [`Solution1756_DesignMostRecentlyUsedQueue_Approach3_test.py`](../../../../../../test/python/linked_list/lc_1756_design_most_recently_used_queue/Solution1756_DesignMostRecentlyUsedQueue_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1756_DesignMostRecentlyUsedQueue_Approach1.py`](./Solution1756_DesignMostRecentlyUsedQueue_Approach1.py)

```python
class MRUQueue:

    def __init__(self, n: int):
        # Initialize the queue with numbers from 1 to n
        self.queue = [i for i in range(1, n + 1)]

    def fetch(self, k: int) -> int:
        # Get the k-th element (1-indexed)
        value = self.queue.pop(k - 1)
        # Append the element to the end of the queue
        self.queue.append(value)
        return value
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1756_DesignMostRecentlyUsedQueue_Approach2.py`](./Solution1756_DesignMostRecentlyUsedQueue_Approach2.py)

```python
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next


class MRUQueue:

    def __init__(self, n: int):
        self.head = ListNode()
        self.tail = self.head
        current = self.head
        for i in range(1, n + 1):
            current.next = ListNode(i)
            current = current.next

        self.tail = current

    def fetch(self, k: int) -> int:
        current = self.head
        for _ in range(1, k):
            current = current.next

        # Fetch node value
        val = current.next.val

        # Move fetched node to tail
        self.tail.next = current.next
        current.next = current.next.next
        self.tail = self.tail.next
        self.tail.next = None

        return val
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1756_DesignMostRecentlyUsedQueue_Approach3.py`](./Solution1756_DesignMostRecentlyUsedQueue_Approach3.py)

```python
class MRUQueue:

    def __init__(self, n: int):
        self.total_elements = n
        self.BUCKET_SIZE = int(n**0.5)
        self.data = []
        self.index = []
        for number in range(1, n + 1):
            bucket_index = (number - 1) // self.BUCKET_SIZE
            if bucket_index == len(self.data):
                self.data.append([])
                self.index.append(number)
            self.data[-1].append(number)

    def fetch(self, k: int) -> int:
        bucket_index = self.upper_bound(self.index, k) - 1
        element = self.data[bucket_index][k - self.index[bucket_index]]
        del self.data[bucket_index][k - self.index[bucket_index]]
        for i in range(bucket_index + 1, len(self.index)):
            self.index[i] -= 1

        if len(self.data[-1]) >= self.BUCKET_SIZE:
            self.data.append([])
            self.index.append(self.total_elements)
        self.data[-1].append(element)

        if len(self.data[bucket_index]) == 0:
            del self.data[bucket_index]
            del self.index[bucket_index]

        return element

    def upper_bound(self, nums, target):
        left, right = 0, len(nums)
        while left < right:
            mid = (left + right) // 2
            if nums[mid] > target:
                right = mid
            else:
                left = mid + 1
        return left
```
