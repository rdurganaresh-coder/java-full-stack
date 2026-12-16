<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #352 — Data Stream as Disjoint Intervals

### *Binary Search · Hash Table, Binary Search, Union-Find, Design, Data Stream, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#352** | 🔴 Hard | Hash Table, Binary Search, Union-Find, Design, Data Stream, Ordered Set | [`Solution0352_DataStreamAsDisjointIntervals_Approach1.java`](./Solution0352_DataStreamAsDisjointIntervals_Approach1.java) · [`Solution0352_DataStreamAsDisjointIntervals_Approach2.java`](./Solution0352_DataStreamAsDisjointIntervals_Approach2.java) | [Open Problem](https://leetcode.com/problems/data-stream-as-disjoint-intervals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a data stream input of non-negative integers `a_1, a_2, ..., a_n`, summarize the numbers seen so far as a list of disjoint intervals.

Implement the `SummaryRanges` class:

  * `SummaryRanges()` Initializes the object with an empty stream.
  * `void addNum(int value)` Adds the integer `value` to the stream.
  * `int[][] getIntervals()` Returns a summary of the integers in the stream currently as a list of disjoint intervals `[start_i, end_i]`. The answer should be sorted by `start_i`.



**Example 1:**
    
    
    **Input**
    ["SummaryRanges", "addNum", "getIntervals", "addNum", "getIntervals", "addNum", "getIntervals", "addNum", "getIntervals", "addNum", "getIntervals"]
    [[], [1], [], [3], [], [7], [], [2], [], [6], []]
    **Output**
    [null, null, [[1, 1]], null, [[1, 1], [3, 3]], null, [[1, 1], [3, 3], [7, 7]], null, [[1, 3], [7, 7]], null, [[1, 3], [6, 7]]]
    
    **Explanation**
    SummaryRanges summaryRanges = new SummaryRanges();
    summaryRanges.addNum(1);      // arr = [1]
    summaryRanges.getIntervals(); // return [[1, 1]]
    summaryRanges.addNum(3);      // arr = [1, 3]
    summaryRanges.getIntervals(); // return [[1, 1], [3, 3]]
    summaryRanges.addNum(7);      // arr = [1, 3, 7]
    summaryRanges.getIntervals(); // return [[1, 1], [3, 3], [7, 7]]
    summaryRanges.addNum(2);      // arr = [1, 2, 3, 7]
    summaryRanges.getIntervals(); // return [[1, 3], [7, 7]]
    summaryRanges.addNum(6);      // arr = [1, 2, 3, 6, 7]
    summaryRanges.getIntervals(); // return [[1, 3], [6, 7]]
    

**Constraints:**

  * `0 <= value <= 10^4`
  * At most `3 * 10^4` calls will be made to `addNum` and `getIntervals`.
  * At most `10^2` calls will be made to `getIntervals`.



**Follow up:** What if there are lots of merges and the number of disjoint intervals is small compared to the size of the data stream?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0352_DataStreamAsDisjointIntervals_Approach1.java`](./Solution0352_DataStreamAsDisjointIntervals_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Use TreeMap to easily find the lower and higher keys, the key is the start of the interval.
Merge the lower and higher intervals when necessary. The time complexity for adding is O(logN) since lowerKey(), higherKey(), put() and remove() are all O(logN). It would be O(N) if you use an ArrayList and remove an interval from it.

    public class SummaryRanges {
        TreeMap<Integer, Interval> tree;

        public SummaryRanges() {
            tree = new TreeMap<>();
        }

        public void addNum(int val) {
            if(tree.containsKey(val)) return;
            Integer l = tree.lowerKey(val);
            Integer h = tree.higherKey(val);
            if(l != null && h != null && tree.get(l).end + 1 == val && h == val + 1) {
                tree.get(l).end = tree.get(h).end;
                tree.remove(h);
            } else if(l != null && tree.get(l).end + 1 >= val) {
                tree.get(l).end = Math.max(tree.get(l).end, val);
            } else if(h != null && h == val + 1) {
                tree.put(val, new Interval(val, tree.get(h).end));
                tree.remove(h);
            } else {
                tree.put(val, new Interval(val, val));
            }
        }

        public List<Interval> getIntervals() {
            return new ArrayList<>(tree.values());
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/data-stream-as-disjoint-intervals/solutions/82553/)_

```java
import java.util.*;

public class Solution0352_DataStreamAsDisjointIntervals_Approach1 {
    class SummaryRanges {
        private Set<Integer> values;
    
        public SummaryRanges() {
            values = new TreeSet<>();
        }
        
        public void addNum(int value) {
           values.add(value);
        }
        
        public int[][] getIntervals() {
            if (values.isEmpty()) {
                return new int[0][2];
            }
            List<int[]> intervals = new ArrayList<>();
            int left = -1, right = -1;
            for (Integer value : values) {
                if (left < 0) {
                    left = right = value;
                } else if (value == right + 1) {
                    right = value;
                } else {
                    intervals.add(new int[] {left, right});
                    left = right = value;
                } 
            }
            intervals.add(new int[] {left, right});
            return intervals.toArray(new int[0][]); 
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0352_DataStreamAsDisjointIntervals_Approach2.java`](./Solution0352_DataStreamAsDisjointIntervals_Approach2.java)

```java
import java.util.*;

public class Solution0352_DataStreamAsDisjointIntervals_Approach2 {
    class SummaryRanges {
        private TreeMap<Integer, Integer> intervals;
    
        public SummaryRanges() {
            intervals = new TreeMap<>(); 
        }
        
        public void addNum(int value) {
            final Map.Entry<Integer, Integer> smallEntry = intervals.floorEntry(value); 
            int left = value, right = value;
            if (smallEntry != null) {
                final int previous = smallEntry.getValue();
                if (previous >= value) {
                    return;
                }
                if (previous == value - 1) {
                    left = smallEntry.getKey();
                }
            }
            final Map.Entry<Integer, Integer> maxEntry = intervals.higherEntry(value); 
            if (maxEntry != null && maxEntry.getKey() == value + 1) {
                right = maxEntry.getValue();
                intervals.remove(value + 1);
            }
            intervals.put(left, right);
        }
        
        public int[][] getIntervals() {
            final int[][] answer = new int[intervals.size()][2];
            int ind = 0;
            for (Map.Entry<Integer, Integer> entry : intervals.entrySet()) {
                answer[ind][0] = entry.getKey();
                answer[ind++][1] = entry.getValue();
            }
            return answer; 
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0352_DataStreamAsDisjointIntervals_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0352_data_stream_as_disjoint_intervals/java/Solution0352_DataStreamAsDisjointIntervals_Approach1Test.java)
- [`Solution0352_DataStreamAsDisjointIntervals_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0352_data_stream_as_disjoint_intervals/java/Solution0352_DataStreamAsDisjointIntervals_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
