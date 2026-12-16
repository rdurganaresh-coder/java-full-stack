<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #146 — LRU Cache

### *Linked Lists · Hash Table, Linked List, Design, Doubly-Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#146** | 🟡 Medium | Hash Table, Linked List, Design, Doubly-Linked List | [`Solution0146_LruCache_Approach1.java`](./Solution0146_LruCache_Approach1.java) · [`Solution0146_LruCache_Approach2.java`](./Solution0146_LruCache_Approach2.java) · [`Solution0146_LruCache_Approach3.java`](./Solution0146_LruCache_Approach3.java) | [Open Problem](https://leetcode.com/problems/lru-cache/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Simple C++ and Java Solution with Detailed Explanation :- — [`Solution0146_LruCache_Approach1.java`](./Solution0146_LruCache_Approach1.java)

#### 📝 Explanation

In this question we have to keep track of the most least recently used item in the cache. I have designed the cache using list and map in C++.
We do it by following the steps below :-
* When we access an item in the cache it moves to the front of the list as it is the most recently used item.
* When we want to remove an item we remove it from the last of the list as it is the least recently used item in the cache.
* When we insert an item we insert it into the front of the list as it is the most recently used item.
The idea is to store the keys in the map and its corrosponding values into the list...
**Note : splice() function here takes the element at the m[key] and places it at the beginning of the list...**

For those who want to do it in Java using Linked List below is the implementation for the same using Doubly-LinkedL list and HashMap in Java.

_Explanation source: [original post](https://leetcode.com/problems/lru-cache/solutions/792449/)_

```java
import java.util.*;

public class Solution0146_LruCache_Approach1 {
    class LRUCache {
        class DLL {
            int key;
            int val;
            DLL prev;
            DLL next;
    
            public DLL(int key, int val) {
                this.key = key;
                this.val = val;
                this.prev = null;
                this.next = null;
            }
        }
        
        private Map<Integer, DLL> posMp;
        private int maxCap;
        private DLL firstElement, lastElement;
    
        public LRUCache(int capacity) {
            posMp = new HashMap<>();
            maxCap = capacity;
            firstElement = null;
            lastElement = null;
        }
    
        private void moveForward(DLL node) {
            if (firstElement == node) {
                return;
            } else {
                DLL prev = node.prev;
                DLL next = node.next;
                if (next != null) {
                    prev.next = next;
                    next.prev = prev;
                } else {
                    prev.next = null;
                    lastElement = prev;
                }
                // change current node's pointing...
                node.prev = null;
                node.next = firstElement;
                firstElement.prev = node;
                firstElement = node;
            }
        }
        
        public int get(int key) {
            if (posMp.containsKey(key)) {
                moveForward(posMp.get(key));
                return posMp.get(key).val;
            }
            return -1;
        }
        
        public void put(int key, int value) {
            if (posMp.containsKey(key)) {
                DLL node = posMp.get(key);
                node.val = value;
                posMp.put(key, node);
                moveForward(posMp.get(key));
            } else {
                if (posMp.size() >= maxCap) {
                    if (firstElement == lastElement) {
                        posMp.remove(firstElement.key);
                        firstElement = null;
                        lastElement = null;
                    } else {
                        posMp.remove(lastElement.key);
                        DLL prev = lastElement.prev;
                        prev.next = null;
                        lastElement.prev = null;
                        lastElement = prev;
                    }
                }
                DLL dll = new DLL(key, value);
                if (firstElement == null && firstElement == lastElement) {
                    firstElement = dll;
                    lastElement = dll;
                } else {
                    dll.next = firstElement;
                    firstElement.prev = dll;
                    firstElement = dll;
                }
                posMp.put(key, dll);
            }
        }
    }
}
```

### 💡 Approach 2: [Easiest Imlementation🔥] | Doubly Linked List Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0146_LruCache_Approach2.java`](./Solution0146_LruCache_Approach2.java)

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

```java
import java.util.*;

public class Solution0146_LruCache_Approach2 {
    class Node {
        int key, value;
        Node prev, next;
        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    
    class LRUCache {
        private final int capacity;
        private final Map<Integer, Node> map;
        private final Node head, tail;
    
        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.map = new HashMap<>();
            head = new Node(0, 0);
            tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
        }
        
        public int get(int key) {
            if (!map.containsKey(key)) return -1;
            Node node = map.get(key);
            remove(node);
            insertAtFront(node);
            return node.value;
        }
        
        public void put(int key, int value) {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                node.value = value;
                remove(node);
                insertAtFront(node);
            } else {
                if (map.size() == capacity) {
                    Node lru = tail.prev;
                    remove(lru);
                    map.remove(lru.key);
                }
                Node newNode = new Node(key, value);
                insertAtFront(newNode);
                map.put(key, newNode);
            }
        }
    
        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    
        private void insertAtFront(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0146_LruCache_Approach3.java`](./Solution0146_LruCache_Approach3.java)

```java
import java.util.*;

public class Solution0146_LruCache_Approach3 {
    class LRUCache {
    
        private Map<Integer, Node> cache;
        private int capacity;
    
        private Node left;
        private Node right;
    
        public LRUCache(int capacity) {
            this.capacity = capacity;
            cache = new HashMap<>();
    
            //left = LRU , right = most recent
            this.left = new Node(0, 0);
            this.right = new Node(0, 0);
            this.left.next = this.right;
            this.right.prev = this.left;
        }
    
        public int get(int key) {
            if (cache.containsKey(key)) {
                remove(cache.get(key));
                insert(cache.get(key));
                return cache.get(key).val;
            } else {
                return -1;
            }
        }
    
        public void put(int key, int value) {
            if (cache.containsKey(key)) {
                remove(cache.get(key));
            }
            cache.put(key, new Node(key, value));
            insert(cache.get(key));
    
            if (cache.size() > capacity) {
                // remove from the list and delte the LRU from the hashmap
                Node lru = this.left.next;
                remove(lru);
                cache.remove(lru.key);
            }
        }
    
        // remove node from list
        public void remove(Node node) {
            Node prev = node.prev;
            Node next = node.next;
    
            prev.next = next;
            next.prev = prev;
        }
    
        // insert node at right
        public void insert(Node node) {
            Node prev = this.right.prev;
            Node next = this.right;
    
            prev.next = node;
            next.prev = node;
    
            node.next = next;
            node.prev = prev;
        }
    
        private class Node {
    
            private int key;
            private int val;
    
            Node next;
            Node prev;
    
            public Node(int key, int val) {
                this.key = key;
                this.val = val;
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0146_LruCache_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0146_lru_cache/java/Solution0146_LruCache_Approach1Test.java)
- [`Solution0146_LruCache_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0146_lru_cache/java/Solution0146_LruCache_Approach2Test.java)
- [`Solution0146_LruCache_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0146_lru_cache/java/Solution0146_LruCache_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
