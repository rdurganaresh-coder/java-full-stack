[← Back to Linked Lists](../../README.md)

# 🧩 #705 — Design HashSet (Python)

## 📖 Problem Statement

Design a HashSet without using any built-in hash table libraries.

Implement `MyHashSet` class:

  * `void add(key)` Inserts the value `key` into the HashSet.
  * `bool contains(key)` Returns whether the value `key` exists in the HashSet or not.
  * `void remove(key)` Removes the value `key` in the HashSet. If `key` does not exist in the HashSet, do nothing.



**Example 1:**
    
    
    **Input**
    ["MyHashSet", "add", "add", "contains", "contains", "add", "contains", "remove", "contains"]
    [[], [1], [2], [1], [3], [2], [2], [2], [2]]
    **Output**
    [null, null, null, true, false, null, true, null, false]
    
    **Explanation**
    MyHashSet myHashSet = new MyHashSet();
    myHashSet.add(1);      // set = [1]
    myHashSet.add(2);      // set = [1, 2]
    myHashSet.contains(1); // return True
    myHashSet.contains(3); // return False, (not found)
    myHashSet.add(2);      // set = [1, 2]
    myHashSet.contains(2); // return True
    myHashSet.remove(2);   // set = [1]
    myHashSet.contains(2); // return False, (already removed)

**Constraints:**

  * `0 <= key <= 10^6`
  * At most `10^4` calls will be made to `add`, `remove`, and `contains`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0705_DesignHashset_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0705_design_hashset/Solution0705_DesignHashset_Approach1_test.py) · [`Solution0705_DesignHashset_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0705_design_hashset/Solution0705_DesignHashset_Approach2_test.py)

### 🐍 Python 1: Best Solution for Arrays, HashSet 🚀 in C++, Python and Java || 100% working — [`Solution0705_DesignHashset_Approach1.py`](./Solution0705_DesignHashset_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

To design a HashSet, we can use **hashing** to distribute keys into different buckets. By using a **vector of vectors**, we handle collisions through **separate chaining**.

**🚀 Approach**

- Use a **hash function** (`key % n`) to map keys to buckets.
- **Add**: Insert the key if it doesn’t already exist.
- **Remove**: Find and delete the key from the bucket.
- **Contains**: Check if the key exists in the bucket.

**⏱️ Complexity**

- **Time Complexity:**
  - `add`, `remove`, `contains`: Average case **O(1)**, worst case **O(n)** (when many keys hash to the same bucket)
- **Space Complexity:**
  - **O(n)** for storing keys

**💻 Code**

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/design-hashset/solutions/6279609/)_

```python
class MyHashSet:
    def __init__(self):
        self.n = 10000
        self.arr = [[] for _ in range(self.n)]

    def add(self, key: int) -> None:
        idx = key % self.n
        if key not in self.arr[idx]:
            self.arr[idx].append(key)

    def remove(self, key: int) -> None:
        idx = key % self.n
        if key in self.arr[idx]:
            self.arr[idx].remove(key)

    def contains(self, key: int) -> bool:
        idx = key % self.n
        return key in self.arr[idx]
```

### 🐍 Python 2: NeetCode Python — [`Solution0705_DesignHashset_Approach2.py`](./Solution0705_DesignHashset_Approach2.py)

```python
class MyHashSet:

    def __init__(self):
        self.hashset = []

    def add(self, key: int) -> None:
        if not self.contains(key):
            self.hashset.append(key)

    def remove(self, key: int) -> None:
        if self.contains(key):
            self.hashset.remove(key)

    def contains(self, key: int) -> bool:
        return True if key in self.hashset else False


# Your MyHashSet object will be instantiated and called as such:
# obj = MyHashSet()
# obj.add(key)
# obj.remove(key)
# param_3 = obj.contains(key)
```
