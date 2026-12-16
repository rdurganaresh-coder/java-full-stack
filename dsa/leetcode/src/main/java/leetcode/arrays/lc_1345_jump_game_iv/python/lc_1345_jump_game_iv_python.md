[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1345 — Jump Game IV (Python)

## 📖 Problem Statement

Given an array of integers `arr`, you are initially positioned at the first index of the array.

In one step you can jump from index `i` to index:

  * `i + 1` where: `i + 1 < arr.length`.
  * `i - 1` where: `i - 1 >= 0`.
  * `j` where: `arr[i] == arr[j]` and `i != j`.



Return _the minimum number of steps_ to reach the **last index** of the array.

Notice that you can not jump outside of the array at any time.

**Example 1:**
    
    
    **Input:** arr = [100,-23,-23,404,100,23,23,23,3,404]
    **Output:** 3
    **Explanation:** You need three jumps from index 0 --> 4 --> 3 --> 9. Note that index 9 is the last index of the array.
    

**Example 2:**
    
    
    **Input:** arr = [7]
    **Output:** 0
    **Explanation:** Start index is the last index. You do not need to jump.
    

**Example 3:**
    
    
    **Input:** arr = [7,6,9,6,9,6,9,7]
    **Output:** 1
    **Explanation:** You can jump directly from index 0 to index 7 which is last index of the array.
    

**Constraints:**

  * `1 <= arr.length <= 5 * 10^4`
  * `-10^8 <= arr[i] <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1345_JumpGameIv_Approach1_test.py`](../../../../../../test/python/arrays/lc_1345_jump_game_iv/Solution1345_JumpGameIv_Approach1_test.py) · [`Solution1345_JumpGameIv_Approach2_test.py`](../../../../../../test/python/arrays/lc_1345_jump_game_iv/Solution1345_JumpGameIv_Approach2_test.py) · [`Solution1345_JumpGameIv_Approach3_test.py`](../../../../../../test/python/arrays/lc_1345_jump_game_iv/Solution1345_JumpGameIv_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1345_JumpGameIv_Approach1.py`](./Solution1345_JumpGameIv_Approach1.py)

```python
class Solution1345_JumpGameIv_Approach1:
    def minJumps(self, arr: List[int]) -> int:
        n = len(arr)
        if n <= 1:
            return 0

        graph = {}
        for i in range(n):
            if arr[i] in graph:
                graph[arr[i]].append(i)
            else:
                graph[arr[i]] = [i]

        curs = [0]  # store current layers
        visited = {0}
        step = 0

        # when current layer exists
        while curs:
            nex = []

            # iterate the layer
            for node in curs:
                # check if reached end
                if node == n-1:
                    return step

                # check same value
                for child in graph[arr[node]]:
                    if child not in visited:
                        visited.add(child)
                        nex.append(child)

                # clear the list to prevent redundant search
                graph[arr[node]].clear()

                # check neighbors
                for child in [node-1, node+1]:
                    if 0 <= child < len(arr) and child not in visited:
                        visited.add(child)
                        nex.append(child)

            curs = nex
            step += 1

        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1345_JumpGameIv_Approach2.py`](./Solution1345_JumpGameIv_Approach2.py)

```python
class Solution1345_JumpGameIv_Approach2:
    def minJumps(self, arr) -> int:
        n = len(arr)
        if n <= 1:
            return 0

        graph = {}
        for i in range(n):
            if arr[i] in graph:
                graph[arr[i]].append(i)
            else:
                graph[arr[i]] = [i]

        curs = set([0])  # store layers from start
        visited = {0, n-1}
        step = 0

        other = set([n-1]) # store layers from end

        # when current layer exists
        while curs:
            # search from the side with fewer nodes
            if len(curs) > len(other):
                curs, other = other, curs
            nex = set()

            # iterate the layer
            for node in curs:

                # check same value
                for child in graph[arr[node]]:
                    if child in other:
                        return step + 1
                    if child not in visited:
                        visited.add(child)
                        nex.add(child)

                # clear the list to prevent redundant search
                graph[arr[node]].clear()

                # check neighbors
                for child in [node-1, node+1]:
                    if child in other:
                        return step + 1
                    if 0 <= child < len(arr) and child not in visited:
                        visited.add(child)
                        nex.add(child)

            curs = nex
            step += 1

        return -1
```

### 🐍 Python 3: BFS+hashtable+Linked list|33ms Beats 100% — [`Solution1345_JumpGameIv_Approach3.py`](./Solution1345_JumpGameIv_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done several years ago. Revise & resubmit!

Modeling the array as a graph and using BFS to find the shortest path while optimizing edge traversal.

The bottelneck for the elasped time is this complicate 2D container hashtable `unordered_map<int, vector<int>> dict`; Python code is also made

2nd approach is to replace this 2D container by a 1D hash table which denotes the headers of linked list & the array `nxt[]` to point the next element.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare the globals:

2. let `n=|arr|`
3. reset `vis`
4. declare the hash table `unordered_map<int, vector<int>> dict` & reserve space for it.
5. Proceed `dict[arr[i]].push_back(i)` for i=0 ... n-1
6. Reset the queue `q` by setting `front=back=0`
7. Push 0 to `q` by `q[back++]=0`
8. Proceed the BFS as follows:

9. 2nd approach declares `int nxt[N]` as the array for linked lists pointing the next element.
10. Use 1D hash map `unordered_map<int, int> dict`; to trasverse the all idx with `arr[idx]=x` is to use the loop `for(int idx=dict[x]; idx!=-1; idx=nxt[idx]){...}`
11. Add aPython code in the 1st approach
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code BFS+hashtable|C++ 59ms beats 99.53%|Py3 133ms Beats 94.19%**

**2nd C++ BFS+1D hash map+ linked list|33ms**

_Explanation source: [original post](https://leetcode.com/problems/jump-game-iv/solutions/8258515/)_

```python
class Solution1345_JumpGameIv_Approach3:
    def minJumps(self, arr: List[int]) -> int:
        n=len(arr)
        vis=[False]*n
        mp=defaultdict(list)
        for i, x in enumerate(arr):
            mp[x].append(i)
        q=deque([0])
        step=0
        while q:
            s=len(q)
            for _ in range(s):
                cur=q.popleft()
                if cur==n-1: return step
                if cur>=1 and not vis[cur-1]:
                    q.append(cur-1)
                    vis[cur-1]=True
                if cur<=n and not vis[cur+1]:
                    q.append(cur+1)
                    vis[cur+1]=True
                x=arr[cur]
                for idx in mp[x]:
                    if not vis[idx]:
                        q.append(idx)
                        vis[idx]=True
                mp[x].clear()
            step+=1
        return -1
```
