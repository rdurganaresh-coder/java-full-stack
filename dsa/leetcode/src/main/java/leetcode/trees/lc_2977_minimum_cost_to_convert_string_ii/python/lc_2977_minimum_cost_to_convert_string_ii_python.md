[← Back to Trees & Tries](../../README.md)

# 🧩 #2977 — Minimum Cost to Convert String II (Python)

## 📖 Problem Statement

You are given two **0-indexed** strings `source` and `target`, both of length `n` and consisting of **lowercase** English characters. You are also given two **0-indexed** string arrays `original` and `changed`, and an integer array `cost`, where `cost[i]` represents the cost of converting the string `original[i]` to the string `changed[i]`.

You start with the string `source`. In one operation, you can pick a **substring** `x` from the string, and change it to `y` at a cost of `z` **if** there exists **any** index `j` such that `cost[j] == z`, `original[j] == x`, and `changed[j] == y`. You are allowed to do **any** number of operations, but any pair of operations must satisfy **either** of these two conditions:

  * The substrings picked in the operations are `source[a..b]` and `source[c..d]` with either `b < c` **or** `d < a`. In other words, the indices picked in both operations are **disjoint**.
  * The substrings picked in the operations are `source[a..b]` and `source[c..d]` with `a == c` **and** `b == d`. In other words, the indices picked in both operations are **identical**.



Return _the**minimum** cost to convert the string _`source` _to the string_`target` _using**any** number of operations_. _If it is impossible to convert_ `source` _to_ `target`,_return_ `-1`.

**Note** that there may exist indices `i`, `j` such that `original[j] == original[i]` and `changed[j] == changed[i]`.

**Example 1:**
    
    
    **Input:** source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]
    **Output:** 28
    **Explanation:** To convert "abcd" to "acbe", do the following operations:
    - Change substring source[1..1] from "b" to "c" at a cost of 5.
    - Change substring source[2..2] from "c" to "e" at a cost of 1.
    - Change substring source[2..2] from "e" to "b" at a cost of 2.
    - Change substring source[3..3] from "d" to "e" at a cost of 20.
    The total cost incurred is 5 + 1 + 2 + 20 = 28. 
    It can be shown that this is the minimum possible cost.
    

**Example 2:**
    
    
    **Input:** source = "abcdefgh", target = "acdeeghh", original = ["bcd","fgh","thh"], changed = ["cde","thh","ghh"], cost = [1,3,5]
    **Output:** 9
    **Explanation:** To convert "abcdefgh" to "acdeeghh", do the following operations:
    - Change substring source[1..3] from "bcd" to "cde" at a cost of 1.
    - Change substring source[5..7] from "fgh" to "thh" at a cost of 3. We can do this operation because indices [5,7] are disjoint with indices picked in the first operation.
    - Change substring source[5..7] from "thh" to "ghh" at a cost of 5. We can do this operation because indices [5,7] are disjoint with indices picked in the first operation, and identical with indices picked in the second operation.
    The total cost incurred is 1 + 3 + 5 = 9.
    It can be shown that this is the minimum possible cost.
    

**Example 3:**
    
    
    **Input:** source = "abcdefgh", target = "addddddd", original = ["bcd","defgh"], changed = ["ddd","ddddd"], cost = [100,1578]
    **Output:** -1
    **Explanation:** It is impossible to convert "abcdefgh" to "addddddd".
    If you select substring source[1..3] as the first operation to change "abcdefgh" to "adddefgh", you cannot select substring source[3..7] as the second operation because it has a common index, 3, with the first operation.
    If you select substring source[3..7] as the first operation to change "abcdefgh" to "abcddddd", you cannot select substring source[1..3] as the second operation because it has a common index, 3, with the first operation.
    

**Constraints:**

  * `1 <= source.length == target.length <= 1000`
  * `source`, `target` consist only of lowercase English characters.
  * `1 <= cost.length == original.length == changed.length <= 100`
  * `1 <= original[i].length == changed[i].length <= source.length`
  * `original[i]`, `changed[i]` consist only of lowercase English characters.
  * `original[i] != changed[i]`
  * `1 <= cost[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2977_MinimumCostToConvertStringIi_Approach1_test.py`](../../../../../../test/python/trees/lc_2977_minimum_cost_to_convert_string_ii/Solution2977_MinimumCostToConvertStringIi_Approach1_test.py) · [`Solution2977_MinimumCostToConvertStringIi_Approach2_test.py`](../../../../../../test/python/trees/lc_2977_minimum_cost_to_convert_string_ii/Solution2977_MinimumCostToConvertStringIi_Approach2_test.py) · [`Solution2977_MinimumCostToConvertStringIi_Approach3_test.py`](../../../../../../test/python/trees/lc_2977_minimum_cost_to_convert_string_ii/Solution2977_MinimumCostToConvertStringIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2977_MinimumCostToConvertStringIi_Approach1.py`](./Solution2977_MinimumCostToConvertStringIi_Approach1.py)

```python
INF = 10**18
INF_INT = 10**9


class Solution2977_MinimumCostToConvertStringIi_Approach1:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: List[str],
        changed: List[str],
        cost: List[int],
    ) -> int:
        n = len(source)
        m = len(original)

        child = [[-1] * 26]
        tid = [-1]

        def new_node() -> int:
            child.append([-1] * 26)
            tid.append(-1)
            return len(child) - 1

        idx = -1

        def add(word: str) -> int:
            nonlocal idx
            node = 0
            for ch in word:
                c = ord(ch) - 97
                nxt = child[node][c]
                if nxt == -1:
                    nxt = new_node()
                    child[node][c] = nxt
                node = nxt
            if tid[node] == -1:
                idx += 1
                tid[node] = idx
            return tid[node]

        edges = []
        for i in range(m):
            x = add(original[i])
            y = add(changed[i])
            edges.append((x, y, cost[i]))

        P = idx + 1
        if P == 0:
            return 0 if source == target else -1

        dist = [[INF_INT] * P for _ in range(P)]
        for i in range(P):
            dist[i][i] = 0
        for x, y, w in edges:
            if w < dist[x][y]:
                dist[x][y] = w

        for k in range(P):
            dk = dist[k]
            for i in range(P):
                di = dist[i]
                dik = di[k]
                if dik == INF_INT:
                    continue
                base = dik
                for j in range(P):
                    nd = base + dk[j]
                    if nd < di[j]:
                        di[j] = nd

        dp = [INF] * (n + 1)
        dp[0] = 0

        s_arr = [ord(c) - 97 for c in source]
        t_arr = [ord(c) - 97 for c in target]

        for j in range(n):
            if dp[j] >= INF:
                continue

            base = dp[j]

            if source[j] == target[j] and base < dp[j + 1]:
                dp[j + 1] = base

            u = 0
            v = 0
            for i in range(j, n):
                u = child[u][s_arr[i]]
                v = child[v][t_arr[i]]
                if u == -1 or v == -1:
                    break
                uid = tid[u]
                vid = tid[v]
                if uid != -1 and vid != -1:
                    w = dist[uid][vid]
                    if w != INF_INT:
                        ni = i + 1
                        cand = base + w
                        if cand < dp[ni]:
                            dp[ni] = cand

        ans = dp[n]
        return -1 if ans >= INF else ans
```

### 🐍 Python 2: 🌟186ms | Beats 95.40% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2977_MinimumCostToConvertStringIi_Approach2.py`](./Solution2977_MinimumCostToConvertStringIi_Approach2.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

**Step 1: Treat each unique substring as a graph node**

* Every string in `original` and `changed` becomes a **node**
* Each operation is a **directed edge**

  * `original[i] → changed[i]` with weight `cost[i]`
* Multiple edges may exist → keep the **minimum cost**

---

**Step 2: Floyd Warshall on substring graph**

* I run Floyd Warshall to compute:

  * minimum cost to convert **any substring A → any substring B**
* This allows chaining operations on the **same interval**
* This is the **core fix** compared to wrong approaches

---

**Step 3: DP on the source string**

Let
`dp[i] = minimum cost to convert source[0..i-1] → target[0..i-1]`

Transition:

1. **Single character match**

   * If `source[i] == target[i]`
   * I can move forward freely
     `dp[i+1] = min(dp[i+1], dp[i])`

2. **Try all valid substring lengths**

   * Only lengths that appear in `original`
   * For length `L`:

     * `s = source[i .. i+L-1]`
     * `t = target[i .. i+L-1]`
     * If both exist in graph and `dist[s][t]` is finite:

---

**Step 4: Final answer**

* If `dp[n]` is still infinity → return `-1`
* Else return `dp[n]`

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/solutions/7535589/)_

```python
class Solution2977_MinimumCostToConvertStringIi_Approach2:
    def minimumCost(self, source, target, original, changed, cost):
        INF = 10**30
        id = {}
        lens = set()
        sz = 0

        dist = [[INF]*201 for _ in range(201)]

        for s, t, c in zip(original, changed, cost):
            if s not in id:
                id[s] = sz
                lens.add(len(s))
                sz += 1
            if t not in id:
                id[t] = sz
                sz += 1
            dist[id[s]][id[t]] = min(dist[id[s]][id[t]], c)

        for i in range(sz):
            dist[i][i] = 0

        for k in range(sz):
            for i in range(sz):
                if dist[i][k] < INF:
                    for j in range(sz):
                        if dist[k][j] < INF:
                            dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])

        n = len(source)
        dp = [INF] * (n + 1)
        dp[0] = 0

        for i in range(n):
            if dp[i] == INF:
                continue

            if source[i] == target[i]:
                dp[i + 1] = min(dp[i + 1], dp[i])

            for L in lens:
                if i + L > n:
                    continue
                s = source[i:i+L]
                t = target[i:i+L]
                if s in id and t in id:
                    dp[i + L] = min(dp[i + L], dp[i] + dist[id[s]][id[t]])

        return -1 if dp[n] == INF else dp[n]
```

### 🐍 Python 3: DP + Dijkstra. Runtime 100% (+ solutions with Trie and Floyd-Warshall) — [`Solution2977_MinimumCostToConvertStringIi_Approach3.py`](./Solution2977_MinimumCostToConvertStringIi_Approach3.py)

#### 📝 Explanation

1. DP + Dijkstra. Runtime 100% (388 ms)

Alternative version of DP

2. DP + Dijkstra + Trie (Trie-based solutions are slower due to the large overhead involved in implementing them in Python)

3. DP + Floyd-Warshall + Trie

4. Dijkstra + Trie + Dijkstra

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/solutions/7535477/)_

```python
class Solution2977_MinimumCostToConvertStringIi_Approach3:
    def minimumCost(self, source: str, target: str, original: List[str], changed: List[str], cost: List[int]) -> int:
        graph, dict_costs = defaultdict(dict), {}
        for u, v, c in zip(original, changed, cost):
            graph[u][v] = min(c, graph[u].get(v, inf))

        def calc_cost(source, target):
            if source in dict_costs:
                return dict_costs[source].get(target, inf)
            heap, memo = [(0, source)], {source : 0}
            while heap:
                cost_current, word = heappop(heap)
                if cost_current == memo[word]:
                    for neighbor, cost_neighbor in graph[word].items():
                        cost_new = cost_neighbor + cost_current
                        if cost_new < memo.get(neighbor, inf):
                            memo[neighbor] = cost_new
                            heappush(heap, (cost_new, neighbor))
            dict_costs[source] = memo
            return memo.get(target, inf)

        n = len(source)
        set_len = sorted({*map(len, original)})
        dp = [inf] * (n+1)
        dp[0] = 0
        for start in range(n):
            if dp[start] == inf:
                continue
            if source[start] == target[start]:
                dp[start + 1] = min(dp[start + 1], dp[start])
            for l in set_len:
                end = start + l
                if end > n:
                    break
                s = source[start:end]
                if s in graph:
                    dp[end] = min(dp[end], dp[start] + calc_cost(s, target[start:end]))
        return -1 if dp[-1] == inf else dp[-1]
```
