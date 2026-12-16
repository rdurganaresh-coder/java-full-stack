<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #732 — My Calendar III

### *Trees & Tries · Binary Search, Design, Segment Tree, Prefix Sum, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#732** | 🔴 Hard | Binary Search, Design, Segment Tree, Prefix Sum, Ordered Set | [`Solution0732_MyCalendarIii.java`](./Solution0732_MyCalendarIii.java) | [Open Problem](https://leetcode.com/problems/my-calendar-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A `k`-booking happens when `k` events have some non-empty intersection (i.e., there is some time that is common to all `k` events.)

You are given some events `[startTime, endTime)`, after each given event, return an integer `k` representing the maximum `k`-booking between all the previous events.

Implement the `MyCalendarThree` class:

  * `MyCalendarThree()` Initializes the object.
  * `int book(int startTime, int endTime)` Returns an integer `k` representing the largest integer such that there exists a `k`-booking in the calendar.



**Example 1:**
    
    
    **Input**
    ["MyCalendarThree", "book", "book", "book", "book", "book", "book"]
    [[], [10, 20], [50, 60], [10, 40], [5, 15], [5, 10], [25, 55]]
    **Output**
    [null, 1, 1, 2, 3, 3, 3]
    
    **Explanation**
    MyCalendarThree myCalendarThree = new MyCalendarThree();
    myCalendarThree.book(10, 20); // return 1
    myCalendarThree.book(50, 60); // return 1
    myCalendarThree.book(10, 40); // return 2
    myCalendarThree.book(5, 15); // return 3
    myCalendarThree.book(5, 10); // return 3
    myCalendarThree.book(25, 55); // return 3
    
    

**Constraints:**

  * `0 <= startTime < endTime <= 10^9`
  * At most `400` calls will be made to `book`.

---

## ☕ Java Solutions

### 💡 Approach 1: || Easy Solution ✅|| Beats 90%🔥|| Dynamic Segment Tree + Lazy Propagation || — [`Solution0732_MyCalendarIii.java`](./Solution0732_MyCalendarIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The task is to track the maximum number of overlapping events (k-bookings) dynamically as new events are added. A brute-force approach of checking all previous events for overlaps each time would be too slow, especially given the large possible range of times (`0` to `10^9`).

A more efficient way is to use a **Segment Tree with lazy propagation**, which allows:
- Efficiently updating a range of times when a new event is booked.
- Efficiently querying the maximum number of overlaps at any point in time.

By representing time intervals as nodes in a segment tree, we only create nodes when needed (dynamic allocation), making it memory-efficient despite the large time range.

**Approach**

1. **Segment Tree Structure**:
   - Each node represents a time interval `[min, max]`.
   - Each node stores:
     - `max`: the maximum number of overlapping events in this interval.
     - `lazy`: a pending increment to propagate to child nodes later (lazy propagation).
   - Nodes are created dynamically only if an event affects that interval.

2. **Booking an Event**:
   - For a new booking `[startTime, endTime)`:
     - If the node's interval is completely outside `[startTime, endTime)`, do nothing.
     - If the node's interval is fully inside `[startTime, endTime)`, increment both `max` and `lazy`.
     - Otherwise, partially overlapping intervals are recursively updated:
       - Split the interval into two halves (`left` and `right`) and update both children.
       - After updating children, update the current node's `max` as `lazy + max(left.max, right.max)` to account for any inherited lazy updates.

3. **Lazy Propagation**:
   - The `lazy` value ensures that updates are propagated down the tree only when necessary, avoiding redundant updates and keeping operations efficient.
   - This is essential because the range of possible times is huge (`0` to `10^9`).

4. **Query Maximum Overlaps**:
   - The root node always contains the maximum number of overlapping events across the entire time range.
   - After each booking, simply return `root.max`.

5. **Example Walkthrough**:
   - Booking `[10, 20]` → no previous events, `max = 1`.
   - Booking `[50, 60]` → no overlap with previous, `max = 1`.
   - Booking `[10, 40]` → overlaps with `[10, 20]`, `max = 2`.
   - Booking `[5, 15]` → overlaps with `[10, 20]` and `[10, 40]`, `max = 3`.
   - Booking `[5, 10]` → overlaps with `[5, 15]`, `max = 3`.
   - Booking `[25, 55]` → overlaps with `[10, 40]` and `[50, 60]`, `max = 3`.

This approach efficiently manages overlapping events, even with very large time ranges and multiple bookings.

**Complexity**

- **Time complexity:** `O(N log T)`, where N is the number of bookings and T is the range of time (`0 <= time <= 10^9`). Each booking update takes O(log T) due to segment tree recursion.
- **Space complexity:** `O(N log T)` in the worst case due to dynamically creating segment tree nodes only where events exist.

_Explanation source: [original post](https://leetcode.com/problems/my-calendar-iii/solutions/7413546/)_

```java
import java.util.*;

public class Solution0732_MyCalendarIii {
    class Node{
        int left,right,result,lazy;
        Node leftNode,rightNode;
        Node(int result,int left,int right){
            this.result = result;
            this.right = right;
            this.left = left;
        }
        Node(){}
    }
    class MyCalendarThree {
        Node root;
        public MyCalendarThree() {
            root = new Node(0,0,(int)1e9 - 1);
        }
        
        public int book(int st, int end) {
            updateTree(root,st,end - 1);
            return root.result;
        }
        private void updateTree(Node node,int left,int right){
            int l = node.left,h = node.right;
            int mid = (h - l) / 2 + l;
            if(l > right || h < left) return;
            if(l >= left && h <= right){
                node.result++;
                node.lazy++;
                return;
            }
            push(node);
            updateTree(node.leftNode,left,right);
            updateTree(node.rightNode,left,right);
            node.result = Math.max(node.leftNode.result,node.rightNode.result); 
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
            if(node.lazy == 0)return;
            node.leftNode.result += node.lazy;
            node.rightNode.result += node.lazy;
            node.leftNode.lazy += node.lazy;
            node.rightNode.lazy += node.lazy;
            node.lazy = 0;
        }
    }
    
    /**
     * Your MyCalendarThree object will be instantiated and called as such:
     * MyCalendarThree obj = new MyCalendarThree();
     * int param_1 = obj.book(startTime,endTime);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0732_MyCalendarIiiTest.java`](../../../../../../test/java/leetcode/trees/lc_0732_my_calendar_iii/java/Solution0732_MyCalendarIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
