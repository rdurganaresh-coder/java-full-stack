<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1409 — Queries on a Permutation With Key

### *Trees & Tries · Array, Binary Indexed Tree, Simulation, Sqrt Decomposition*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1409** | 🟡 Medium | Array, Binary Indexed Tree, Simulation, Sqrt Decomposition | [`Solution1409_QueriesOnAPermutationWithKey_Approach1.java`](./Solution1409_QueriesOnAPermutationWithKey_Approach1.java) · [`Solution1409_QueriesOnAPermutationWithKey_Approach2.java`](./Solution1409_QueriesOnAPermutationWithKey_Approach2.java) | [Open Problem](https://leetcode.com/problems/queries-on-a-permutation-with-key/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `queries` of positive integers between `1` and `m`, you have to process all `queries[i]` (from `i=0` to `i=queries.length-1`) according to the following rules:

  * In the beginning, you have the permutation `P=[1,2,3,...,m]`.
  * For the current `i`, find the position of `queries[i]` in the permutation `P` (**indexing from 0**) and then move this at the beginning of the permutation `P`. Notice that the position of `queries[i]` in `P` is the result for `queries[i]`.



Return an array containing the result for the given `queries`.

**Example 1:**
    
    
    **Input:** queries = [3,1,2,1], m = 5
    **Output:** [2,1,2,1] 
    **Explanation:** The queries are processed as follow: 
    For i=0: queries[i]=3, P=[1,2,3,4,5], position of 3 in P is **2** , then we move 3 to the beginning of P resulting in P=[3,1,2,4,5]. 
    For i=1: queries[i]=1, P=[3,1,2,4,5], position of 1 in P is **1** , then we move 1 to the beginning of P resulting in P=[1,3,2,4,5]. 
    For i=2: queries[i]=2, P=[1,3,2,4,5], position of 2 in P is **2** , then we move 2 to the beginning of P resulting in P=[2,1,3,4,5]. 
    For i=3: queries[i]=1, P=[2,1,3,4,5], position of 1 in P is **1** , then we move 1 to the beginning of P resulting in P=[1,2,3,4,5]. 
    Therefore, the array containing the result is [2,1,2,1].  
    

**Example 2:**
    
    
    **Input:** queries = [4,1,2,2], m = 4
    **Output:** [3,1,2,0]
    

**Example 3:**
    
    
    **Input:** queries = [7,5,5,8,3], m = 8
    **Output:** [6,5,0,7,5]
    

**Constraints:**

  * `1 <= m <= 10^3`
  * `1 <= queries.length <= m`
  * `1 <= queries[i] <= m`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy & Simple JAVA Solution — [`Solution1409_QueriesOnAPermutationWithKey_Approach1.java`](./Solution1409_QueriesOnAPermutationWithKey_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(q*m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(m+q)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/queries-on-a-permutation-with-key/solutions/8505612/)_

```java
import java.util.*;

public class Solution1409_QueriesOnAPermutationWithKey_Approach1 {
    public int[] processQueries(int[] queries, int m) {
        int ans[] = new int[queries.length];

        List<Integer>list=new ArrayList<>();
        for(int i=1;i<=m;i++){
            list.add(i);
        }

        for(int i=0;i<queries.length;i++){
            int idx = list.indexOf(queries[i]);

            ans[i] = idx;
            
            list.remove(idx);
            list.add(0,queries[i]);
        }  

        return ans;
    }
}
```

### 💡 Approach 2: Easy java solution using 2 pointers  — [`Solution1409_QueriesOnAPermutationWithKey_Approach2.java`](./Solution1409_QueriesOnAPermutationWithKey_Approach2.java)

#### 📝 Explanation

**Intuition**

We need to simulate a permutation of `[1, 2, ..., m]` and for each query, find the current position of that value, then move it to the front (like a move-to-front cache). Since m and queries.length are small, a simple array with linear search and linear shift is fast enough.

**Approach**

- Keep an array `P` initialized as `[1, 2, ..., m]`.
- For each query `q`:
  - Linearly search `P` for `q`, get its index `s`.
  - Add `s` to the result list.
  - Shift all elements from index `0` to `s-1` one step right, and place `q` at index `0`.
- Return the result list.

**Complexity**

- Time complexity: $$O(n \times m)$$

- Space complexity: $$O(m + n)$$

_Explanation source: [original post](https://leetcode.com/problems/queries-on-a-permutation-with-key/solutions/8397390/)_

```java
import java.util.*;

public class Solution1409_QueriesOnAPermutationWithKey_Approach2 {
    public int[] processQueries(int[] queries, int m) {
        int ans[] = new int[m];
        int list[] = new int[queries.length];
        for(int i = 0; i < m; i++){
            ans[i] = i + 1;
        }

        for(int i = 0; i < queries.length; i++){
            int q = queries[i];
            int s = search(ans, q);
            list[i] = s;
            move(ans, s);
        }
        return list;
    }

    static void move(int[] P, int first){
        if(first == 0) return;

        for(int i = first; i >= 1; i--){
            int temp = P[i];
            P[i] = P[i-1];
            P[i-1] = temp;
        }
    }

    static int search(int[] P, int t){
        for(int i = 0; i < P.length; i++){
            if(P[i] == t) return i;
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1409_QueriesOnAPermutationWithKey_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1409_queries_on_a_permutation_with_key/java/Solution1409_QueriesOnAPermutationWithKey_Approach1Test.java)
- [`Solution1409_QueriesOnAPermutationWithKey_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1409_queries_on_a_permutation_with_key/java/Solution1409_QueriesOnAPermutationWithKey_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
