<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #295 — Find Median from Data Stream

### *Heaps & Priority Queues · Two Pointers, Design, Sorting, Heap (Priority Queue), Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#295** | 🔴 Hard | Two Pointers, Design, Sorting, Heap (Priority Queue), Data Stream | [`Solution0295_FindMedianFromDataStream_Approach1.java`](./Solution0295_FindMedianFromDataStream_Approach1.java) · [`Solution0295_FindMedianFromDataStream_Approach2.java`](./Solution0295_FindMedianFromDataStream_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-median-from-data-stream/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **median** is the middle value in an ordered integer list. If the size of the list is even, there is no middle value, and the median is the mean of the two middle values.

  * For example, for `arr = [2,3,4]`, the median is `3`.
  * For example, for `arr = [2,3]`, the median is `(2 + 3) / 2 = 2.5`.



Implement the MedianFinder class:

  * `MedianFinder()` initializes the `MedianFinder` object.
  * `void addNum(int num)` adds the integer `num` from the data stream to the data structure.
  * `double findMedian()` returns the median of all elements so far. Answers within `10^-5` of the actual answer will be accepted.



**Example 1:**
    
    
    **Input**
    ["MedianFinder", "addNum", "addNum", "findMedian", "addNum", "findMedian"]
    [[], [1], [2], [], [3], []]
    **Output**
    [null, null, null, 1.5, null, 2.0]
    
    **Explanation**
    MedianFinder medianFinder = new MedianFinder();
    medianFinder.addNum(1);    // arr = [1]
    medianFinder.addNum(2);    // arr = [1, 2]
    medianFinder.findMedian(); // return 1.5 (i.e., (1 + 2) / 2)
    medianFinder.addNum(3);    // arr[1, 2, 3]
    medianFinder.findMedian(); // return 2.0
    

**Constraints:**

  * `-10^5 <= num <= 10^5`
  * There will be at least one element in the data structure before calling `findMedian`.
  * At most `5 * 10^4` calls will be made to `addNum` and `findMedian`.



**Follow up:**

  * If all integer numbers from the stream are in the range `[0, 100]`, how would you optimize your solution?
  * If `99%` of all integer numbers from the stream are in the range `[0, 100]`, how would you optimize your solution?

---

## ☕ Java Solutions

### 💡 Approach 1: Hard made Super Easy| Heap - Efficient Solution| C++| Java| Python — [`Solution0295_FindMedianFromDataStream_Approach1.java`](./Solution0295_FindMedianFromDataStream_Approach1.java)

#### 📝 Explanation

**Intuition**

To efficiently find the median in a stream of numbers, we need a data structure that allows:
- Quick access to the **middle elements**, and
- Efficient **insertion** of new numbers.

A perfect approach is to use **two heaps**:
- A **max-heap** (`lowerHalf`) to store the smaller half of numbers.
- A **min-heap** (`upperHalf`) to store the larger half of numbers.

This ensures:
- All elements in `lowerHalf` are ≤ elements in `upperHalf`.
- The size difference between the heaps is at most 1.

This allows us to compute the median in **O(1)** time.

---

**Approach**

1. Use two heaps:
   - `lowerHalf`: max-heap (stores smaller half)
   - `upperHalf`: min-heap (stores larger half)
2. When inserting a new number:
   - If it's smaller than or equal to the top of `lowerHalf`, push it into `lowerHalf`.
   - Otherwise, push it into `upperHalf`.
3. **Rebalance** the heaps so that:
   - `|size(lowerHalf) - size(upperHalf)| <= 1`
4. To find the median:
   - If both heaps have the same size → median = average of tops.
   - Otherwise → median = top of the larger heap.

---

**Complexity**

- **Time complexity:**
  - `O(log n)` for `addNum` (due to heap insertion)
  - `O(1)` for `findMedian`
- **Space complexity:**
  - `O(n)` to store the numbers in heaps

---

**🟦 C++ Solution**

**please UPVOTE if it Helped!**

_Explanation source: [original post](https://leetcode.com/problems/find-median-from-data-stream/solutions/7306390/)_

```java
public class Solution0295_FindMedianFromDataStream_Approach1 {
    import java.util.*;
    
    class MedianFinder {
        private PriorityQueue<Integer> lowerHalf; // max-heap
        private PriorityQueue<Integer> upperHalf; // min-heap
    
        public MedianFinder() {
            lowerHalf = new PriorityQueue<>(Collections.reverseOrder());
            upperHalf = new PriorityQueue<>();
        }
    
        public void addNum(int num) {
            if (lowerHalf.isEmpty() || num <= lowerHalf.peek()) {
                lowerHalf.offer(num);
            } else {
                upperHalf.offer(num);
            }
    
            // Balance the heaps
            if (lowerHalf.size() > upperHalf.size() + 1) {
                upperHalf.offer(lowerHalf.poll());
            } else if (upperHalf.size() > lowerHalf.size()) {
                lowerHalf.offer(upperHalf.poll());
            }
        }
    
        public double findMedian() {
            if (lowerHalf.size() > upperHalf.size()) {
                return lowerHalf.peek();
            }
            return (lowerHalf.peek() + upperHalf.peek()) / 2.0;
        }
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0295_FindMedianFromDataStream_Approach2.java`](./Solution0295_FindMedianFromDataStream_Approach2.java)

```java
import java.util.*;

public class Solution0295_FindMedianFromDataStream_Approach2 {
    class MedianFinder {
    
        private Queue<Integer> smallHeap; //small elements - maxHeap
        private Queue<Integer> largeHeap; //large elements - minHeap
    
        public MedianFinder() {
            smallHeap = new PriorityQueue<>((a, b) -> b - a);
            largeHeap = new PriorityQueue<>((a, b) -> a - b);
        }
    
        public void addNum(int num) {
            smallHeap.add(num);
            if (
                smallHeap.size() - largeHeap.size() > 1 ||
                !largeHeap.isEmpty() &&
                smallHeap.peek() > largeHeap.peek()
            ) {
                largeHeap.add(smallHeap.poll());
            }
            if (largeHeap.size() - smallHeap.size() > 1) {
                smallHeap.add(largeHeap.poll());
            }
        }
    
        public double findMedian() {
            if (smallHeap.size() == largeHeap.size()) {
                return (double) (largeHeap.peek() + smallHeap.peek()) / 2;
            } else if (smallHeap.size() > largeHeap.size()) {
                return (double) smallHeap.peek();
            } else {
                return (double) largeHeap.peek();
            }
        }
    }
    /**
     * Your MedianFinder object will be instantiated and called as such:
     * MedianFinder obj = new MedianFinder();
     * obj.addNum(num);
     * double param_2 = obj.findMedian();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0295_FindMedianFromDataStream_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0295_find_median_from_data_stream/java/Solution0295_FindMedianFromDataStream_Approach1Test.java)
- [`Solution0295_FindMedianFromDataStream_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0295_find_median_from_data_stream/java/Solution0295_FindMedianFromDataStream_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
