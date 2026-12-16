<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1496 — Path Crossing

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1496** | 🟢 Easy | Hash Table, String | [`Solution1496_PathCrossing_Approach1.java`](./Solution1496_PathCrossing_Approach1.java) · [`Solution1496_PathCrossing_Approach2.java`](./Solution1496_PathCrossing_Approach2.java) | [Open Problem](https://leetcode.com/problems/path-crossing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `path`, where `path[i] = 'N'`, `'S'`, `'E'` or `'W'`, each representing moving one unit north, south, east, or west, respectively. You start at the origin `(0, 0)` on a 2D plane and walk on the path specified by `path`.

Return `true` _if the path crosses itself at any point, that is, if at any time you are on a location you have previously visited_. Return `false` otherwise.

**Example 1:**

![](./images/lc_1496_path_crossing_img1.png)
    
    
    **Input:** path = "NES"
    **Output:** false 
    **Explanation:** Notice that the path doesn't cross any point more than once.
    

**Example 2:**

![](./images/lc_1496_path_crossing_img2.png)
    
    
    **Input:** path = "NESWW"
    **Output:** true
    **Explanation:** Notice that the path visits the origin twice.

**Constraints:**

  * `1 <= path.length <= 10^4`
  * `path[i]` is either `'N'`, `'S'`, `'E'`, or `'W'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1496_PathCrossing_Approach1.java`](./Solution1496_PathCrossing_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Example Explanation**

Let\'s create a step-by-step explanation using a table.

| **Step** | **Current Position (x, y)** | **Visited Locations** | **Move** | **New Position** | **Check Crossing** | **Update Visited** |
|----------|-----------------------------|------------------------|----------|------------------|--------------------|--------------------|
| 1        | (0, 0)                      | {(0, 0)}               | N        | (0, 1)           | No                 | {(0, 0), (0, 1)}   |
| 2        | (0, 1)                      | {(0, 0), (0, 1)}       | E        | (1, 1)           | No                 | {(0, 0), (0, 1), (1, 1)} |
| 3        | (1, 1)                      | {(0, 0), (0, 1), (1, 1)} | S        | (1, 0)           | No                 | {(0, 0), (0, 1), (1, 1), (1, 0)} |
| 4        | (1, 0)                      | {(0, 0), (0, 1), (1, 1), (1, 0)} | W        | (0, 0)           | Yes                | (Crossing found)   |

In this example, the path "NESW" crosses itself when reaching the starting position again. If the traversal completes without finding any crossing, the function returns `false`.

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to determine if a path crosses itself at any point. We need to keep track of the visited locations during the traversal of the path and check if we revisit any location.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create a map `moves` to map the characters \'N\', \'S\', \'E\', \'W\' to their respective coordinate changes.
2. Initialize a set `visited` to store the visited locations. Add the starting location (0, 0) to the set.
3. Traverse the path character by character:
   - Update the current position based on the move.
   - Create a pair of the current position.
   - Check if the pair is already in the `visited` set. If yes, return `true` as the path crosses itself.
   - Otherwise, add the pair to the `visited` set.
4. If the traversal completes without finding any crossing, return `false`.

**Complexity**

- Time complexity: O(n) - We iterate through the path once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n) - We use a set to store visited locations. In the worst case, all locations are unique.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/path-crossing/solutions/4443651/)_

```java
import java.util.*;

public class Solution1496_PathCrossing_Approach1 {
    public boolean isPathCrossing(String path) {
        Map<Character, Pair<Integer, Integer>> moves = new HashMap();
        moves.put('N', new Pair(0, 1));
        moves.put('S', new Pair(0, -1));
        moves.put('W', new Pair(-1, 0));
        moves.put('E', new Pair(1, 0));
        
        Set<Pair<Integer, Integer>> visited = new HashSet();
        visited.add(new Pair(0, 0));
        
        int x = 0;
        int y = 0;
        
        for (Character c : path.toCharArray()) {
            Pair<Integer, Integer> curr = moves.get(c);
            int dx = curr.getKey();
            int dy = curr.getValue();
            x += dx;
            y += dy;
            
            Pair<Integer, Integer> pair = new Pair(x, y);
            if (visited.contains(pair)) {
                return true;
            }
            
            visited.add(pair);
        }
        
        return false;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1496_PathCrossing_Approach2.java`](./Solution1496_PathCrossing_Approach2.java)

```java
import java.util.*;

public class Solution1496_PathCrossing_Approach2 {
    public boolean isPathCrossing(String path) {
        Set<String> set = new HashSet<>();
        set.add("[0, 0]");
        int[] pos = {0, 0};
      
        for(char c: path.toCharArray()){
            if(c == 'N'){
                pos[1] += 1;
            }
            else if(c == 'S')
                pos[1] -= 1;
            else if(c == 'E')
                pos[0] += 1;
            else
                pos[0] -= 1;
            if(set.contains(Arrays.toString(pos)))
                return true;
            set.add(Arrays.toString(pos));
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1496_PathCrossing_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1496_path_crossing/java/Solution1496_PathCrossing_Approach1Test.java)
- [`Solution1496_PathCrossing_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1496_path_crossing/java/Solution1496_PathCrossing_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
