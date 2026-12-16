<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #460 — LFU Cache

### *Linked Lists · Hash Table, Linked List, Design, Doubly-Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#460** | 🔴 Hard | Hash Table, Linked List, Design, Doubly-Linked List | [`Solution0460_LfuCache_Approach1.java`](./Solution0460_LfuCache_Approach1.java) · [`Solution0460_LfuCache_Approach2.java`](./Solution0460_LfuCache_Approach2.java) · [`Solution0460_LfuCache_Approach3.java`](./Solution0460_LfuCache_Approach3.java) | [Open Problem](https://leetcode.com/problems/lfu-cache/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0460_LfuCache_Approach1.java`](./Solution0460_LfuCache_Approach1.java)

```java
import java.util.*;

public class Solution0460_LfuCache_Approach1 {
    class LFUCache {
    
        // key: original key, value: frequency and original value.
        private Map<Integer, Pair<Integer, Integer>> cache;
        // key: frequency, value: All keys that have the same frequency.
        private Map<Integer, LinkedHashSet<Integer>> frequencies;
        private int minf;
        private int capacity;
    
        private void insert(int key, int frequency, int value) {
            cache.put(key, new Pair<>(frequency, value));
            frequencies.putIfAbsent(frequency, new LinkedHashSet<>());
            frequencies.get(frequency).add(key);
        }
    
        public LFUCache(int capacity) {
            cache = new HashMap<>();
            frequencies = new HashMap<>();
            minf = 0;
            this.capacity = capacity;
        }
    
        public int get(int key) {
            Pair<Integer, Integer> frequencyAndValue = cache.get(key);
            if (frequencyAndValue == null) {
                return -1;
            }
            final int frequency = frequencyAndValue.getKey();
            final Set<Integer> keys = frequencies.get(frequency);
            keys.remove(key);
            if (keys.isEmpty()) {
                frequencies.remove(frequency);
    
                if (minf == frequency) {
                    ++minf;
                }
            }
            final int value = frequencyAndValue.getValue();
            insert(key, frequency + 1, value);
            return value;
        }
    
        public void put(int key, int value) {
            if (capacity <= 0) {
                return;
            }
            Pair<Integer, Integer> frequencyAndValue = cache.get(key);
            if (frequencyAndValue != null) {
                cache.put(key, new Pair<>(frequencyAndValue.getKey(), value));
                get(key);
                return;
            }
            if (capacity == cache.size()) {
                final Set<Integer> keys = frequencies.get(minf);
                final int keyToDelete = keys.iterator().next();
                cache.remove(keyToDelete);
                keys.remove(keyToDelete);
                if (keys.isEmpty()) {
                    frequencies.remove(minf);
                }
            }
            minf = 1;
            insert(key, 1, value);
        }
    }
}
```

### 💡 Approach 2: The Easiest Implementation I Could Come Up With During My Interview | JAVA | CPP | PYTHON | — [`Solution0460_LfuCache_Approach2.java`](./Solution0460_LfuCache_Approach2.java)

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

```java
public class Solution0460_LfuCache_Approach2 {
    import java.util.*;
    
    class LFUCache {
    
        class Node {
            int key, value, freq;
            Node prev, next;
    
            Node(int k, int v) {
                key = k;
                value = v;
                freq = 1;
            }
        }
    
        class DLL {
            Node head = new Node(0,0);
            Node tail = new Node(0,0);
            int size = 0;
    
            DLL() {
                head.next = tail;
                tail.prev = head;
            }
    
            void add(Node node) {
                node.prev = head;
                node.next = head.next;
                head.next.prev = node;
                head.next = node;
                size++;
            }
    
            void remove(Node node) {
                node.prev.next = node.next;
                node.next.prev = node.prev;
                size--;
            }
    
            Node removeLast() {
                if(size > 0) {
                    Node node = tail.prev;
                    remove(node);
                    return node;
                }
                return null;
            }
        }
    
        Map<Integer, Node> keyMap = new HashMap<>();
        Map<Integer, DLL> freqMap = new HashMap<>();
    
        int capacity;
        int minFreq;
    
        public LFUCache(int capacity) {
            this.capacity = capacity;
        }
    
        public int get(int key) {
            if(!keyMap.containsKey(key)) return -1;
    
            Node node = keyMap.get(key);
            update(node);
            return node.value;
        }
    
        public void put(int key, int value) {
    
            if(capacity == 0) return;
    
            if(keyMap.containsKey(key)) {
                Node node = keyMap.get(key);
                node.value = value;
                update(node);
                return;
            }
    
            if(keyMap.size() == capacity) {
                DLL list = freqMap.get(minFreq);
                Node removed = list.removeLast();
                keyMap.remove(removed.key);
            }
    
            Node node = new Node(key,value);
            keyMap.put(key,node);
    
            minFreq = 1;
    
            freqMap.putIfAbsent(1,new DLL());
            freqMap.get(1).add(node);
        }
    
        private void update(Node node) {
    
            int freq = node.freq;
            DLL list = freqMap.get(freq);
    
            list.remove(node);
    
            if(freq == minFreq && list.size == 0) {
                minFreq++;
            }
    
            node.freq++;
    
            freqMap.putIfAbsent(node.freq,new DLL());
            freqMap.get(node.freq).add(node);
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0460_LfuCache_Approach3.java`](./Solution0460_LfuCache_Approach3.java)

```java
import java.util.*;

public class Solution0460_LfuCache_Approach3 {
    class LFUCache {
        private static class Entry {
            int key;
            int value;
            int freq;
    
            public Entry(int key, int value, int freq) {
                this.key = key;
                this.value = value;
                this.freq = freq;
            }
        }
    
        private final int capacity;
        private int minFreq = 0;
        private final Map<Integer, Entry> entries = new HashMap<>();
        private final Map<Integer, LinkedHashSet<Entry>> freqMap = new HashMap<>();
    
        public LFUCache(int capacity) {
            this.capacity = capacity;
        }
    
        public int get(int key) {
            Entry e = entries.get(key);
            if (e == null) return -1;
            updateFrequency(e);
            return e.value;
        }
    
        public void put(int key, int value) {
            if (capacity == 0) return;
            if (entries.containsKey(key)) {
                Entry e = entries.get(key);
                e.value = value;
                updateFrequency(e);
            } else {
                if (entries.size() == capacity) {
                    evictLeastFrequent();
                }
                Entry e = new Entry(key, value, 1);
                entries.put(key, e);
                freqMap.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(e);
                minFreq = 1; // Reset min frequency to 1 for new entry
            }
        }
    
        private void updateFrequency(Entry e) {
            int oldFreq = e.freq;
            int newFreq = oldFreq + 1;
    
            freqMap.get(oldFreq).remove(e);
            if (freqMap.get(oldFreq).isEmpty()) {
                freqMap.remove(oldFreq);
                if (minFreq == oldFreq) minFreq++;
            }
    
            e.freq = newFreq;
            freqMap.computeIfAbsent(newFreq, k -> new LinkedHashSet<>()).add(e);
        }
    
        private void evictLeastFrequent() {
            LinkedHashSet<Entry> minFreqEntries = freqMap.get(minFreq);
            Entry toRemove = minFreqEntries.iterator().next();
            minFreqEntries.remove(toRemove);
            if (minFreqEntries.isEmpty()) {
                freqMap.remove(minFreq);
            }
    
            entries.remove(toRemove.key);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0460_LfuCache_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0460_lfu_cache/java/Solution0460_LfuCache_Approach1Test.java)
- [`Solution0460_LfuCache_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0460_lfu_cache/java/Solution0460_LfuCache_Approach2Test.java)
- [`Solution0460_LfuCache_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0460_lfu_cache/java/Solution0460_LfuCache_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
