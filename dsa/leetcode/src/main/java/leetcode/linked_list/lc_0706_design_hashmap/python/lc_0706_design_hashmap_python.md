[← Back to Linked Lists](../../README.md)

# 🧩 #706 — Design HashMap (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0706_DesignHashmap_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0706_design_hashmap/Solution0706_DesignHashmap_Approach1_test.py) · [`Solution0706_DesignHashmap_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0706_design_hashmap/Solution0706_DesignHashmap_Approach2_test.py) · [`Solution0706_DesignHashmap_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0706_design_hashmap/Solution0706_DesignHashmap_Approach3_test.py)

### 🐍 Python 1: 【Video】How we think about a solution - Python, JavaScript, Java, C++ — [`Solution0706_DesignHashmap_Approach1.py`](./Solution0706_DesignHashmap_Approach1.py)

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

```python
class Node:
    def __init__(self, key = -1, val = -1, next = None):
        self.key = key
        self.val = val
        self.next = next

class MyHashMap:

    def __init__(self):
        self.map = []

        for _ in range(1000):
            self.map.append(Node())

    def put(self, key: int, value: int) -> None:
        cur = self.map[self.hash(key)]

        while cur.next:
            if cur.next.key == key:
                cur.next.val = value
                return

            cur = cur.next

        cur.next = Node(key, value)

    def get(self, key: int) -> int:
        cur = self.map[self.hash(key)]

        while cur.next:
            if cur.next.key == key:
                return cur.next.val
            cur = cur.next

        return -1

    def remove(self, key: int) -> None:
        cur = self.map[self.hash(key)]

        while cur.next:
            if cur.next.key == key:
                cur.next = cur.next.next
                return

            cur = cur.next

    def hash(self, key):
        return key % len(self.map)        


# Your MyHashMap object will be instantiated and called as such:
# obj = MyHashMap()
# obj.put(key,value)
# param_2 = obj.get(key)
# obj.remove(key)
```

### 🐍 Python 2: Best Solution for Arrays, HashMap 🚀 in C++, Python and Java || 100% working — [`Solution0706_DesignHashmap_Approach2.py`](./Solution0706_DesignHashmap_Approach2.py)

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

```python
class MyHashMap:
    def __init__(self):
        self.n = 10000
        self.arr = [[] for _ in range(self.n)]

    def put(self, key: int, value: int) -> None:
        idx = key % self.n
        for i, (k, v) in enumerate(self.arr[idx]):
            if k == key:
                self.arr[idx][i] = (key, value)
                return
        self.arr[idx].append((key, value))

    def get(self, key: int) -> int:
        idx = key % self.n
        for k, v in self.arr[idx]:
            if k == key:
                return v
        return -1

    def remove(self, key: int) -> None:
        idx = key % self.n
        self.arr[idx] = [(k, v) for k, v in self.arr[idx] if k != key]
```

### 🐍 Python 3: NeetCode Python — [`Solution0706_DesignHashmap_Approach3.py`](./Solution0706_DesignHashmap_Approach3.py)

```python
class ListNode:
    def __init__(self, key=-1, val=-1, next=None):
        self.key = key
        self.val = val
        self.next = next

class MyHashMap:
    def __init__(self):
        self.map = [ListNode() for i in range(1000)]
        
    def hashcode(self, key):
        return key % len(self.map)

    def put(self, key: int, value: int) -> None:
        cur = self.map[self.hashcode(key)]
        while cur.next:
            if cur.next.key == key:
                cur.next.val = value
                return
            cur = cur.next
        cur.next = ListNode(key, value)
         
    def get(self, key: int) -> int:
        cur = self.map[self.hashcode(key)].next
        while cur and cur.key != key:
            cur = cur.next
        if cur:
            return cur.val
        return -1

    def remove(self, key: int) -> None:
        cur = self.map[self.hashcode(key)]
        while cur.next and cur.next.key != key:
            cur = cur.next
        if cur and cur.next:
            cur.next = cur.next.next
```
