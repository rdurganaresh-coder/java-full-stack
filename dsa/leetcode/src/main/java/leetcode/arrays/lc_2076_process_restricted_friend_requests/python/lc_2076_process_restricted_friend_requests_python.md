[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2076 — Process Restricted Friend Requests (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2076_ProcessRestrictedFriendRequests_Approach1_test.py`](../../../../../../test/python/arrays/lc_2076_process_restricted_friend_requests/Solution2076_ProcessRestrictedFriendRequests_Approach1_test.py) · [`Solution2076_ProcessRestrictedFriendRequests_Approach2_test.py`](../../../../../../test/python/arrays/lc_2076_process_restricted_friend_requests/Solution2076_ProcessRestrictedFriendRequests_Approach2_test.py) · [`Solution2076_ProcessRestrictedFriendRequests_Approach3_test.py`](../../../../../../test/python/arrays/lc_2076_process_restricted_friend_requests/Solution2076_ProcessRestrictedFriendRequests_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2076_ProcessRestrictedFriendRequests_Approach1.py`](./Solution2076_ProcessRestrictedFriendRequests_Approach1.py)

```python
# Union-find template
class UnionFind:
    def __init__(self, n: int):
        self.parent = list(range(n))
        self.size = [1] * n
        self.n = n
        # Current number of connected components
        self.setCount = n

    def findset(self, x: int) -> int:
        if self.parent[x] == x:
            return x
        self.parent[x] = self.findset(self.parent[x])
        return self.parent[x]

    def unite(self, x: int, y: int) -> bool:
        x, y = self.findset(x), self.findset(y)
        if x == y:
            return False
        if self.size[x] < self.size[y]:
            x, y = y, x
        self.parent[y] = x
        self.size[x] += self.size[y]
        self.setCount -= 1
        return True

    def connected(self, x: int, y: int) -> bool:
        x, y = self.findset(x), self.findset(y)
        return x == y


class Solution2076_ProcessRestrictedFriendRequests_Approach1:
    def friendRequests(
        self, n: int, restrictions: List[List[int]], requests: List[List[int]]
    ) -> List[bool]:
        uf = UnionFind(n)
        ans = list()

        for req in requests:
            x, y = uf.findset(req[0]), uf.findset(req[1])
            if x != y:
                check = True
                for res in restrictions:
                    u, v = uf.findset(res[0]), uf.findset(res[1])
                    if (x == u and y == v) or (x == v and y == u):
                        check = False
                        break
                if check:
                    ans.append(True)
                    uf.unite(x, y)
                else:
                    ans.append(False)
            else:
                ans.append(True)

        return ans
```

### 🐍 Python 2: ✅ Can We Be Friends? Just & and See | Union-Find + Two Bitmasks — [`Solution2076_ProcessRestrictedFriendRequests_Approach2.py`](./Solution2076_ProcessRestrictedFriendRequests_Approach2.py)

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

```python
class Solution2076_ProcessRestrictedFriendRequests_Approach2:
    def friendRequests(self, n: int, restrictions: list[list[int]], requests: list[list[int]]) -> list[bool]:
        parent = list(range(n))

        def find(i):
            while parent[i] != i:
                parent[i] = i = parent[parent[i]]
            return i

        friends = [1 << i for i in range(n)]  # friends[b]: the group of leader b, bit i is person i
        banned = [0] * n  # banned[b]: everyone that group cannot take in
        for x, y in restrictions:
            banned[x] |= 1 << y
            banned[y] |= 1 << x

        result = []
        for u, v in requests:
            u, v = find(u), find(v)
            ok = not friends[u] & banned[v]  # nobody in one group is banned for the other
            if ok:
                parent[v] = u  # the two groups join
                friends[u] |= friends[v]
                banned[u] |= banned[v]
            result.append(ok)
        return result
```

### 🐍 Python 3: God is Great 539 — [`Solution2076_ProcessRestrictedFriendRequests_Approach3.py`](./Solution2076_ProcessRestrictedFriendRequests_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/process-restricted-friend-requests/solutions/8628125/)_

```python
class UnionFind:

	def __init__(self, n: int):
		self.parent = list(range(n))
		self.rank = [1] * n

	def find(self, p: int, halving: bool=True) -> int:
		if p != self.parent[p]:
			self.parent[p] = self.find(self.parent[p]) 
		return self.parent[p]

	def union(self, p: int, q: int) -> bool:
		prt, qrt = self.find(p), self.find(q)
		if prt == qrt: return False 
		if self.rank[prt] > self.rank[qrt]: prt, qrt = qrt, prt 
		self.parent[prt] = qrt
		self.rank[qrt] += self.rank[prt]
		return True


class Solution2076_ProcessRestrictedFriendRequests_Approach3:
    def friendRequests(self, n: int, restrictions: List[List[int]], requests: List[List[int]]) -> List[bool]:
        ans = []
        uf = UnionFind(n)
        for u, v in requests: 
            uu = uf.find(u)
            vv = uf.find(v)
            for x, y in restrictions: 
                xx = uf.find(x)
                yy = uf.find(y)
                if uu == xx and vv == yy or uu == yy and vv == xx: 
                    ans.append(False)
                    break 
            else: 
                ans.append(True)
                uf.union(u, v)
        return ans
```
