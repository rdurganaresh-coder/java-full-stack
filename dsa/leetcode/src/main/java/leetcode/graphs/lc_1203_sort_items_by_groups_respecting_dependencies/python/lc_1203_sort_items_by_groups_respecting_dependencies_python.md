[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1203 — Sort Items by Groups Respecting Dependencies (Python)

## 📖 Problem Statement

There are `n` items each belonging to zero or one of `m` groups where `group[i]` is the group that the `i`-th item belongs to and it's equal to `-1` if the `i`-th item belongs to no group. The items and the groups are zero indexed. A group can have no item belonging to it.

Return a sorted list of the items such that:

  * The items that belong to the same group are next to each other in the sorted list.
  * There are some relations between these items where `beforeItems[i]` is a list containing all the items that should come before the `i`-th item in the sorted array (to the left of the `i`-th item).



Return any solution if there is more than one solution and return an **empty list** if there is no solution.

**Example 1:**

**![](../java/images/lc_1203_sort_items_by_groups_respecting_dependencies_img1.png)**
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach1_test.py`](../../../../../../test/python/graphs/lc_1203_sort_items_by_groups_respecting_dependencies/Solution1203_SortItemsByGroupsRespectingDependencies_Approach1_test.py) · [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach2_test.py`](../../../../../../test/python/graphs/lc_1203_sort_items_by_groups_respecting_dependencies/Solution1203_SortItemsByGroupsRespectingDependencies_Approach2_test.py) · [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach3_test.py`](../../../../../../test/python/graphs/lc_1203_sort_items_by_groups_respecting_dependencies/Solution1203_SortItemsByGroupsRespectingDependencies_Approach3_test.py)

### 🐍 Python 1: ✅ A Tale of Two Graphs in Pictures — [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach1.py`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach1.py)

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

```python
class Solution1203_SortItemsByGroupsRespectingDependencies_Approach1:
    def sortItems(self, n: int, m: int, group: list[int], beforeItems: list[list[int]]) -> list[int]:
        def toposort(before):  # before[v]: everything that must come before v
            after = [[] for _ in before]  # after[u]: everything that waits for u
            for v, earlier in enumerate(before):
                for u in earlier:
                    after[u].append(v)
            need = list(map(len, before))  # need[v]: how many v still waits for
            ready = [v for v, count in enumerate(need) if not count]
            for u in ready:  # the list grows while we walk it
                for v in after[u]:
                    need[v] -= 1
                    if not need[v]:
                        ready.append(v)
            return ready if len(ready) == len(before) else []  # a cycle leaves somebody waiting

        group = [g if g >= 0 else m + i for i, g in enumerate(group)]  # an item without a group is its own group
        before_groups = [[] for _ in range(m + n)]  # the groups that must come before each group
        for i, g in enumerate(group):
            before_groups[g] += [group[j] for j in beforeItems[i] if group[j] != g]

        items, groups = toposort(beforeItems), toposort(before_groups)
        rank = {g: r for r, g in enumerate(groups)}
        return sorted(items, key=lambda i: rank[group[i]]) if items and groups else []
```

### 🐍 Python 2: God is Great 543 — [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach2.py`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/solutions/8632606/)_

```python
class CyclicDependencyException(Exception):
    "Raised when there is a cyclic dependecy in graph"
    pass

class Solution1203_SortItemsByGroupsRespectingDependencies_Approach2:
    def sortItems(self, n: int, m: int, group: List[int], beforeItems: List[List[int]]) -> List[int]:

        # 1. Fill item to group mapping to create new groups for items non in any group
        def create_and_fill_groups():
            nonlocal m
            for i in range(n):
                if group[i] == -1:
                    group[i] = m
                    m += 1
            return m

        def get_items_in_group():
            nonlocal m
            items_in_group = [ [] for _ in range(m)]
            for i in range(n):
                items_in_group[group[i]].append(i)
            return items_in_group

        # 2. Create adjacency list from beforeItems[] also calculate indegree
        def get_adjacency_list_from_beforeItems():     
            nonlocal m, n
            group_indegree = [0] * m
            group_adj = [ set() for _ in range(m)]
            group_item_adj = []
            item_adj = [ [] for _ in range(n)]
            item_indegree = [0] * n

            for i in range(n):
                for beforeItem in beforeItems[i]:
                    if group[beforeItem] == group[i]:
                        item_adj[beforeItem].append(i)
                        item_indegree[i] += 1
                    else:
                        if group[i] not in group_adj[group[beforeItem]]:
                            group_adj[group[beforeItem]].add(group[i])
                            group_indegree[group[i]] += 1

            return item_adj, item_indegree, group_adj, group_indegree


        def get_topological_order_of_items_in_group(items: List[int]) -> List[int]:
            queue = []
            items_topological_order = []

            for i in items:
                if item_indegree[i] == 0:
                    queue.append(i)

            while len(queue):
                new_queue = []
                for item in queue:
                    items_topological_order.append(item)
                    for after_item in item_adj[item]:
                        item_indegree[after_item] -= 1
                        if item_indegree[after_item] == 0:
                            new_queue.append(after_item)
                queue = new_queue

            for item in items:
                if item_indegree[item] != 0:
                    raise CyclicDependencyException

            return items_topological_order

        # 3. Perform topological sorting based on groups
        def get_topological_order(items_in_group: List[List[int]]):
            nonlocal m
            queue = []
            for group_id in range(m):
                if group_indegree[group_id] == 0:
                    queue.append(group_id)

            topological_order = []
            while len(queue):
                new_queue = []
                for group_id in queue:
                    try:
                        # topological order of items with in group
                        items_topological_order = get_topological_order_of_items_in_group(items_in_group[group_id])
                    except CyclicDependencyException:
                        # fail fast and return empty list if items with in group have cyclic dependency
                        return []
                    topological_order.extend(items_topological_order)
                    for after_group_id in group_adj[group_id]:
                        group_indegree[after_group_id] -= 1
                        if group_indegree[after_group_id] == 0:
                            new_queue.append(after_group_id)
                queue = new_queue

            for group_id in range(m):
                if group_indegree[group_id] != 0:
                    # fail fast and return empty list if groups have cyclic dependency 
                    return []
            return topological_order

        create_and_fill_groups()
        item_adj, item_indegree, group_adj, group_indegree =  get_adjacency_list_from_beforeItems()
        items_in_group = get_items_in_group()

        return get_topological_order(items_in_group)
```

### 🐍 Python 3: 100% Beats | (C, C++, Python, Python3, Java, JS, Go, Swift, PHP, C#) — [`Solution1203_SortItemsByGroupsRespectingDependencies_Approach3.py`](./Solution1203_SortItemsByGroupsRespectingDependencies_Approach3.py)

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

```python
class Solution1203_SortItemsByGroupsRespectingDependencies_Approach3(object):
    def _topoSort(self, graph, inDegree):
        count = len(graph)
        q = deque(i for i in range(count) if inDegree[i] == 0)
        order = []

        while q:
            curr = q.popleft()
            order.append(curr)
            for neighbor in graph[curr]:
                inDegree[neighbor] -= 1
                if inDegree[neighbor] == 0:
                    q.append(neighbor)

        return order if len(order) == count else []

    def sortItems(self, n, m, group, beforeItems):
        """
        :type n: int
        :type m: int
        :type group: List[int]
        :type beforeItems: List[List[int]]
        :rtype: List[int]
        """
        groupCount = m
        for i in range(n):
            if group[i] == -1:
                group[i] = groupCount
                groupCount += 1

        itemGraph = [[] for _ in range(n)]
        groupGraph = [[] for _ in range(groupCount)]
        itemInDegree = [0] * n
        groupInDegree = [0] * groupCount

        for i in range(n):
            toGroup = group[i]
            for prev in beforeItems[i]:
                itemGraph[prev].append(i)
                itemInDegree[i] += 1

                fromGroup = group[prev]
                if fromGroup != toGroup:
                    groupGraph[fromGroup].append(toGroup)
                    groupInDegree[toGroup] += 1

        groupOrder = self._topoSort(groupGraph, groupInDegree)
        itemOrder = self._topoSort(itemGraph, itemInDegree)

        if not groupOrder or not itemOrder:
            return []

        groupedItems = [[] for _ in range(groupCount)]
        for item in itemOrder:
            groupedItems[group[item]].append(item)

        ans = []
        for g in groupOrder:
            ans.extend(groupedItems[g])

        return ans
```
