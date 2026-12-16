<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #832 — Flipping an Image

### *Sliding Window & Two Pointers · Array, Two Pointers, Bit Manipulation, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#832** | 🟢 Easy | Array, Two Pointers, Bit Manipulation, Matrix, Simulation | [`Solution0832_FlippingAnImage_Approach1.java`](./Solution0832_FlippingAnImage_Approach1.java) · [`Solution0832_FlippingAnImage_Approach2.java`](./Solution0832_FlippingAnImage_Approach2.java) | [Open Problem](https://leetcode.com/problems/flipping-an-image/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `n x n` binary matrix `image`, flip the image **horizontally** , then invert it, and return _the resulting image_.

To flip an image horizontally means that each row of the image is reversed.

  * For example, flipping `[1,1,0]` horizontally results in `[0,1,1]`.



To invert an image means that each `0` is replaced by `1`, and each `1` is replaced by `0`.

  * For example, inverting `[0,1,1]` results in `[1,0,0]`.



**Example 1:**
    
    
    **Input:** image = [[1,1,0],[1,0,1],[0,0,0]]
    **Output:** [[1,0,0],[0,1,0],[1,1,1]]
    **Explanation:** First reverse each row: [[0,1,1],[1,0,1],[0,0,0]].
    Then, invert the image: [[1,0,0],[0,1,0],[1,1,1]]
    

**Example 2:**
    
    
    **Input:** image = [[1,1,0,0],[1,0,0,1],[0,1,1,1],[1,0,1,0]]
    **Output:** [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
    **Explanation:** First reverse each row: [[0,0,1,1],[1,0,0,1],[1,1,1,0],[0,1,0,1]].
    Then invert the image: [[1,1,0,0],[0,1,1,0],[0,0,0,1],[1,0,1,0]]
    

**Constraints:**

  * `n == image.length`
  * `n == image[i].length`
  * `1 <= n <= 20`
  * `images[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0832_FlippingAnImage_Approach1.java`](./Solution0832_FlippingAnImage_Approach1.java)

```java
import java.util.*;

public class Solution0832_FlippingAnImage_Approach1 {
    public int[][] flipAndInvertImage(int[][] A) {
        int C = A[0].length;
        for (int[] row: A)
            for (int i = 0; i < (C + 1) / 2; ++i) {
                int tmp = row[i] ^ 1;
                row[i] = row[C - 1 - i] ^ 1;
                row[C - 1 - i] = tmp;
            }

        return A;
    }
}
```

### 💡 Approach 2: In-Place | Beats 100% | 0ms | Beginner Friendly!! 🔥🔥🔥 | Simple Solution — [`Solution0832_FlippingAnImage_Approach2.java`](./Solution0832_FlippingAnImage_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Each row needs to be flipped horizontally and then inverted. Instead of doing two separate passes, we can flip and invert in one pass for better efficiency.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Traverse each row of the image.
- Use two pointers: start from both ends of the row.
- Swap elements while also inverting (0 → 1, 1 → 0).
- If both pointers point to the same element, just invert it.
- Return the modified image.
**Complexity**

- Time complexity: **$$O(n²)$$**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **$$O(1)$$**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/flipping-an-image/solutions/7030023/)_

```java
import java.util.*;

public class Solution0832_FlippingAnImage_Approach2 
{
    public static void flip(int[] arr) 
    {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) 
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    public int[][] flipAndInvertImage(int[][] image) 
    {
        int n = image.length;
        for(int i=0;i<n;i++)
        {   
            flip(image[i]); // Flip
            for(int j=0;j<n;j++)
                image[i][j] = (image[i][j] == 1) ? 0 : 1; // Invert
        }   
        return image;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0832_FlippingAnImage_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0832_flipping_an_image/java/Solution0832_FlippingAnImage_Approach1Test.java)
- [`Solution0832_FlippingAnImage_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0832_flipping_an_image/java/Solution0832_FlippingAnImage_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
