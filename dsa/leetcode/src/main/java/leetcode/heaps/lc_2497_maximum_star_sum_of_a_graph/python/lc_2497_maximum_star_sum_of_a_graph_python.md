[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2497 — Maximum Star Sum of a Graph (Python)

## 📖 Problem Statement

There is an undirected graph consisting of `n` nodes numbered from `0` to `n - 1`. You are given a **0-indexed** integer array `vals` of length `n` where `vals[i]` denotes the value of the `i^th` node.

You are also given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting nodes `a_i` and `b_i.`

A **star graph** is a subgraph of the given graph having a center node containing `0` or more neighbors. In other words, it is a subset of edges of the given graph such that there exists a common node for all edges.

The image below shows star graphs with `3` and `4` neighbors respectively, centered at the blue node.

![](../java/images/lc_2497_maximum_star_sum_of_a_graph_img1.png)

The **star sum** is the sum of the values of all the nodes present in the star graph.

Given an integer `k`, return _the**maximum star sum** of a star graph containing **at most** _`k` _edges._

**Example 1:**

![](../java/images/lc_2497_maximum_star_sum_of_a_graph_img2.png)
    
    
    **Input:** vals = [1,2,3,4,10,-10,-20], edges = [[0,1],[1,2],[1,3],[3,4],[3,5],[3,6]], k = 2
    **Output:** 16
    **Explanation:** The above diagram represents the input graph.
    The star graph with the maximum star sum is denoted by blue. It is centered at 3 and includes its neighbors 1 and 4.
    It can be shown it is not possible to get a star graph with a sum greater than 16.
    

**Example 2:**
    
    
    **Input:** vals = [-5], edges = [], k = 0
    **Output:** -5
    **Explanation:** There is only one possible star graph, which is node 0 itself.
    Hence, we return -5.
    

**Constraints:**

  * `n == vals.length`
  * `1 <= n <= 10^5`
  * `-10^4 <= vals[i] <= 10^4`
  * `0 <= edges.length <= min(n * (n - 1) / 2``, 10^5)`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * `0 <= k <= n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2497_MaximumStarSumOfAGraph_test.py`](../../../../../../test/python/heaps/lc_2497_maximum_star_sum_of_a_graph/Solution2497_MaximumStarSumOfAGraph_test.py)

### 🐍 Python 1: 🚀Every Node Gets a Chance! | Max Star Sum | Greedy + Sorting | Hindi & English | C++ Java Python JS — [`Solution2497_MaximumStarSumOfAGraph.py`](./Solution2497_MaximumStarSumOfAGraph.py)

#### 📝 Explanation

**⭐ Maximum Star Sum of a Graph | Greedy + Sorting | Visual Explanation | C++ Java Python JS**

---

**💡 Intuition**

Okay so first time jab maine ye problem dekhi, ek simple cheez dimaag mein aayi —

> *"Main har node ko ek captain bana deta hoon. Captain apni best team choose karega."*

Ek **star graph** basically hota hai ek center node + uske kuch neighbors. Toh problem yahi hai — **har node ko center banao**, uske best neighbors lo (max k), aur dekho kitna bada sum banta hai.

Lekin ek twist hai ⚠️ — **negative value wala neighbor mat lo!** Woh toh score girayega. Toh greedy move yahi hai:

Bas itna hi! Baaki sab implementation hai.

> 📙 Hindi explanation chahiye? Scroll karo neeche — maine woh bhi likha hai! 😄

---

**🔍 Approach**

**Step 1 — Graph Banao (Adjacency List)**

Simple undirected graph — dono directions mein store karo.

---

**Step 2 — Har Node Ko Center Banao**

---

**Step 3 — Neighbors Ko Sort Karo (Greedy Magic ✨)**

Yahan common mistake hoti hai — log **node index** se sort karte hain, **value** se nahi!

---

**Step 4 — Top-K Neighbors Lo (Sirf Positive!)**

---

**Step 5 — Maximum Track Karo**

Har center ka best sum compare karte rehte hain. `INT_MIN` se initialize karo — `0` se mat karna! (Sab values negative ho sakti hain 😬)

---

**⚠️ Common Mistakes**

| Mistake | Galat ❌ | Sahi ✅ |
|---|---|---|
| Index se sort karna | `sort(temp.begin(), temp.end())` | Custom comparator on `vals` |
| Negative neighbor lena | `sum += vals[temp[j]]` | Check `>= 0` pehle |
| 0 se initialize karna | `int maxi = 0` | `int maxi = INT_MIN` |
| k=0 handle na karna | Extra if-else | `&& num` condition handle karta hai |

---

**🧠 Hindi Explanation — Hinglish Mein Samjho**

**Intuition**

Jab pehli baar maine ye problem dekhi, ek simple cheez dimaag mein aayi —

> *"Main har node ko ek captain bana deta hoon. Captain apni best team choose karega."*

Ek **star graph** basically hota hai — ek **center node** aur uske kuch **neighbors**.
Toh problem yahi hai — **har node ko center banao**, uske best neighbors lo (max k),
aur dekho kitna bada sum banta hai.

Lekin ek twist hai ⚠️ —
**Negative value wala neighbor kabhi mat lo!**
Woh toh score girayega seedha 📉

---

**Step 1 — Graph Banao**

Dono directions mein store karo — undirected graph hai.

---

**Step 2 — Har Node Ko Center Banao**

---

**Step 3 — Neighbors Ko Sort Karo (Index Se Nahi, VALUE Se!)**

Yahan sabse common galti hoti hai 😬

---

**Step 4 — Greedy Se Top-K Lo (Sirf Positive!)**

---

**Step 5 — Maximum Track Karo**

`INT_MIN` se initialize karo — `0` se bilkul mat karna!
Kyunki agar saari values negative hain, toh bhi ek single node answer ho sakta hai. 😬

---

**⚠️ Common Mistakes — Dhyan Se!**

| Mistake | Galat ❌ | Sahi ✅ |
|---|---|---|
| Index se sort karna | `sort(temp.begin(), temp.end())` | Custom comparator on `vals` |
| Negative neighbor lena | `sum += vals[temp[j]]` | Pehle `>= 0` check karo |
| 0 se initialize karna | `int maxi = 0` | `int maxi = INT_MIN` |
| k=0 handle na karna | Extra if-else likhna | `&& num` condition karta hai kaam |

---

**⏱️ Complexity**

- **Time complexity:** $$O(N + E + N \cdot d \log d)$$

  Jahan `d` = average degree of a node. Har node ke neighbors sort kar rahe hain.

- **Space complexity:** $$O(N + E)$$

  Adjacency list ke liye.

---

**💻 Code**

---

**💬 Final Thoughts**

It takes one click for you, but it means a lot and helps this reach more people who might be stuck on the same problem. 🫶❤️

> *"Good explanations should travel far."* ❤️‍🔥

Drop a **comment** if you have a better approach, found a bug, or just want to say hi — always happy to discuss! 😄💬

Happy Coding! 🚀❤️‍🔥

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-star-sum-of-a-graph/solutions/7597105/)_

```python
class Solution2497_MaximumStarSumOfAGraph:
    def maxStarSum(self, vals: List[int], edges: List[List[int]], k: int) -> int:
        n = len(vals)
        adj = [[] for _ in range(n)]

        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        maxi = float('-inf')

        for i in range(n):
            neighbors = sorted(adj[i], key=lambda x: vals[x], reverse=True)

            total = vals[i]
            num = k
            for j in neighbors:
                if num == 0:
                    break
                total += vals[j] if vals[j] >= 0 else 0
                num -= 1

            maxi = max(maxi, total)

        return maxi
```
