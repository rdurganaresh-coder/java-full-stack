<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #703 — Kth Largest Element in a Stream

### *Trees & Tries · Tree, Design, Binary Search Tree, Heap (Priority Queue), Binary Tree, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#703** | 🟢 Easy | Tree, Design, Binary Search Tree, Heap (Priority Queue), Binary Tree, Data Stream | [`Solution0703_KthLargestElementInAStream_Approach1.java`](./Solution0703_KthLargestElementInAStream_Approach1.java) · [`Solution0703_KthLargestElementInAStream_Approach2.java`](./Solution0703_KthLargestElementInAStream_Approach2.java) · [`Solution0703_KthLargestElementInAStream_Approach3.java`](./Solution0703_KthLargestElementInAStream_Approach3.java) | [Open Problem](https://leetcode.com/problems/kth-largest-element-in-a-stream/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are part of a university admissions office and need to keep track of the `kth` highest test score from applicants in real-time. This helps to determine cut-off marks for interviews and admissions dynamically as new applicants submit their scores.

You are tasked to implement a class which, for a given integer `k`, maintains a stream of test scores and continuously returns the `k`th highest test score **after** a new score has been submitted. More specifically, we are looking for the `k`th highest score in the sorted list of all scores.

Implement the `KthLargest` class:

  * `KthLargest(int k, int[] nums)` Initializes the object with the integer `k` and the stream of test scores `nums`.
  * `int add(int val)` Adds a new test score `val` to the stream and returns the element representing the `k^th` largest element in the pool of test scores so far.



**Example 1:**

**Input:**  
["KthLargest", "add", "add", "add", "add", "add"]  
[[3, [4, 5, 8, 2]], [3], [5], [10], [9], [4]]

**Output:** [null, 4, 5, 5, 8, 8]

**Explanation:**

KthLargest kthLargest = new KthLargest(3, [4, 5, 8, 2]);  
kthLargest.add(3); // return 4  
kthLargest.add(5); // return 5  
kthLargest.add(10); // return 5  
kthLargest.add(9); // return 8  
kthLargest.add(4); // return 8

**Example 2:**

**Input:**  
["KthLargest", "add", "add", "add", "add"]  
[[4, [7, 7, 7, 7, 8, 3]], [2], [10], [9], [9]]

**Output:** [null, 7, 7, 7, 8]

**Explanation:**

KthLargest kthLargest = new KthLargest(4, [7, 7, 7, 7, 8, 3]);  
kthLargest.add(2); // return 7  
kthLargest.add(10); // return 7  
kthLargest.add(9); // return 7  
kthLargest.add(9); // return 8

**Constraints:**

  * `0 <= nums.length <= 10^4`
  * `1 <= k <= nums.length + 1`
  * `-10^4 <= nums[i] <= 10^4`
  * `-10^4 <= val <= 10^4`
  * At most `10^4` calls will be made to `add`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0703_KthLargestElementInAStream_Approach1.java`](./Solution0703_KthLargestElementInAStream_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The `KthLargest` class is designed to efficiently find the `k`th largest element in a stream of integers. The challenge here is to maintain the `k` largest elements seen so far, so that when a new element is added, the class can quickly determine the `k`th largest element.

**Approach**

1. **Min-Heap (Priority Queue)**:
   - The key idea is to use a min-heap (priority queue) to maintain the `k` largest elements seen so far.
   - A min-heap is a binary tree where the root node is the smallest element. This property allows us to efficiently get the smallest element of the heap in constant time.

2. **Initialization**:
   - During the initialization (`KthLargest` constructor), we iterate through the given list of numbers (`nums`).
   - Each number is added to the min-heap (`pq`), and if the heap size exceeds `k`, we remove the smallest element. This ensures that the heap always contains exactly `k` elements, representing the `k` largest elements seen so far.

3. **Adding New Elements**:
   - When a new value is added using the `add` method, we insert this value into the min-heap.
   - Again, if the heap size exceeds `k`, we remove the smallest element to maintain the heap\'s size.
   - After adding the new value, the root of the heap (`pq.top()`) is the `k`th largest element, as the heap contains the largest `k` elements, with the smallest of these being the `k`th largest overall.

**Example Walkthrough**

Let\'s walk through an example to better understand the approach:

- Suppose `k = 3`, and the initial stream of numbers is `[4, 5, 8, 2]`.
- After constructing the `KthLargest` object, we will have the min-heap storing the `3` largest elements: `[5, 8, 4]` (min-heap represented as `[4, 5, 8]` because `4` is the smallest).

Now, if we add new elements:

- Adding `3`: The heap becomes `[4, 5, 8]` after adding `3` and popping the smallest element (`3` is ignored since it\'s smaller than `4`).
- Adding `5`: The heap becomes `[5, 5, 8]` after adding `5`.
- Adding `10`: The heap becomes `[5, 8, 10]`.
- Adding `9`: The heap becomes `[8, 9, 10]`.
- Adding `4`: The heap remains `[8, 9, 10]`.

At each step, the smallest element in the heap is the `3`rd largest element in the stream.

**Time Complexity**

- **Constructor (`KthLargest`)**:
  - Building the initial heap from `n` elements takes `(O(n log k))` time because each insertion into the heap takes `(O(log k))` time and we do this `n` times.

- **Adding a New Element (`add`)**:
  - Each call to `add` takes `(O(log k))` time since we may need to adjust the heap after inserting the new element.

This approach is efficient for scenarios where we have a large stream of numbers and need to frequently find the `k`th largest element.

_Explanation source: [original post](https://leetcode.com/problems/kth-largest-element-in-a-stream/solutions/5624295/)_

```java
import java.util.*;

public class Solution0703_KthLargestElementInAStream_Approach1 {
    class KthLargest {
    
        List<Integer> stream;
        int k;
    
        public KthLargest(int k, int[] nums) {
            stream = new ArrayList<Integer>(nums.length);
            this.k = k;
    
            for (int num : nums) {
                stream.add(num);
            }
    
            Collections.sort(stream);
        }
    
        public int add(int val) {
            int index = getIndex(val);
            // Add val to correct position
            stream.add(index, val);
            return stream.get(stream.size() - k);
        }
    
        private int getIndex(int val) {
            int left = 0;
            int right = stream.size() - 1;
            while (left <= right) {
                int mid = (left + right) / 2;
                int midElement = stream.get(mid);
                if (midElement == val) return mid;
                if (midElement > val) {
                    // Go to left half
                    right = mid - 1;
                } else {
                    // Go to right half
                    left = mid + 1;
                }
            }
            return left;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0703_KthLargestElementInAStream_Approach2.java`](./Solution0703_KthLargestElementInAStream_Approach2.java)

```java
import java.util.*;

public class Solution0703_KthLargestElementInAStream_Approach2 {
    class KthLargest {
    
        PriorityQueue<Integer> minHeap;
        int k;
    
        public KthLargest(int k, int[] nums) {
            minHeap = new PriorityQueue<>();
            this.k = k;
    
            for (int num : nums) {
                add(num);
            }
        }
    
        public int add(int val) {
            // Add to our minHeap if we haven't processed k elements yet
            // or if val is greater than the top element (the k-th largest)
            if (minHeap.size() < k || minHeap.peek() < val) {
                minHeap.add(val);
                if (minHeap.size() > k) {
                    minHeap.remove();
                }
            }
            return minHeap.peek();
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0703_KthLargestElementInAStream_Approach3.java`](./Solution0703_KthLargestElementInAStream_Approach3.java)

```java
import java.util.*;

public class Solution0703_KthLargestElementInAStream_Approach3 {
    class KthLargest {
    
        final PriorityQueue<Integer> heap = new PriorityQueue<>();
        final int k;
    
        public KthLargest(int k, int[] nums) {
            this.k = k;
            for (int n : nums) add(n);
        }
    
        public int add(int val) {
            if (heap.size() < k) heap.offer(val); //for adding the values of the array
            else if (val > heap.peek()) {
                heap.poll(); //remove the top element
                heap.add(val); //add the new element
            }
            return heap.peek();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0703_KthLargestElementInAStream_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0703_kth_largest_element_in_a_stream/java/Solution0703_KthLargestElementInAStream_Approach1Test.java)
- [`Solution0703_KthLargestElementInAStream_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0703_kth_largest_element_in_a_stream/java/Solution0703_KthLargestElementInAStream_Approach2Test.java)
- [`Solution0703_KthLargestElementInAStream_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0703_kth_largest_element_in_a_stream/java/Solution0703_KthLargestElementInAStream_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
