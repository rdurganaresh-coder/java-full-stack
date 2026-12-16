<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #666 — Path Sum IV

### *Trees & Tries · Array, Hash Table, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#666** | 🟡 Medium | Array, Hash Table, Tree, Depth-First Search, Binary Tree | [`Solution0666_PathSumIv_Approach1.java`](./Solution0666_PathSumIv_Approach1.java) · [`Solution0666_PathSumIv_Approach2.java`](./Solution0666_PathSumIv_Approach2.java) | [Open Problem](https://leetcode.com/problems/path-sum-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/path-sum-iv/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0666_PathSumIv_Approach1.java`](./Solution0666_PathSumIv_Approach1.java)

```java
import java.util.*;

public class Solution0666_PathSumIv_Approach1 {

    Map<Integer, Integer> map = new HashMap<>();

    public int pathSum(int[] nums) {
        // Store the data in a hashmap, with the coordinates as the key and the
        // node value as the value
        for (int num : nums) {
            int key = num / 10;
            int value = num % 10;
            map.put(key, value);
        }

        return dfs(nums[0] / 10, 0);
    }

    private int dfs(int root, int preSum) {
        // Find the level and position values from the coordinates
        int level = root / 10;
        int pos = root % 10;

        //the left child and right child position in the tree
        int left = (level + 1) * 10 + pos * 2 - 1;
        int right = (level + 1) * 10 + pos * 2;
        int currSum = preSum + map.get(root);

        // If the node is a leaf node, return its root to leaf path sum.
        if (!map.containsKey(left) && !map.containsKey(right)) {
            return currSum;
        }

        // Otherwise iterate through the left and right children recursively
        // using depth first search
        int leftSum = map.containsKey(left) ? dfs(left, currSum) : 0;
        int rightSum = map.containsKey(right) ? dfs(right, currSum) : 0;

        //return the total path sum of the tree rooted at the current node
        return leftSum + rightSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0666_PathSumIv_Approach2.java`](./Solution0666_PathSumIv_Approach2.java)

```java
import java.util.*;

public class Solution0666_PathSumIv_Approach2 {

    public int pathSum(int[] nums) {
        // Store the node values in a hashmap, using coordinates as the key.
        Map<Integer, Integer> map = new HashMap<>();
        for (int element : nums) {
            int coordinates = element / 10;
            int value = element % 10;
            map.put(coordinates, value);
        }

        // Initialize the BFS queue and start with the root node.
        Queue<Pair<Integer, Integer>> q = new LinkedList<>();
        int totalSum = 0;

        int rootCoordinates = nums[0] / 10;
        q.add(
            new Pair<Integer, Integer>(
                rootCoordinates,
                map.get(rootCoordinates)
            )
        );

        while (!q.isEmpty()) {
            Pair<Integer, Integer> current = q.poll();
            int coordinates = current.getKey();
            int currentSum = current.getValue();
            int level = coordinates / 10;
            int position = coordinates % 10;

            // Find the left and right child coordinates.
            int left = (level + 1) * 10 + position * 2 - 1;
            int right = (level + 1) * 10 + position * 2;

            // If it's a leaf node (no left and right children), add currentSum to totalSum.
            if (!map.containsKey(left) && !map.containsKey(right)) {
                totalSum += currentSum;
            }

            // Add the left child to the queue if it exists.
            if (map.containsKey(left)) {
                q.add(
                    new Pair<Integer, Integer>(left, currentSum + map.get(left))
                );
            }

            // Add the right child to the queue if it exists.
            if (map.containsKey(right)) {
                q.add(
                    new Pair<Integer, Integer>(
                        right,
                        currentSum + map.get(right)
                    )
                );
            }
        }

        return totalSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0666_PathSumIv_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0666_path_sum_iv/java/Solution0666_PathSumIv_Approach1Test.java)
- [`Solution0666_PathSumIv_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0666_path_sum_iv/java/Solution0666_PathSumIv_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
