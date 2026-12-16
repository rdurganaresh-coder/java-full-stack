[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2747 — Count Zero Request Servers (Python)

## 📖 Problem Statement

You are given an integer `n` denoting the total number of servers and a **2D** **0-indexed** integer array `logs`, where `logs[i] = [server_id, time]` denotes that the server with id `server_id` received a request at time `time`.

You are also given an integer `x` and a **0-indexed** integer array `queries`.

Return _a**0-indexed** integer array_ `arr` _of length_ `queries.length` _where_ `arr[i]` _represents the number of servers that**did not receive** any requests during the time interval_ `[queries[i] - x, queries[i]]`.

Note that the time intervals are inclusive.

**Example 1:**
    
    
    **Input:** n = 3, logs = [[1,3],[2,6],[1,5]], x = 5, queries = [10,11]
    **Output:** [1,2]
    **Explanation:** 
    For queries[0]: The servers with ids 1 and 2 get requests in the duration of [5, 10]. Hence, only server 3 gets zero requests.
    For queries[1]: Only the server with id 2 gets a request in duration of [6,11]. Hence, the servers with ids 1 and 3 are the only servers that do not receive any requests during that time period.
    
    

**Example 2:**
    
    
    **Input:** n = 3, logs = [[2,4],[2,1],[1,2],[3,1]], x = 2, queries = [3,4]
    **Output:** [0,1]
    **Explanation:** 
    For queries[0]: All servers get at least one request in the duration of [1, 3].
    For queries[1]: Only server with id 3 gets no request in the duration [2,4].
    
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= logs.length <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `logs[i].length == 2`
  * `1 <= logs[i][0] <= n`
  * `1 <= logs[i][1] <= 10^6`
  * `1 <= x <= 10^5`
  * `x < queries[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2747_CountZeroRequestServers_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2747_count_zero_request_servers/Solution2747_CountZeroRequestServers_Approach1_test.py) · [`Solution2747_CountZeroRequestServers_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2747_count_zero_request_servers/Solution2747_CountZeroRequestServers_Approach2_test.py) · [`Solution2747_CountZeroRequestServers_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_2747_count_zero_request_servers/Solution2747_CountZeroRequestServers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2747_CountZeroRequestServers_Approach1.py`](./Solution2747_CountZeroRequestServers_Approach1.py)

```python
class Solution2747_CountZeroRequestServers_Approach1:
    def countServers(
        self, n: int, logs: List[List[int]], x: int, queries: List[int]
    ) -> List[int]:
        logs.sort(key=lambda log: log[1])
        ids = sorted(range(len(queries)), key=lambda i: queries[i])
        ans = [0] * len(queries)
        cnt = [0] * (n + 1)
        left = right = active = 0

        for i in ids:
            q = queries[i]
            while right < len(logs) and logs[right][1] <= q:
                id = logs[right][0]
                if cnt[id] == 0:
                    active += 1
                cnt[id] += 1
                right += 1
            while left < right and logs[left][1] < q - x:
                id = logs[left][0]
                cnt[id] -= 1
                if cnt[id] == 0:
                    active -= 1
                left += 1
            ans[i] = n - active

        return ans
```

### 🐍 Python 2: ✅ Sort and Slide — [`Solution2747_CountZeroRequestServers_Approach2.py`](./Solution2747_CountZeroRequestServers_Approach2.py)

#### 📝 Explanation

**Intuition**

Query  looks at . A server with at least one request in there is busy, and the answer is how many of the  servers are not.

Example 2, , , , :

**Every window has the same width.**
Answer the queries from smallest to largest, keeping their positions, and each window is just the previous one moved to the right. Most of it stays the same:

**Sort the logs by time, and a window becomes a block.**
The requests inside  sit next to each other, between two pointers  and . As  grows, both only move right:

Each request comes in once and goes out once, so all the queries together take  after sorting.

**Count servers, not requests.**
One server can have several requests in a block, but it's busy only once. So  counts server 's requests inside, and  changes only when a count leaves zero or comes back to it:

**Approach**

**Sort the logs by time and split them.**
Keep the servers and the times in two separate arrays, in time order, and add one more request at time infinity as a sentinel:

**The sentinel ends both loops.**
No window reaches infinity, so the right pointer stops at the sentinel without a bounds check. The left pointer can't pass the right one: every request before  has already come in.

**The window keeps three things.**
The requests from  up to  are the ones inside ,  counts server 's requests among them, and  counts the servers whose  isn't zero:

**Queries go in time order, answers go back in place.**
Sort the queries but keep each one's original position, so its answer lands in the right slot:

**Then the standard sliding window: right end first, then left.**
Requests up to  come in. A server whose count is still 0 becomes busy:

Requests before  go out. A count that drops to 0 means the server is free again:

**The answer is everyone else.**
Exactly  servers had no request in the window:

The sliding window over sorted queries is the standard part. The problem-specific part is counting servers instead of requests:  changes only when a count moves between 0 and 1.

**Complexity**

**Time: **
With  logs and  queries, the two sorts dominate. After them, each request comes in once and goes out once, which is .

**Space: **
The counts take  slots, the two split arrays  entries each with the sentinel, and the sorted queries and the answers  each.

_Explanation source: [original post](https://leetcode.com/problems/count-zero-request-servers/solutions/8603112/)_

```python
class Solution2747_CountZeroRequestServers_Approach2:
    def countServers(self, n: int, logs: List[List[int]], x: int, queries: List[int]) -> List[int]:
        server, time = zip(*sorted(logs, key=itemgetter(1)), [0, inf])  # split the logs
        cnt = [0] * (n + 1)  # requests per server inside the window [q - x, q]
        busy = lo = hi = 0  # servers with at least one request in it
        ans = [0] * len(queries)
        for i, q in sorted(enumerate(queries), key=itemgetter(1)):
            while time[hi] <= q:  # requests up to q come in
                busy += not cnt[server[hi]]
                cnt[server[hi]] += 1
                hi += 1
            while time[lo] < q - x:  # requests before q - x go out
                cnt[server[lo]] -= 1
                busy -= not cnt[server[lo]]
                lo += 1
            ans[i] = n - busy
        return ans
```

### 🐍 Python 3: God is Great 516 — [`Solution2747_CountZeroRequestServers_Approach3.py`](./Solution2747_CountZeroRequestServers_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-zero-request-servers/solutions/8603227/)_

```python
class Solution2747_CountZeroRequestServers_Approach3:
    def countServers(self, n: int, logs: List[List[int]], x: int, queries: List[int]) -> List[int]:
        dico={i:0 for i in range (1,n+1)}
        logs=sorted(logs,key=lambda x:x[1])
        queries=sorted([query,i] for i,query in enumerate(queries))
        p=len(logs)
        right,left=0,-1
        countNull=n
        res=[0]*len(queries)
        for query,i in queries:
            while right <p and logs[right][1]<=query:
                serv=logs[right][0]
                if dico[serv]==0:
                    countNull-=1
                dico[serv]+=1
                right+=1
            while left+1<p and logs[left+1][1]<query-x:
                left+=1
                serv=logs[left][0]
                dico[serv]-=1
                if dico[serv]==0:
                    countNull+=1
            res[i]=countNull
        return res
```
