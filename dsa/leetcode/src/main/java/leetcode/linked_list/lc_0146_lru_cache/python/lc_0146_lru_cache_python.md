[← Back to Linked Lists](../../README.md)

# 🧩 #146 — LRU Cache (Python)

## 📖 Problem Statement

Design a data structure that follows the constraints of a **[Least Recently Used (LRU) cache](https://en.wikipedia.org/wiki/Cache_replacement_policies#LRU)**.

Implement the `LRUCache` class:

  * `LRUCache(int capacity)` Initialize the LRU cache with **positive** size `capacity`.
  * `int get(int key)` Return the value of the `key` if the key exists, otherwise return `-1`.
  * `void put(int key, int value)` Update the value of the `key` if the `key` exists. Otherwise, add the `key-value` pair to the cache. If the number of keys exceeds the `capacity` from this operation, **evict** the least recently used key.



The functions `get` and `put` must each run in `O(1)` average time complexity.

**Example 1:**
    
    
    **Input**
    ["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
    [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
    **Output**
    [null, null, null, 1, null, -1, null, -1, 3, 4]
    
    **Explanation**
    LRUCache lRUCache = new LRUCache(2);
    lRUCache.put(1, 1); // cache is {1=1}
    lRUCache.put(2, 2); // cache is {1=1, 2=2}
    lRUCache.get(1);    // return 1
    lRUCache.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
    lRUCache.get(2);    // returns -1 (not found)
    lRUCache.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
    lRUCache.get(1);    // return -1 (not found)
    lRUCache.get(3);    // return 3
    lRUCache.get(4);    // return 4
    

**Constraints:**

  * `1 <= capacity <= 3000`
  * `0 <= key <= 10^4`
  * `0 <= value <= 10^5`
  * At most `2 * 10^5` calls will be made to `get` and `put`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0146_LruCache_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0146_lru_cache/Solution0146_LruCache_Approach1_test.py) · [`Solution0146_LruCache_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0146_lru_cache/Solution0146_LruCache_Approach2_test.py) · [`Solution0146_LruCache_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0146_lru_cache/Solution0146_LruCache_Approach3_test.py)

### 🐍 Python 1: [Easiest Imlementation🔥] | Doubly Linked List Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0146_LruCache_Approach1.py`](./Solution0146_LruCache_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The **Least Recently Used (LRU) Cache** is a data structure that removes the "oldest" (least recently accessed) item when it reaches its capacity.

To achieve $O(1)$ time complexity for both `get` and `put`, we combine two data structures:

1. **HashMap:** Provides $O(1)$ lookups for any key.
2. **Doubly Linked List:** Maintains the order of access. We move "fresh" items to the front and "stale" items stay at the back.

By using **Dummy Head** and **Dummy Tail** nodes, we avoid null pointer checks during node removal or insertion, making the code much cleaner.

---

**🚀 Approach**

1. **Data Structure Design:** Each node in the list stores both the `key` and `value`. The `key` is necessary so that when we evict from the list, we know which entry to remove from the HashMap.
2. **The `get(key)` Operation:**
* If the key doesn't exist in the HashMap, return `-1`.
* If it exists, the item is now "recently used." **Remove** it from its current position in the list and **Insert** it at the front (right after the dummy head).

3. **The `put(key, value)` Operation:**
* **If key exists:** Update the value, remove the node, and move it to the front.
* **If key is new:** * Check if the cache is at **capacity**. If so, delete the node right before the `tail` (the Least Recently Used item) and remove it from the HashMap.
* Create a new node and insert it at the front.

4. **Helper Methods:**
* `remove(node)`: Unlinks a node from its neighbors.
* `insertAtFront(node)`: Places a node between the `head` and the original `head.next`.

---

**📈 Complexity**

* **Time complexity:** $O(1)$ for both `get` and `put` operations.
* **Space complexity:** $O(C)$ where $C$ is the capacity of the cache, as we store at most $C$ nodes and HashMap entries.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/lru-cache/solutions/7621802/)_

```python
class Node:
    def __init__(self, key, val):
        self.key, self.val = key, val
        self.prev = self.next = None

class LRUCache:
    def __init__(self, capacity: int):
        self.cap = capacity
        self.cache = {}
        self.head, self.tail = Node(0, 0), Node(0, 0)
        self.head.next, self.tail.prev = self.tail, self.head

    def remove(self, node):
        prev, nxt = node.prev, node.next
        prev.next, nxt.prev = nxt, prev

    def insert(self, node):
        prev, nxt = self.head, self.head.next
        prev.next = nxt.prev = node
        node.next, node.prev = nxt, prev

    def get(self, key: int) -> int:
        if key in self.cache:
            self.remove(self.cache[key])
            self.insert(self.cache[key])
            return self.cache[key].val
        return -1

    def put(self, key: int, value: int) -> None:
        if key in self.cache:
            self.remove(self.cache[key])
        self.cache[key] = Node(key, value)
        self.insert(self.cache[key])
        if len(self.cache) > self.cap:
            lru = self.tail.prev
            self.remove(lru)
            del self.cache[lru.key]
```

### 🐍 Python 2: 【Video】doubly-linked list with Hash table solution — [`Solution0146_LruCache_Approach2.py`](./Solution0146_LruCache_Approach2.py)

#### 📝 Explanation

**Intuition**

doubly-linked list with Hash table

---

**Solution Video**

**[⭐️ 146. LRU Cache video is available from here](https://youtu.be/XM0eVHfKyF4)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

I think this question has two challenging parts.

1. We have to keep access order of data, because if we have data more than capacity, we have to remove LRU data.

2. `get` and `put` functions must be $$O(1)$$ time.

At first, I tried to solve this question with `deque`, because if we access some data, that data will be Most Recently Used(MRU), so just put that data at the last place of `deque`. If we want to remove LRU data, we can remove the first data in `deque`.

But problem is we can't meet $$O(1)$$ time when we remove data from `deque`.

It seems challenging to meet the problem's requirements using a deque, so I considered a similar data structure: a combination of a doubly-linked list and a hash table.

In this case, capacity is `2` and the first two operation are `put`.

Let's use doubly-linked list

**Execute get operation**

Next operation is `get 1`. By coincidence, `[1,1]` happens to be at the head of the doubly-linked list, but what if we want to access `[2,2]`? In that case, we would need to traverse through `[1,1]` to reach `[2,2]`, resulting in linear time complexity. **To avoid this, we use a hash table, so that we can access any data with $$O(1)$$ time.**

Acutually there is another problem. We can acesss any data $$O(1)$$ time. But since we accessed `[1,1]`, `[1,1]` will be MRU. **We should reorder the linked list.**

To do that, we have to access `[2,2]`, but accessing `[2,2]` is linear time, not $$O(1)$$. That is another problem.

**My strategy to avoid linear time is that we will have dummy nodes at the first and last places, so that we can access easily the first node and the last node.**

To access `[1,1]`, just `oldest.next`
To access `[2,2]`, just `latest.prev`

Let's reorder `[1,1]`. First of all, keep `node.prev` and `node.next`.

Since we remove `[1,1]`, `[2,2]` will be the first place, so

Let's call that `remove` function.

Then we have to put `[1,1]` at the last position. But wait. you may think `[1,1]` was already removed from the linked list. Don't worry. We have hashMap to access each data.

We use `latest`.

We put `[1,1]` between `[2,2]` and `latest`.

Now the linked list is like this.

Let's call that `insert` function.

**Execute put operation**

Next there is `put` operation with `[3,3]`. If we don't have the same key, just add `[3,3]` to `hashMap` and to the last position in the linked list(= `insert` function). If we have it, execute `remove` function then add it to hashMap and the last position in the linked list(= `insert` function).

If number of data is greater than capacity, we will remove `LRU` data from the `linked list` and `hashMap`.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(capacity)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

---

**Other LinkedList Problem**

**[⭐️ 234. Palindrome Linked List video is available from here](https://youtu.be/X6VjvRSC0-E)**

_Explanation source: [original post](https://leetcode.com/problems/lru-cache/solutions/8509804/)_

```python
# doubly-linked list
class Node:
    def __init__(self, key, val):
        self.key = key
        self.val = val
        self.prev = None
        self.next = None
```

### 🐍 Python 3: NeetCode Python — [`Solution0146_LruCache_Approach3.py`](./Solution0146_LruCache_Approach3.py)

```python
class Node:
    def __init__(self, key, val):
        self.key, self.val = key, val
        self.prev = self.next = None


class LRUCache:
    def __init__(self, capacity: int):
        self.cap = capacity
        self.cache = {}  # map key to node

        self.left, self.right = Node(0, 0), Node(0, 0)
        self.left.next, self.right.prev = self.right, self.left

    # remove node from list
    def remove(self, node):
        prev, nxt = node.prev, node.next
        prev.next, nxt.prev = nxt, prev

    # insert node at right
    def insert(self, node):
        prev, nxt = self.right.prev, self.right
        prev.next = nxt.prev = node
        node.next, node.prev = nxt, prev

    def get(self, key: int) -> int:
        if key in self.cache:
            self.remove(self.cache[key])
            self.insert(self.cache[key])
            return self.cache[key].val
        return -1

    def put(self, key: int, value: int) -> None:
        if key in self.cache:
            self.remove(self.cache[key])
        self.cache[key] = Node(key, value)
        self.insert(self.cache[key])

        if len(self.cache) > self.cap:
            # remove from the list and delete the LRU from hashmap
            lru = self.left.next
            self.remove(lru)
            del self.cache[lru.key]
```
