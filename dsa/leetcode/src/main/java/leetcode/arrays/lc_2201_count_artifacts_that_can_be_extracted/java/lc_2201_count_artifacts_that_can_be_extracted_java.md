<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2201 — Count Artifacts That Can Be Extracted

### *Arrays, Hashing & Greedy · Array, Hash Table, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2201** | 🟡 Medium | Array, Hash Table, Simulation | [`Solution2201_CountArtifactsThatCanBeExtracted.java`](./Solution2201_CountArtifactsThatCanBeExtracted.java) | [Open Problem](https://leetcode.com/problems/count-artifacts-that-can-be-extracted/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `n x n` **0-indexed** grid with some artifacts buried in it. You are given the integer `n` and a **0-indexed** 2D integer array `artifacts` describing the positions of the rectangular artifacts where `artifacts[i] = [r1_i, c1_i, r2_i, c2_i]` denotes that the `i^th` artifact is buried in the subgrid where:

  * `(r1_i, c1_i)` is the coordinate of the **top-left** cell of the `i^th` artifact and
  * `(r2_i, c2_i)` is the coordinate of the **bottom-right** cell of the `i^th` artifact.



You will excavate some cells of the grid and remove all the mud from them. If the cell has a part of an artifact buried underneath, it will be uncovered. If all the parts of an artifact are uncovered, you can extract it.

Given a **0-indexed** 2D integer array `dig` where `dig[i] = [r_i, c_i]` indicates that you will excavate the cell `(r_i, c_i)`, return _the number of artifacts that you can extract_.

The test cases are generated such that:

  * No two artifacts overlap.
  * Each artifact only covers at most `4` cells.
  * The entries of `dig` are unique.



**Example 1:**

![](./images/lc_2201_count_artifacts_that_can_be_extracted_img1.jpg)
    
    
    **Input:** n = 2, artifacts = [[0,0,0,0],[0,1,1,1]], dig = [[0,0],[0,1]]
    **Output:** 1
    **Explanation:** 
    The different colors represent different artifacts. Excavated cells are labeled with a 'D' in the grid.
    There is 1 artifact that can be extracted, namely the red artifact.
    The blue artifact has one part in cell (1,1) which remains uncovered, so we cannot extract it.
    Thus, we return 1.
    

**Example 2:**

![](./images/lc_2201_count_artifacts_that_can_be_extracted_img2.jpg)
    
    
    **Input:** n = 2, artifacts = [[0,0,0,0],[0,1,1,1]], dig = [[0,0],[0,1],[1,1]]
    **Output:** 2
    **Explanation:** Both the red and blue artifacts have all parts uncovered (labeled with a 'D') and can be extracted, so we return 2. 
    

**Constraints:**

  * `1 <= n <= 1000`
  * `1 <= artifacts.length, dig.length <= min(n^2, 10^5)`
  * `artifacts[i].length == 4`
  * `dig[i].length == 2`
  * `0 <= r1_i, c1_i, r2_i, c2_i, r_i, c_i <= n - 1`
  * `r1_i <= r2_i`
  * `c1_i <= c2_i`
  * No two artifacts will overlap.
  * The number of cells covered by an artifact is **at most** `4`.
  * The entries of `dig` are unique.

---

## ☕ Java Solutions

### 💡 Approach 1: EASIEST JAVA SOLUTION!!! — [`Solution2201_CountArtifactsThatCanBeExtracted.java`](./Solution2201_CountArtifactsThatCanBeExtracted.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-artifacts-that-can-be-extracted/solutions/8373476/)_

```java
import java.util.*;

public class Solution2201_CountArtifactsThatCanBeExtracted {
    public int digArtifacts(int n, int[][] artifacts, int[][] dig) {
        boolean grid[][]=new boolean[n][n];
        int m = dig.length;
        for(int i=0;i<m;i++)
            {
                int x = dig[i][0];
                int y = dig[i][1];
                grid[x][y]=true;
            }
        int ans=0;
        for(int arr[] : artifacts)
            {
                ans+=recur(grid,n,arr);
            }
        return ans;
    }
    static int recur(boolean grid[][],int n,int arr[])
    {
            for(int i=arr[0];i<=arr[2];i++)
                {
                    for(int j=arr[1];j<=arr[3];j++)
                        {
                            if(!grid[i][j])return 0;
                        }
                }
        return 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2201_CountArtifactsThatCanBeExtractedTest.java`](../../../../../../test/java/leetcode/arrays/lc_2201_count_artifacts_that_can_be_extracted/java/Solution2201_CountArtifactsThatCanBeExtractedTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
