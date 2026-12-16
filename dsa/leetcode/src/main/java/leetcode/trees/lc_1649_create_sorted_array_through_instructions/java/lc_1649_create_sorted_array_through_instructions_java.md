<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1649 — Create Sorted Array through Instructions

### *Trees & Tries · Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1649** | 🔴 Hard | Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set | [`Solution1649_CreateSortedArrayThroughInstructions.java`](./Solution1649_CreateSortedArrayThroughInstructions.java) | [Open Problem](https://leetcode.com/problems/create-sorted-array-through-instructions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `instructions`, you are asked to create a sorted array from the elements in `instructions`. You start with an empty container `nums`. For each element from **left to right** in `instructions`, insert it into `nums`. The **cost** of each insertion is the **minimum** of the following:

  * The number of elements currently in `nums` that are **strictly less than** `instructions[i]`.
  * The number of elements currently in `nums` that are **strictly greater than** `instructions[i]`.



For example, if inserting element `3` into `nums = [1,2,3,5]`, the **cost** of insertion is `min(2, 1)` (elements `1` and `2` are less than `3`, element `5` is greater than `3`) and `nums` will become `[1,2,3,3,5]`.

Return _the**total cost** to insert all elements from _`instructions` _into_`nums`. Since the answer may be large, return it **modulo** `10^9 + 7`

**Example 1:**
    
    
    **Input:** instructions = [1,5,6,2]
    **Output:** 1
    **Explanation:** Begin with nums = [].
    Insert 1 with cost min(0, 0) = 0, now nums = [1].
    Insert 5 with cost min(1, 0) = 0, now nums = [1,5].
    Insert 6 with cost min(2, 0) = 0, now nums = [1,5,6].
    Insert 2 with cost min(1, 2) = 1, now nums = [1,2,5,6].
    The total cost is 0 + 0 + 0 + 1 = 1.

**Example 2:**
    
    
    **Input:** instructions = [1,2,3,6,5,4]
    **Output:** 3
    **Explanation:** Begin with nums = [].
    Insert 1 with cost min(0, 0) = 0, now nums = [1].
    Insert 2 with cost min(1, 0) = 0, now nums = [1,2].
    Insert 3 with cost min(2, 0) = 0, now nums = [1,2,3].
    Insert 6 with cost min(3, 0) = 0, now nums = [1,2,3,6].
    Insert 5 with cost min(3, 1) = 1, now nums = [1,2,3,5,6].
    Insert 4 with cost min(3, 2) = 2, now nums = [1,2,3,4,5,6].
    The total cost is 0 + 0 + 0 + 0 + 1 + 2 = 3.
    

**Example 3:**
    
    
    **Input:** instructions = [1,3,3,3,2,4,2,1,2]
    **Output:** 4
    **Explanation:** Begin with nums = [].
    Insert 1 with cost min(0, 0) = 0, now nums = [1].
    Insert 3 with cost min(1, 0) = 0, now nums = [1,3].
    Insert 3 with cost min(1, 0) = 0, now nums = [1,3,3].
    Insert 3 with cost min(1, 0) = 0, now nums = [1,3,3,3].
    Insert 2 with cost min(1, 3) = 1, now nums = [1,2,3,3,3].
    Insert 4 with cost min(5, 0) = 0, now nums = [1,2,3,3,3,4].
    ​​​​​​​Insert 2 with cost min(1, 4) = 1, now nums = [1,2,2,3,3,3,4].
    ​​​​​​​Insert 1 with cost min(0, 6) = 0, now nums = [1,1,2,2,3,3,3,4].
    ​​​​​​​Insert 2 with cost min(2, 4) = 2, now nums = [1,1,2,2,2,3,3,3,4].
    The total cost is 0 + 0 + 0 + 0 + 1 + 0 + 1 + 0 + 2 = 4.
    

**Constraints:**

  * `1 <= instructions.length <= 10^5`
  * `1 <= instructions[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: [Video 🎦] Easy to Understand | Segment Tree O(N log N) | C++ / Java / Python / JavaScript / Go — [`Solution1649_CreateSortedArrayThroughInstructions.java`](./Solution1649_CreateSortedArrayThroughInstructions.java)

#### 📝 Explanation

**Intuition**

* Use a segment tree `st` to store count of values we seen so far
* Iterate over `instructions`. `num = instructions[i]`
    * Use segment tree to count smaller and larger values added before
    * `cost = min(st.rangeQuery(0, num-1), st.rangeQuery(num+1, MAX_VALUE))`
    * Increase count of `num` by 1

**Coordinate Compression**

Maintain a hashmap from num to its index in sorted(unique(nums)).

Thereby making segment tree refers to rank instead of raw value.

Benefit
* Handle negative values
* Not wasting memory on absent values. (e.g. input range is $[1, 10^{5}]$, but not all of them show up in nums). Also we can't allocate this much memory.

**Video**

**Complexity**

- Time complexity: $O(N \log N)$
- Space complexity: $O(N)$

_Explanation source: [original post](https://leetcode.com/problems/create-sorted-array-through-instructions/solutions/7233102/)_

```java
import java.util.*;

class SegmentTree {
    private class Node {
        int l, r;
        int sum;
        Node lChild;
        Node rChild;
        
        Node(int l, int r) {
            this.l = l;
            this.r = r;
            this.sum = 0;
            this.lChild = null;
            this.rChild = null;
        }
    }
    
    private Node root;
    
    public SegmentTree(int[] nums) {
        root = build(nums, 0, nums.length - 1);
    }
    
    private Node build(int[] nums, int l, int r) {
        Node node = new Node(l, r);
        
        if (l == r) {
            node.sum = nums[l];
            return node;
        }
        
        int mid = (l + r) / 2;
        node.lChild = build(nums, l, mid);
        node.rChild = build(nums, mid + 1, r);
        node.sum = node.lChild.sum + node.rChild.sum;
        
        return node;
    }
    
    public void update(int index, int val) {
        pointUpdate(root, index, val);
    }
    
    private void pointUpdate(Node node, int index, int value) {
        if (node.l == node.r) {
            node.sum = value;
            return;
        }
        
        int mid = (node.l + node.r) / 2;
        if (index <= mid) {
            pointUpdate(node.lChild, index, value);
        } else {
            pointUpdate(node.rChild, index, value);
        }
        node.sum = node.lChild.sum + node.rChild.sum;
    }
    
    public int rangeQuery(int left, int right) {
        return rangeQuery(root, left, right);
    }
    
    private int rangeQuery(Node node, int l, int r) {
        if (l > node.r || r < node.l) {
            return 0;
        }
        
        if (l <= node.l && r >= node.r) {
            return node.sum;
        }
        
        return rangeQuery(node.lChild, l, r) + rangeQuery(node.rChild, l, r);
    }
}

public class Solution1649_CreateSortedArrayThroughInstructions {
    private Map<Integer, Integer> valueToIndexMap(int[] input) {
        Set<Integer> uniqueValues = new TreeSet<>();
        for (int value : input) {
            uniqueValues.add(value);
        }
        Map<Integer, Integer> mapping = new HashMap<>();
        int index = 0;
        for (int value : uniqueValues) {
            mapping.put(value, index++);
        }
        return mapping;
    }
    
    public int createSortedArray(int[] instructions) {
        final int MOD = 1000000007;
        
        Map<Integer, Integer> mapping = valueToIndexMap(instructions);
        int n = mapping.size();
        int[] counts = new int[n];
        SegmentTree st = new SegmentTree(counts);
        
        long totalCost = 0;
        
        for (int instruction : instructions) {
            int idx = mapping.get(instruction);
            
            int lessCount = idx > 0 ? st.rangeQuery(0, idx - 1) : 0;
            int greaterCount = idx < n - 1 ? st.rangeQuery(idx + 1, n - 1) : 0;
            
            totalCost = (totalCost + Math.min(lessCount, greaterCount)) % MOD;
            
            counts[idx]++;
            st.update(idx, counts[idx]);
        }
        
        return (int) totalCost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1649_CreateSortedArrayThroughInstructionsTest.java`](../../../../../../test/java/leetcode/trees/lc_1649_create_sorted_array_through_instructions/java/Solution1649_CreateSortedArrayThroughInstructionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
