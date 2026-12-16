<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #706 — Design HashMap

### *Linked Lists · Array, Hash Table, Linked List, Design, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#706** | 🟢 Easy | Array, Hash Table, Linked List, Design, Hash Function | [`Solution0706_DesignHashmap_Approach1.java`](./Solution0706_DesignHashmap_Approach1.java) · [`Solution0706_DesignHashmap_Approach2.java`](./Solution0706_DesignHashmap_Approach2.java) · [`Solution0706_DesignHashmap_Approach3.java`](./Solution0706_DesignHashmap_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-hashmap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a HashMap without using any built-in hash table libraries.

Implement the `MyHashMap` class:

  * `MyHashMap()` initializes the object with an empty map.
  * `void put(int key, int value)` inserts a `(key, value)` pair into the HashMap. If the `key` already exists in the map, update the corresponding `value`.
  * `int get(int key)` returns the `value` to which the specified `key` is mapped, or `-1` if this map contains no mapping for the `key`.
  * `void remove(key)` removes the `key` and its corresponding `value` if the map contains the mapping for the `key`.



**Example 1:**
    
    
    **Input**
    ["MyHashMap", "put", "put", "get", "get", "put", "get", "remove", "get"]
    [[], [1, 1], [2, 2], [1], [3], [2, 1], [2], [2], [2]]
    **Output**
    [null, null, null, 1, -1, null, 1, null, -1]
    
    **Explanation**
    MyHashMap myHashMap = new MyHashMap();
    myHashMap.put(1, 1); // The map is now [[1,1]]
    myHashMap.put(2, 2); // The map is now [[1,1], [2,2]]
    myHashMap.get(1);    // return 1, The map is now [[1,1], [2,2]]
    myHashMap.get(3);    // return -1 (i.e., not found), The map is now [[1,1], [2,2]]
    myHashMap.put(2, 1); // The map is now [[1,1], [2,1]] (i.e., update the existing value)
    myHashMap.get(2);    // return 1, The map is now [[1,1], [2,1]]
    myHashMap.remove(2); // remove the mapping for 2, The map is now [[1,1]]
    myHashMap.get(2);    // return -1 (i.e., not found), The map is now [[1,1]]
    

**Constraints:**

  * `0 <= key, value <= 10^6`
  * At most `10^4` calls will be made to `put`, `get`, and `remove`.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】How we think about a solution - Python, JavaScript, Java, C++ — [`Solution0706_DesignHashmap_Approach1.java`](./Solution0706_DesignHashmap_Approach1.java)

#### 📝 Explanation

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

Using Linked List to store data

---

**Solution Video**

■ Timeline of the video
`0:00` Read the question of Number of Design HashMap
`0:42` How we think about a solution
`2:25` Coding
`10:52` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

We have constraints saying "without using any built-in hash table libraries" and "At most `10^4` calls will be made to `put`, `get`, and `remove`". Given that we might have the same hash key, we can't use `Set`and hard to use `Tree`, so seems like simply we should use `Array` with `Linked List`.

---
⭐️ Points

- Why do we use `Linked List`?
That's because basically `Array` can keep one data in a place(index). But there is possibility that we have the same hash key with different data. In that case, we need to put multiple data in the same place. That's why we need to connect each data with links.

For example,

`[0]`,`[1]`,`[2]` are `Array` and `node` part is `Linked List`

---

Let's see one by one. First of all, `constructor`.

- constructor

In `constructor`, we create `Array` with length of `1000 (10^4)`. I think it's good idea to create default node `1000` times and put them at each index of the `Array`, so that we can connect data immediately.

Initializing with Length of `1000` is very important because we want to use the length when we calcualte `hash key`. Let's see `hash`

- hash function

There are many ways to calculate hash key but the simplest way to calculate it is `modulo`. the formula is

That's why we should initialize `Array` with length of `1000` in `constructor`. If `Array` is empty, we have to divide by `0`.

- put function

First of all, try to get `default node` with a `key`.

`default node` doesn't have any data, so check `node.next.key` until we find `target key`. If we find the same key, update the value with new value. If not, put new data to `node.next`. That `node` should be `default node`.

- get function

We do the almost same thing. First of all, try to get `default node` with a `key`. Check `node.next.key` until we find `target key`.

If we find the same key, just return `value`. If not, return `-1`

- remove function

First of all, try to get `default node` with a `key`. Check `node.next.key` until we find `target key`.

If we find the target key, connect `node.next` and `node.next.next`, so that we can remove `node.next`.

It works like this. Let's say node2.key is a target key.

Algorithm Overview:
1. Initialize a hash map using chaining for collision resolution.
2. Implement methods to insert a key-value pair, retrieve the value for a given key, and remove a key-value pair.

Detailed Explanation:
1. **Node Class**:
   - Create a class `Node` to represent key-value pairs.
   - Initialize the `Node` with a key (default to -1), value (default to -1), and a reference to the next node (default to None).

2. **MyHashMap Class Initialization**:
   - Create a class `MyHashMap` to represent the hash map.
   - Initialize an array `map` to store nodes, with a length of 1000.
   - For each index in the `map` array, create a new `Node` and append it to the array.

3. **Put Method**:
   - Accepts a `key` (integer) and a `value` (integer).
   - Calculate the hash using the `hash` method based on the key.
   - Access the node at the calculated hash index.
   - Traverse the linked list starting from this node.
   - If a node with the given key is found, update its value and return.
   - If the end of the linked list is reached, add a new node with the given key and value.

4. **Get Method**:
   - Accepts a `key` (integer).
   - Calculate the hash using the `hash` method based on the key.
   - Access the node at the calculated hash index.
   - Traverse the linked list starting from this node.
   - If a node with the given key is found, return its value.
   - If the end of the linked list is reached, return -1.

5. **Remove Method**:
   - Accepts a `key` (integer).
   - Calculate the hash using the `hash` method based on the key.
   - Access the node at the calculated hash index.
   - Traverse the linked list starting from this node.
   - If a node with the given key is found, remove it by adjusting the next reference.
   - If the end of the linked list is reached, do nothing.

6. **Hash Method**:
   - Accepts a `key` (integer).
   - Calculate the hash by taking the remainder of the key divided by the length of the `map` array.

**Complexity**

Time Complexity:
- Insertion (put): O(1) on average, assuming a good hash function and uniform distribution of keys. However, in the worst case, it could be O(n) if all keys hash to the same index, and we have to traverse a long linked list.
- Retrieval (get): O(1) on average for the same reasons as insertion. In the worst case (all keys hashing to the same index), it could be O(n) due to traversing the linked list.
- Deletion (remove): O(1) on average, similar to insertion and retrieval. In the worst case (all keys hashing to the same index), it could be O(n) due to traversing the linked list.

Space Complexity:
- The space complexity of the hash map is O(n + m), where n is the number of buckets in the hash map (in this case, 1000), and m is the number of unique keys inserted into the hash map.
- Additionally, the space complexity of each node (i.e., key, value, next) is O(1), as it does not depend on the size of the input or the total number of elements in the hash map.

Overall, the space complexity is dominated by the size of the array used to store buckets and the unique keys inserted into the hash map, resulting in O(n + m) space complexity.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/design-hashmap/solutions/6279872/)_

```java
import java.util.*;

public class Solution0706_DesignHashmap_Approach1 {
    class Node {
        int key;
        int val;
        Node next;
    
        Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.next = null;
        }
    }
    
    class MyHashMap {
    
        private Node[] map;
    
        public MyHashMap() {
            map = new Node[1000];
            for (int i = 0; i < 1000; i++) {
                map[i] = new Node(-1, -1);
            }
        }
    
        public void put(int key, int value) {
            int hash = hash(key);
            Node cur = map[hash];
    
            while (cur.next != null) {
                if (cur.next.key == key) {
                    cur.next.val = value;
                    return;
                }
                cur = cur.next;
            }
    
            cur.next = new Node(key, value);
        }
    
        public int get(int key) {
            int hash = hash(key);
            Node cur = map[hash].next;
    
            while (cur != null) {
                if (cur.key == key)
                    return cur.val;
                cur = cur.next;
            }
    
            return -1;
        }
    
        public void remove(int key) {
            int hash = hash(key);
            Node cur = map[hash];
    
            while (cur.next != null) {
                if (cur.next.key == key) {
                    cur.next = cur.next.next;
                    return;
                }
                cur = cur.next;
            }
        }
    
        private int hash(int key) {
            return key % 1000;
        }
    }
    
    /**
     * Your MyHashMap object will be instantiated and called as such:
     * MyHashMap obj = new MyHashMap();
     * obj.put(key,value);
     * int param_2 = obj.get(key);
     * obj.remove(key);
     */
}
```

### 💡 Approach 2: Best Solution for Arrays, HashMap 🚀 in C++, Python and Java || 100% working — [`Solution0706_DesignHashmap_Approach2.java`](./Solution0706_DesignHashmap_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

Use an array of buckets with chaining to handle collisions! 🪣🔗 Each bucket is a list that stores key-value pairs.

**🛠️ Approach**

- Use a fixed-size array of size `10000` to distribute keys.
- Apply modulo (`key % n`) for hashing.
- Handle collisions by storing key-value pairs in a vector for each bucket.

**⏳ Complexity**

- **Time Complexity:**
  - `put`: $$O(k)$$ (k = bucket size)
  - `get`: $$O(k)$$
  - `remove`: $$O(k)$$
- **Space Complexity:** $$O(N)$$ (for N key-value pairs)

---

**🔥 Code**

---

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/design-hashmap/solutions/6279454/)_

```java
import java.util.*;

public class Solution0706_DesignHashmap_Approach2 {
    class MyHashMap {
        int n = 10000;
        List<int[]>[] arr;
    
        public MyHashMap() {
            arr = new ArrayList[n];
            for (int i = 0; i < n; i++) {
                arr[i] = new ArrayList<>();
            }
        }
    
        public void put(int key, int value) {
            int idx = key % n;
            for (int[] pair : arr[idx]) {
                if (pair[0] == key) {
                    pair[1] = value;
                    return;
                }
            }
            arr[idx].add(new int[]{key, value});
        }
    
        public int get(int key) {
            int idx = key % n;
            for (int[] pair : arr[idx]) {
                if (pair[0] == key) {
                    return pair[1];
                }
            }
            return -1;
        }
    
        public void remove(int key) {
            int idx = key % n;
            arr[idx].removeIf(pair -> pair[0] == key);
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0706_DesignHashmap_Approach3.java`](./Solution0706_DesignHashmap_Approach3.java)

```java
import java.util.*;

public class Solution0706_DesignHashmap_Approach3 {
    class ListNode {
        int key, val;
        ListNode next;
        public ListNode(int key, int val, ListNode next) {
            this.key = key;
            this.val = val;
            this.next = next;
        }
    }
    class MyHashMap {
        static final int size = 19997;
        static final int mult = 12582917;
        ListNode[] data;
        public MyHashMap() {
            this.data = new ListNode[size];
        }
        private int hash(int key) {
            return (int)((long)key * mult % size);
        }
        public void put(int key, int val) {
            remove(key);
            int h = hash(key);
            ListNode node = new ListNode(key, val, data[h]);
            data[h] = node;
        }
        public int get(int key) {
            int h = hash(key);
            ListNode node = data[h];
            for (; node != null; node = node.next)
                if (node.key == key) return node.val;
            return -1;
        }
        public void remove(int key) {
            int h = hash(key);
            ListNode node = data[h];
            if (node == null) return;
            if (node.key == key) data[h] = node.next;
            else for (; node.next != null; node = node.next)
                if (node.next.key == key) {
                    node.next = node.next.next;
                    return;
                }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0706_DesignHashmap_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0706_design_hashmap/java/Solution0706_DesignHashmap_Approach1Test.java)
- [`Solution0706_DesignHashmap_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0706_design_hashmap/java/Solution0706_DesignHashmap_Approach2Test.java)
- [`Solution0706_DesignHashmap_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0706_design_hashmap/java/Solution0706_DesignHashmap_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
