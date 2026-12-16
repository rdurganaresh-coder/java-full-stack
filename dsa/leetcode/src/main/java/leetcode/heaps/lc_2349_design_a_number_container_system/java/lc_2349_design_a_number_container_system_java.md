<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2349 — Design a Number Container System

### *Heaps & Priority Queues · Hash Table, Design, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2349** | 🟡 Medium | Hash Table, Design, Heap (Priority Queue), Ordered Set | [`Solution2349_DesignANumberContainerSystem_Approach1.java`](./Solution2349_DesignANumberContainerSystem_Approach1.java) · [`Solution2349_DesignANumberContainerSystem_Approach2.java`](./Solution2349_DesignANumberContainerSystem_Approach2.java) · [`Solution2349_DesignANumberContainerSystem_Approach3.java`](./Solution2349_DesignANumberContainerSystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-a-number-container-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a number container system that can do the following:

  * **Insert** or **Replace** a number at the given index in the system.
  * **Return** the smallest index for the given number in the system.



Implement the `NumberContainers` class:

  * `NumberContainers()` Initializes the number container system.
  * `void change(int index, int number)` Fills the container at `index` with the `number`. If there is already a number at that `index`, replace it.
  * `int find(int number)` Returns the smallest index for the given `number`, or `-1` if there is no index that is filled by `number` in the system.



**Example 1:**
    
    
    **Input**
    ["NumberContainers", "find", "change", "change", "change", "change", "find", "change", "find"]
    [[], [10], [2, 10], [1, 10], [3, 10], [5, 10], [10], [1, 20], [10]]
    **Output**
    [null, -1, null, null, null, null, 1, null, 2]
    
    **Explanation**
    NumberContainers nc = new NumberContainers();
    nc.find(10); // There is no index that is filled with number 10. Therefore, we return -1.
    nc.change(2, 10); // Your container at index 2 will be filled with number 10.
    nc.change(1, 10); // Your container at index 1 will be filled with number 10.
    nc.change(3, 10); // Your container at index 3 will be filled with number 10.
    nc.change(5, 10); // Your container at index 5 will be filled with number 10.
    nc.find(10); // Number 10 is at the indices 1, 2, 3, and 5. Since the smallest index that is filled with 10 is 1, we return 1.
    nc.change(1, 20); // Your container at index 1 will be filled with number 20. Note that index 1 was filled with 10 and then replaced with 20. 
    nc.find(10); // Number 10 is at the indices 2, 3, and 5. The smallest index that is filled with 10 is 2. Therefore, we return 2.
    

**Constraints:**

  * `1 <= index, number <= 10^9`
  * At most `10^5` calls will be made **in total** to `change` and `find`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2349_DesignANumberContainerSystem_Approach1.java`](./Solution2349_DesignANumberContainerSystem_Approach1.java)

```java
import java.util.*;

public class Solution2349_DesignANumberContainerSystem_Approach1 {
    class NumberContainers {
    
        // Maps from number to set of indices and from index to number
        private Map<Integer, TreeSet<Integer>> numberToIndices;
        private Map<Integer, Integer> indexToNumbers;
    
        // Constructor
        public NumberContainers() {
            // Initialize the data structures
            numberToIndices = new HashMap<>();
            indexToNumbers = new HashMap<>();
        }
    
        public void change(int index, int number) {
            // If index already has a number, remove it from the old number's index set
            if (indexToNumbers.containsKey(index)) {
                int previousNumber = indexToNumbers.get(index);
                numberToIndices.get(previousNumber).remove(index);
                if (numberToIndices.get(previousNumber).isEmpty()) {
                    numberToIndices.remove(previousNumber);
                }
            }
            // Update the number and add the index to the new number's set
            indexToNumbers.put(index, number);
            numberToIndices.putIfAbsent(number, new TreeSet<>());
            numberToIndices.get(number).add(index);
        }
    
        public int find(int number) {
            // Return the smallest index for the given number, or -1 if not found
            if (numberToIndices.containsKey(number)) {
                return numberToIndices.get(number).first(); // Get the smallest index
            }
            return -1;
        }
    }
    /**
     * Your NumberContainers object will be instantiated and called as such:
     * NumberContainers obj = new NumberContainers();
     * obj.change(index, number);
     * int param_2 = obj.find(number);
     */
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2349_DesignANumberContainerSystem_Approach2.java`](./Solution2349_DesignANumberContainerSystem_Approach2.java)

```java
import java.util.*;

public class Solution2349_DesignANumberContainerSystem_Approach2 {
    class NumberContainers {
    
        public NumberContainers() {
            numberToIndices = new HashMap<>();
            indexToNumbers = new HashMap<>();
        }
    
        public void change(int index, int number) {
            // Update index to number mapping
            indexToNumbers.put(index, number);
    
            // Add index to the min heap for this number
            numberToIndices
                .computeIfAbsent(number, k -> new PriorityQueue<>())
                .add(index);
        }
    
        public int find(int number) {
            // If number doesn't exist in our map
            if (!numberToIndices.containsKey(number)) {
                return -1;
            }
    
            // Get min heap for this number
            PriorityQueue<Integer> minHeap = numberToIndices.get(number);
    
            // Keep checking top element until we find valid index
            while (!minHeap.isEmpty()) {
                int index = minHeap.peek();
    
                // If index still maps to our target number, return it
                if (indexToNumbers.get(index) == number) {
                    return index;
                }
    
                // Otherwise remove this stale index
                minHeap.poll();
            }
    
            return -1;
        }
    
        // Map to store number -> min heap of indices
        private Map<Integer, PriorityQueue<Integer>> numberToIndices;
        // Map to store index -> number
        private Map<Integer, Integer> indexToNumbers;
    }
    /**
     * Your NumberContainers object will be instantiated and called as such:
     * NumberContainers obj = new NumberContainers();
     * obj.change(index,number);
     * int param_2 = obj.find(number);
     */
}
```

### 💡 Approach 3: 🚀 Beats 100% | Simple Solution | Beginner-Friendly | HashMap + Priority Queue 🔥 — [`Solution2349_DesignANumberContainerSystem_Approach3.java`](./Solution2349_DesignANumberContainerSystem_Approach3.java)

#### 📝 Explanation

**Youtube**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**🔹 Implement NumberContainers Class Efficiently | O(log N) 🔹**

**🧠 Intuition**

The problem requires us to **efficiently track indices and values** so that we can:
1. **Update an index with a new number** (`change(index, number)`).
2. **Find the smallest index storing a specific number** (`find(number)`).

**Key Observations**

- **Use a HashMap (`index_val`)** to store `index -> number`.
- **Use a MinHeap (Priority Queue) (`res`)** to keep track of the **smallest index** for each number.
- If we update an index with a new number, we **remove it from the old number’s heap**.

---

**💡 Approach**

1. **Use HashMaps & MinHeap for Efficiency**
   - `index_val`: **Stores the number at each index**.
   - `res`: **Maps each number to a MinHeap of indices**.
2. **Efficient Updates**
   - If an index changes, remove the old value from its heap.
   - Add the new index to the heap of its new number.
3. **Find the smallest index of a number in O(log N)** using a MinHeap.

📌 **Heap operations are log-time**, making this approach optimal.

---

**🚀 Code Implementations**

**🔷 Java Solution**

---

**🔷 C++ Solution**

---

**🔷 Python Solution**

---

**🔷 JavaScript Solution**

---

**⏱ Complexity Analysis**

- **Time Complexity:**
  - **`change(index, number)`** → **O(log N)** (Heap insert)
  - **`find(number)`** → **O(log N)** (Heap cleanup)

- **Space Complexity:** **O(N)** (Storing indices in hash maps & heaps)

---

**✅ Edge Cases Considered**

🔹 **Single update and query** `[change(1, 10), find(10)]` → `1`
🔹 **Multiple updates on same index** `[change(1, 10), change(1, 20), find(10)]` → `-1`
🔹 **Queries for non-existent numbers** `[change(1, 5), find(3)]` → `-1`

---

**🔥 Why This Solution is Optimal?**

✅ **Efficient O(log N) operations** (Heap for fast min lookups)
✅ **Avoids direct heap removals** (Uses lazy deletion)
✅ **Handles large inputs efficiently**

🚀 **This solution is highly optimized and beats 100% in runtime & memory!** 🚀

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/design-a-number-container-system/solutions/6391595/)_

```java
public class Solution2349_DesignANumberContainerSystem_Approach3 {
    import java.util.*;
    
    class NumberContainers {
        private Map<Integer, PriorityQueue<Integer>> res;
        private Map<Integer, Integer> index_val;
    
        public NumberContainers() {
            res = new HashMap<>();
            index_val = new HashMap<>();
        }
        
        public void change(int index, int number) {
            if (index_val.containsKey(index)) {
                int prevNum = index_val.get(index);
                if (prevNum == number) return;
                res.get(prevNum).remove(index);
            }
    
            res.computeIfAbsent(number, k -> new PriorityQueue<>()).offer(index);
            index_val.put(index, number);
        }
        
        public int find(int number) {
            PriorityQueue<Integer> pq = res.getOrDefault(number, new PriorityQueue<>());
            return pq.isEmpty() ? -1 : pq.peek();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2349_DesignANumberContainerSystem_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2349_design_a_number_container_system/java/Solution2349_DesignANumberContainerSystem_Approach1Test.java)
- [`Solution2349_DesignANumberContainerSystem_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2349_design_a_number_container_system/java/Solution2349_DesignANumberContainerSystem_Approach2Test.java)
- [`Solution2349_DesignANumberContainerSystem_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2349_design_a_number_container_system/java/Solution2349_DesignANumberContainerSystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
