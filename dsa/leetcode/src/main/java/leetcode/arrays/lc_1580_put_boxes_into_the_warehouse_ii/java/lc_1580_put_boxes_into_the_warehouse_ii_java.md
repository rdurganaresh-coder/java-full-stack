<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1580 — Put Boxes Into the Warehouse II

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1580** | 🟡 Medium | Array, Greedy, Sorting | [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach1.java`](./Solution1580_PutBoxesIntoTheWarehouseIi_Approach1.java) · [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach2.java`](./Solution1580_PutBoxesIntoTheWarehouseIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/put-boxes-into-the-warehouse-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/put-boxes-into-the-warehouse-ii/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach1.java`](./Solution1580_PutBoxesIntoTheWarehouseIi_Approach1.java)

```java
import java.util.*;

public class Solution1580_PutBoxesIntoTheWarehouseIi_Approach1 {

    public int maxBoxesInWarehouse(int[] boxes, int[] warehouse) {
        int n = warehouse.length;
        int minHeight = Integer.MAX_VALUE;
        int[] effectiveHeights = new int[n];

        // Preprocess the height of the warehouse rooms to
        // get usable heights from the left end
        for (int i = 0; i < n; ++i) {
            minHeight = Math.min(minHeight, warehouse[i]);
            effectiveHeights[i] = minHeight;
        }

        minHeight = Integer.MAX_VALUE;
        // Update the effective heights considering the right end
        for (int i = n - 1; i >= 0; --i) {
            minHeight = Math.min(minHeight, warehouse[i]);
            effectiveHeights[i] = Math.max(effectiveHeights[i], minHeight);
        }

        // Sort the effective heights of the warehouse rooms
        Arrays.sort(effectiveHeights);
        // Sort the boxes by height
        Arrays.sort(boxes);

        int count = 0;
        int boxIndex = 0;
        // Try to place each box in the warehouse from
        // the smallest room to the largest
        for (int i = 0; i < n; ++i) {
            if (
                boxIndex < boxes.length &&
                boxes[boxIndex] <= effectiveHeights[i]
            ) {
                // Place the box and move to the next one
                ++count;
                ++boxIndex;
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach2.java`](./Solution1580_PutBoxesIntoTheWarehouseIi_Approach2.java)

```java
import java.util.*;

public class Solution1580_PutBoxesIntoTheWarehouseIi_Approach2 {

    public int maxBoxesInWarehouse(int[] boxes, int[] warehouse) {
        int warehouseSize = warehouse.length;

        // Sort the boxes by height
        Arrays.sort(boxes);

        int leftIndex = 0;
        int rightIndex = warehouseSize - 1;
        int boxCount = 0;
        int boxIndex = boxes.length - 1;

        // Iterate through the boxes from largest to smallest
        while (leftIndex <= rightIndex && boxIndex >= 0) {
            // Check if the current box can fit in the leftmost available room
            if (boxes[boxIndex] <= warehouse[leftIndex]) {
                boxCount++;
                leftIndex++;
                // Check if the current box can fit in the rightmost available room
            } else if (boxes[boxIndex] <= warehouse[rightIndex]) {
                boxCount++;
                rightIndex--;
            }
            boxIndex--;
        }

        return boxCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1580_put_boxes_into_the_warehouse_ii/java/Solution1580_PutBoxesIntoTheWarehouseIi_Approach1Test.java)
- [`Solution1580_PutBoxesIntoTheWarehouseIi_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1580_put_boxes_into_the_warehouse_ii/java/Solution1580_PutBoxesIntoTheWarehouseIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
