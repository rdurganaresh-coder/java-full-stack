<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2076 — Process Restricted Friend Requests

### *Arrays, Hashing & Greedy · Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2076** | 🔴 Hard | Union-Find, Graph Theory | [`Solution2076_ProcessRestrictedFriendRequests_Approach1.java`](./Solution2076_ProcessRestrictedFriendRequests_Approach1.java) · [`Solution2076_ProcessRestrictedFriendRequests_Approach2.java`](./Solution2076_ProcessRestrictedFriendRequests_Approach2.java) · [`Solution2076_ProcessRestrictedFriendRequests_Approach3.java`](./Solution2076_ProcessRestrictedFriendRequests_Approach3.java) | [Open Problem](https://leetcode.com/problems/process-restricted-friend-requests/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` indicating the number of people in a network. Each person is labeled from `0` to `n - 1`.

You are also given a **0-indexed** 2D integer array `restrictions`, where `restrictions[i] = [x_i, y_i]` means that person `x_i` and person `y_i` **cannot** become **friends** ,**** either **directly** or **indirectly** through other people.

Initially, no one is friends with each other. You are given a list of friend requests as a **0-indexed** 2D integer array `requests`, where `requests[j] = [u_j, v_j]` is a friend request between person `u_j` and person `v_j`.

A friend request is **successful** if `u_j` and `v_j` can be **friends**. Each friend request is processed in the given order (i.e., `requests[j]` occurs before `requests[j + 1]`), and upon a successful request, `u_j` and `v_j` **become direct friends** for all future friend requests.

Return _a**boolean array** _`result`,_where each_`result[j]`_is_`true` _if the_`j^th` _friend request is**successful** or _`false` _if it is not_.

**Note:** If `u_j` and `v_j` are already direct friends, the request is still **successful**.

**Example 1:**
    
    
    **Input:** n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
    **Output:** [true,false]
    **Explanation:** Request 0: Person 0 and person 2 can be friends, so they become direct friends. 
    Request 1: Person 2 and person 1 cannot be friends since person 0 and person 1 would be indirect friends (1--2--0).
    

**Example 2:**
    
    
    **Input:** n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
    **Output:** [true,false]
    **Explanation:** Request 0: Person 1 and person 2 can be friends, so they become direct friends.
    Request 1: Person 0 and person 2 cannot be friends since person 0 and person 1 would be indirect friends (0--2--1).
    

**Example 3:**
    
    
    **Input:** n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
    **Output:** [true,false,true,false]
    **Explanation:** Request 0: Person 0 and person 4 can be friends, so they become direct friends.
    Request 1: Person 1 and person 2 cannot be friends since they are directly restricted.
    Request 2: Person 3 and person 1 can be friends, so they become direct friends.
    Request 3: Person 3 and person 4 cannot be friends since person 0 and person 1 would be indirect friends (0--4--3--1).
    

**Constraints:**

  * `2 <= n <= 1000`
  * `0 <= restrictions.length <= 1000`
  * `restrictions[i].length == 2`
  * `0 <= x_i, y_i <= n - 1`
  * `x_i != y_i`
  * `1 <= requests.length <= 1000`
  * `requests[j].length == 2`
  * `0 <= u_j, v_j <= n - 1`
  * `u_j != v_j`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2076_ProcessRestrictedFriendRequests_Approach1.java`](./Solution2076_ProcessRestrictedFriendRequests_Approach1.java)

```java
import java.util.*;

public class Solution2076_ProcessRestrictedFriendRequests_Approach1 {

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int[] req = requests[i];
            int x = uf.findset(req[0]),
                y = uf.findset(req[1]);
            if (x != y) {
                boolean check = true;
                for (int[] res : restrictions) {
                    int u = uf.findset(res[0]),
                        v = uf.findset(res[1]);
                    if ((x == u && y == v) || (x == v && y == u)) {
                        check = false;
                        break;
                    }
                }
                if (check) {
                    ans[i] = true;
                    uf.unite(x, y);
                } else {
                    ans[i] = false;
                }
            } else {
                ans[i] = true;
            }
        }
        return ans;
    }

    // Union-find template
    class UnionFind {

        int[] parent;
        int[] size;
        int n;
        int setCount;

        public UnionFind(int _n) {
            n = _n;
            setCount = _n;
            parent = new int[n];
            size = new int[n];
            Arrays.fill(size, 1);
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int findset(int x) {
            if (parent[x] != x) {
                parent[x] = findset(parent[x]);
            }
            return parent[x];
        }

        public boolean unite(int x, int y) {
            x = findset(x);
            y = findset(y);
            if (x == y) {
                return false;
            }
            if (size[x] < size[y]) {
                int temp = x;
                x = y;
                y = temp;
            }
            parent[y] = x;
            size[x] += size[y];
            setCount--;
            return true;
        }

        public boolean connected(int x, int y) {
            x = findset(x);
            y = findset(y);
            return x == y;
        }
    }
}
```

### 💡 Approach 2: ✅ Can We Be Friends? Just & and See | Union-Find + Two Bitmasks — [`Solution2076_ProcessRestrictedFriendRequests_Approach2.java`](./Solution2076_ProcessRestrictedFriendRequests_Approach2.java)

#### 📝 Explanation

**Friends Form Groups**

Every successful request joins two groups of friends. A request must be refused when some restriction has one person in each of the two groups, because joining would make these two indirect friends.

**Approach 1: Union-Find and a Scan**

**The standard part: union-find.**
Every group has a leader, and  returns the leader of the group of person . Two people are in the same group when their leaders are the same. To join two groups, one leader becomes the parent of the other.

**The check.**
A request joins the groups of the leaders  and . A restriction blocks it when its two people have exactly these two leaders, so every request looks at every restriction.

**Complexity**

Let $$n$$ be the number of people, $$R$$ the number of restrictions and $$Q$$ the number of requests.

**Time** $$O(n + Q \cdot R \cdot \log n)$$
Every request calls  for every restriction, and with path halving a call takes $$O(\log n)$$ amortized.

**Space** $$O(n)$$

**Approach 2: Ask the Groups, Not the Restrictions**

Scanning all restrictions for every request is the slow part. Instead, each group can remember everything the check needs.

**The twist: two bitmasks per group.**
For a leader , the mask  holds the people of the group, and  holds everyone who has a restriction with somebody in the group. Bit  stands for person .

**The check is one .**
The groups cannot join when somebody in one group is banned for the other. Every restriction is written on both sides, so checking one direction is enough.

**The join is two .**
The new group has the friends of both and is banned for everyone either of them was.

If  and  are the same leader, the two people are friends already. A group never contains anyone it is banned for, so the check passes and the join changes nothing.

**Complexity**

Let $$w$$ be the number of bits in a machine word.

**Time** $$O((n + R + Q) \cdot \frac{n}{w} + Q \log n)$$
A mask has up to $$n$$ bits, so creating one or one  or  takes $$O(\frac{n}{w})$$. No request looks at the restrictions any more.

**Space** $$O(\frac{n^2}{w})$$
There are $$2n$$ masks of $$n$$ bits.

_Explanation source: [original post](https://leetcode.com/problems/process-restricted-friend-requests/solutions/8628026/)_

```java
import java.util.*;

public class Solution2076_ProcessRestrictedFriendRequests_Approach2 {
    private int[] parent;

    private int find(int i) {
        while (parent[i] != i) i = parent[i] = parent[parent[i]];
        return i;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = IntStream.range(0, n).toArray();

        BitSet[] friends = new BitSet[n], banned = new BitSet[n];
        for (int i = 0; i < n; i++) {
            friends[i] = new BitSet(n);  // friends[b]: the group of leader b, bit i is person i
            friends[i].set(i);
            banned[i] = new BitSet(n);  // banned[b]: everyone that group cannot take in
        }
        for (int[] restriction : restrictions) {
            int x = restriction[0], y = restriction[1];
            banned[x].set(y);
            banned[y].set(x);
        }

        boolean[] result = new boolean[requests.length];
        for (int j = 0; j < requests.length; j++) {
            int u = find(requests[j][0]), v = find(requests[j][1]);
            boolean ok = !friends[u].intersects(banned[v]);  // nobody in one group is banned for the other
            if (ok) {
                parent[v] = u;  // the two groups join
                friends[u].or(friends[v]);
                banned[u].or(banned[v]);
            }
            result[j] = ok;
        }
        return result;
    }
}
```

### 💡 Approach 3: 90ms | Beats 88.99% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2076_ProcessRestrictedFriendRequests_Approach3.java`](./Solution2076_ProcessRestrictedFriendRequests_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Use **Union-Find** to keep track of each person's friend group.
2. Process each friend request `(u, v)` one by one.
3. Find the roots of `u` and `v`.
   - If both have the same root, accept the request.
4. Otherwise, check every restriction.
   - If a restricted pair would end up in the same group after merging, reject the request.
5. If no restriction is violated, merge the two groups and accept the request.
6. Store each result and return the answer array.

---

_Explanation source: [original post](https://leetcode.com/problems/process-restricted-friend-requests/solutions/8628104/)_

```java
import java.util.*;

public class Solution2076_ProcessRestrictedFriendRequests_Approach3 {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0], v = requests[i][1];
            int pu = find(parent, u), pv = find(parent, v);
            if (pu == pv) {
                ans[i] = true;
                continue;
            }
            boolean ok = true;
            for (int[] r : restrictions) {
                int x = find(parent, r[0]), y = find(parent, r[1]);
                if ((x == pu && y == pv) || (x == pv && y == pu)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                unite(parent, rank, u, v);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }
    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
    private void unite(int[] parent, int[] rank, int a, int b) {
        a = find(parent, a); b = find(parent, b);
        if (a == b) return;
        if (rank[a] < rank[b]) {
            int t = a; a = b; b = t;
        }
        parent[b] = a;
        if (rank[a] == rank[b]) rank[a]++;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2076_ProcessRestrictedFriendRequests_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2076_process_restricted_friend_requests/java/Solution2076_ProcessRestrictedFriendRequests_Approach1Test.java)
- [`Solution2076_ProcessRestrictedFriendRequests_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2076_process_restricted_friend_requests/java/Solution2076_ProcessRestrictedFriendRequests_Approach2Test.java)
- [`Solution2076_ProcessRestrictedFriendRequests_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2076_process_restricted_friend_requests/java/Solution2076_ProcessRestrictedFriendRequests_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
