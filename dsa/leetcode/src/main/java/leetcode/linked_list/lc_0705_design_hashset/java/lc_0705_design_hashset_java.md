<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #705 — Design HashSet

### *Linked Lists · Array, Hash Table, Linked List, Design, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#705** | 🟢 Easy | Array, Hash Table, Linked List, Design, Hash Function | [`Solution0705_DesignHashset_Approach1.java`](./Solution0705_DesignHashset_Approach1.java) · [`Solution0705_DesignHashset_Approach2.java`](./Solution0705_DesignHashset_Approach2.java) | [Open Problem](https://leetcode.com/problems/design-hashset/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: CPP/JAVA ||🫅Design ||👍100% beats ||😊easy to understand — [`Solution0705_DesignHashset_Approach1.java`](./Solution0705_DesignHashset_Approach1.java)

#### 📝 Explanation

**CPP**

**🧠 Intuition**

The problem requires implementing a basic HashSet without using built-in hash table libraries.

The key constraints are:
- All values are in the range [0, 10⁶].
- This allows us to use a **direct-access table** (array of booleans) to track presence/absence of keys.

This makes for a very efficient and simple implementation.

---

**🛠️ Approach**

1. **Initialization:**
   - Use a `vector<bool>` (or `boolean[]` in Java / list in Python) of size 1,000,001 (since max key = 10⁶).
   - Each index in the array corresponds to a key.
   - Initially, set all values to `false`.

2. **add(key):**
   - Set `v[key] = true`.

3. **remove(key):**
   - Set `v[key] = false`.

4. **contains(key):**
   - Return the value of `v[key]`.

This approach assumes a fixed range of keys and gives **constant time operations**.

---

**⏱️ Complexity**

- **Time Complexity:**
  - `add()`, `remove()`, and `contains()` all take **O(1)** time.

- **Space Complexity:**
  - $$O(10^6) = O(1)$$ (considered constant for this problem since the size is fixed and bounded)

---

**✅ Code (C++)**

---
**Java**

**🧠 Intuition**

We're asked to implement a HashSet from scratch. Since all keys are constrained within [0, 10⁶], we can use a **boolean array** where each index represents a key, and the value at that index indicates whether the key exists in the set.

---

**🛠️ Approach**

1. **Initialization:**
   - Use a `boolean[]` of size `1_000_001` (to handle key = 10⁶).
   - All values are initially `false`, representing an empty set.

2. **add(key):**
   - Set `storage[key] = true`.

3. **remove(key):**
   - Set `storage[key] = false`.

4. **contains(key):**
   - Return the value at `storage[key]`.

This is a very fast and memory-efficient solution when the range is known and small.

---

**⏱️ Complexity**

- **Time Complexity:**
  - `add()`, `remove()`, `contains()` — all run in **O(1)** time.

- **Space Complexity:**
  - $$O(10^6) = O(1)$$ (since array size is constant and known)

---

**✅ Java Code**

_Explanation source: [original post](https://leetcode.com/problems/design-hashset/solutions/6803076/)_

```java
import java.util.*;

public class Solution0705_DesignHashset_Approach1 {
    class MyHashSet {
    
        private boolean[] storage;
    
        public MyHashSet() {
            storage = new boolean[1_000_001]; // Initialize array for keys in range [0, 1000000]
        }
    
        public void add(int key) {
            storage[key] = true; // Mark key as present
        }
    
        public void remove(int key) {
            storage[key] = false; // Mark key as absent
        }
    
        public boolean contains(int key) {
            return storage[key]; // Check if key is present
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0705_DesignHashset_Approach2.java`](./Solution0705_DesignHashset_Approach2.java)

```java
import java.util.*;

public class Solution0705_DesignHashset_Approach2 {
    class MyHashSet {
        boolean [] setArray;
        public MyHashSet() {
            setArray=new boolean[(int)1e6+1];
        }
    
        public void add(int key) {
            setArray[key]=true;
        }
    
        public void remove(int key) {
            setArray[key]=false;
        }
    
        public boolean contains(int key) {
            return setArray[key];
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0705_DesignHashset_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0705_design_hashset/java/Solution0705_DesignHashset_Approach1Test.java)
- [`Solution0705_DesignHashset_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0705_design_hashset/java/Solution0705_DesignHashset_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
