<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1825 — Finding MK Average

### *Heaps & Priority Queues · Design, Queue, Heap (Priority Queue), Data Stream, Ordered Set, Treap*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1825** | 🔴 Hard | Design, Queue, Heap (Priority Queue), Data Stream, Ordered Set, Treap | [`Solution1825_FindingMkAverage.java`](./Solution1825_FindingMkAverage.java) | [Open Problem](https://leetcode.com/problems/finding-mk-average/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers, `m` and `k`, and a stream of integers. You are tasked to implement a data structure that calculates the **MKAverage** for the stream.

The **MKAverage** can be calculated using these steps:

  1. If the number of the elements in the stream is less than `m` you should consider the **MKAverage** to be `-1`. Otherwise, copy the last `m` elements of the stream to a separate container.
  2. Remove the smallest `k` elements and the largest `k` elements from the container.
  3. Calculate the average value for the rest of the elements **rounded down to the nearest integer**.



Implement the `MKAverage` class:

  * `MKAverage(int m, int k)` Initializes the **MKAverage** object with an empty stream and the two integers `m` and `k`.
  * `void addElement(int num)` Inserts a new element `num` into the stream.
  * `int calculateMKAverage()` Calculates and returns the **MKAverage** for the current stream **rounded down to the nearest integer**.



**Example 1:**
    
    
    **Input**
    ["MKAverage", "addElement", "addElement", "calculateMKAverage", "addElement", "calculateMKAverage", "addElement", "addElement", "addElement", "calculateMKAverage"]
    [[3, 1], [3], [1], [], [10], [], [5], [5], [5], []]
    **Output**
    [null, null, null, -1, null, 3, null, null, null, 5]
    
    **Explanation**
    MKAverage obj = new MKAverage(3, 1); 
    obj.addElement(3);        // current elements are [3]
    obj.addElement(1);        // current elements are [3,1]
    obj.calculateMKAverage(); // return -1, because m = 3 and only 2 elements exist.
    obj.addElement(10);       // current elements are [3,1,10]
    obj.calculateMKAverage(); // The last 3 elements are [3,1,10].
                              // After removing smallest and largest 1 element the container will be [3].
                              // The average of [3] equals 3/1 = 3, return 3
    obj.addElement(5);        // current elements are [3,1,10,5]
    obj.addElement(5);        // current elements are [3,1,10,5,5]
    obj.addElement(5);        // current elements are [3,1,10,5,5,5]
    obj.calculateMKAverage(); // The last 3 elements are [5,5,5].
                              // After removing smallest and largest 1 element the container will be [5].
                              // The average of [5] equals 5/1 = 5, return 5
    

**Constraints:**

  * `3 <= m <= 10^5`
  * `1 < k*2 < m`
  * `1 <= num <= 10^5`
  * At most `10^5` calls will be made to `addElement` and `calculateMKAverage`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1825_FindingMkAverage.java`](./Solution1825_FindingMkAverage.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Haven\'t seen this in the comments so I\'ll just go ahead with some bullet points.

* We need to be able to access the first and last k elements (of the last m elements) of the stream. If there was something as a SortedQueue in Java it would be cool, but there isn\'t, so **TreeMap** was all I could come up with, in order to manage the repeated elements correctly. This TreeMap will preserve the natural order of the last m elements of the stream.

* We\'re gonna keep track of the **totalSum** of the last m elements of the stream.

* We need to keep the last m elements of the Stream. We\'ll use a **queue** to do this. As soon as the queue has more than m elements, we push the first one out and subtract it from the total sum. We also reduce its count from the TreeMap (and delete the key if its count becomes 0).

* In order to subtract the first and last k elements, we literally just have to get that info from the TreeMap. In a SortedList, we would do an iteration for the first k and one for the last k, subtract the sum of those from the totalSum. Here we have to be more careful with how we advance through the keys, since they\'re grouped by counts.

* Next, just take the average, which is **(totalSum - sumOfExtremes) / (m - 2 * k)**

Example:

This is not the fastest implementation but the one I first came up with. It\'s giving me something between top 45% and top 80% regarding times.

**Time Complexity:** **`O(NlogN)`**, N being the size of the stream.
**Space Complexity:** **`O(M)`**

_Explanation source: [original post](https://leetcode.com/problems/finding-mk-average/solutions/2851654/)_

```java
import java.util.*;

public class Solution1825_FindingMkAverage {
    class MKAverage {
    
        public MKAverage(int m, int k) {
            
        }
        
        public void addElement(int num) {
            
        }
        
        public int calculateMKAverage() {
            
        }
    }
    
    /**
     * Your MKAverage object will be instantiated and called as such:
     * MKAverage obj = new MKAverage(m, k);
     * obj.addElement(num);
     * int param_2 = obj.calculateMKAverage();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1825_FindingMkAverageTest.java`](../../../../../../test/java/leetcode/heaps/lc_1825_finding_mk_average/java/Solution1825_FindingMkAverageTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
