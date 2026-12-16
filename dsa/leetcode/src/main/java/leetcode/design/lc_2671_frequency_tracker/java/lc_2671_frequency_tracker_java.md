<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2671 — Frequency Tracker

### *Design & Data Structures · Hash Table, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2671** | 🟡 Medium | Hash Table, Design | [`Solution2671_FrequencyTracker.java`](./Solution2671_FrequencyTracker.java) | [Open Problem](https://leetcode.com/problems/frequency-tracker/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a data structure that keeps track of the values in it and answers some queries regarding their frequencies.

Implement the `FrequencyTracker` class.

  * `FrequencyTracker()`: Initializes the `FrequencyTracker` object with an empty array initially.
  * `void add(int number)`: Adds `number` to the data structure.
  * `void deleteOne(int number)`: Deletes **one** occurrence of `number` from the data structure. The data structure **may not contain** `number`, and in this case nothing is deleted.
  * `bool hasFrequency(int frequency)`: Returns `true` if there is a number in the data structure that occurs `frequency` number of times, otherwise, it returns `false`.



**Example 1:**
    
    
    **Input**
    ["FrequencyTracker", "add", "add", "hasFrequency"]
    [[], [3], [3], [2]]
    **Output**
    [null, null, null, true]
    
    **Explanation**
    FrequencyTracker frequencyTracker = new FrequencyTracker();
    frequencyTracker.add(3); // The data structure now contains [3]
    frequencyTracker.add(3); // The data structure now contains [3, 3]
    frequencyTracker.hasFrequency(2); // Returns true, because 3 occurs twice
    
    

**Example 2:**
    
    
    **Input**
    ["FrequencyTracker", "add", "deleteOne", "hasFrequency"]
    [[], [1], [1], [1]]
    **Output**
    [null, null, null, false]
    
    **Explanation**
    FrequencyTracker frequencyTracker = new FrequencyTracker();
    frequencyTracker.add(1); // The data structure now contains [1]
    frequencyTracker.deleteOne(1); // The data structure becomes empty []
    frequencyTracker.hasFrequency(1); // Returns false, because the data structure is empty
    
    

**Example 3:**
    
    
    **Input**
    ["FrequencyTracker", "hasFrequency", "add", "hasFrequency"]
    [[], [2], [3], [1]]
    **Output**
    [null, false, null, true]
    
    **Explanation**
    FrequencyTracker frequencyTracker = new FrequencyTracker();
    frequencyTracker.hasFrequency(2); // Returns false, because the data structure is empty
    frequencyTracker.add(3); // The data structure now contains [3]
    frequencyTracker.hasFrequency(1); // Returns true, because 3 occurs once
    
    

**Constraints:**

  * `1 <= number <= 10^5`
  * `1 <= frequency <= 10^5`
  * At most, `2 * 10^5` calls will be made to `add`, `deleteOne`, and `hasFrequency` in **total**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2671_FrequencyTracker.java`](./Solution2671_FrequencyTracker.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/frequency-tracker/solutions/3494843/)_

```java
import java.util.*;

public class Solution2671_FrequencyTracker {
    class FrequencyTracker {
    
        public FrequencyTracker() {
            
        }
        
        public void add(int number) {
            
        }
        
        public void deleteOne(int number) {
            
        }
        
        public boolean hasFrequency(int frequency) {
            
        }
    }
    
    /**
     * Your FrequencyTracker object will be instantiated and called as such:
     * FrequencyTracker obj = new FrequencyTracker();
     * obj.add(number);
     * obj.deleteOne(number);
     * boolean param_3 = obj.hasFrequency(frequency);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2671_FrequencyTrackerTest.java`](../../../../../../test/java/leetcode/design/lc_2671_frequency_tracker/java/Solution2671_FrequencyTrackerTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
