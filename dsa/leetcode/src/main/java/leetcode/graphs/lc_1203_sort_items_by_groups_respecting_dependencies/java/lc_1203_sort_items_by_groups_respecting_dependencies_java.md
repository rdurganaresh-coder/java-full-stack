<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1203 — Sort Items by Groups Respecting Dependencies

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1203** | 🔴 Hard | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph | [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach1.java`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach1.java) · [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach2.java`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach2.java) · [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach3.java`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach3.java) | [Open Problem](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` items each belonging to zero or one of `m` groups where `group[i]` is the group that the `i`-th item belongs to and it's equal to `-1` if the `i`-th item belongs to no group. The items and the groups are zero indexed. A group can have no item belonging to it.

Return a sorted list of the items such that:

  * The items that belong to the same group are next to each other in the sorted list.
  * There are some relations between these items where `beforeItems[i]` is a list containing all the items that should come before the `i`-th item in the sorted array (to the left of the `i`-th item).



Return any solution if there is more than one solution and return an **empty list** if there is no solution.

**Example 1:**

**![](./images/lc_1203_sort_items_by_groups_respecting_dependencies_img1.png)**
    
    
    **Input:** n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
    **Output:** [6,3,4,1,5,2,0,7]
    

**Example 2:**
    
    
    **Input:** n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
    **Output:** []
    **Explanation:** This is the same as example 1 except that 4 needs to be before 6 in the sorted list.
    

**Constraints:**

  * `1 <= m <= n <= 3 * 10^4`
  * `group.length == beforeItems.length == n`
  * `-1 <= group[i] <= m - 1`
  * `0 <= beforeItems[i].length <= n - 1`
  * `0 <= beforeItems[i][j] <= n - 1`
  * `i != beforeItems[i][j]`
  * `beforeItems[i] `does not contain duplicates elements.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ A Tale of Two Graphs in Pictures — [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach1.java`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach1.java)

#### 📝 Explanation

**What the Problem Asks**

Put all items in one line so that two rules hold.

**1. Before.**
Every item stands after all the items in its  list. Draw an arrow from each of them to the item: every arrow has to point right.

**2. Together.**
The items of one group stand next to each other, with nobody else in between. An item without a group can stand anywhere.

Return any line that follows both rules, or an empty list if there is none.

The first rule alone is an ordinary sort by dependencies. The second rule is what makes the problem hard: a group moves as one block, so its place depends on everything that any of its items waits for.

**It Is a Two Graphs Problem**

The input is a list of pairs: item  must come before item . Draw every item as a point and every pair as an arrow from  to , and the input becomes a directed graph.

**What we are looking for.**
A line of all items in which every arrow points forward. That is a topological order of the graph, and it exists exactly when the arrows form no cycle.

**How to build the graph.**
For the items  already lists the arrows that enter .

**The groups make a second graph.**
The items of a group stand together, so a whole group comes before or after another one. Turn every group into one node, and every item without a group into a group of its own. Then draw an arrow from one group to another when some item of the first must come before some item of the second.

So there are two graphs to put in order, and one function does both.

**Topological Sort**

It returns an order in which everything comes after all it has to wait for, or an empty list when there is no such order.

**1. Count what everybody waits for.**
The number  says how many things must come before , and  lists everything that waits for .

**2. Take whoever waits for nothing.**
These are in . Taking  releases everything in : each  drops by one, and whoever reaches zero joins .

**3. A cycle never gets ready.**
Its members wait for each other forever, so  ends up shorter than the input. That is the whole check.

**Twist: Sort Both Graphs, Merge with a Stable Sort**

**Build the group graph.**
The first line gives every item without a group a group of its own. Then  collects the groups of everything that must come before an item of , except  itself.

**Sort both graphs.**
The items by their dependencies only, as if there were no groups, and the groups by the second graph.

**Merge.**
Sort the item order by the rank of each item's group. Items of one group have the same rank, so they end up next to each other. The sort is stable, so inside a group they keep the order they had, and that order already respects their dependencies.

**No answer.**
A cycle among the items or among the groups makes every order impossible. Then one of the two sorts returns an empty list, and so do we.

**Complexity**

Let $$E$$ be the total length of the lists in .

**Time** $$O(n \log n + E)$$
Both topological sorts look at every dependency once: $$O(n + m + E)$$. The stable sort takes $$O(n \log n)$$.

**Space** $$O(n + E)$$

_Explanation source: [original post](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/solutions/8632477/)_

```java
import java.util.*;

public class Solution1203_SortItemsByGroupsRespectingDependencies_Approach1 {
    public List<Integer> sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++)
            if (group[i] < 0)
                group[i] = m + i;  // an item without a group is its own group
        List<List<Integer>> beforeGroups = new ArrayList<>();  // the groups that must come before each group
        for (int g = 0; g < m + n; g++)
            beforeGroups.add(new ArrayList<>());
        for (int i = 0; i < n; i++)
            for (int j : beforeItems.get(i))
                if (group[j] != group[i])
                    beforeGroups.get(group[i]).add(group[j]);

        List<Integer> items = toposort(beforeItems), groups = toposort(beforeGroups);
        if (items.isEmpty() || groups.isEmpty())
            return List.of();
        int[] rank = new int[m + n];
        for (int r = 0; r < m + n; r++)
            rank[groups.get(r)] = r;
        items.sort(Comparator.comparingInt(i -> rank[group[i]]));  // stable: the items of a group keep their order
        return items;
    }

    private List<Integer> toposort(List<List<Integer>> before) {  // before.get(v): everything that must come before v
        int n = before.size();
        List<List<Integer>> after = new ArrayList<>();  // after.get(u): everything that waits for u
        for (int v = 0; v < n; v++)
            after.add(new ArrayList<>());
        int[] need = new int[n];  // need[v]: how many v still waits for
        List<Integer> ready = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            need[v] = before.get(v).size();
            for (int u : before.get(v))
                after.get(u).add(v);
            if (need[v] == 0)
                ready.add(v);
        }
        for (int k = 0; k < ready.size(); k++)  // the list grows while we walk it
            for (int v : after.get(ready.get(k)))
                if (--need[v] == 0)
                    ready.add(v);
        return ready.size() == n ? ready : List.of();  // a cycle leaves somebody waiting
    }
}
```

### 💡 Approach 2: 100% Beats | (C, C++, Python, Python3, Java, JS, Go, Swift, PHP, C#) — [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach2.java`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach2.java)

#### 📝 Explanation

**Intuition**

We have two levels of ordering constraints that must be satisfied simultaneously:
1. **Item-level dependencies:** Certain items must appear before other items (`beforeItems`).

2. **Group-level grouping & dependencies:** All items belonging to the same group must sit contiguously in the final array, and if an item in group $A$ must precede an item in group $B$, then the entire group $A$ must precede group $B$.

Notice that items with `group[i] == -1` have no grouping constraint—they don't need to stay together. By assigning each ungrouped item its own unique virtual group ID (`m`, `m + 1`, ...), every single item belongs to a well-defined group, allowing us to treat both levels uniformly with **Topological Sort (Kahn's Algorithm)**.

**Approach**

1. **Normalize Ungrouped Items:**
   Iterate through `group`. Whenever `group[i] == -1`, assign `group[i] = groupCount++` (starting from `m`). Now there are `groupCount` total groups.

2. **Build Dual Directed Acyclic Graphs (DAGs):**
   - **Item Graph (`itemGraph` & `itemInDegree`):** For every dependency `prev` of item `i`, add a directed edge `prev -> i` and increment `itemInDegree[i]`.

   - **Group Graph (`groupGraph` & `groupInDegree`):** If `group[prev] != group[i]`, add a directed edge `group[prev] -> group[i]` and increment `groupInDegree[group[i]]`.

3. **Run Kahn's Topological Sort on Both Graphs:**
   - Topologically sort all `groupCount` groups into `groupOrder`.
   - Topologically sort all `n` items into `itemOrder`.
   - If either sort visits fewer nodes than expected, a dependency cycle exists—return an empty array `[]`.

4. **Bucket & Reassemble:**
   - Iterate through `itemOrder` and append each `item` into its corresponding bucket `groupedItems[group[item]]`. Because `itemOrder` is already topologically sorted, the items inside every group bucket automatically preserve their valid internal relative order.
   - Finally, iterate through `groupOrder` and append all items from each group bucket into the final answer array.

**Complexity**

- **Time complexity:** $$O(n + E)$$, where $n$ is the number of items and $E$ is the total number of prerequisite pairs in `beforeItems`. Both graphs have at most $n$ vertices and $E$ edges, so graph construction, both BFS topological sorts, and final assembly run in linear time.

- **Space complexity:** $$O(n + E)$$ to store the adjacency lists, in-degree arrays, BFS queues, and grouped item buckets.

_Explanation source: [original post](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/solutions/8632603/)_

```java
import java.util.*;

public class Solution1203_SortItemsByGroupsRespectingDependencies_Approach2 {
    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree) {
        int count = graph.size();
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int neighbor : graph.get(curr)) {
                if (--inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return order.size() == count ? order : Collections.emptyList();
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        List<List<Integer>> groupGraph = new ArrayList<>(groupCount);
        int[] itemInDegree = new int[n];
        int[] groupInDegree = new int[groupCount];

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        for (int g = 0; g < groupCount; g++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            int toGroup = group[i];
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemInDegree[i]++;

                int fromGroup = group[prev];
                if (fromGroup != toGroup) {
                    groupGraph.get(fromGroup).add(toGroup);
                    groupInDegree[toGroup]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree);
        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree);

        if (groupOrder.isEmpty() || itemOrder.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> groupedItems = new ArrayList<>(groupCount);
        for (int g = 0; g < groupCount; g++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int pos = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[pos++] = item;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: 🌟 99ms | Beats 21.98% || Easy Approach || C++, Java, JavaScript, TypeScript, Python3, Go — [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach3.java`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Assign groups: Give every item with group `-1` a new unique group ID so each item belongs to a group.

2. Build two graphs:
   - Group graph: Add an edge between groups when an item in one group must come before an item in another.
   - Item graph: Add an edge between items only when they belong to the same group.

3. Sort the groups:** Run Kahn’s topological sort on the group graph. If a cycle exists, return an empty list.

4. Sort items within each group: Follow the sorted group order and run topological sort on the items of each group. If any group contains a cycle, return an empty list.

5. Build the answer: Add each group's sorted items to the result. This keeps every group together and respects all dependencies.

---

_Explanation source: [original post](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/solutions/8632604/)_

```java
import java.util.*;

public class Solution1203_SortItemsByGroupsRespectingDependencies_Approach3 {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int newGroup = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = newGroup++;
        }
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < newGroup; i++) groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        int[] groupInd = new int[newGroup];
        int[] itemInd = new int[n];
        List<List<Integer>> groupItems = new ArrayList<>();
        for (int i = 0; i < newGroup; i++) groupItems.add(new ArrayList<>());
        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
            for (int pre : beforeItems.get(i)) {
                if (group[pre] == group[i]) {
                    itemGraph.get(pre).add(i);
                    itemInd[i]++;
                } else {
                    groupGraph.get(group[pre]).add(group[i]);
                    groupInd[group[i]]++;
                }
            }
        }
        List<Integer> allGroups = new ArrayList<>();
        for (int i = 0; i < newGroup; i++) allGroups.add(i);
        List<Integer> groupOrder = topo(groupGraph, groupInd, allGroups);
        if (groupOrder.isEmpty()) return new int[0];
        List<Integer> ans = new ArrayList<>();
        for (int g : groupOrder) {
            List<Integer> items = groupItems.get(g);
            List<Integer> itemOrder = topo(itemGraph, itemInd, items);
            if (itemOrder.size() != items.size()) return new int[0];
            ans.addAll(itemOrder);
        }
        int[] res = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) res[i] = ans.get(i);
        return res;
    }
    private List<Integer> topo(List<List<Integer>> g, int[] ind, List<Integer> nodes) {
        Queue<Integer> q = new LinkedList<>();
        for (int u : nodes) if (ind[u] == 0) q.offer(u);
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : g.get(u)) {
                if (--ind[v] == 0) q.offer(v);
            }
        }
        return order.size() == nodes.size() ? order : new ArrayList<>();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1203_sort_items_by_groups_respecting_dependencies/java/Solution1203_SortItemsByGroupsRespectingDependencies_Approach1Test.java)
- [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1203_sort_items_by_groups_respecting_dependencies/java/Solution1203_SortItemsByGroupsRespectingDependencies_Approach2Test.java)
- [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1203_sort_items_by_groups_respecting_dependencies/java/Solution1203_SortItemsByGroupsRespectingDependencies_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
