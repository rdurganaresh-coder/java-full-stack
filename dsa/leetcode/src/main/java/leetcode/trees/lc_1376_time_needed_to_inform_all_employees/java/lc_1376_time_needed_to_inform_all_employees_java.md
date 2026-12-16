<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1376 — Time Needed to Inform All Employees

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1376** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search | [`Solution1376_TimeNeededToInformAllEmployees.java`](./Solution1376_TimeNeededToInformAllEmployees.java) | [Open Problem](https://leetcode.com/problems/time-needed-to-inform-all-employees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A company has `n` employees with a unique ID for each employee from `0` to `n - 1`. The head of the company is the one with `headID`.

Each employee has one direct manager given in the `manager` array where `manager[i]` is the direct manager of the `i-th` employee, `manager[headID] = -1`. Also, it is guaranteed that the subordination relationships have a tree structure.

The head of the company wants to inform all the company employees of an urgent piece of news. He will inform his direct subordinates, and they will inform their subordinates, and so on until all employees know about the urgent news.

The `i-th` employee needs `informTime[i]` minutes to inform all of his direct subordinates (i.e., After informTime[i] minutes, all his direct subordinates can start spreading the news).

Return _the number of minutes_ needed to inform all the employees about the urgent news.

**Example 1:**
    
    
    **Input:** n = 1, headID = 0, manager = [-1], informTime = [0]
    **Output:** 0
    **Explanation:** The head of the company is the only employee in the company.
    

**Example 2:**

![](./images/lc_1376_time_needed_to_inform_all_employees_img1.png)
    
    
    **Input:** n = 6, headID = 2, manager = [2,2,-1,2,2,2], informTime = [0,0,1,0,0,0]
    **Output:** 1
    **Explanation:** The head of the company with id = 2 is the direct manager of all the employees in the company and needs 1 minute to inform them all.
    The tree structure of the employees in the company is shown.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `0 <= headID < n`
  * `manager.length == n`
  * `0 <= manager[i] < n`
  * `manager[headID] == -1`
  * `informTime.length == n`
  * `0 <= informTime[i] <= 1000`
  * `informTime[i] == 0` if employee `i` has no subordinates.
  * It is **guaranteed** that all the employees can be informed.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1376_TimeNeededToInformAllEmployees.java`](./Solution1376_TimeNeededToInformAllEmployees.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

**Similar Problems**

- [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/)
- [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/)
- [111. Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/)
- [559. Maximum Depth of N-ary Tree](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/)
- [2385. Amount of Time for Binary Tree to Be Infected](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/)
- [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/)
- [112. Path Sum](https://leetcode.com/problems/path-sum/)
- [129. Sum Root to Leaf Numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/)

**Complexity**

- Time complexity: $$O(N)$$
We first iterate over the employees to create the adjacency list; then, we perform the DFS, where we iterate over each node once to find when they get the information from **headID**.

- Space complexity: $$O(N)$$
The size of the adjacency list is $$N$$, and there will be only $$N\u22121$$ edges in the tree.

_Explanation source: [original post](https://leetcode.com/problems/time-needed-to-inform-all-employees/solutions/3591420/)_

```java
import java.util.*;

public class Solution1376_TimeNeededToInformAllEmployees {

    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        Map<Integer, List<Integer>> adjacentMap = prepareAdjacentMap(headID, manager);

        int time = 0;

        Deque<Pair<Integer, Integer>> deque = new ArrayDeque<>();
        deque.addFirst(new Pair<>(headID, informTime[headID]));

        while (!deque.isEmpty()) {
            Pair<Integer, Integer> curManager = deque.pollLast();
            time = Math.max(time, curManager.getValue());

            if (adjacentMap.containsKey(curManager.getKey())) {
                for (Integer employee : adjacentMap.get(curManager.getKey())) {
                    deque.addFirst(new Pair<>(employee, curManager.getValue() + informTime[employee]));
                }
            }
        }

        return time;
    }

    private Map<Integer, List<Integer>> prepareAdjacentMap(int headId, int[] manager) {
        Map<Integer, List<Integer>> adjacentMap = new HashMap<>();

        for (int i = 0; i < manager.length; i++) {
            if (i == headId) {
                continue;
            }
            if (!adjacentMap.containsKey(manager[i])) {
                adjacentMap.put(manager[i], new ArrayList<>());
            }
            adjacentMap.get(manager[i]).add(i);
        }

        return adjacentMap;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1376_TimeNeededToInformAllEmployeesTest.java`](../../../../../../test/java/leetcode/trees/lc_1376_time_needed_to_inform_all_employees/java/Solution1376_TimeNeededToInformAllEmployeesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
