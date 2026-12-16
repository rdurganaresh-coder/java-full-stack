<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #118 — Pascal's Triangle

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#118** | 🟢 Easy | Array, Dynamic Programming | [`Solution0118_PascalSTriangle_Approach1.java`](./Solution0118_PascalSTriangle_Approach1.java) · [`Solution0118_PascalSTriangle_Approach2.java`](./Solution0118_PascalSTriangle_Approach2.java) | [Open Problem](https://leetcode.com/problems/pascals-triangle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `numRows`.

Return the first `numRows` of **Pascal's triangle**.

In **Pascal's triangle** , each number is the sum of the two numbers directly above it and the first and last number on each row must be equal to 1, as shown below:

![](./images/lc_0118_pascal_s_triangle_img1.gif)

**Example 1:**
    
    
    **Input:** numRows = 5
    **Output:** [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
    

**Example 2:**
    
    
    **Input:** numRows = 1
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= numRows <= 30`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Bottom-Up Approach | Example Walkthrough | 🔥 Beats 100% | C++ | Py | Java — [`Solution0118_PascalSTriangle_Approach1.java`](./Solution0118_PascalSTriangle_Approach1.java)

#### 📝 Explanation

**🔍 What is Pascal's Triangle?**

Pascal's Triangle is a triangular array where:
* The first and last elements of each row are 1.
* Any internal element is the sum of the two elements directly above it:

**💡 Intuition**

* Each row depends only on the previous row.
* First and last elements are always 1.
*  The triangle grows row-by-row using a simple rule:

    > "**Every cell is the sum of the two cells above it.**"

**🛠️ Approach**

1. Start with an empty 2D vector `pascal`.
2. Loop from `i = 0` to `numRows - 1`:
    * Create a vector `row` of size `i+1` and fill with `1`s.
    * Loop through `j = 1` to `i - 1` (internal elements).
        * Use the rule : `row[j] = pascal[i-1][j-1] + pascal[i-1][j]`
    * Push the row into `pascal`.
3. Return the full triangle.

**🪜 Example Walkthrough**

**🧾 Input**

**🧮 Step-by-step Execution**

**✅ Final Output**

**Upvote Please 👍**

**Complexity**

- Time complexity: O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n^2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated😊😊**

_Explanation source: [original post](https://leetcode.com/problems/pascals-triangle/solutions/7030277/)_

```java
import java.util.*;

public class Solution0118_PascalSTriangle_Approach1 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> pascal = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>(Collections.nCopies(i + 1, 1));
            
            for (int j = 1; j < i; j++) {
                int val = pascal.get(i - 1).get(j - 1) + pascal.get(i - 1).get(j);
                row.set(j, val);
            }
            pascal.add(row);
        }
        return pascal;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0118_PascalSTriangle_Approach2.java`](./Solution0118_PascalSTriangle_Approach2.java)

```java
import java.util.*;

public class Solution0118_PascalSTriangle_Approach2 {
    public List<List<Integer>> generate(int numRows) {
        
        List<List<Integer>> res = new ArrayList<>();
        
        for(int i=0; i<numRows; i++){
            List<Integer> list = new ArrayList<>();
            
            for(int j=0; j<=i; j++){
                if(j>0 && i>0 && res.get(i-1).size()-1>=j){
                    list.add(res.get(i-1).get(j-1)+res.get(i-1).get(j));
                } else{
                    list.add(1);
                }
            }
            res.add(list);
        }
        
        return res;
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0118_PascalSTriangle_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0118_pascal_s_triangle/java/Solution0118_PascalSTriangle_Approach1Test.java)
- [`Solution0118_PascalSTriangle_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0118_pascal_s_triangle/java/Solution0118_PascalSTriangle_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
