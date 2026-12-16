<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2127 — Maximum Employees to Be Invited to a Meeting

### *Graphs & Shortest Path · Array, Dynamic Programming, Depth-First Search, Graph Theory, Topological Sort, Kosaraju's Algorithm, Tarjan's SCC Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2127** | 🔴 Hard | Array, Dynamic Programming, Depth-First Search, Graph Theory, Topological Sort, Kosaraju's Algorithm, Tarjan's SCC Algorithm | [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1.java`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1.java) · [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2.java`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2.java) · [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3.java`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-employees-to-be-invited-to-a-meeting/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A company is organizing a meeting and has a list of `n` employees, waiting to be invited. They have arranged for a large **circular** table, capable of seating **any number** of employees.

The employees are numbered from `0` to `n - 1`. Each employee has a **favorite** person and they will attend the meeting **only if** they can sit next to their favorite person at the table. The favorite person of an employee is **not** themself.

Given a **0-indexed** integer array `favorite`, where `favorite[i]` denotes the favorite person of the `i^th` employee, return _the**maximum number of employees** that can be invited to the meeting_.

**Example 1:**

![](./images/lc_2127_maximum_employees_to_be_invited_to_a_meeting_img1.png)
    
    
    **Input:** favorite = [2,2,1,2]
    **Output:** 3
    **Explanation:**
    The above figure shows how the company can invite employees 0, 1, and 2, and seat them at the round table.
    All employees cannot be invited because employee 2 cannot sit beside employees 0, 1, and 3, simultaneously.
    Note that the company can also invite employees 1, 2, and 3, and give them their desired seats.
    The maximum number of employees that can be invited to the meeting is 3. 
    

**Example 2:**
    
    
    **Input:** favorite = [1,2,0]
    **Output:** 3
    **Explanation:** 
    Each employee is the favorite person of at least one other employee, and the only way the company can invite them is if they invite every employee.
    The seating arrangement will be the same as that in the figure given in example 1:
    - Employee 0 will sit between employees 2 and 1.
    - Employee 1 will sit between employees 0 and 2.
    - Employee 2 will sit between employees 1 and 0.
    The maximum number of employees that can be invited to the meeting is 3.
    

**Example 3:**

![](./images/lc_2127_maximum_employees_to_be_invited_to_a_meeting_img2.png)
    
    
    **Input:** favorite = [3,0,1,4,1]
    **Output:** 4
    **Explanation:**
    The above figure shows how the company will invite employees 0, 1, 3, and 4, and seat them at the round table.
    Employee 2 cannot be invited because the two spots next to their favorite employee 1 are taken.
    So the company leaves them out of the meeting.
    The maximum number of employees that can be invited to the meeting is 4.
    

**Constraints:**

  * `n == favorite.length`
  * `2 <= n <= 10^5`
  * `0 <= favorite[i] <= n - 1`
  * `favorite[i] != i`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1.java`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1.java)

```java
import java.util.*;

public class Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1 {

    // Calculate the maximum distance from a given start node
    private int bfs(
        int startNode,
        Set<Integer> visitedNodes,
        List<List<Integer>> reversedGraph
    ) {
        // Queue to store nodes and their distances
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] { startNode, 0 });
        int maxDistance = 0;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int currentNode = current[0];
            int currentDistance = current[1];
            for (int neighbor : reversedGraph.get(currentNode)) {
                if (visitedNodes.contains(neighbor)) continue; // Skip already visited nodes
                visitedNodes.add(neighbor);
                queue.offer(new int[] { neighbor, currentDistance + 1 });
                maxDistance = Math.max(maxDistance, currentDistance + 1);
            }
        }
        return maxDistance;
    }

    public int maximumInvitations(int[] favorite) {
        int numPeople = favorite.length;
        List<List<Integer>> reversedGraph = new ArrayList<>(numPeople);
        // Build the reversed graph where each node points to its admirers
        for (int i = 0; i < numPeople; i++) {
            reversedGraph.add(new ArrayList<>());
        }
        for (int person = 0; person < numPeople; person++) {
            reversedGraph.get(favorite[person]).add(person);
        }

        int longestCycle = 0;
        int twoCycleInvitations = 0;
        boolean[] visited = new boolean[numPeople];

        // Find all cycles in the graph
        for (int person = 0; person < numPeople; person++) {
            if (!visited[person]) {
                // Track visited persons and their distances
                Map<Integer, Integer> visitedPersons = new HashMap<>();
                int currentPerson = person;
                int distance = 0;
                while (true) {
                    if (visited[currentPerson]) break;
                    visited[currentPerson] = true;
                    visitedPersons.put(currentPerson, distance++);
                    int nextPerson = favorite[currentPerson];

                    // Cycle detected
                    if (visitedPersons.containsKey(nextPerson)) {
                        int cycleLength =
                            distance - visitedPersons.get(nextPerson);
                        longestCycle = Math.max(longestCycle, cycleLength);

                        // Handle cycles of length 2
                        if (cycleLength == 2) {
                            Set<Integer> visitedNodes = new HashSet<>();
                            visitedNodes.add(currentPerson);
                            visitedNodes.add(nextPerson);
                            twoCycleInvitations +=
                                2 +
                                bfs(nextPerson, visitedNodes, reversedGraph) +
                                bfs(currentPerson, visitedNodes, reversedGraph);
                        }
                        break;
                    }
                    currentPerson = nextPerson;
                }
            }
        }
        return Math.max(longestCycle, twoCycleInvitations);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2.java`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2.java)

```java
import java.util.*;

public class Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2 {

    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        int[] inDegree = new int[n];

        // Calculate in-degree for each node
        for (int person = 0; person < n; ++person) {
            inDegree[favorite[person]]++;
        }

        // Topological sorting to remove non-cycle nodes
        Queue<Integer> q = new LinkedList<>();
        for (int person = 0; person < n; ++person) {
            if (inDegree[person] == 0) {
                q.offer(person);
            }
        }

        int[] depth = new int[n]; // Depth of each node
        Arrays.fill(depth, 1);

        while (!q.isEmpty()) {
            int currentNode = q.poll();
            int nextNode = favorite[currentNode];
            depth[nextNode] = Math.max(depth[nextNode], depth[currentNode] + 1);
            if (--inDegree[nextNode] == 0) {
                q.offer(nextNode);
            }
        }

        int longestCycle = 0;
        int twoCycleInvitations = 0;

        // Detect cycles
        for (int person = 0; person < n; ++person) {
            if (inDegree[person] == 0) continue; // Already processed

            int cycleLength = 0;
            int current = person;
            while (inDegree[current] != 0) {
                inDegree[current] = 0; // Mark as visited
                cycleLength++;
                current = favorite[current];
            }

            if (cycleLength == 2) {
                // For 2-cycles, add the depth of both nodes
                twoCycleInvitations += depth[person] + depth[favorite[person]];
            } else {
                longestCycle = Math.max(longestCycle, cycleLength);
            }
        }

        return Math.max(longestCycle, twoCycleInvitations);
    }
}
```

### 💡 Approach 3: Scenario Analysis: Topological Sorting | Cycle Detection with Example — [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3.java`](./Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3.java)

#### 📝 Explanation

**Intuition with A->B Examples**

**1. Large Cycles (Size >2)**

**Example:**
A → B → C → A (cycle of 3)
**Explanation:**
- Each person must sit next to their favorite.
- Seating: A next to B, B next to C, C next to A (circular).
- All 3 can attend.
**Result:**
Maximum invitations = cycle length (3).

---

**2. Mutual Pairs (Cycle of 2) with Chains**

**Example:**
A ↔ B (mutual favorites), with chains:
C → A and D → E → B
**Explanation:**
- A and B sit together.
- Chain C → A adds 1 person (C sits next to A).
- Chain D → E → B adds 2 people (D next to E, E next to B).
**Seating:** C-A-B-E-D (circular).
**Result:**
Total = 2 (pair) + 1 (C) + 2 (D,E) = 5.

---

**Why Cycle Length 2 is Special**

- **Mutual pairs** (A ↔ B) allow combining two independent chains.
- Larger cycles (like A→B→C→A) can't add external people—every seat is already taken by cycle members.

---

**Code Walkthrough**

---

**Key Code Steps Explained**

1. **Track Dependencies (`inDeg`):**
   - Count how many employees favor each person.
   - Example: If B is favorited by A and C, `inDeg[B] = 2`.

2. **Process Chains (Queue):**
   - Employees with `inDeg = 0` start chains (e.g., C in C→A).
   - Propagate chain lengths (e.g., C→A increases A's chain length to 1).

3. **Detect Cycles:**
   - Unvisited employees after chain processing form cycles.
   - For cycles of 2 (A ↔ B), add both employees plus their chains.
   - For larger cycles, track the longest one.

4. **Final Decision:**
   - Compare the largest cycle size with the sum of all mutual pairs and their chains.

---

**Example Execution:**
For favorite list `[2,2,1,2]` (Example 1):
- Chain processing handles employees 0 and 3, updating chain lengths.
- Cycle detection finds the mutual pair 1 ↔ 2, adding their chains.
- Result: `max(3, 3) = 3`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-employees-to-be-invited-to-a-meeting/solutions/6329874/)_

```java
import java.util.*;

public class Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3 {
    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        int[] inDeg = new int[n];
        int[] chainLen = new int[n];
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        
        // Count how many people favor each employee
        for (int f : favorite) inDeg[f]++;
        
        // Start with employees no one favorites (chain starters)
        for (int i = 0; i < n; i++) 
            if (inDeg[i] == 0) q.add(i);
        
        // Process chains to calculate max chain lengths
        while (!q.isEmpty()) {
            int u = q.poll();
            visited[u] = true;
            int v = favorite[u];
            chainLen[v] = Math.max(chainLen[v], chainLen[u] + 1);
            if (--inDeg[v] == 0) q.add(v);
        }
        
        int maxCycle = 0, pairChains = 0;
        
        // Detect cycles and calculate results
        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            
            int cycleLen = 0, current = i;
            // Measure cycle length
            while (!visited[current]) {
                visited[current] = true;
                current = favorite[current];
                cycleLen++;
            }
            
            if (cycleLen == 2) // Mutual pair
                pairChains += 2 + chainLen[i] + chainLen[favorite[i]];
            else 
                maxCycle = Math.max(maxCycle, cycleLen);
        }
        
        return Math.max(maxCycle, pairChains);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2127_maximum_employees_to_be_invited_to_a_meeting/java/Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach1Test.java)
- [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2127_maximum_employees_to_be_invited_to_a_meeting/java/Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach2Test.java)
- [`Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2127_maximum_employees_to_be_invited_to_a_meeting/java/Solution2127_MaximumEmployeesToBeInvitedToAMeeting_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
