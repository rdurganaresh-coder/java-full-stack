<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2092 — Find All People With Secret

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2092** | 🔴 Hard | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Sorting | [`Solution2092_FindAllPeopleWithSecret_Approach1.java`](./Solution2092_FindAllPeopleWithSecret_Approach1.java) · [`Solution2092_FindAllPeopleWithSecret_Approach2.java`](./Solution2092_FindAllPeopleWithSecret_Approach2.java) · [`Solution2092_FindAllPeopleWithSecret_Approach3.java`](./Solution2092_FindAllPeopleWithSecret_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-all-people-with-secret/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` indicating there are `n` people numbered from `0` to `n - 1`. You are also given a **0-indexed** 2D integer array `meetings` where `meetings[i] = [x_i, y_i, time_i]` indicates that person `x_i` and person `y_i` have a meeting at `time_i`. A person may attend **multiple meetings** at the same time. Finally, you are given an integer `firstPerson`.

Person `0` has a **secret** and initially shares the secret with a person `firstPerson` at time `0`. This secret is then shared every time a meeting takes place with a person that has the secret. More formally, for every meeting, if a person `x_i` has the secret at `time_i`, then they will share the secret with person `y_i`, and vice versa.

The secrets are shared **instantaneously**. That is, a person may receive the secret and share it with people in other meetings within the same time frame.

Return _a list of all the people that have the secret after all the meetings have taken place._ You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** n = 6, meetings = [[1,2,5],[2,3,8],[1,5,10]], firstPerson = 1
    **Output:** [0,1,2,3,5]
    **Explanation:** At time 0, person 0 shares the secret with person 1.
    At time 5, person 1 shares the secret with person 2.
    At time 8, person 2 shares the secret with person 3.
    At time 10, person 1 shares the secret with person 5.​​​​
    Thus, people 0, 1, 2, 3, and 5 know the secret after all the meetings.
    

**Example 2:**
    
    
    **Input:** n = 4, meetings = [[3,1,3],[1,2,2],[0,3,3]], firstPerson = 3
    **Output:** [0,1,3]
    **Explanation:**
    At time 0, person 0 shares the secret with person 3.
    At time 2, neither person 1 nor person 2 know the secret.
    At time 3, person 3 shares the secret with person 0 and person 1.
    Thus, people 0, 1, and 3 know the secret after all the meetings.
    

**Example 3:**
    
    
    **Input:** n = 5, meetings = [[3,4,2],[1,2,1],[2,3,1]], firstPerson = 1
    **Output:** [0,1,2,3,4]
    **Explanation:**
    At time 0, person 0 shares the secret with person 1.
    At time 1, person 1 shares the secret with person 2, and person 2 shares the secret with person 3.
    Note that person 2 can share the secret at the same time as receiving it.
    At time 2, person 3 shares the secret with person 4.
    Thus, people 0, 1, 2, 3, and 4 know the secret after all the meetings.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= meetings.length <= 10^5`
  * `meetings[i].length == 3`
  * `0 <= x_i, y_i <= n - 1`
  * `x_i != y_i`
  * `1 <= time_i <= 10^5`
  * `1 <= firstPerson <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2092_FindAllPeopleWithSecret_Approach1.java`](./Solution2092_FindAllPeopleWithSecret_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\u25CF Idea**

Intuition 1.
Pairs=connections=graph. If we want to propagate the value of some property to connected nodes usually it means we have to use a union find ds since it\'s more efficient than going through all connected nodes each time and update. (When propagating on a range we usually use Segment Tree).

Intuition 2.
If someone from current time knows the secret, the next times these people can tell the secret to others.
Also if someone from current time knows the secret, people who they contacted previously can\'t know the secret.
We reset the connections of people who talked to each other but don\'t know the secret - these connections shouldn\'t affect future meetings.

**\u25CF Solutions**

**\u25CB Solution 1**

Clean solution with treemap.

**\u25CB Solution 2**

Sort array by time instead of using treemap. Then process iteratively.

**\u25CF Stats**

Time complexity `O(m*log(m))`, where m is number of meetings
Space - `O(m)`

_Explanation source: [original post](https://leetcode.com/problems/find-all-people-with-secret/solutions/1599942/)_

```java
import java.util.*;

public class Solution2092_FindAllPeopleWithSecret_Approach1 {

    public List<Integer> findAllPeople(
        int n,
        int[][] meetings,
        int firstPerson
    ) {
        // For every person, we store the meeting time and label of the person met.
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] meeting : meetings) {
            int x = meeting[0], y = meeting[1], t = meeting[2];
            graph
                .computeIfAbsent(x, k -> new ArrayList<>())
                .add(new int[] { t, y });
            graph
                .computeIfAbsent(y, k -> new ArrayList<>())
                .add(new int[] { t, x });
        }

        // Earliest time at which a person learned the secret
        // as per current state of knowledge. If due to some new information,
        // the earliest time of knowing the secret changes, we will update it
        // and again process all the people whom he/she meets after the time
        // at which he/she learned the secret.
        int[] earliest = new int[n];
        Arrays.fill(earliest, Integer.MAX_VALUE);
        earliest[0] = 0;
        earliest[firstPerson] = 0;

        // Queue for BFS. It will store (person, time of knowing the secret)
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] { 0, 0 });
        q.offer(new int[] { firstPerson, 0 });

        // Do BFS
        while (!q.isEmpty()) {
            int[] personTime = q.poll();
            int person = personTime[0], time = personTime[1];
            for (int[] nextPersonTime : graph.getOrDefault(
                person,
                new ArrayList<>()
            )) {
                int t = nextPersonTime[0], nextPerson = nextPersonTime[1];
                if (t >= time && earliest[nextPerson] > t) {
                    earliest[nextPerson] = t;
                    q.offer(new int[] { nextPerson, t });
                }
            }
        }

        // Since we visited only those people who know the secret,
        // we need to return indices of all visited people.
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (earliest[i] != Integer.MAX_VALUE) {
                ans.add(i);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2092_FindAllPeopleWithSecret_Approach2.java`](./Solution2092_FindAllPeopleWithSecret_Approach2.java)

```java
import java.util.*;

public class Solution2092_FindAllPeopleWithSecret_Approach2 {

    public List<Integer> findAllPeople(
        int n,
        int[][] meetings,
        int firstPerson
    ) {
        // For every person, we store the meeting time and label of the person met.
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] meeting : meetings) {
            int x = meeting[0], y = meeting[1], t = meeting[2];
            graph
                .computeIfAbsent(x, k -> new ArrayList<>())
                .add(new int[] { t, y });
            graph
                .computeIfAbsent(y, k -> new ArrayList<>())
                .add(new int[] { t, x });
        }

        // Earliest time at which a person learned the secret
        // as per current state of knowledge. If due to some new information,
        // the earliest time of knowing the secret changes, we will update it
        // and again process all the people whom he/she meets after the time
        // at which he/she learned the secret.
        int[] earliest = new int[n];
        Arrays.fill(earliest, Integer.MAX_VALUE);
        earliest[0] = 0;
        earliest[firstPerson] = 0;

        // Stack for DFS. It will store (person, time of knowing the secret)
        Stack<int[]> stack = new Stack<>();
        stack.push(new int[] { 0, 0 });
        stack.push(new int[] { firstPerson, 0 });

        // Do DFS
        while (!stack.isEmpty()) {
            int[] personTime = stack.pop();
            int person = personTime[0], time = personTime[1];
            for (int[] nextPersonTime : graph.getOrDefault(
                person,
                new ArrayList<>()
            )) {
                int t = nextPersonTime[0], nextPerson = nextPersonTime[1];
                if (t >= time && earliest[nextPerson] > t) {
                    earliest[nextPerson] = t;
                    stack.push(new int[] { nextPerson, t });
                }
            }
        }

        // Since we visited only those people who know the secret
        // we need to return indices of all visited people.
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (earliest[i] != Integer.MAX_VALUE) {
                ans.add(i);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2092_FindAllPeopleWithSecret_Approach3.java`](./Solution2092_FindAllPeopleWithSecret_Approach3.java)

```java
import java.util.*;

public class Solution2092_FindAllPeopleWithSecret_Approach3 {

    public List<Integer> findAllPeople(
        int n,
        int[][] meetings,
        int firstPerson
    ) {
        // For every person, we store the meeting time and label of the person met.
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] meeting : meetings) {
            int x = meeting[0], y = meeting[1], t = meeting[2];
            graph
                .computeIfAbsent(x, k -> new ArrayList<>())
                .add(new int[] { t, y });
            graph
                .computeIfAbsent(y, k -> new ArrayList<>())
                .add(new int[] { t, x });
        }

        // Earliest time at which a person learned the secret
        // as per current state of knowledge. If due to some new information,
        // the earliest time of knowing the secret changes, we will update it
        // and again process all the people whom he/she meets after the time
        // at which he/she learned the secret.
        int[] earliest = new int[n];
        Arrays.fill(earliest, Integer.MAX_VALUE);
        earliest[0] = 0;
        earliest[firstPerson] = 0;

        // Do DFS
        dfs(0, 0, graph, earliest);
        dfs(firstPerson, 0, graph, earliest);

        // Since we visited only those people who know the secret
        // we need to return indices of all visited people.
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (earliest[i] != Integer.MAX_VALUE) {
                ans.add(i);
            }
        }
        return ans;
    }

    private void dfs(
        int person,
        int time,
        Map<Integer, List<int[]>> graph,
        int[] earliest
    ) {
        for (int[] nextPersonTime : graph.getOrDefault(
            person,
            new ArrayList<>()
        )) {
            int t = nextPersonTime[0], nextPerson = nextPersonTime[1];
            if (t >= time && earliest[nextPerson] > t) {
                earliest[nextPerson] = t;
                dfs(nextPerson, t, graph, earliest);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2092_FindAllPeopleWithSecret_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2092_find_all_people_with_secret/java/Solution2092_FindAllPeopleWithSecret_Approach1Test.java)
- [`Solution2092_FindAllPeopleWithSecret_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2092_find_all_people_with_secret/java/Solution2092_FindAllPeopleWithSecret_Approach2Test.java)
- [`Solution2092_FindAllPeopleWithSecret_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2092_find_all_people_with_secret/java/Solution2092_FindAllPeopleWithSecret_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
