<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #911 — Online Election

### *Binary Search · Array, Hash Table, Binary Search, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#911** | 🟡 Medium | Array, Hash Table, Binary Search, Design | [`Solution0911_OnlineElection.java`](./Solution0911_OnlineElection.java) | [Open Problem](https://leetcode.com/problems/online-election/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `persons` and `times`. In an election, the `i^th` vote was cast for `persons[i]` at time `times[i]`.

For each query at a time `t`, find the person that was leading the election at time `t`. Votes cast at time `t` will count towards our query. In the case of a tie, the most recent vote (among tied candidates) wins.

Implement the `TopVotedCandidate` class:

  * `TopVotedCandidate(int[] persons, int[] times)` Initializes the object with the `persons` and `times` arrays.
  * `int q(int t)` Returns the number of the person that was leading the election at time `t` according to the mentioned rules.



**Example 1:**
    
    
    **Input**
    ["TopVotedCandidate", "q", "q", "q", "q", "q", "q"]
    [[[0, 1, 1, 0, 0, 1, 0], [0, 5, 10, 15, 20, 25, 30]], [3], [12], [25], [15], [24], [8]]
    **Output**
    [null, 0, 1, 1, 0, 0, 1]
    
    **Explanation**
    TopVotedCandidate topVotedCandidate = new TopVotedCandidate([0, 1, 1, 0, 0, 1, 0], [0, 5, 10, 15, 20, 25, 30]);
    topVotedCandidate.q(3); // return 0, At time 3, the votes are [0], and 0 is leading.
    topVotedCandidate.q(12); // return 1, At time 12, the votes are [0,1,1], and 1 is leading.
    topVotedCandidate.q(25); // return 1, At time 25, the votes are [0,1,1,0,0,1], and 1 is leading (as ties go to the most recent vote.)
    topVotedCandidate.q(15); // return 0
    topVotedCandidate.q(24); // return 0
    topVotedCandidate.q(8); // return 1
    
    

**Constraints:**

  * `1 <= persons.length <= 5000`
  * `times.length == persons.length`
  * `0 <= persons[i] < persons.length`
  * `0 <= times[i] <= 10^9`
  * `times` is sorted in a strictly increasing order.
  * `times[0] <= t <= 10^9`
  * At most `10^4` calls will be made to `q`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0911_OnlineElection.java`](./Solution0911_OnlineElection.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

The TopVotedCandidate class represents the online election system. The constructor takes two arrays as input: persons, which is an array of integers representing the ID of each person who voted, and times, which is an array of integers representing the time at which each vote was cast. The constructor initializes two arrays: times, which stores the input times array, and leads, which stores the ID of the current leader at each time in the times array.

The q method takes a time t as input and returns the ID of the leader at that time. This method uses binary search to find the index i of the largest time in the times array that is less than or equal to t. It then returns the leader at that index in the leads array.

**Complexity**

- Time complexity:
The time complexity of the constructor is O(N), where N is the length of the input persons and times arrays. This is because we need to iterate through the arrays once to compute the leads array.

The time complexity of the q method is O(log N), where N is the length of the input times array. This is because we use binary search to find the index of the largest time that is less than or equal to t.

- Space complexity:
The space complexity of the TopVotedCandidate class is O(N), where N is the length of the input persons and times arrays. This is because we store the input arrays and the leads array, which each take up O(N) space. The space complexity of the q method is O(1), because we only use a constant amount of extra space for the lo, hi, and mid variables used in binary search.

_Explanation source: [original post](https://leetcode.com/problems/online-election/solutions/3246744/)_

```java
import java.util.*;

public class Solution0911_OnlineElection {
    class TopVotedCandidate {
    
        public TopVotedCandidate(int[] persons, int[] times) {
            
        }
        
        public int q(int t) {
            
        }
    }
    
    /**
     * Your TopVotedCandidate object will be instantiated and called as such:
     * TopVotedCandidate obj = new TopVotedCandidate(persons, times);
     * int param_1 = obj.q(t);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0911_OnlineElectionTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0911_online_election/java/Solution0911_OnlineElectionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
