<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #432 — All O`one Data Structure

### *Linked Lists · Hash Table, Linked List, Design, Doubly-Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#432** | 🔴 Hard | Hash Table, Linked List, Design, Doubly-Linked List | [`Solution0432_AllOOneDataStructure.java`](./Solution0432_AllOOneDataStructure.java) | [Open Problem](https://leetcode.com/problems/all-oone-data-structure/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a data structure to store the strings' count with the ability to return the strings with minimum and maximum counts.

Implement the `AllOne` class:

  * `AllOne()` Initializes the object of the data structure.
  * `inc(String key)` Increments the count of the string `key` by `1`. If `key` does not exist in the data structure, insert it with count `1`.
  * `dec(String key)` Decrements the count of the string `key` by `1`. If the count of `key` is `0` after the decrement, remove it from the data structure. It is guaranteed that `key` exists in the data structure before the decrement.
  * `getMaxKey()` Returns one of the keys with the maximal count. If no element exists, return an empty string `""`.
  * `getMinKey()` Returns one of the keys with the minimum count. If no element exists, return an empty string `""`.



**Note** that each function must run in `O(1)` average time complexity.

**Example 1:**
    
    
    **Input**
    ["AllOne", "inc", "inc", "getMaxKey", "getMinKey", "inc", "getMaxKey", "getMinKey"]
    [[], ["hello"], ["hello"], [], [], ["leet"], [], []]
    **Output**
    [null, null, null, "hello", "hello", null, "hello", "leet"]
    
    **Explanation**
    AllOne allOne = new AllOne();
    allOne.inc("hello");
    allOne.inc("hello");
    allOne.getMaxKey(); // return "hello"
    allOne.getMinKey(); // return "hello"
    allOne.inc("leet");
    allOne.getMaxKey(); // return "hello"
    allOne.getMinKey(); // return "leet"
    

**Constraints:**

  * `1 <= key.length <= 10`
  * `key` consists of lowercase English letters.
  * It is guaranteed that for each call to `dec`, `key` is existing in the data structure.
  * At most `5 * 10^4` calls will be made to `inc`, `dec`, `getMaxKey`, and `getMinKey`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0432_AllOOneDataStructure.java`](./Solution0432_AllOOneDataStructure.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Explore a collection of solutions to LeetCode problems in multiple programming languages. Each solution includes a detailed explanation and step-by-step approach to solving the problem efficiently. Whether you\'re a beginner looking to learn or an experienced coder seeking optimized solutions, this repository aims to provide clear and insightful approaches to tackling challenging LeetCode problems.

**Access daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

The goal of the **All O`one Data Structure** is to keep track of string counts and efficiently retrieve the minimum and maximum counts. We need to ensure all operations \u2014 increment, decrement, and retrieval of the min/max key \u2014 operate in constant time, on average. This requires maintaining a balance between count tracking and efficient querying for min/max keys.

---

**Approach**

1. **Count Map:** Use a hash map (`unordered_map`) to store the count of each string.
2. **Sorted Set:** Use a set to maintain a sorted order of counts and corresponding keys. The set will be based on a pair of (count, key), ensuring the counts are sorted, and if two strings have the same count, their lexicographical order is preserved.
3. **Increment/Decrement Operations:**
   - When incrementing, we update the count in the map and update the set by removing the old count and inserting the new count.
   - When decrementing, we do the reverse. If the count drops to zero, we remove the key from both the map and set.
4. **GetMaxKey/GetMinKey:** Since the set is sorted, the first element gives the minimum, and the last element gives the maximum.

---

**Complexity**

- **Time Complexity:** Each operation (`inc`, `dec`, `getMaxKey`, `getMinKey`) runs in **O(1)** on average, as insertion and deletion in a set (backed by a balanced binary search tree) are logarithmic but constant on average due to limited keys and operations.
- **Space Complexity:** **O(N)**, where `N` is the number of unique keys.

---

**C++ Solution**

---

**Step-by-Step Detailed Explanation**

1. **Initialization (`AllOne` constructor)**:
   - We initialize two structures:
     - `count`: a hash map to store the count of each string.
     - `set`: a sorted set or a tree structure to store pairs of (count, string). This will allow us to retrieve the minimum and maximum counts in constant time.

2. **Increment Operation (`inc` method)**:
   - Retrieve the current count of the string from the `count` map (if it doesn\'t exist, treat it as 0).
   - Increment the count of the string in the `count` map.
   - Remove the old count of the string from the `set` (if it exists).
   - Insert the new count of the string back into the `set`.
   - This ensures the set remains up to date with the new count for the string.

3. **Decrement Operation (`dec` method)**:
   - Retrieve the current count of the string.
   - Decrement the count of the string in the `count` map.
   - Remove the old count of the string from the `set`.
   - If the count of the string becomes 0, remove the string from the `count` map entirely. Otherwise, update the set with the new count.

4. **Getting the Maximum Key (`getMaxKey` method)**:
   - The `set` stores the keys in a sorted order by their count. The last element of the set gives us the string with the maximum count.
   - If the set is empty, return an empty string.

5. **Getting the Minimum Key (`getMinKey` method)**:
   - The `set` stores the keys in a sorted order by their count. The first element of the set gives us the string with the minimum count.
   - If the set is empty, return an empty string.

By maintaining both the `count` map and the `set`, we ensure that we can increment, decrement, and retrieve the min/max key in O(1) average time. This combination allows us to handle dynamic changes to the string counts while efficiently querying for the highest and lowest counts.

---

**Visualization**

Imagine a scenario where we have strings, each with a count of how many times they\'ve been incremented or decremented. To make this clearer, visualize it as a table and a sorted list.

1. **Count Map (`count`)**:
   - Think of this as a table where each string has a corresponding count:

2. **Sorted Set (`set`)**:
   - Visualize the set as a sorted list where each entry is a pair of (count, string). This allows us to easily find the smallest and largest counts:

   - The first element, `(1, "leet")`, represents the minimum count. The last element, `(2, "hello")`, represents the maximum count.

3. **Increment Operation Example**:
   - Let\'s say you call `inc("hello")`. This increments the count of "hello" from 2 to 3. The new table and set will look like this:

   - The set now reflects the updated count for "hello."

4. **Decrement Operation Example**:
   - If you call `dec("hello")`, the count of "hello" will decrease from 3 to 2, and the set will update accordingly:

5. **Max and Min Key Retrieval**:
   - After updates, the first element of the set gives you the minimum key ("leet"), and the last element gives you the maximum key ("hello").

This visualization helps illustrate how the `count` map and `set` work together to maintain and update counts, while allowing efficient retrieval of minimum and maximum keys.

---

_Explanation source: [original post](https://leetcode.com/problems/all-oone-data-structure/solutions/5845777/)_

```java
import java.util.*;

public class Solution0432_AllOOneDataStructure {
    public class Node {
    
        int freq;
        Node prev;
        Node next;
        Set<String> keys = new HashSet<>();
    
        Node(int freq) {
            this.freq = freq;
        }
    }
    
    class AllOne {
    
        Node head;
        Node tail;
        Map<String, Node> map = new HashMap<>();
    
        AllOne() {
            head = new Node(0);
            tail = new Node(0);
            head.next = tail;
            tail.prev = head;
        }
    
        public void inc(String key) {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                int freq = node.freq;
                node.keys.remove(key);
    
                Node nextNode = node.next;
                if (nextNode == tail || nextNode.freq != freq + 1) {
                    Node newNode = new Node(freq + 1);
                    newNode.keys.add(key);
                    newNode.prev = node;
                    newNode.next = nextNode;
                    node.next = newNode;
                    nextNode.prev = newNode;
                    map.put(key, newNode);
                } else {
                    nextNode.keys.add(key);
                    map.put(key, nextNode);
                }
    
                if (node.keys.isEmpty()) {
                    removeNode(node);
                }
            } else {
                Node firstNode = head.next;
                if (firstNode == tail || firstNode.freq > 1) {
                    Node newNode = new Node(1);
                    newNode.keys.add(key);
                    newNode.prev = head;
                    newNode.next = firstNode;
                    head.next = newNode;
                    firstNode.prev = newNode;
                    map.put(key, newNode);
                } else {
                    firstNode.keys.add(key);
                    map.put(key, firstNode);
                }
            }
        }
    
        public void dec(String key) {
            if (!map.containsKey(key)) {
                return;
            }
    
            Node node = map.get(key);
            node.keys.remove(key);
            int freq = node.freq;
    
            if (freq == 1) {
                map.remove(key);
            } else {
                Node prevNode = node.prev;
                if (prevNode == head || prevNode.freq != freq - 1) {
                    Node newNode = new Node(freq - 1);
                    newNode.keys.add(key);
                    newNode.prev = prevNode;
                    newNode.next = node;
                    prevNode.next = newNode;
                    node.prev = newNode;
                    map.put(key, newNode);
                } else {
                    prevNode.keys.add(key);
                    map.put(key, prevNode);
                }
            }
    
            if (node.keys.isEmpty()) {
                removeNode(node);
            }
        }
    
        public String getMaxKey() {
            if (tail.prev == head) {
                return "";
            }
            return tail.prev.keys.iterator().next();
        }
    
        public String getMinKey() {
            if (head.next == tail) {
                return "";
            }
            return head.next.keys.iterator().next();
        }
    
        private void removeNode(Node node) {
            Node prevNode = node.prev;
            Node nextNode = node.next;
    
            prevNode.next = nextNode;
            nextNode.prev = prevNode;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0432_AllOOneDataStructureTest.java`](../../../../../../test/java/leetcode/linked_list/lc_0432_all_o_one_data_structure/java/Solution0432_AllOOneDataStructureTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
