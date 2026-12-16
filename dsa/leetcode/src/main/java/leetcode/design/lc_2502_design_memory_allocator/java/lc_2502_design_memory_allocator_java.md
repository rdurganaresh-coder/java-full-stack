<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2502 — Design Memory Allocator

### *Design & Data Structures · Array, Hash Table, Design, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2502** | 🟡 Medium | Array, Hash Table, Design, Simulation | [`Solution2502_DesignMemoryAllocator.java`](./Solution2502_DesignMemoryAllocator.java) | [Open Problem](https://leetcode.com/problems/design-memory-allocator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the size of a **0-indexed** memory array. All memory units are initially free.

You have a memory allocator with the following functionalities:

  1. **Allocate** a block of `size` consecutive free memory units and assign it the id `mID`.
  2. **Free** all memory units with the given id `mID`.



**Note** that:

  * Multiple blocks can be allocated to the same `mID`.
  * You should free all the memory units with `mID`, even if they were allocated in different blocks.



Implement the `Allocator` class:

  * `Allocator(int n)` Initializes an `Allocator` object with a memory array of size `n`.
  * `int allocate(int size, int mID)` Find the **leftmost** block of `size` **consecutive** free memory units and allocate it with the id `mID`. Return the block's first index. If such a block does not exist, return `-1`.
  * `int freeMemory(int mID)` Free all memory units with the id `mID`. Return the number of memory units you have freed.



**Example 1:**
    
    
    **Input**
    ["Allocator", "allocate", "allocate", "allocate", "freeMemory", "allocate", "allocate", "allocate", "freeMemory", "allocate", "freeMemory"]
    [[10], [1, 1], [1, 2], [1, 3], [2], [3, 4], [1, 1], [1, 1], [1], [10, 2], [7]]
    **Output**
    [null, 0, 1, 2, 1, 3, 1, 6, 3, -1, 0]
    
    **Explanation**
    Allocator loc = new Allocator(10); // Initialize a memory array of size 10. All memory units are initially free.
    loc.allocate(1, 1); // The leftmost block's first index is 0. The memory array becomes [**1** ,_,_,_,_,_,_,_,_,_]. We return 0.
    loc.allocate(1, 2); // The leftmost block's first index is 1. The memory array becomes [1,**2** ,_,_,_,_,_,_,_,_]. We return 1.
    loc.allocate(1, 3); // The leftmost block's first index is 2. The memory array becomes [1,2,**3** ,_,_,_,_,_,_,_]. We return 2.
    loc.freeMemory(2); // Free all memory units with mID 2. The memory array becomes [1,_, 3,_,_,_,_,_,_,_]. We return 1 since there is only 1 unit with mID 2.
    loc.allocate(3, 4); // The leftmost block's first index is 3. The memory array becomes [1,_,3,**4** ,**4** ,**4** ,_,_,_,_]. We return 3.
    loc.allocate(1, 1); // The leftmost block's first index is 1. The memory array becomes [1,**1** ,3,4,4,4,_,_,_,_]. We return 1.
    loc.allocate(1, 1); // The leftmost block's first index is 6. The memory array becomes [1,1,3,4,4,4,**1** ,_,_,_]. We return 6.
    loc.freeMemory(1); // Free all memory units with mID 1. The memory array becomes [_,_,3,4,4,4,_,_,_,_]. We return 3 since there are 3 units with mID 1.
    loc.allocate(10, 2); // We can not find any free block with 10 consecutive free memory units, so we return -1.
    loc.freeMemory(7); // Free all memory units with mID 7. The memory array remains the same since there is no memory unit with mID 7. We return 0.
    

**Constraints:**

  * `1 <= n, size, mID <= 1000`
  * At most `1000` calls will be made to `allocate` and `freeMemory`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2502_DesignMemoryAllocator.java`](./Solution2502_DesignMemoryAllocator.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Use TreeMaps to track ranges of each mID, including mID = 0 which represents free memories
- Both free and allocated memories can have mulitple segments
    - For one time allocation, memory must be consecutive, but there can be mulitple allocations to one mID to create segments
- Allocate: remove a range from free memory and insert it into allocated memory
- Free: remove all ranges (intervals) for a mID, and insert them into free memory TreeMap one by one
- All insert require merge considerations which is same as problem: [715. Range Module](https://leetcode.com/problems/range-module/description/)

**Approach**

<!-- Describe your approach to solving the problem. -->
Refer to intuition

**Complexity**

- Time complexity: to add
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: to add
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Optimize free with map (mid -> List of ranges)**

[23ms](https://leetcode.com/problems/design-memory-allocator/submissions/858262622/)

**Brute Force simulation**

24 ms
- TC:
    - Allocate: Worst: O(1000)
    - Actual run time is likely better
    - Free: O(1000)
- SC: O(1000)

_Explanation source: [original post](https://leetcode.com/problems/design-memory-allocator/solutions/2902331/)_

```java
import java.util.*;

public class Solution2502_DesignMemoryAllocator {
    class Allocator {
    
        public Allocator(int n) {
            
        }
        
        public int allocate(int size, int mID) {
            
        }
        
        public int freeMemory(int mID) {
            
        }
    }
    
    /**
     * Your Allocator object will be instantiated and called as such:
     * Allocator obj = new Allocator(n);
     * int param_1 = obj.allocate(size,mID);
     * int param_2 = obj.freeMemory(mID);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2502_DesignMemoryAllocatorTest.java`](../../../../../../test/java/leetcode/design/lc_2502_design_memory_allocator/java/Solution2502_DesignMemoryAllocatorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
