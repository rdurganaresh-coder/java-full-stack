<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2747 — Count Zero Request Servers

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2747** | 🟡 Medium | Array, Hash Table, Sliding Window, Sorting | [`Solution2747_CountZeroRequestServers_Approach1.java`](./Solution2747_CountZeroRequestServers_Approach1.java) · [`Solution2747_CountZeroRequestServers_Approach2.java`](./Solution2747_CountZeroRequestServers_Approach2.java) · [`Solution2747_CountZeroRequestServers_Approach3.java`](./Solution2747_CountZeroRequestServers_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-zero-request-servers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2747_CountZeroRequestServers_Approach1.java`](./Solution2747_CountZeroRequestServers_Approach1.java)

```java
import java.util.*;

public class Solution2747_CountZeroRequestServers_Approach1 {

    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a, b) -> Integer.compare(a[1], b[1]));

        int m = queries.length;
        Integer[] ids = new Integer[m];
        for (int i = 0; i < m; i++) ids[i] = i;
        Arrays.sort(ids, (i, j) -> Integer.compare(queries[i], queries[j]));

        int[] ans = new int[m];
        int[] cnt = new int[n + 1];
        int left = 0,
            right = 0,
            active = 0;

        for (int i : ids) {
            int q = queries[i];
            while (right < logs.length && logs[right][1] <= q) {
                int id = logs[right++][0];
                if (cnt[id]++ == 0) {
                    ++active;
                }
            }
            while (left < right && logs[left][1] < q - x) {
                int id = logs[left++][0];
                if (--cnt[id] == 0) {
                    --active;
                }
            }
            ans[i] = n - active;
        }
        return ans;
    }
}
```

### 💡 Approach 2: ✅ Sort and Slide — [`Solution2747_CountZeroRequestServers_Approach2.java`](./Solution2747_CountZeroRequestServers_Approach2.java)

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

```java
import java.util.*;

public class Solution2747_CountZeroRequestServers_Approach2 {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        int[][] reqs = Arrays.copyOf(logs, logs.length + 1);
        reqs[logs.length] = new int[] {0, Integer.MAX_VALUE};  // sentinel: no window ever reaches it
        Arrays.sort(reqs, 0, logs.length, Comparator.comparingInt(r -> r[1]));  // by time, the sentinel stays last
        Integer[] order = new Integer[queries.length];
        Arrays.setAll(order, i -> i);
        Arrays.sort(order, Comparator.comparingInt(i -> queries[i]));  // query positions in time order

        int[] cnt = new int[n + 1], ans = new int[queries.length];  // cnt: requests per server inside the window [q - x, q]
        int busy = 0, lo = 0, hi = 0;  // busy: servers with at least one request in it
        for (int i : order) {
            int q = queries[i];
            for (; reqs[hi][1] <= q; hi++)  // requests up to q come in
                if (cnt[reqs[hi][0]]++ == 0) busy++;
            for (; reqs[lo][1] < q - x; lo++)  // requests before q - x go out
                if (--cnt[reqs[lo][0]] == 0) busy--;
            ans[i] = n - busy;
        }
        return ans;
    }
}
```

### 💡 Approach 3: ✅ Optimal Solution → O(m log m + k log k) | Sliding Window  — [`Solution2747_CountZeroRequestServers_Approach3.java`](./Solution2747_CountZeroRequestServers_Approach3.java)

#### 📝 Explanation

**Idea**

To count servers that received zero requests, sort logs and queries by time and use a sliding window.

Use a frequency array to track active servers. Add requests within the current time range and remove expired requests.

> Sorting + Sliding Window + Frequency Array = Optimal Solution.

**Solution**

**Approach**

**Step 1: Sort Logs and Queries**

Sort logs by request time and queries by query time while preserving their original indices.

**Step 2: Maintain Frequency Array**

Use `cnt[id]` to track how many requests a server has inside the current window.

- If frequency changes from `0 → 1`, increase `active`.
- If frequency changes from `1 → 0`, decrease `active`.

**Step 3: Sliding Window**

- Add requests while `logs[r][1] <= t`.
- Remove expired requests while `logs[l][1] < t - x`.

**Step 4: Calculate Answer**

Calculate the number of servers that received no requests:

` [ ans[i] = n - active  ]
`
**Complexity**

- Time Complexity: `(O(mlogm + klog k))`
- Space Complexity: `(O(n+m+k))`

Here, (m) is the number of logs,  ( k ) is the number of queries, and  ( n ) is the number of servers.

**Key Insight**

The interval is inclusive: `[t - x, t]`.

Therefore:

- Add requests with time `<= t`.
- Remove requests with time `< t - x`, not `<= t - x`.

Each log is added and removed at most once, making the sliding window efficient.

**⬆️ Upvote if it helps ⬆️**

**💬 Feedback**

- Suggestions or better optimization ideas are always welcome.
- Feel free to ask if anything is unclear.

**👉 [Follow me](https://leetcode.com/u/BijoySingh7/?utm_source=chatgpt.com) for more clean and structured problem-solving approaches.**

_Explanation source: [original post](https://leetcode.com/problems/count-zero-request-servers/solutions/8603181/)_

```java
import java.util.*;

public class Solution2747_CountZeroRequestServers_Approach3 {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        Arrays.sort(logs, (a, b) -> Integer.compare(a[1], b[1]));

        Integer[] q = new Integer[queries.length];
        for (int i = 0; i < q.length; i++) q[i] = i;
        Arrays.sort(q, (a, b) -> Integer.compare(queries[a], queries[b]));

        int[] cnt = new int[n + 1], ans = new int[q.length];
        int l = 0, r = 0, active = 0;

        for (int i : q) {
            int t = queries[i];

            while (r < logs.length && logs[r][1] <= t)
                if (++cnt[logs[r++][0]] == 1) active++;

            while (l < r && logs[l][1] < t - x)
                if (--cnt[logs[l++][0]] == 0) active--;

            ans[i] = n - active;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2747_CountZeroRequestServers_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2747_count_zero_request_servers/java/Solution2747_CountZeroRequestServers_Approach1Test.java)
- [`Solution2747_CountZeroRequestServers_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2747_count_zero_request_servers/java/Solution2747_CountZeroRequestServers_Approach2Test.java)
- [`Solution2747_CountZeroRequestServers_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2747_count_zero_request_servers/java/Solution2747_CountZeroRequestServers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
