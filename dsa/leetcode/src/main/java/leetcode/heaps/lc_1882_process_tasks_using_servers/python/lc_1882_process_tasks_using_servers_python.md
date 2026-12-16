[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1882 — Process Tasks Using Servers (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1882_ProcessTasksUsingServers_Approach1_test.py`](../../../../../../test/python/heaps/lc_1882_process_tasks_using_servers/Solution1882_ProcessTasksUsingServers_Approach1_test.py) · [`Solution1882_ProcessTasksUsingServers_Approach2_test.py`](../../../../../../test/python/heaps/lc_1882_process_tasks_using_servers/Solution1882_ProcessTasksUsingServers_Approach2_test.py) · [`Solution1882_ProcessTasksUsingServers_Approach3_test.py`](../../../../../../test/python/heaps/lc_1882_process_tasks_using_servers/Solution1882_ProcessTasksUsingServers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1882_ProcessTasksUsingServers_Approach1.py`](./Solution1882_ProcessTasksUsingServers_Approach1.py)

```python
class Solution1882_ProcessTasksUsingServers_Approach1:
    def assignTasks(self, servers: List[int], tasks: List[int]) -> List[int]:
        # Busy servers, stored as pairs (t, idx)
        busy = list()

        # Idle servers, stored as pairs (w, idx)
        idle = [(w, i) for i, w in enumerate(servers)]
        heapq.heapify(idle)

        ts = 0

        # Move servers with t<=ts from priority queue busy to priority queue idle one by one
        def release():
            while busy and busy[0][0] <= ts:
                _, idx = heapq.heappop(busy)
                heapq.heappush(idle, (servers[idx], idx))

        ans = list()
        for i, task in enumerate(tasks):
            ts = max(ts, i)
            release()
            if not idle:
                ts = busy[0][0]
                release()

            _, idx = heapq.heappop(idle)
            ans.append(idx)
            heapq.heappush(busy, (ts + task, idx))

        return ans
```

### 🐍 Python 2: ✅ Two Heaps of Servers | Beats 100% — [`Solution1882_ProcessTasksUsingServers_Approach2.py`](./Solution1882_ProcessTasksUsingServers_Approach2.py)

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

```python
class Solution1882_ProcessTasksUsingServers_Approach2:
    def assignTasks(self, servers: list[int], tasks: list[int]) -> list[int]:
        free = [(w, i) for i, w in enumerate(servers)]
        heapify(free)

        ans, busy = [], []  # busy: (second it frees up, weight, index)
        for s, t in enumerate(tasks):
            while busy and busy[0][0] <= s:  # done by second s
                heappush(free, heappop(busy)[1:])
            start, w, i = (s, *heappop(free)) if free else heappop(busy)  # none free: the first to finish takes it
            heappush(busy, (start + t, w, i))
            ans.append(i)

        return ans
```

### 🐍 Python 3: God is Great 517 — [`Solution1882_ProcessTasksUsingServers_Approach3.py`](./Solution1882_ProcessTasksUsingServers_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/process-tasks-using-servers/solutions/8604161/)_

```python
class Solution1882_ProcessTasksUsingServers_Approach3:
    def assignTasks(self, servers: List[int], tasks: List[int]) -> List[int]:

        n, ans, busy_servers = len(servers), [], []
        free_servers = list(zip(servers, range(n)))
        heapify(free_servers)

        for time, task in enumerate(tasks):

            while busy_servers:
                sec, wgt, idx = busy_servers[0]
                if sec != time: break

                heappush(free_servers, (wgt, idx))
                heappop(busy_servers)

            if free_servers == []:
                sec, wgt, idx = heappop(busy_servers)
                heappush(busy_servers, (sec + task, wgt, idx))

            else:
                wgt, idx = heappop(free_servers)
                heappush(busy_servers, (time + task, wgt, idx))

            ans.append(idx)

        return ans
```
