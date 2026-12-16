<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2363 — Merge Similar Items

### *Design & Data Structures · Array, Hash Table, Sorting, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2363** | 🟢 Easy | Array, Hash Table, Sorting, Ordered Set | [`Solution2363_MergeSimilarItems.java`](./Solution2363_MergeSimilarItems.java) | [Open Problem](https://leetcode.com/problems/merge-similar-items/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two 2D integer arrays, `items1` and `items2`, representing two sets of items. Each array `items` has the following properties:

  * `items[i] = [value_i, weight_i]` where `value_i` represents the **value** and `weight_i` represents the **weight** of the `i^th` item.
  * The value of each item in `items` is **unique**.



Return _a 2D integer array_ `ret` _where_ `ret[i] = [value_i, weight_i]`_,_ _with_ `weight_i` _being the**sum of weights** of all items with value_ `value_i`.

**Note:** `ret` should be returned in **ascending** order by value.

**Example 1:**
    
    
    **Input:** items1 = [[1,1],[4,5],[3,8]], items2 = [[3,1],[1,5]]
    **Output:** [[1,6],[3,9],[4,5]]
    **Explanation:** 
    The item with value = 1 occurs in items1 with weight = 1 and in items2 with weight = 5, total weight = 1 + 5 = 6.
    The item with value = 3 occurs in items1 with weight = 8 and in items2 with weight = 1, total weight = 8 + 1 = 9.
    The item with value = 4 occurs in items1 with weight = 5, total weight = 5.  
    Therefore, we return [[1,6],[3,9],[4,5]].
    

**Example 2:**
    
    
    **Input:** items1 = [[1,1],[3,2],[2,3]], items2 = [[2,1],[3,2],[1,3]]
    **Output:** [[1,4],[2,4],[3,4]]
    **Explanation:** 
    The item with value = 1 occurs in items1 with weight = 1 and in items2 with weight = 3, total weight = 1 + 3 = 4.
    The item with value = 2 occurs in items1 with weight = 3 and in items2 with weight = 1, total weight = 3 + 1 = 4.
    The item with value = 3 occurs in items1 with weight = 2 and in items2 with weight = 2, total weight = 2 + 2 = 4.
    Therefore, we return [[1,4],[2,4],[3,4]].

**Example 3:**
    
    
    **Input:** items1 = [[1,3],[2,2]], items2 = [[7,1],[2,2],[1,4]]
    **Output:** [[1,7],[2,4],[7,1]]
    **Explanation:** The item with value = 1 occurs in items1 with weight = 3 and in items2 with weight = 4, total weight = 3 + 4 = 7. 
    The item with value = 2 occurs in items1 with weight = 2 and in items2 with weight = 2, total weight = 2 + 2 = 4. 
    The item with value = 7 occurs in items2 with weight = 1, total weight = 1.
    Therefore, we return [[1,7],[2,4],[7,1]].
    

**Constraints:**

  * `1 <= items1.length, items2.length <= 1000`
  * `items1[i].length == items2[i].length == 2`
  * `1 <= value_i, weight_i <= 1000`
  * Each `value_i` in `items1` is **unique**.
  * Each `value_i` in `items2` is **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: 3 Solutions:- Brute | Better | Optimal [NO NEED TO SORT] — [`Solution2363_MergeSimilarItems.java`](./Solution2363_MergeSimilarItems.java)

#### 📝 Explanation

**Method 1: Brute Approch**

**Complexity**

- Time complexity: O((n + m)²)
- Space complexity: O(k) where k <= m + n
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Method 2: Better Approch**

**Complexity**

- Time complexity: O((n + m) log (n + m))
- Space complexity: O(n + m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Method 3: Most optimal**

**Complexity**

- Time complexity: O(n + m)
- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/merge-similar-items/solutions/7558799/)_

```java
import java.util.*;

public class Solution2363_MergeSimilarItems {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        List<List<Integer>> list = new ArrayList<>();
        
        for(int[] element : items1) {
            int val = element[0];
            int weight = element[1];
            list.add(new ArrayList<>(Arrays.asList(val, weight)));
        }

        for(int[] element : items2) {
            int val = element[0];
            int weight = element[1];
            boolean flag = false;

            for(List<Integer> l : list) {
                if(l.get(0).equals(val)) {
                    l.set(1, l.get(1) + weight);
                    flag = true;
                    break;
                }
            }

            if(!flag) {
                list.add(new ArrayList<>(Arrays.asList(val, weight)));
            }
        }

        Collections.sort(list, 
            new Comparator<List<Integer>>() {
                public int compare(List<Integer> l1, List<Integer> l2) {
                    return l1.get(0) - l2.get(0);
                }
            }
        );
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2363_MergeSimilarItemsTest.java`](../../../../../../test/java/leetcode/design/lc_2363_merge_similar_items/java/Solution2363_MergeSimilarItemsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
