<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2039 — The Time When the Network Becomes Idle

### *Arrays, Hashing & Greedy · Array, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2039** | 🟡 Medium | Array, Breadth-First Search, Graph Theory | [`Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1.java`](./Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1.java) · [`Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach2.java`](./Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach2.java) | [Open Problem](https://leetcode.com/problems/the-time-when-the-network-becomes-idle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a network of `n` servers, labeled from `0` to `n - 1`. You are given a 2D integer array `edges`, where `edges[i] = [u_i, v_i]` indicates there is a message channel between servers `u_i` and `v_i`, and they can pass **any** number of messages to **each other** directly in **one** second. You are also given a **0-indexed** integer array `patience` of length `n`.

All servers are **connected** , i.e., a message can be passed from one server to any other server(s) directly or indirectly through the message channels.

The server labeled `0` is the **master** server. The rest are **data** servers. Each data server needs to send its message to the master server for processing and wait for a reply. Messages move between servers **optimally** , so every message takes the **least amount of time** to arrive at the master server. The master server will process all newly arrived messages **instantly** and send a reply to the originating server via the **reversed path** the message had gone through.

At the beginning of second `0`, each data server sends its message to be processed. Starting from second `1`, at the **beginning** of **every** second, each data server will check if it has received a reply to the message it sent (including any newly arrived replies) from the master server:

  * If it has not, it will **resend** the message periodically. The data server `i` will resend the message every `patience[i]` second(s), i.e., the data server `i` will resend the message if `patience[i]` second(s) have **elapsed** since the **last** time the message was sent from this server.
  * Otherwise, **no more resending** will occur from this server.



The network becomes **idle** when there are **no** messages passing between servers or arriving at servers.

Return _the**earliest second** starting from which the network becomes **idle**_.

**Example 1:**

![example 1](./images/lc_2039_the_time_when_the_network_becomes_idle_img1.png)
    
    
    **Input:** edges = [[0,1],[1,2]], patience = [0,2,1]
    **Output:** 8
    **Explanation:**
    At (the beginning of) second 0,
    - Data server 1 sends its message (denoted 1A) to the master server.
    - Data server 2 sends its message (denoted 2A) to the master server.
    
    At second 1,
    - Message 1A arrives at the master server. Master server processes message 1A instantly and sends a reply 1A back.
    - Server 1 has not received any reply. 1 second (1 < patience[1] = 2) elapsed since this server has sent the message, therefore it does not resend the message.
    - Server 2 has not received any reply. 1 second (1 == patience[2] = 1) elapsed since this server has sent the message, therefore it resends the message (denoted 2B).
    
    At second 2,
    - The reply 1A arrives at server 1. No more resending will occur from server 1.
    - Message 2A arrives at the master server. Master server processes message 2A instantly and sends a reply 2A back.
    - Server 2 resends the message (denoted 2C).
    ...
    At second 4,
    - The reply 2A arrives at server 2. No more resending will occur from server 2.
    ...
    At second 7, reply 2D arrives at server 2.
    
    Starting from the beginning of the second 8, there are no messages passing between servers or arriving at servers.
    This is the time when the network becomes idle.
    

**Example 2:**

![example 2](./images/lc_2039_the_time_when_the_network_becomes_idle_img2.png)
    
    
    **Input:** edges = [[0,1],[0,2],[1,2]], patience = [0,10,10]
    **Output:** 3
    **Explanation:** Data servers 1 and 2 receive a reply back at the beginning of second 2.
    From the beginning of the second 3, the network becomes idle.
    

**Constraints:**

  * `n == patience.length`
  * `2 <= n <= 10^5`
  * `patience[0] == 0`
  * `1 <= patience[i] <= 10^5` for `1 <= i < n`
  * `1 <= edges.length <= min(10^5, n * (n - 1) / 2)`
  * `edges[i].length == 2`
  * `0 <= u_i, v_i < n`
  * `u_i != v_i`
  * There are no duplicate edges.
  * Each server can directly or indirectly reach another server.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1.java`](./Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/the-time-when-the-network-becomes-idle/solutions/8584672/)_

```java
import java.util.*;

public class Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1 {
    public int networkBecomesIdle(int[][] edges, int[] patience) {
        int n = patience.length;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++)
          adj.add(new ArrayList<>());

        for(int i=0;i<edges.length;i++)
        {
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        int distance[] = new int[n];
        int vis[] = new int[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        while(!q.isEmpty())
        {
            int node = q.poll();
            vis[node]=1;
            for(int neighbor : adj.get(node))
                {
                    if(vis[neighbor]==0)
                    {
                        vis[neighbor]=1;
                        q.add(neighbor);
                        distance[neighbor]=1+distance[node];
                    }
                }
        }
        int maxTime = 0;
        for(int i=1;i<n;i++)
        {
            int resendTime = time(distance[i],patience[i]);
            int total = resendTime + 2*distance[i];
            maxTime = Math.max(maxTime,total);
        }
        return maxTime+1;
    }
    int time(int d,int p)
    {
        if(p >= 2*d)return 0;

        if(2*d % p == 0)return 2*d-p;

        return 2*d - (2*d)%p;
    }
}
```

### 💡 Approach 2: java 100% rated  solution in simple way — [`Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach2.java`](./Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Depth First Search
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(V+E)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:  O (V+E)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/the-time-when-the-network-becomes-idle/solutions/7847664/)_

```java
import java.util.*;

public class Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach2 {

    record Node(int v, Node next) {
    }

    public int networkBecomesIdle(int[][] edges, int[] patience) {

      var n = patience.length;

      var graph = new Node[n];

      for (var e : edges) {
        graph[e[0]] = new Node(e[1], graph[e[0]]);
        graph[e[1]] = new Node(e[0], graph[e[1]]);
      }

      var visited = new boolean[n];
      visited[0] = true;

      var q = new ArrayDeque<Integer>();
      q.addLast(0);

      var time = -1;
      var ans = 0;

      while (!q.isEmpty()) {

        time++;
        var size = q.size();

        while (size-- > 0) {

          var next = q.poll();

          if (next != 0) {

            var lastMessageTime = ((2 * time - 1) / patience[next]) * patience[next];
            ans = Math.max(ans, 2 * time + lastMessageTime);

          }

          for (var nbr = graph[next]; nbr != null; nbr = nbr.next) {

            if (!visited[nbr.v]) {
              visited[nbr.v] = true;
              q.addLast(nbr.v);
            }
          }
        }

      }

      return ans + 1;
    }
  }
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2039_the_time_when_the_network_becomes_idle/java/Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach1Test.java)
- [`Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2039_the_time_when_the_network_becomes_idle/java/Solution2039_TheTimeWhenTheNetworkBecomesIdle_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
