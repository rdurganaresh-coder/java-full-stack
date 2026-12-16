[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1606 — Find Servers That Handled Most Number of Requests (Python)

## 📖 Problem Statement

You have `k` servers numbered from `0` to `k-1` that are being used to handle multiple requests simultaneously. Each server has infinite computational capacity but **cannot handle more than one request at a time**. The requests are assigned to servers according to a specific algorithm:

  * The `i^th` (0-indexed) request arrives.
  * If all servers are busy, the request is dropped (not handled at all).
  * If the `(i % k)^th` server is available, assign the request to that server.
  * Otherwise, assign the request to the next available server (wrapping around the list of servers and starting from 0 if necessary). For example, if the `i^th` server is busy, try to assign the request to the `(i+1)^th` server, then the `(i+2)^th` server, and so on.



You are given a **strictly increasing** array `arrival` of positive integers, where `arrival[i]` represents the arrival time of the `i^th` request, and another array `load`, where `load[i]` represents the load of the `i^th` request (the time it takes to complete). Your goal is to find the **busiest server(s)**. A server is considered **busiest** if it handled the most number of requests successfully among all the servers.

Return _a list containing the IDs (0-indexed) of the**busiest server(s)**_. You may return the IDs in any order.

**Example 1:**

![](../java/images/lc_1606_find_servers_that_handled_most_number_of_requests_img1.png)
    
    
    **Input:** k = 3, arrival = [1,2,3,4,5], load = [5,2,3,3,3] 
    **Output:** [1] 
    **Explanation:** 
    All of the servers start out available.
    The first 3 requests are handled by the first 3 servers in order.
    Request 3 comes in. Server 0 is busy, so it's assigned to the next available server, which is 1.
    Request 4 comes in. It cannot be handled since all servers are busy, so it is dropped.
    Servers 0 and 2 handled one request each, while server 1 handled two requests. Hence server 1 is the busiest server.
    

**Example 2:**
    
    
    **Input:** k = 3, arrival = [1,2,3,4], load = [1,2,1,2]
    **Output:** [0]
    **Explanation:** 
    The first 3 requests are handled by first 3 servers.
    Request 3 comes in. It is handled by server 0 since the server is available.
    Server 0 handled two requests, while servers 1 and 2 handled one request each. Hence server 0 is the busiest server.
    

**Example 3:**
    
    
    **Input:** k = 3, arrival = [1,2,3], load = [10,12,11]
    **Output:** [0,1,2]
    **Explanation:** Each server handles a single request, so they are all considered the busiest.
    

**Constraints:**

  * `1 <= k <= 10^5`
  * `1 <= arrival.length, load.length <= 10^5`
  * `arrival.length == load.length`
  * `1 <= arrival[i], load[i] <= 10^9`
  * `arrival` is **strictly increasing**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1_test.py`](../../../../../../test/python/heaps/lc_1606_find_servers_that_handled_most_number_of_requests/Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1_test.py) · [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2_test.py`](../../../../../../test/python/heaps/lc_1606_find_servers_that_handled_most_number_of_requests/Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2_test.py) · [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3_test.py`](../../../../../../test/python/heaps/lc_1606_find_servers_that_handled_most_number_of_requests/Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3_test.py)

### 🐍 Python 1: ✅ Two Heaps Around a Circle | Next-Turn Keys | Beats 100% — [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1.py`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1.py)

#### 📝 Explanation

**Intuition**

It's 2 days ago problem [1882. Process Tasks Using Servers](https://leetcode.com/problems/process-tasks-using-servers/solutions/8604093/two-heaps-of-servers-beats-100-by-asnork-y29x/) with two changes: a request takes the first free server clockwise from , and when all are busy it's dropped instead of waiting.

**Two questions for every request**
- Which servers are done by its arrival?
- Which free one comes first clockwise from ?

Scanning all  servers answers both in $$O(k)$$. Better: order each set so the answer is always its smallest item.

**Done by its arrival: order by finish time**
The finished servers come first, and we stop at the first one still working.

**First free clockwise: unroll the circle**
Requests are dealt like cards around a table: turn  belongs to server , and request  starts at turn . In a row, the circle becomes a line, and a request walks right until it meets a free server. For  and request :

So each free server is labeled with its next turn, the start plus the steps to reach it: $$i + (x - i) \bmod k$$. The first free server clockwise has the smallest label. A server gets its label when it frees up and keeps it: at that turn, the request starts right at it.

**Smallest item of a changing set: min-heap**
Servers move between the two heaps with every request, and each heap gives its smallest item in $$O(\log k)$$:

Example: , arrivals , loads :

Server 1 handles two requests, so the answer is .

**Approach**

Only the steps 2 and 3 are new compared to 1882.

**1. Set up the heaps**
At request , server  has next turn , so  is already free heap.

**2. Release the servers done by time **
Each one goes back to  labeled with its next turn from  on.

**3. Take the smallest label, or drop the request**
Taking  turns the label back into a server.

**4. Return the busiest servers**
Python's  returns every most common value.

**Complexity**

- Time: $$O(k + n \log k)$$: each request goes in and out each heap at most once
- Space: $$O(k + n)$$:  for each heap,  for

**Bonus: free first lap, one int per job | Beats 100%**

**The first lap is free**
Request  always finds server  untouched, so the first  jobs go straight into  with one . If , the answer is .

**One int per busy job**
The entry  sorts by time first, like the tuple. It is done by time  when it's below , and  gives its turn directly, because  is the server.

**The last release goes straight to the pick**
Pushing the last finished server and popping the smallest turn is one : a single sift.

**All busy: jump**
Nothing changes until the earliest finish, so  skips every request before it.

Same complexity: it just skips the work that's known in advance.

_Explanation source: [original post](https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/solutions/8606192/)_

```python
class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1:
    def busiestServers(self, k: int, arrival: list[int], load: list[int]) -> list[int]:
        free = list(range(k))  # already a heap: each free server is keyed by its next turn

        handled, busy = [], []  # busy: (time it frees up, server)
        for i, (t, d) in enumerate(zip(arrival, load)):
            while busy and busy[0][0] <= t:  # done by time t
                heappush(free, i + (heappop(busy)[1] - i) % k)  # its first turn from i on
            if free:  # otherwise the request is dropped
                x = heappop(free) % k
                heappush(busy, (t + d, x))
                handled.append(x)

        return multimode(handled)
```

### 🐍 Python 2: 151ms | Beats 49.06% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2.py`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2.py)

#### 📝 Explanation

---

**Approach**

1. Add all server IDs to a sorted set of available servers.
2. Use a min-heap to track busy servers by their finish time.
3. For each request:
   - Free all servers whose finish time is less than or equal to the current arrival time.
   - If no server is available, skip the request.
   - Find the first available server with an ID greater than or equal to `i % k`.
   - If none exists, choose the smallest available server (wrap around).
   - Remove the chosen server, increase its request count, and add it to the busy heap with its finish time.
4. After processing all requests, find the highest request count and return all servers with that count.

---

_Explanation source: [original post](https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/solutions/8606271/)_

```python
from sortedcontainers import SortedList
import heapq

class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2:
    def busiestServers(self, k: int, arrival: list[int], load: list[int]) -> list[int]:
        free = SortedList(range(k))
        busy = []
        cnt = [0] * k
        n = len(arrival)
        for i in range(n):
            t = arrival[i]
            while busy and busy[0][0] <= t:
                free.add(heapq.heappop(busy)[1])
            if not free:
                continue
            pref = i % k
            idx = free.bisect_left(pref)
            if idx == len(free):
                idx = 0
            s = free[idx]
            free.pop(idx)
            cnt[s] += 1
            heapq.heappush(busy, (t + load[i], s))
        mx = max(cnt)
        return [i for i in range(k) if cnt[i] == mx]
```

### 🐍 Python 3: God is Great 519 — [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3.py`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/solutions/8606282/)_

```python
class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3:
    def busiestServers(self, k: int, arrival: List[int], load: List[int]) -> List[int]:
        busy = [] # min-heap
        free = list(range(k)) # min-heap 
        freq = [0]*k

        for i, (ta, tl) in enumerate(zip(arrival, load)): 
            while busy and busy[0][0] <= ta: 
                _, ii = heappop(busy)
                heappush(free, i + (ii - i) % k) # circularly relocate it
            if free: 
                ii = heappop(free) % k 
                freq[ii] += 1
                heappush(busy, (ta+tl, ii))

        mx = max(freq)
        return [i for i, x in enumerate(freq) if x == mx]
```
