<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1606 — Find Servers That Handled Most Number of Requests

### *Heaps & Priority Queues · Array, Heap (Priority Queue), Simulation, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1606** | 🔴 Hard | Array, Heap (Priority Queue), Simulation, Ordered Set | [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1.java`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1.java) · [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2.java`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2.java) · [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3.java`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `k` servers numbered from `0` to `k-1` that are being used to handle multiple requests simultaneously. Each server has infinite computational capacity but **cannot handle more than one request at a time**. The requests are assigned to servers according to a specific algorithm:

  * The `i^th` (0-indexed) request arrives.
  * If all servers are busy, the request is dropped (not handled at all).
  * If the `(i % k)^th` server is available, assign the request to that server.
  * Otherwise, assign the request to the next available server (wrapping around the list of servers and starting from 0 if necessary). For example, if the `i^th` server is busy, try to assign the request to the `(i+1)^th` server, then the `(i+2)^th` server, and so on.



You are given a **strictly increasing** array `arrival` of positive integers, where `arrival[i]` represents the arrival time of the `i^th` request, and another array `load`, where `load[i]` represents the load of the `i^th` request (the time it takes to complete). Your goal is to find the **busiest server(s)**. A server is considered **busiest** if it handled the most number of requests successfully among all the servers.

Return _a list containing the IDs (0-indexed) of the**busiest server(s)**_. You may return the IDs in any order.

**Example 1:**

![](./images/lc_1606_find_servers_that_handled_most_number_of_requests_img1.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: ✅ Two Heaps Around a Circle | Next-Turn Keys | Beats 100% — [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1.java`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1.java)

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

```java
import java.util.*;

public class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1 {
    record Job(int at, int server) {}  // at: the time its server frees up

    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        PriorityQueue<Integer> free = new PriorityQueue<>();  // each free server, keyed by its next turn
        for (int x = 0; x < k; x++) free.add(x);  // at request 0, server x's next turn is x
        PriorityQueue<Job> busy = new PriorityQueue<>(Comparator.comparingInt(Job::at));

        int[] handled = new int[k];
        for (int i = 0; i < arrival.length; i++) {
            while (!busy.isEmpty() && busy.peek().at() <= arrival[i]) {  // done by the arrival
                int x = busy.poll().server();
                free.add(i + Math.floorMod(x - i, k));  // its first turn from i on
            }
            if (free.isEmpty()) continue;  // none free: the request is dropped
            int x = free.poll() % k;
            busy.add(new Job(arrival[i] + load[i], x));
            handled[x]++;
        }

        int most = Arrays.stream(handled).max().getAsInt();
        return IntStream.range(0, k).filter(x -> handled[x] == most).boxed().toList();
    }
}
```

### 💡 Approach 2: 151ms | Beats 49.06% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2.java`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2.java)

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

```java
import java.util.*;

public class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2 {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        TreeSet<Integer> free = new TreeSet<>();
        for (int i = 0; i < k; i++) free.add(i);
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        int[] cnt = new int[k];
        int n = arrival.length;
        for (int i = 0; i < n; i++) {
            long t = arrival[i];
            while (!busy.isEmpty() && busy.peek()[0] <= t) {
                free.add((int) busy.poll()[1]);
            }
            if (free.isEmpty()) continue;
            int pref = i % k;
            Integer s = free.ceiling(pref);
            if (s == null) s = free.first();
            free.remove(s);
            cnt[s]++;
            busy.offer(new long[]{t + load[i], s});
        }
        int mx = 0;
        for (int c : cnt) mx = Math.max(mx, c);
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < k; i++)
            if (cnt[i] == mx) ans.add(i);
        return ans;
    }
}
```

### 💡 Approach 3: SIMPLE INTUITION | VISUAL EXAMPLE | {JAVA,C++} — [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3.java`](./Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
All we have to do is simulate the situation, but the solution is about how efficiently we simulate this.

- First, let's formulate the steps involved in this process:
  1. Each request arrives at `arrival[i]`. Its preferred server is `i % k`.
  2. If all servers are busy, drop the request. Otherwise, assign it to the first available server starting from `i % k`, searching in circular order. The assigned server remains busy until `arrival[i] + load[i]`.
  3. Before processing every request, release all servers whose ongoing requests have finished by the current arrival time.

- Now, the main challenge is **efficiently maintaining busy and available servers**.
- We use a **Min Heap / Priority Queue** to keep track of busy servers, ordered by their finishing times. This allows us to efficiently release servers whenever their requests finish.
- We use a **Sorted Set** to maintain the indices of available servers. Using `lower_bound` / `ceiling`, we can directly find the first available server starting from `i % k`. If no such server exists, we wrap around and choose the smallest available server.
- Once a server is assigned, we remove it from the available set and add its finishing time to the busy-server heap.
- we also maintain a frequency array to track the number of requests handled by each server and update the maximum frequency whenever a request is assigned.
- Finally,we traverse the frequency array and collect all servers whose request count equals the maximum frequency. These are the busiest servers.

**Visual Example**

<!-- Describe your approach to solving the problem. -->

**Complexity**

> m : requests
k : servers
- Time complexity:$$O(m\log k+k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/solutions/8606403/)_

```java
import java.util.*;

public class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3 {
    record Server(long ends,int id){}
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        TreeSet<Integer> nextAvailable = new TreeSet<>();
        int[] freq = new int[k];
        int maxReq = 0;
        List<Integer> res = new ArrayList<>();
        Comparator<Server> order = Comparator.comparingLong(Server::ends);
        PriorityQueue<Server> pq = new PriorityQueue<>(order);
        for(int i = 0 ; i < k ; ++i){
            nextAvailable.add(i);
        }
        for(int i = 0 ; i < arrival.length ;  ++i){
            while(!pq.isEmpty() && pq.peek().ends() <= arrival[i]){
                nextAvailable.add(pq.poll().id());
            }
            if(nextAvailable.isEmpty())continue; // request Dropped
            Integer next = nextAvailable.ceiling(i % k);
            if(next == null){
                next = nextAvailable.first();
            }
            pq.add(new Server(arrival[i] + load[i],next));
            nextAvailable.remove(next);
            freq[next]++;
            if(maxReq < freq[next]){
                maxReq = freq[next];    // update the maximum request
            }
        }
        for(int i = 0 ; i < k ; ++i){
            //System.out.println(freq[i]);
            if(maxReq == freq[i])res.add(i);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1606_find_servers_that_handled_most_number_of_requests/java/Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1Test.java)
- [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1606_find_servers_that_handled_most_number_of_requests/java/Solution1606_FindServersThatHandledMostNumberOfRequests_Approach2Test.java)
- [`Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1606_find_servers_that_handled_most_number_of_requests/java/Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
