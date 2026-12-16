<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2497 — Maximum Star Sum of a Graph

### *Heaps & Priority Queues · Array, Greedy, Graph Theory, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2497** | 🟡 Medium | Array, Greedy, Graph Theory, Sorting, Heap (Priority Queue) | [`Solution2497_MaximumStarSumOfAGraph_Approach1.java`](./Solution2497_MaximumStarSumOfAGraph_Approach1.java) · [`Solution2497_MaximumStarSumOfAGraph_Approach2.java`](./Solution2497_MaximumStarSumOfAGraph_Approach2.java) · [`Solution2497_MaximumStarSumOfAGraph_Approach3.java`](./Solution2497_MaximumStarSumOfAGraph_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-star-sum-of-a-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected graph consisting of `n` nodes numbered from `0` to `n - 1`. You are given a **0-indexed** integer array `vals` of length `n` where `vals[i]` denotes the value of the `i^th` node.

You are also given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting nodes `a_i` and `b_i.`

A **star graph** is a subgraph of the given graph having a center node containing `0` or more neighbors. In other words, it is a subset of edges of the given graph such that there exists a common node for all edges.

The image below shows star graphs with `3` and `4` neighbors respectively, centered at the blue node.

![](./images/lc_2497_maximum_star_sum_of_a_graph_img1.png)

The **star sum** is the sum of the values of all the nodes present in the star graph.

Given an integer `k`, return _the**maximum star sum** of a star graph containing **at most** _`k` _edges._

**Example 1:**

![](./images/lc_2497_maximum_star_sum_of_a_graph_img2.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Easy & Beginner's Friendly Approach✅| Heap + Adjacency List🚀| JAVA/C++/Python/JS | — [`Solution2497_MaximumStarSumOfAGraph_Approach1.java`](./Solution2497_MaximumStarSumOfAGraph_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

A star graph is formed by choosing one node as the center and connecting it with some of its neighboring nodes.

Our goal is to find the maximum possible sum by selecting at most `k` neighbors for each center node.

The key observation is that selecting negative or zero-valued neighbors will never increase the sum. Therefore, we only need to consider positive neighboring values.

To efficiently select the largest `k` positive values, we can use a **Min Heap (PriorityQueue)**.

A Min Heap keeps the smallest selected value at the top, allowing us to remove it whenever the heap size exceeds `k`. This ensures that we always maintain the largest `k` positive neighboring values.

**🚀 Approach**

1. First, initialize `maxSum` with `Integer.MIN_VALUE` to handle cases where all node values are negative.

2. Build an adjacency list to represent the graph:
   - For every edge `(u, v)`, add `v` to `graph[u]`.
   - Similarly, add `u` to `graph[v]` because the graph is undirected.

3. Iterate through every node and consider it as the center of the star.

4. For each center node:
   - Create a Min Heap (`PriorityQueue`) to store the largest `k` positive neighboring values.
   - Initialize `sum` with the value of the current center node, i.e., `vals[i]`.

5. Traverse all the neighbors of the current center node:
   - Get the value of the neighboring node.
   - If the value is less than or equal to zero, skip it because it cannot increase the sum.
   - If `k == 0`, skip all neighbors because we cannot select any.
   - Otherwise, add the positive neighbor value to the Min Heap and update `sum`.

6. If the heap size becomes greater than `k`:
   - Remove the smallest element using `pq.remove()`.
   - Subtract that removed value from `sum`.
   - This ensures that the heap never contains more than `k` elements and always maintains the largest `k` positive values.

7. After processing all neighbors of the current center node, update `maxSum` with the maximum value between `maxSum` and the current `sum`.

8. Finally, return `maxSum`, which represents the maximum possible star sum.

**⏱️ Complexity**

Let:
- `n` = Number of vertices.
- `m` = Number of edges.
- `k` = Maximum number of neighbors we can select.

- **Time complexity:** $$O(n + m \log(k+1))$$
  - Building the adjacency list takes `O(n + m)` time.
  - Since the graph is undirected, every edge is processed twice while traversing the adjacency list.
  - Each insertion into the Min Heap takes `O(log(k+1))` time.
  - If the heap size exceeds `k`, removing the smallest element also takes `O(log(k+1))` time.
  - Since the heap maintains at most `k` elements, the total heap processing takes `O(m log(k+1))` time.
  - Therefore, the overall time complexity is `O(n + m log(k+1))`.

- **Space complexity:** $$O(n + m + k)$$
  - The adjacency list requires `O(n + m)` space to store all vertices and edges.
  - The Min Heap requires at most `O(k)` additional space.
  - Therefore, the overall space complexity is `O(n + m + k)`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-star-sum-of-a-graph/solutions/8610763/)_

```java
import java.util.*;

public class Solution2497_MaximumStarSumOfAGraph_Approach1 {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        int n = vals.length;
        int maxSum = Integer.MIN_VALUE;

        List<Integer>[] graph = new ArrayList[n];

        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }

        for(int[] e : edges){
            int u = e[0];
            int v = e[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        for(int i = 0; i < n; i++){
            PriorityQueue<Integer> pq = new PriorityQueue<>();
            int sum = vals[i];

            for(int nb : graph[i]){
                int v = vals[nb];
                if(v <= 0 || k == 0){
                    continue;
                }

                pq.add(v);
                sum += v;

                if(pq.size() > k){
                    sum -= pq.remove();
                }
            }

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }
}
```

### 💡 Approach 2: || Easy To Understand || Beats 75% || HashMap<Integer,PriorityQueue<Integer>> || — [`Solution2497_MaximumStarSumOfAGraph_Approach2.java`](./Solution2497_MaximumStarSumOfAGraph_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-star-sum-of-a-graph/solutions/8307167/)_

```java
import java.util.*;

public class Solution2497_MaximumStarSumOfAGraph_Approach2 {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        int[]sum = new int[vals.length];
        System.arraycopy(vals,0,sum,0,vals.length);
        HashMap<Integer,PriorityQueue<Integer>> hm = new HashMap<>();
        int max = Integer.MIN_VALUE;
        for(int[]edge : edges){
            PriorityQueue<Integer> pq = hm.getOrDefault(edge[0],new PriorityQueue<Integer>());
            if(vals[edge[1]] > 0){
                pq.offer(vals[edge[1]]);
                sum[edge[0]] += vals[edge[1]];
                if(pq.size() > k){
                    sum[edge[0]] -= pq.poll();
                }
            }
            hm.put(edge[0],pq);
            pq = hm.getOrDefault(edge[1],new PriorityQueue<Integer>());
            if(vals[edge[0]] > 0){
                pq.offer(vals[edge[0]]);
                sum[edge[1]] += vals[edge[0]];
                if(pq.size() > k){
                    sum[edge[1]] -= pq.poll();
                }
            }
            hm.put(edge[1],pq);
        }
        for(int ele : sum){
            max = Math.max(max,ele);
        }
        return max;
    }
}
```

### 💡 Approach 3: 🚀Every Node Gets a Chance! | Max Star Sum | Greedy + Sorting | Hindi & English | C++ Java Python JS — [`Solution2497_MaximumStarSumOfAGraph_Approach3.java`](./Solution2497_MaximumStarSumOfAGraph_Approach3.java)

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

```java
import java.util.*;

public class Solution2497_MaximumStarSumOfAGraph_Approach3 {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        int n = vals.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int[] it : edges) {
            adj.get(it[0]).add(it[1]);
            adj.get(it[1]).add(it[0]);
        }

        int maxi = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            List<Integer> temp = new ArrayList<>(adj.get(i));
            temp.sort((a, b) -> vals[b] - vals[a]);

            int sum = vals[i];
            int num = k;
            for (int j = 0; j < temp.size() && num > 0; j++) {
                sum += vals[temp.get(j)] >= 0 ? vals[temp.get(j)] : 0;
                num--;
            }
            maxi = Math.max(maxi, sum);
        }
        return maxi;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2497_MaximumStarSumOfAGraph_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2497_maximum_star_sum_of_a_graph/java/Solution2497_MaximumStarSumOfAGraph_Approach1Test.java)
- [`Solution2497_MaximumStarSumOfAGraph_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2497_maximum_star_sum_of_a_graph/java/Solution2497_MaximumStarSumOfAGraph_Approach2Test.java)
- [`Solution2497_MaximumStarSumOfAGraph_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2497_maximum_star_sum_of_a_graph/java/Solution2497_MaximumStarSumOfAGraph_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
