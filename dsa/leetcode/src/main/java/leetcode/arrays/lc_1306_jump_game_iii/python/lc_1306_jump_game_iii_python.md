[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1306 — Jump Game III (Python)

## 📖 Problem Statement

Given an array of non-negative integers `arr`, you are initially positioned at `start` index of the array. When you are at index `i`, you can jump to `i + arr[i]` or `i - arr[i]`, check if you can reach **any** index with value 0.

Notice that you can not jump outside of the array at any time.

**Example 1:**
    
    
    **Input:** arr = [4,2,3,0,3,1,2], start = 5
    **Output:** true
    **Explanation:** 
    All possible ways to reach at index 3 with value 0 are: 
    index 5 -> index 4 -> index 1 -> index 3 
    index 5 -> index 6 -> index 4 -> index 1 -> index 3 
    

**Example 2:**
    
    
    **Input:** arr = [4,2,3,0,3,1,2], start = 0
    **Output:** true 
    **Explanation:** One possible way to reach at index 3 with value 0 is: 
    index 0 -> index 4 -> index 1 -> index 3
    

**Example 3:**
    
    
    **Input:** arr = [3,0,2,1,2], start = 2
    **Output:** false
    **Explanation:** There is no way to reach at index 1 with value 0.
    

**Constraints:**

  * `1 <= arr.length <= 5 * 10^4`
  * `0 <= arr[i] < arr.length`
  * `0 <= start < arr.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1306_JumpGameIii_Approach1_test.py`](../../../../../../test/python/arrays/lc_1306_jump_game_iii/Solution1306_JumpGameIii_Approach1_test.py) · [`Solution1306_JumpGameIii_Approach2_test.py`](../../../../../../test/python/arrays/lc_1306_jump_game_iii/Solution1306_JumpGameIii_Approach2_test.py) · [`Solution1306_JumpGameIii_Approach3_test.py`](../../../../../../test/python/arrays/lc_1306_jump_game_iii/Solution1306_JumpGameIii_Approach3_test.py)

### 🐍 Python 1: 🔥 AOT BEATS 100% VIDEO | SEE IT IN ACTION 🔥 — [`Solution1306_JumpGameIii_Approach1.py`](./Solution1306_JumpGameIii_Approach1.py)

#### 📝 Explanation

<!-- Site -->

**[SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1306-jump-game-iii) 👇🔗**

> [Tap the title to understand quickly](https://code-crusaders-leetcode.vercel.app/potd/1306-jump-game-iii) 🔗

[](https://code-crusaders-leetcode.vercel.app/potd/1306-jump-game-iii)

> [potd/1306-jump-game-iii](https://code-crusaders-leetcode.vercel.app/potd/1306-jump-game-iii) 👈🔗

---

**⚔️ [Attack on Titan Analogy](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

> Skip if not interested‼️

**[Hidden Escape Routes](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf) 🕊️**

<details>
<summary> 👈 Tap to open </summary>

<br>

Inside the walls, scouts discover a strange tunnel system.

Each room contains a number:

Commander **Hange** explains:

> “From any room, you can move exactly that many rooms left or right.”

So from room:

You may jump:

But there’s a goal.

Somewhere exists a room marked:

That room means:

The scouts must determine:

Levi starts exploring:

At room:

They find:

Mission successful ✅

But there’s danger.

Some rooms loop forever:

Without tracking visited rooms:

So Hange marks visited rooms:

Key realization:

Each index is a node.

Each jump creates edges:

We are not solving an array problem anymore.

</details>

---
---

**[What Are We Actually Doing?](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

We are given:

At every index:

Goal:

This becomes:

Use:

---

**[Key Insight](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

Each index behaves like a graph node:

Need to avoid cycles:

Otherwise:

---

**[Pattern](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

| Signal                    | Technique       |
| ------------------------- | --------------- |
| Jump to indices           | Graph traversal |
| Reach any valid node      | BFS / DFS       |
| Repeated states possible  | visited set     |
| Array behaving like graph | Implicit graph  |

Pattern →

---

**[Example Walkthrough](https://code-crusaders-leetcode.vercel.app/potd/1306-jump-game-iii)**

> [SEE IT IN ACTION](https://code-crusaders-leetcode.vercel.app/potd/1306-jump-game-iii)🔗

| Current Index `i` | `arr[i]` | Left Jump `i - arr[i]` | Right Jump `i + arr[i]` |
| ----------------- | -------- | ---------------------- | ----------------------- |
| 0                 | 4        | -4 ❌                   | 4 ✅                     |
| 1                 | 2        | -1 ❌                   | 3 ✅                     |
| 2                 | 3        | -1 ❌                   | 5 ✅                     |
| 3                 | 0        | 3 ⭐                    | 3 ⭐                     |
| 4                 | 3        | 1 ✅                    | 7 ❌                     |
| 5                 | 1        | 4 ✅                    | 6 ✅                     |
| 6                 | 2        | 4 ✅                    | 8 ❌                     |

**Actual BFS Path From `start = 5`**

**Path That Reaches Zero**

| Step | Index | Value | Next Jump |
| ---- | ----- | ----- | --------- |
| 1    | 5     | 1     | 5 - 1 = 4 |
| 2    | 4     | 3     | 4 - 3 = 1 |
| 3    | 1     | 2     | 1 + 2 = 3 |
| 4    | 3     | 0 ⭐   | FOUND     |

---

**[Why This Works](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

We explore all reachable indices.

At every node:

Visited prevents revisiting:

Each index processed once.

---

**[Code](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

**[Complexity](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

| Metric | Value    |
| ------ | -------- |
| Time   | **O(n)** |
| Space  | **O(n)** |

---

**[Recap](https://youtu.be/OZJ-ByAFiwE?si=H3AjNxE3S2YoXMcf)**

Core idea:

Each index:

Need:

Pattern:

---

| ------------------------------------------------------------------------------------------------------------------ |
|  |

_Explanation source: [original post](https://leetcode.com/problems/jump-game-iii/solutions/8253378/)_

```python
class Solution1306_JumpGameIii_Approach1:
    def canReach(self, arr: list[int], start: int) -> bool:
        n = len(arr)
        visited = set()
        q = deque([start])

        while q:
            i = q.popleft()

            if i < 0 or i >= n or i in visited:
                continue

            if arr[i] == 0:
                return True

            visited.add(i)
            q.append(i + arr[i])
            q.append(i - arr[i])

        return False

    # DFS alternative (recursive)
    def canReachDFS(self, arr: list[int], start: int) -> bool:
        n = len(arr)
        visited = set()

        def dfs(i: int) -> bool:
            if i < 0 or i >= n or i in visited:
                return False
            if arr[i] == 0:
                return True
            visited.add(i)
            return dfs(i + arr[i]) or dfs(i - arr[i])

        return dfs(start)
```

### 🐍 Python 2: BFS | video solution available — [`Solution1306_JumpGameIii_Approach2.py`](./Solution1306_JumpGameIii_Approach2.py)

#### 📝 Explanation

**Intuition**

steps:
1. we will treat every index i as a node
2. now from this node we can go to i+arr[i] or i-arr[i] if they are within the bounds of the array
3. so now this is a graph traversal problem, so we can either use bfs or dfs
4. BFS: use queue and visited array (to avoid cycles)
5. steps of BFS:
- Pop the current index from the queue.
- If arr[index] == 0, return true.
- Compute the next possible indices:
index + arr[index]
index - arr[index]
- If the new index is within bounds and not visited, push it into the queue.

_Explanation source: [original post](https://leetcode.com/problems/jump-game-iii/solutions/8253407/)_

```python
class Solution1306_JumpGameIii_Approach2:
    def canReach(self, arr: List[int], start: int) -> bool:
        n = len(arr)

        q = deque([start])
        vis = [False] * n

        vis[start] = True

        while q:

            i = q.popleft()

            if arr[i] == 0:
                return True

            forward = i + arr[i]
            backward = i - arr[i]

            if forward < n and not vis[forward]:
                vis[forward] = True
                q.append(forward)

            if backward >= 0 and not vis[backward]:
                vis[backward] = True
                q.append(backward)

        return False
```

### 🐍 Python 3: BFS over queue vs DFS|beats 100% — [`Solution1306_JumpGameIii_Approach3.py`](./Solution1306_JumpGameIii_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use BFS over a queue containing the indices which is implemented by static array `q` with 2 variables `front=0, back=0`.

Modeling the array as a graph where indices are nodes and jumps are edges, then using BFS to find a target node

DFS is also implemented.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare the globals:

2.  let `n=|arr|`
3. reset `q` by `front=back=0`
4. Push `start` to `q` by `q[back++]=start;
        vis[start]=1;`
5. Proceed BFS over `q` as follows:

6. return false, but not forget to reset `vis`
7. Python code is done by using `deque`; the visited status is to mark `arr[i]=-1` without an extra container for `vis`.
8. C code is made.
9. Add a DFS C++ code.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code BFS|C++ 0ms**

**BFS |Python 3ms beats 99.94%|C 0ms**

**DFS C++|0ms**

_Explanation source: [original post](https://leetcode.com/problems/jump-game-iii/solutions/8253389/)_

```python
class Solution1306_JumpGameIii_Approach3:
    def canReach(self, arr: List[int], start: int) -> bool:
        n=len(arr)
        q=deque()
        q.append(start)
        while q:
            i=q.popleft()
            x=arr[i]
            if x==-1: continue #visited
            if x==0: return True
            arr[i]=-1
            if (l:=i-x)>=0 and arr[l]>=0: 
                q.append(l)
            if (r:=i+x)<n and arr[r]>=0: 
                q.append(r)
        return False
```
