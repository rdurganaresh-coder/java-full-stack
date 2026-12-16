[← Back to Linked Lists](../../README.md)

# 🧩 #460 — LFU Cache (Python)

## 📖 Problem Statement

Design and implement a data structure for a [Least Frequently Used (LFU)](https://en.wikipedia.org/wiki/Least_frequently_used) cache.

Implement the `LFUCache` class:

  * `LFUCache(int capacity)` Initializes the object with the `capacity` of the data structure.
  * `int get(int key)` Gets the value of the `key` if the `key` exists in the cache. Otherwise, returns `-1`.
  * `void put(int key, int value)` Update the value of the `key` if present, or inserts the `key` if not already present. When the cache reaches its `capacity`, it should invalidate and remove the **least frequently used** key before inserting a new item. For this problem, when there is a **tie** (i.e., two or more keys with the same frequency), the **least recently used** `key` would be invalidated.



To determine the least frequently used key, a **use counter** is maintained for each key in the cache. The key with the smallest **use counter** is the least frequently used key.

When a key is first inserted into the cache, its **use counter** is set to `1` (due to the `put` operation). The **use counter** for a key in the cache is incremented either a `get` or `put` operation is called on it.

The functions `get` and `put` must each run in `O(1)` average time complexity.

**Example 1:**
    
    
    **Input**
    ["LFUCache", "put", "put", "get", "put", "get", "get", "put", "get", "get", "get"]
    [[2], [1, 1], [2, 2], [1], [3, 3], [2], [3], [4, 4], [1], [3], [4]]
    **Output**
    [null, null, null, 1, null, -1, 3, null, -1, 3, 4]
    
    **Explanation**
    // cnt(x) = the use counter for key x
    // cache=[] will show the last used order for tiebreakers (leftmost element is  most recent)
    LFUCache lfu = new LFUCache(2);
    lfu.put(1, 1);   // cache=[1,_], cnt(1)=1
    lfu.put(2, 2);   // cache=[2,1], cnt(2)=1, cnt(1)=1
    lfu.get(1);      // return 1
                     // cache=[1,2], cnt(2)=1, cnt(1)=2
    lfu.put(3, 3);   // 2 is the LFU key because cnt(2)=1 is the smallest, invalidate 2.
                     // cache=[3,1], cnt(3)=1, cnt(1)=2
    lfu.get(2);      // return -1 (not found)
    lfu.get(3);      // return 3
                     // cache=[3,1], cnt(3)=2, cnt(1)=2
    lfu.put(4, 4);   // Both 1 and 3 have the same cnt, but 1 is LRU, invalidate 1.
                     // cache=[4,3], cnt(4)=1, cnt(3)=2
    lfu.get(1);      // return -1 (not found)
    lfu.get(3);      // return 3
                     // cache=[3,4], cnt(4)=1, cnt(3)=3
    lfu.get(4);      // return 4
                     // cache=[4,3], cnt(4)=2, cnt(3)=3
    

**Constraints:**

  * `1 <= capacity <= 10^4`
  * `0 <= key <= 10^5`
  * `0 <= value <= 10^9`
  * At most `2 * 10^5` calls will be made to `get` and `put`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0460_LfuCache_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0460_lfu_cache/Solution0460_LfuCache_Approach1_test.py) · [`Solution0460_LfuCache_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0460_lfu_cache/Solution0460_LfuCache_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0460_LfuCache_Approach1.py`](./Solution0460_LfuCache_Approach1.py)

```python
class LFUCache:

    def __init__(self, capacity: int):
        self.cap = capacity
        self.key2val = {}
        self.key2freq = {}
        self.freq2key = collections.defaultdict(collections.OrderedDict)
        self.minf = 0

    def get(self, key: int) -> int:
        if key not in self.key2val:
            return -1
        oldfreq = self.key2freq[key]
        self.key2freq[key] = oldfreq + 1
        self.freq2key[oldfreq].pop(key)
        if not self.freq2key[oldfreq]:
            del self.freq2key[oldfreq]
        self.freq2key[oldfreq + 1][key] = 1
        if self.minf not in self.freq2key:
            self.minf += 1
        return self.key2val[key]

    def put(self, key: int, value: int) -> None:
        if self.cap <= 0:
            return
        if key in self.key2val:
            self.get(key)
            self.key2val[key] = value
            return

        if len(self.key2val) == self.cap:
            delkey, _ = self.freq2key[self.minf].popitem(last=False)
            del self.key2val[delkey]
            del self.key2freq[delkey]
        self.key2val[key] = value
        self.key2freq[key] = 1
        self.freq2key[1][key] = 1
        self.minf = 1
```

### 🐍 Python 2: The Easiest Implementation I Could Come Up With During My Interview | JAVA | CPP | PYTHON | — [`Solution0460_LfuCache_Approach2.py`](./Solution0460_LfuCache_Approach2.py)

#### 📝 Explanation

**Approach**

The LFU (Least Frequently Used) cache requires that both get() and put()
operations run in O(1) time. In addition to that, when the cache reaches
capacity, we must evict the element that has the smallest frequency of use.
If multiple elements have the same frequency, we remove the least recently
used among them.

So the problem has two ordering rules:
    1) Frequency order (LFU)
    2) Recency order inside the same frequency (LRU)

A single data structure cannot efficiently maintain both of these orders,
so we organize the cache in two layers.

------------------------------------------------------------

**Core Idea**

We group elements by their frequency of access.

For example, the cache might look conceptually like this:

    freq = 1 → [nodes used once]
    freq = 2 → [nodes used twice]
    freq = 3 → [nodes used three times]

Inside each frequency group, nodes are stored in LRU order. This means the
most recently used node stays at the front of the list, and the least
recently used node stays at the end.

------------------------------------------------------------

**Data Structures**

1) keyMap : HashMap<Key, Node>

This map allows us to immediately locate a node when get(key) is called.
Without this map, we would need to search through lists to find a node.

2) freqMap : HashMap<Frequency, DoublyLinkedList>

Each frequency value maps to a doubly linked list containing all nodes
with that frequency. The doubly linked list helps us maintain the LRU
ordering within the same frequency.

3) minFreq

This variable keeps track of the minimum frequency currently present in
the cache. It is extremely important during eviction because the node
that must be removed will always belong to this frequency bucket.

------------------------------------------------------------

**Node Structure**

Each node stores:
    key
    value
    frequency
    prev pointer
    next pointer

The key is stored inside the node so that when we evict a node from the
cache, we can remove the corresponding entry from keyMap in O(1) time.

------------------------------------------------------------

**Doubly Linked List**

Each frequency has its own doubly linked list. The list maintains nodes
in LRU order.

The list supports three operations:

add(node)
    Inserts the node at the front of the list. This represents the most
    recently used position.

remove(node)
    Removes a specific node from the list. This is needed when the node's
    frequency increases and it needs to move to a different list.

removeLast()
    Removes the node at the end of the list. This node represents the
    least recently used element within that frequency bucket and is
    selected during eviction.

------------------------------------------------------------

**get(key)**

When get() is called, we first check if the key exists in keyMap.

If the key is not present, we simply return -1.

If the key exists:
    1) Retrieve the corresponding node.
    2) Since the node has been accessed, its frequency increases.
    3) The node must be removed from its current frequency list.
    4) The node is then inserted into the list corresponding to
       the next frequency (freq + 1).

If the old frequency list becomes empty and it was the minimum frequency,
we update minFreq accordingly.

This logic is handled by a helper method called update(node).

------------------------------------------------------------

**update(node)**

This function handles the movement of a node between frequency lists.

Steps:
    1) Remove the node from its current frequency list.
    2) If that list becomes empty and the frequency was equal to minFreq,
       increment minFreq.
    3) Increase the node's frequency.
    4) Insert the node into the list corresponding to the new frequency.

------------------------------------------------------------

**put(key, value)**

There are two situations to handle.

Case 1: Key already exists

If the key is already present in the cache:
    - Update the node's value.
    - Call update(node) to increase its frequency since it was used again.

Case 2: Key does not exist

If the cache is already at full capacity:
    - We must evict one node.
    - The node to remove will be the least recently used element
      from the list corresponding to minFreq.
    - After removing that node, we also remove its entry from keyMap.

After eviction (or if capacity was not full):
    - Create a new node with frequency = 1.
    - Insert it into the frequency list for freq = 1.
    - Update minFreq to 1 because the new node is the least frequently used.

------------------------------------------------------------

**Complexity**

Both operations run in constant time because:

    - HashMap gives O(1) access to nodes
    - Doubly linked list supports O(1) insertion and removal
    - minFreq avoids scanning frequency buckets during eviction

Time Complexity:
    get()  -> O(1)
    put()  -> O(1)

Space Complexity:
    O(capacity)

_Explanation source: [original post](https://leetcode.com/problems/lfu-cache/solutions/7637488/)_

```python
from collections import defaultdict

class Node:
    def __init__(self,key,value):
        self.key = key
        self.value = value
        self.freq = 1
        self.prev = None
        self.next = None


class DLL:

    def __init__(self):
        self.head = Node(0,0)
        self.tail = Node(0,0)

        self.head.next = self.tail
        self.tail.prev = self.head

        self.size = 0

    def add(self,node):
        node.prev = self.head
        node.next = self.head.next

        self.head.next.prev = node
        self.head.next = node

        self.size += 1

    def remove(self,node):
        node.prev.next = node.next
        node.next.prev = node.prev
        self.size -= 1

    def remove_last(self):
        if self.size > 0:
            node = self.tail.prev
            self.remove(node)
            return node
        return None


class LFUCache:

    def __init__(self,capacity:int):
        self.capacity = capacity
        self.keyMap = {}
        self.freqMap = defaultdict(DLL)
        self.minFreq = 0

    def get(self,key:int)->int:

        if key not in self.keyMap:
            return -1

        node = self.keyMap[key]
        self.update(node)

        return node.value

    def put(self,key:int,value:int)->None:

        if self.capacity == 0:
            return

        if key in self.keyMap:
            node = self.keyMap[key]
            node.value = value
            self.update(node)
            return

        if len(self.keyMap) == self.capacity:
            list = self.freqMap[self.minFreq]
            removed = list.remove_last()
            del self.keyMap[removed.key]

        node = Node(key,value)
        self.keyMap[key] = node

        self.minFreq = 1
        self.freqMap[1].add(node)

    def update(self,node):

        freq = node.freq
        list = self.freqMap[freq]

        list.remove(node)

        if freq == self.minFreq and list.size == 0:
            self.minFreq += 1

        node.freq += 1

        self.freqMap[node.freq].add(node)
```
