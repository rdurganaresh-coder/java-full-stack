<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #841 — Keys and Rooms

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#841** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory | [`Solution0841_KeysAndRooms_Approach1.java`](./Solution0841_KeysAndRooms_Approach1.java) · [`Solution0841_KeysAndRooms_Approach2.java`](./Solution0841_KeysAndRooms_Approach2.java) | [Open Problem](https://leetcode.com/problems/keys-and-rooms/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` rooms labeled from `0` to `n - 1` and all the rooms are locked except for room `0`. Your goal is to visit all the rooms. However, you cannot enter a locked room without having its key.

When you visit a room, you may find a set of **distinct keys** in it. Each key has a number on it, denoting which room it unlocks, and you can take all of them with you to unlock the other rooms.

Given an array `rooms` where `rooms[i]` is the set of keys that you can obtain if you visited room `i`, return `true` _if you can visit**all** the rooms, or_ `false` _otherwise_.

**Example 1:**
    
    
    **Input:** rooms = [[1],[2],[3],[]]
    **Output:** true
    **Explanation:** 
    We visit room 0 and pick up key 1.
    We then visit room 1 and pick up key 2.
    We then visit room 2 and pick up key 3.
    We then visit room 3.
    Since we were able to visit every room, we return true.
    

**Example 2:**
    
    
    **Input:** rooms = [[1,3],[3,0,1],[2],[0]]
    **Output:** false
    **Explanation:** We can not enter room number 2 since the only key that unlocks it is in that room.
    

**Constraints:**

  * `n == rooms.length`
  * `2 <= n <= 1000`
  * `0 <= rooms[i].length <= 1000`
  * `1 <= sum(rooms[i].length) <= 3000`
  * `0 <= rooms[i][j] < n`
  * All the values of `rooms[i]` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0841_KeysAndRooms_Approach1.java`](./Solution0841_KeysAndRooms_Approach1.java)

```java
import java.util.*;

public class Solution0841_KeysAndRooms_Approach1 {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] seen = new boolean[rooms.size()];
        seen[0] = true;
        Stack<Integer> stack = new Stack();
        stack.push(0);

        //At the beginning, we have a todo list "stack" of keys to use.
        //'seen' represents at some point we have entered this room.
        while (!stack.isEmpty()) { // While we have keys...
            int node = stack.pop(); // Get the next key 'node'
            for (int nei: rooms.get(node)) // For every key in room # 'node'...
                if (!seen[nei]) { // ...that hasn't been used yet
                    seen[nei] = true; // mark that we've entered the room
                    stack.push(nei); // add the key to the todo list
                }
        }

        for (boolean v: seen)  // if any room hasn't been visited, return false
            if (!v) return false;
        return true;
    }
}
```

### 💡 Approach 2: EASY SOLUTION - KEYS AND ROOMS — [`Solution0841_KeysAndRooms_Approach2.java`](./Solution0841_KeysAndRooms_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We start in room 0, and each room may contain keys to other rooms.
This is exactly like a graph traversal problem, where:

- Rooms = nodes
- Keys = directed edges

If we can visit every room starting from room 0, then the answer is true; otherwise, false.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use Depth First Search (DFS) starting from room 0.

1. Maintain a visited[] array to track which rooms have already been entered.

1. Mark the current room as visited.

1. For each key found in the current room, recursively visit the corresponding room if it hasn’t been visited yet.

1. After DFS completes, check if all rooms are visited.

    - If yes → return true
    - Otherwise → return false

**Complexity**

- Time complexity: O(N+K)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

where N is the number of rooms and K is the total number of keys across all rooms.

- Space complexity: O(N)

for the visited array and recursion stack in DFS.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/keys-and-rooms/solutions/7551794/)_

```java
import java.util.*;

public class Solution0841_KeysAndRooms_Approach2 {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n= rooms.size();
        boolean[] vis = new boolean[n];

        dfs(0, rooms,vis);
        for(int i=0; i<n; i++){
            if(!vis[i]) return false;
        }
        return true;
    }
    private static void dfs(int node, List<List<Integer>> rooms, boolean[] vis ){
        vis[node] = true;
        for(Integer it: rooms.get(node)){
            if(!vis[it]){
                dfs(it, rooms, vis);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0841_KeysAndRooms_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0841_keys_and_rooms/java/Solution0841_KeysAndRooms_Approach1Test.java)
- [`Solution0841_KeysAndRooms_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0841_keys_and_rooms/java/Solution0841_KeysAndRooms_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
