<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1756 — Design Most Recently Used Queue

### *Linked Lists · Array, Linked List, Divide and Conquer, Design, Simulation, Doubly-Linked List, Sqrt Decomposition, Treap, Splay Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1756** | 🟡 Medium | Array, Linked List, Divide and Conquer, Design, Simulation, Doubly-Linked List, Sqrt Decomposition, Treap, Splay Tree | [`Solution1756_DesignMostRecentlyUsedQueue_Approach1.java`](./Solution1756_DesignMostRecentlyUsedQueue_Approach1.java) · [`Solution1756_DesignMostRecentlyUsedQueue_Approach2.java`](./Solution1756_DesignMostRecentlyUsedQueue_Approach2.java) · [`Solution1756_DesignMostRecentlyUsedQueue_Approach3.java`](./Solution1756_DesignMostRecentlyUsedQueue_Approach3.java) | [Open Problem](https://leetcode.com/problems/design-most-recently-used-queue/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/design-most-recently-used-queue/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1756_DesignMostRecentlyUsedQueue_Approach1.java`](./Solution1756_DesignMostRecentlyUsedQueue_Approach1.java)

```java
import java.util.*;

public class Solution1756_DesignMostRecentlyUsedQueue_Approach1 {
    class MRUQueue {
    
        private List<Integer> queue = new ArrayList<>();
    
        public MRUQueue(int n) {
            // Initialize the queue with numbers from 1 to n
            for (int number = 1; number <= n; ++number) {
                queue.add(number);
            }
        }
    
        public int fetch(int k) {
            // Get the k-th element (1-indexed)
            int value = queue.get(k - 1);
            // Remove the element from its current position in the queue
            queue.remove(k - 1);
            // Append the element to the end of the queue
            queue.add(value);
            return value;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1756_DesignMostRecentlyUsedQueue_Approach2.java`](./Solution1756_DesignMostRecentlyUsedQueue_Approach2.java)

```java
import java.util.*;

public class Solution1756_DesignMostRecentlyUsedQueue_Approach2 {
    public class ListNode {
    
        int val;
        ListNode next;
    
        ListNode() {}
    
        ListNode(int val) {
            this.val = val;
        }
    
        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
    
    class MRUQueue {
    
        private ListNode head;
        private ListNode tail;
    
        public MRUQueue(int n) {
            this.head = new ListNode(0, null);
            ListNode current = head;
    
            // Initialize the linked list with values from 1 to n
            for (int number = 1; number <= n; ++number) {
                current.next = new ListNode(number, null);
                current = current.next;
            }
    
            tail = current;
        }
    
        public int fetch(int k) {
            ListNode current = head;
    
            // Traverse to the node before the k-th node
            for (int index = 1; index < k; ++index) {
                current = current.next;
            }
    
            // Get the value of the k-th node
            int value = current.next.val;
    
            // Move the k-th node to the end of the list
            tail.next = current.next;
            tail = tail.next;
            current.next = tail.next;
            tail.next = null;
    
            return value;
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1756_DesignMostRecentlyUsedQueue_Approach3.java`](./Solution1756_DesignMostRecentlyUsedQueue_Approach3.java)

```java
import java.util.*;

public class Solution1756_DesignMostRecentlyUsedQueue_Approach3 {
    class MRUQueue {
    
        private int totalElements;
        private int BUCKET_SIZE;
        List<List<Integer>> data = new ArrayList<>();
        List<Integer> index = new ArrayList<>();
    
        public MRUQueue(int n) {
            this.totalElements = n;
            this.BUCKET_SIZE = (int) Math.sqrt(n);
            for (int number = 1; number <= n; ++number) {
                int bucketIndex = (number - 1) / BUCKET_SIZE;
                if (bucketIndex == data.size()) {
                    data.add(new ArrayList<>());
                    index.add(number);
                }
                data.get(data.size() - 1).add(number);
            }
        }
    
        public int fetch(int k) {
            int bucketIndex = upperBound(index, k) - 1;
            int element = data.get(bucketIndex).get(k - index.get(bucketIndex));
            data.get(bucketIndex).remove(k - index.get(bucketIndex));
    
            for (int i = bucketIndex + 1; i < index.size(); ++i) {
                index.set(i, index.get(i) - 1);
            }
    
            if (data.get(data.size() - 1).size() >= BUCKET_SIZE) {
                data.add(new ArrayList<>());
                index.add(totalElements);
            }
            data.get(data.size() - 1).add(element);
    
            if (data.get(bucketIndex).isEmpty()) {
                data.remove(bucketIndex);
                index.remove(bucketIndex);
            }
            return element;
        }
    
        public int upperBound(List<Integer> nums, int target) {
            int left = 0, right = nums.size();
            while (left < right) {
                int mid = (left + right) / 2;
                if (nums.get(mid) > target) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            return left;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1756_DesignMostRecentlyUsedQueue_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1756_design_most_recently_used_queue/java/Solution1756_DesignMostRecentlyUsedQueue_Approach1Test.java)
- [`Solution1756_DesignMostRecentlyUsedQueue_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1756_design_most_recently_used_queue/java/Solution1756_DesignMostRecentlyUsedQueue_Approach2Test.java)
- [`Solution1756_DesignMostRecentlyUsedQueue_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1756_design_most_recently_used_queue/java/Solution1756_DesignMostRecentlyUsedQueue_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
