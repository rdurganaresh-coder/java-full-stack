<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1882 — Process Tasks Using Servers

### *Heaps & Priority Queues · Array, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1882** | 🟡 Medium | Array, Heap (Priority Queue) | [`Solution1882_ProcessTasksUsingServers_Approach1.java`](./Solution1882_ProcessTasksUsingServers_Approach1.java) · [`Solution1882_ProcessTasksUsingServers_Approach2.java`](./Solution1882_ProcessTasksUsingServers_Approach2.java) · [`Solution1882_ProcessTasksUsingServers_Approach3.java`](./Solution1882_ProcessTasksUsingServers_Approach3.java) | [Open Problem](https://leetcode.com/problems/process-tasks-using-servers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `servers` and `tasks` of lengths `n`​​​​​​ and `m`​​​​​​ respectively. `servers[i]` is the **weight** of the `i^​​​​​​th`​​​​ server, and `tasks[j]` is the **time needed** to process the `j^​​​​​​th`​​​​ task **in seconds**.

Tasks are assigned to the servers using a **task queue**. Initially, all servers are free, and the queue is **empty**.

At second `j`, the `j^th` task is **inserted** into the queue (starting with the `0^th` task being inserted at second `0`). As long as there are free servers and the queue is not empty, the task in the front of the queue will be assigned to a free server with the **smallest weight** , and in case of a tie, it is assigned to a free server with the **smallest index**.

If there are no free servers and the queue is not empty, we wait until a server becomes free and immediately assign the next task. If multiple servers become free at the same time, then multiple tasks from the queue will be assigned **in order of insertion** following the weight and index priorities above.

A server that is assigned task `j` at second `t` will be free again at second `t + tasks[j]`.

Build an array `ans`​​​​ of length `m`, where `ans[j]` is the **index** of the server the `j^​​​​​​th` task will be assigned to.

Return _the array_`ans`​​​​.

**Example 1:**
    
    
    **Input:** servers = [3,3,2], tasks = [1,2,3,2,1,2]
    **Output:** [2,2,0,2,1,2]
    **Explanation:** Events in chronological order go as follows:
    - At second 0, task 0 is added and processed using server 2 until second 1.
    - At second 1, server 2 becomes free. Task 1 is added and processed using server 2 until second 3.
    - At second 2, task 2 is added and processed using server 0 until second 5.
    - At second 3, server 2 becomes free. Task 3 is added and processed using server 2 until second 5.
    - At second 4, task 4 is added and processed using server 1 until second 5.
    - At second 5, all servers become free. Task 5 is added and processed using server 2 until second 7.

**Example 2:**
    
    
    **Input:** servers = [5,1,4,3,2], tasks = [2,1,2,4,5,2,1]
    **Output:** [1,4,1,4,1,3,2]
    **Explanation:** Events in chronological order go as follows: 
    - At second 0, task 0 is added and processed using server 1 until second 2.
    - At second 1, task 1 is added and processed using server 4 until second 2.
    - At second 2, servers 1 and 4 become free. Task 2 is added and processed using server 1 until second 4. 
    - At second 3, task 3 is added and processed using server 4 until second 7.
    - At second 4, server 1 becomes free. Task 4 is added and processed using server 1 until second 9. 
    - At second 5, task 5 is added and processed using server 3 until second 7.
    - At second 6, task 6 is added and processed using server 2 until second 7.
    

**Constraints:**

  * `servers.length == n`
  * `tasks.length == m`
  * `1 <= n, m <= 2 * 10^5`
  * `1 <= servers[i], tasks[j] <= 2 * 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1882_ProcessTasksUsingServers_Approach1.java`](./Solution1882_ProcessTasksUsingServers_Approach1.java)

```java
import java.util.*;

public class Solution1882_ProcessTasksUsingServers_Approach1 {

    public int[] assignTasks(int[] servers, int[] tasks) {
        // Busy servers, stored as pairs (t, idx)
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // Idle servers, stored as pairs (w, idx)
        PriorityQueue<int[]> idle = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            }
            return a[1] - b[1];
        });

        for (int i = 0; i < servers.length; i++) {
            idle.offer(new int[] { servers[i], i });
        }

        int ts = 0;
        int[] ans = new int[tasks.length];

        for (int i = 0; i < tasks.length; i++) {
            ts = Math.max(ts, i);
            release(busy, idle, servers, ts);
            if (idle.isEmpty()) {
                ts = busy.peek()[0];
                release(busy, idle, servers, ts);
            }

            int[] server = idle.poll();
            int idx = server[1];
            ans[i] = idx;
            busy.offer(new int[] { ts + tasks[i], idx });
        }

        return ans;
    }

    // Move servers with t<=ts from priority queue busy to priority queue idle one by one
    private void release(
        PriorityQueue<int[]> busy,
        PriorityQueue<int[]> idle,
        int[] servers,
        int ts
    ) {
        while (!busy.isEmpty() && busy.peek()[0] <= ts) {
            int[] server = busy.poll();
            int idx = server[1];
            idle.offer(new int[] { servers[idx], idx });
        }
    }
}
```

### 💡 Approach 2: ✅ Two Heaps of Servers | Beats 100% — [`Solution1882_ProcessTasksUsingServers_Approach2.java`](./Solution1882_ProcessTasksUsingServers_Approach2.java)

#### 📝 Explanation

**Intuition**

Tasks arrive one per second and go to the lightest free server. If none is free, the task waits for the first server to finish. So we replay this task by task.

**Two options for every task**
If a server is free, the task takes the lightest one. If not, it waits for the busy server that finishes first. Each is the smallest item of a changing set, so a min-heap finds it in $$O(\log n)$$ instead of an $$O(n)$$ scan:

**The twist: waiting**
If every server is busy, the task starts the moment the first server finishes, on that server.

Examples: two servers with weights  and tasks :

The answer is .

Tasks are handled in arrival order, so the statement's queue never has to exist: a waiting task simply takes the first server to finish.

**Approach**

The problem-specific part is: what a task does when nobody is free.

**1. Set up the heaps**
All servers start free. Busy entries start with the second the server frees up.

**2. Release the servers done by second **
Slicing off the time leaves the  pair.

**3. Pick the server and the start**
A free server starts the task at . Otherwise the first busy server to finish takes it at its finish second, and its entry already has that  shape.

**4. Book it until **

**Complexity**

- Time: $$O(n + m \log n)$$
- Space: $$O(n)$$ for the heaps, plus $$O(m)$$ for the answer

**Bonus: one int per server | Beats 100%**

**The free order never changes**
Weights are fixed, so sorting the servers once by weight, then index, gives every server a rank. Python's sort is stable, so equal weights keep their index order. The free heap then holds plain ranks, and the sorted list  is already a heap.

**A busy server becomes one int too**
The entry  sorts by time first and rank second, exactly like the tuple. Taking  gives the rank back,  gives both parts, and  means the server is done by second .

- Time: $$O((n + m) \log n)$$: the sort adds $$O(n \log n)$$, the loop is the same
- Space: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/process-tasks-using-servers/solutions/8604093/)_

```java
import java.util.*;

public class Solution1882_ProcessTasksUsingServers_Approach2 {
    record Server(long at, int weight, int index) {  // at: the second it frees up; 0 while free, so free servers sort by weight, then index
        Server freeAt(long second) { return new Server(second, weight, index); }
    }

    public int[] assignTasks(int[] servers, int[] tasks) {
        Comparator<Server> order = Comparator.comparingLong(Server::at).thenComparingInt(Server::weight).thenComparingInt(Server::index);
        PriorityQueue<Server> free = new PriorityQueue<>(order), busy = new PriorityQueue<>(order);
        for (int i = 0; i < servers.length; i++) free.add(new Server(0, servers[i], i));

        int[] ans = new int[tasks.length];
        for (int s = 0; s < tasks.length; s++) {
            while (!busy.isEmpty() && busy.peek().at() <= s)  // done by second s
                free.add(busy.poll().freeAt(0));
            Server server = (free.isEmpty() ? busy : free).poll();  // none free: the first to finish takes it
            busy.add(server.freeAt(Math.max(server.at(), s) + tasks[s]));
            ans[s] = server.index();
        }

        return ans;
    }
}
```

### 💡 Approach 3: 213ms | Beats 24.54% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1882_ProcessTasksUsingServers_Approach3.java`](./Solution1882_ProcessTasksUsingServers_Approach3.java)

#### 📝 Explanation

---

**Approach**

I use two min-heaps:

1. Free heap: Stores `(weight, index)` and gives the server with the lowest weight. If weights are equal, it gives the lowest index.
2. Busy heap: Stores `(freeTime, weight, index)` and keeps the server that becomes free earliest at the top.

Then, for each task:

1. Move all servers whose `freeTime <= j` from the busy heap to the free heap.
2. If a free server is available:
   - Pick the top server from the free heap.
   - Assign the task to it.
   - Push it into the busy heap with `freeTime = j + tasks[j]`.
3. If no server is free:
   - Pick the server at the top of the busy heap.
   - Assign the task to it.
   - Update its free time to `freeTime + tasks[j]`.
4. Store the assigned server's index in the answer.

Finally, return the answer array.

---

_Explanation source: [original post](https://leetcode.com/problems/process-tasks-using-servers/solutions/8604141/)_

```java
import java.util.*;

public class Solution1882_ProcessTasksUsingServers_Approach3 {
    public int[] assignTasks(int[] servers, int[] tasks) {
        PriorityQueue<int[]> free = new PriorityQueue<>((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        for (int i = 0; i < servers.length; i++) {
            free.offer(new int[]{servers[i], i});
        }
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return Long.compare(a[0], b[0]);
            if (a[1] != b[1]) return Long.compare(a[1], b[1]);
            return Long.compare(a[2], b[2]);
        });
        int m = tasks.length;
        int[] ans = new int[m];
        for (int j = 0; j < m; j++) {
            while (!busy.isEmpty() && busy.peek()[0] <= j) {
                long[] cur = busy.poll();
                free.offer(new int[]{(int)cur[1], (int)cur[2]});
            }
            if (!free.isEmpty()) {
                int[] cur = free.poll();
                ans[j] = cur[1];
                busy.offer(new long[]{j + (long)tasks[j], cur[0], cur[1]});
            } else {
                long[] cur = busy.poll();
                ans[j] = (int)cur[2];
                busy.offer(new long[]{cur[0] + tasks[j], cur[1], cur[2]});
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1882_ProcessTasksUsingServers_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1882_process_tasks_using_servers/java/Solution1882_ProcessTasksUsingServers_Approach1Test.java)
- [`Solution1882_ProcessTasksUsingServers_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1882_process_tasks_using_servers/java/Solution1882_ProcessTasksUsingServers_Approach2Test.java)
- [`Solution1882_ProcessTasksUsingServers_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1882_process_tasks_using_servers/java/Solution1882_ProcessTasksUsingServers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
