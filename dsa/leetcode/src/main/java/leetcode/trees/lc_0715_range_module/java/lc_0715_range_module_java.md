<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #715 — Range Module

### *Trees & Tries · Design, Segment Tree, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#715** | 🔴 Hard | Design, Segment Tree, Ordered Set | [`Solution0715_RangeModule_Approach1.java`](./Solution0715_RangeModule_Approach1.java) · [`Solution0715_RangeModule_Approach2.java`](./Solution0715_RangeModule_Approach2.java) · [`Solution0715_RangeModule_Approach3.java`](./Solution0715_RangeModule_Approach3.java) | [Open Problem](https://leetcode.com/problems/range-module/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A Range Module is a module that tracks ranges of numbers. Design a data structure to track the ranges represented as **half-open intervals** and query about them.

A **half-open interval** `[left, right)` denotes all the real numbers `x` where `left <= x < right`.

Implement the `RangeModule` class:

  * `RangeModule()` Initializes the object of the data structure.
  * `void addRange(int left, int right)` Adds the **half-open interval** `[left, right)`, tracking every real number in that interval. Adding an interval that partially overlaps with currently tracked numbers should add any numbers in the interval `[left, right)` that are not already tracked.
  * `boolean queryRange(int left, int right)` Returns `true` if every real number in the interval `[left, right)` is currently being tracked, and `false` otherwise.
  * `void removeRange(int left, int right)` Stops tracking every real number currently being tracked in the **half-open interval** `[left, right)`.



**Example 1:**
    
    
    **Input**
    ["RangeModule", "addRange", "removeRange", "queryRange", "queryRange", "queryRange"]
    [[], [10, 20], [14, 16], [10, 14], [13, 15], [16, 17]]
    **Output**
    [null, null, null, true, false, true]
    
    **Explanation**
    RangeModule rangeModule = new RangeModule();
    rangeModule.addRange(10, 20);
    rangeModule.removeRange(14, 16);
    rangeModule.queryRange(10, 14); // return True,(Every number in [10, 14) is being tracked)
    rangeModule.queryRange(13, 15); // return False,(Numbers like 14, 14.03, 14.17 in [13, 15) are not being tracked)
    rangeModule.queryRange(16, 17); // return True, (The number 16 in [16, 17) is still being tracked, despite the remove operation)
    

**Constraints:**

  * `1 <= left < right <= 10^9`
  * At most `10^4` calls will be made to `addRange`, `queryRange`, and `removeRange`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0715_RangeModule_Approach1.java`](./Solution0715_RangeModule_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Save all existing ranges in TreeMap
- Add
    - Find potential overlap at two sides (start and end)
    - merge two sides
    - everything in between can be removed
- Query
    - Check whether query range can be 100% covered by an existing range
- Remove
    - Find potential overlap at two sides (start and end)
    - If any, retain non overlap part of overlapping range at two sides
    - remove all ranges within overlap range

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: logn?
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: logn?
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/range-module/solutions/2904396/)_

```java
import java.util.*;

public class Solution0715_RangeModule_Approach1 {
    class RangeModule {
    
        class Interval {
    
            int start;
            int end;
    
            public Interval(int start, int end) {
                this.start = start;
                this.end = end;
            }
        }
    
        private List<Interval> intervals;
    
        public RangeModule() {
            intervals = new ArrayList<>();
        }
    
        public void addRange(int left, int right) {
            List<Interval> result = new ArrayList<>();
            int n = intervals.size(), cur = 0;
            for (; cur < n; cur++) {
                Interval interval = intervals.get(cur);
                if (interval.end < left) {
                    result.add(interval);
                } else if (interval.start > right) {
                    result.add(new Interval(left, right));
                    break;
                } else {
                    left = Math.min(left, interval.start);
                    right = Math.max(right, interval.end);
                }
            }
            if (cur == n) {
                result.add(new Interval(left, right));
            }
            while (cur < n) result.add(intervals.get(cur++));
            intervals = result;
        }
    
        public boolean queryRange(int left, int right) {
            int l = 0, r = intervals.size() - 1;
            while (l <= r) {
                int mid = l + (r - l) / 2;
                Interval interval = intervals.get(mid);
                if (interval.start >= right) {
                    r = mid - 1;
                } else if (interval.end <= left) {
                    l = mid + 1;
                } else {
                    return interval.start <= left && interval.end >= right;
                }
            }
            return false;
        }
    
        public void removeRange(int left, int right) {
            List<Interval> result = new ArrayList<>();
            int n = intervals.size(), cur = 0;
            for (; cur < n; cur++) {
                Interval interval = intervals.get(cur);
                if (interval.end <= left) {
                    result.add(interval);
                } else if (interval.start >= right) {
                    result.add(interval);
                } else {
                    if (interval.start < left) result.add(
                        new Interval(interval.start, left)
                    );
                    if (interval.end > right) result.add(
                        new Interval(right, interval.end)
                    );
                }
            }
            intervals = result;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0715_RangeModule_Approach2.java`](./Solution0715_RangeModule_Approach2.java)

```java
import java.util.*;

public class Solution0715_RangeModule_Approach2 {
    class RangeModule {
    
        TreeSet<Interval> ranges;
    
        public RangeModule() {
            ranges = new TreeSet();
        }
    
        public void addRange(int left, int right) {
            Iterator<Interval> itr = ranges
                .tailSet(new Interval(0, left))
                .iterator();
            while (itr.hasNext()) {
                Interval iv = itr.next();
                if (right < iv.left) {
                    break;
                }
                left = Math.min(left, iv.left);
                right = Math.max(right, iv.right);
                itr.remove();
            }
            ranges.add(new Interval(left, right));
        }
    
        public boolean queryRange(int left, int right) {
            Interval iv = ranges.higher(new Interval(0, left));
            return (iv != null && iv.left <= left && right <= iv.right);
        }
    
        public void removeRange(int left, int right) {
            Iterator<Interval> itr = ranges
                .tailSet(new Interval(0, left - 1))
                .iterator();
            ArrayList<Interval> todo = new ArrayList();
            while (itr.hasNext()) {
                Interval iv = itr.next();
                if (right < iv.left) {
                    break;
                }
                if (iv.left < left) {
                    todo.add(new Interval(iv.left, left));
                }
                if (right < iv.right) {
                    todo.add(new Interval(right, iv.right));
                }
                itr.remove();
            }
            for (Interval iv : todo) {
                ranges.add(iv);
            }
        }
    }
    
    class Interval implements Comparable<Interval> {
    
        int left;
        int right;
    
        public Interval(int left, int right) {
            this.left = left;
            this.right = right;
        }
    
        public int compareTo(Interval that) {
            if (this.right == that.right) {
                return this.left - that.left;
            }
            return this.right - that.right;
        }
    }
}
```

### 💡 Approach 3: || Super Easy Solution ✅|| Dynamic Segment Tree + Lazy Propagation 🔥|| — [`Solution0715_RangeModule_Approach3.java`](./Solution0715_RangeModule_Approach3.java)

```java
import java.util.*;

public class Solution0715_RangeModule_Approach3 {
    class Node{
        int left,right,lazy,result;
        Node leftNode,rightNode;
        boolean containsLazy;
        Node(int result,int left,int right){
            this.result = result;
            this.left = left;
            this.right = right;
        }
    }
    
    class RangeModule {
        Node root;
        public RangeModule() {
            root = new Node(0,1,(int)1e9 - 1);
        }
        
        public void addRange(int left, int right) {
            addQuery(root,left,right - 1);
        }
        private void addQuery(Node node,int left,int right){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(l > right || h < left) return;
            if(l >= left && h <= right){
                node.lazy = 1;
                node.result = 1;
                node.containsLazy = true;
                return;
            }
            push(node);
            addQuery(node.leftNode,left,right);
            addQuery(node.rightNode,left,right);
            node.result = Math.min(node.leftNode.result,node.rightNode.result);
        }
        
        public boolean queryRange(int left, int right){
           boolean cond = getQuery(root,left,right - 1) ;
           return cond;
        }
        private boolean getQuery(Node node,int left,int right){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(l > right || h < left) return true;
            if(l >= left && h <= right){
                return node.result == 1;
            }
            push(node);
            return getQuery(node.leftNode,left,right) && getQuery(node.rightNode,left,right);
        }
        public void removeRange(int left, int right) {
            removeQuery(root,left,right - 1);
        }
        private void removeQuery(Node node,int left,int right){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(l > right || h < left) return;
            if(l >= left && h <= right){
                node.result = 0;
                node.lazy = 0;
                node.containsLazy = true;
                return;
            }
            push(node);
            removeQuery(node.leftNode,left,right);
            removeQuery(node.rightNode,left,right);
            node.result = Math.min(node.leftNode.result,node.rightNode.result);
        }
        private void push(Node node){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(node.leftNode == null){
                node.leftNode = new Node(0,l,mid);
            }
            if(node.rightNode == null){
                node.rightNode = new Node(0,mid + 1,h);
            }
            if(!node.containsLazy)return;
            node.leftNode.result = node.lazy;
            node.rightNode.result = node.lazy;
            node.leftNode.lazy = node.lazy;
            node.rightNode.lazy = node.lazy;
            node.rightNode.containsLazy = true;
            node.leftNode.containsLazy = true;
            node.lazy = 0;
            node.containsLazy = false;
        }
    }
    
    /**
     * Your RangeModule object will be instantiated and called as such:
     * RangeModule obj = new RangeModule();
     * obj.addRange(left,right);
     * boolean param_2 = obj.queryRange(left,right);
     * obj.removeRange(left,right);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0715_RangeModule_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0715_range_module/java/Solution0715_RangeModule_Approach1Test.java)
- [`Solution0715_RangeModule_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0715_range_module/java/Solution0715_RangeModule_Approach2Test.java)
- [`Solution0715_RangeModule_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0715_range_module/java/Solution0715_RangeModule_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
