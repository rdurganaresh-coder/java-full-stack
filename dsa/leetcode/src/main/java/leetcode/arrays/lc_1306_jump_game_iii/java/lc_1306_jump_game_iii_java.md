<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1306 — Jump Game III

### *Arrays, Hashing & Greedy · Array, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1306** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search | [`Solution1306_JumpGameIii_Approach1.java`](./Solution1306_JumpGameIii_Approach1.java) · [`Solution1306_JumpGameIii_Approach2.java`](./Solution1306_JumpGameIii_Approach2.java) · [`Solution1306_JumpGameIii_Approach3.java`](./Solution1306_JumpGameIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/jump-game-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 🔥 AOT BEATS 100% VIDEO | SEE IT IN ACTION 🔥 — [`Solution1306_JumpGameIii_Approach1.java`](./Solution1306_JumpGameIii_Approach1.java)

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

```java
import java.util.*;

public class Solution1306_JumpGameIii_Approach1 {
    public boolean canReach(int[] arr, int start) {
        int n = arr.length;

        boolean[] visited = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();

        q.offer(start);

        while (!q.isEmpty()) {
            int i = q.poll();

            if (i < 0 || i >= n || visited[i])
                continue;

            if (arr[i] == 0)
                return true;

            visited[i] = true;

            q.offer(i + arr[i]);
            q.offer(i - arr[i]);
        }

        return false;
    }
}
```

### 💡 Approach 2: BFS | video solution available — [`Solution1306_JumpGameIii_Approach2.java`](./Solution1306_JumpGameIii_Approach2.java)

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

```java
import java.util.*;

public class Solution1306_JumpGameIii_Approach2 {
    public boolean canReach(int[] arr, int start) {
        int n = arr.length;

        Queue<Integer> q = new LinkedList<>();
        boolean[] vis = new boolean[n];

        q.offer(start);
        vis[start] = true;

        while(!q.isEmpty()) {

            int i = q.poll();

            if(arr[i] == 0)
                return true;

            int forward = i + arr[i];
            int backward = i - arr[i];

            if(forward < n && !vis[forward]) {
                vis[forward] = true;
                q.offer(forward);
            }

            if(backward >= 0 && !vis[backward]) {
                vis[backward] = true;
                q.offer(backward);
            }
        }

        return false;   
    }
}
```

### 💡 Approach 3: Java | Easy Recursion | Beat most | Interview friendly — [`Solution1306_JumpGameIii_Approach3.java`](./Solution1306_JumpGameIii_Approach3.java)

#### 📝 Explanation

**Intuition**

Without a visited check, we can easily get stuck in cycles like:
i → j → i → j → ...
You handle this by:

- Mutating arr[start] to -1 once visited.
- And treating arr[start] < 0 as “already visited”.

This is a space-optimized visited mechanism and is valid because:

- Constraints guarantee arr[i] >= 0, so -1 is a safe sentinel.

**Approach**

We are given an array arr and a starting index start. From any index i, we can jump to:

- i + arr[i]
- i - arr[i]

Goal: Determine if we can reach **any index with value 0**.
This is naturally a graph reachability problem:

- Each index is a node.
- Each node has up to two directed edges (forward/backward jumps).

So we perform a **DFS** starting at start:

1. If start goes out of bounds → cannot proceed → return false.
2. If we revisit an index we’ve already explored → stop to avoid infinite loops.
3. If arr[start] == 0 → we found the target → return true.
4. Otherwise:
    - Store jump distance d = arr[start].
    - Mark current index as visited (in-place) by setting arr[start] = -1.
    - Recurse to both possible next positions:

        - start + d
        - start - d

    - If either path leads to zero → return true, else false.

**Complexity**

- Time complexity:
    - Each index is visited at most once (because after marking -1, it never recurses from that node again).
    - Each visited node triggers constant work + up to 2 recursive calls.

So total work is linear: **O(n)**.

- Space complexity:
    - In the worst case (a long chain), recursion depth can be n.
    - Apart from that, we don’t use extra memory for a visited array (since visited is tracked in-place).

So auxiliary space is **O(n)** due to call stack.

If you want strictly O(1) extra space (besides recursion), this is already optimal in terms of explicit memory. An iterative BFS/stack avoids recursion depth risk but still uses O(n) data structure.

_Explanation source: [original post](https://leetcode.com/problems/jump-game-iii/solutions/8253415/)_

```java
import java.util.*;

public class Solution1306_JumpGameIii_Approach3 {
    public boolean canReach(int[] arr, int start) {
        if (start < 0 || start >= arr.length || arr[start] < 0) {
            return false;
        }
        if (arr[start] == 0) {
            return true;
        }
        int jumpDistance = arr[start];
        arr[start] = -1; // Mark as visited
        return canReach(arr, start + jumpDistance) || canReach(arr, start - jumpDistance);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1306_JumpGameIii_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1306_jump_game_iii/java/Solution1306_JumpGameIii_Approach1Test.java)
- [`Solution1306_JumpGameIii_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1306_jump_game_iii/java/Solution1306_JumpGameIii_Approach2Test.java)
- [`Solution1306_JumpGameIii_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1306_jump_game_iii/java/Solution1306_JumpGameIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
