<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #952 — Largest Component Size by Common Factor

### *Bit Manipulation & Math · Array, Hash Table, Math, Union-Find, Number Theory, Prime Factorization*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#952** | 🔴 Hard | Array, Hash Table, Math, Union-Find, Number Theory, Prime Factorization | [`Solution0952_LargestComponentSizeByCommonFactor_Approach1.java`](./Solution0952_LargestComponentSizeByCommonFactor_Approach1.java) · [`Solution0952_LargestComponentSizeByCommonFactor_Approach2.java`](./Solution0952_LargestComponentSizeByCommonFactor_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-component-size-by-common-factor/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array of unique positive integers `nums`. Consider the following graph:

  * There are `nums.length` nodes, labeled `nums[0]` to `nums[nums.length - 1]`,
  * There is an undirected edge between `nums[i]` and `nums[j]` if `nums[i]` and `nums[j]` share a common factor greater than `1`.



Return _the size of the largest connected component in the graph_.

**Example 1:**

![](./images/lc_0952_largest_component_size_by_common_factor_img1.png)
    
    
    **Input:** nums = [4,6,15,35]
    **Output:** 4
    

**Example 2:**

![](./images/lc_0952_largest_component_size_by_common_factor_img2.png)
    
    
    **Input:** nums = [20,50,9,63]
    **Output:** 2
    

**Example 3:**

![](./images/lc_0952_largest_component_size_by_common_factor_img3.png)
    
    
    **Input:** nums = [2,3,6,7,4,12,21,39]
    **Output:** 8
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i] <= 10^5`
  * All the values of `nums` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Largest Component Size by Common Factor — [`Solution0952_LargestComponentSizeByCommonFactor_Approach1.java`](./Solution0952_LargestComponentSizeByCommonFactor_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-component-size-by-common-factor/solutions/8445502/)_

```java
import java.util.*;

public class Solution0952_LargestComponentSizeByCommonFactor_Approach1 {
    public int largestComponentSize(int[] nums) {
        int max = 100001;
        DSU dsu = new DSU(max);

        for (int num : nums) {
            // Factorization
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    dsu.union(num, i);
                    dsu.union(num, num / i);
                }
            }
        }

        // Count components
        Map<Integer, Integer> count = new HashMap<>();
        int maxSize = 0;

        for (int num : nums) {
            int root = dsu.find(num);
            count.put(root, count.getOrDefault(root, 0) + 1);
            maxSize = Math.max(maxSize, count.get(root));
        }

        return maxSize;
    }
}

class DSU {
    int[] parent;

    public DSU(int size) {
        parent = new int[size];
        for (int i = 0; i < size; i++) {
            parent[i] = i;
        }
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // path compression
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);
        if (pa != pb) {
            parent[pa] = pb;
        }
    }
}
```

### 💡 Approach 2: Prime Factorization + Union Find (Union by Rank + Record Size[] + Path Compression)  — [`Solution0952_LargestComponentSizeByCommonFactor_Approach2.java`](./Solution0952_LargestComponentSizeByCommonFactor_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/largest-component-size-by-common-factor/solutions/7649482/)_

```java
import java.util.*;

public class Solution0952_LargestComponentSizeByCommonFactor_Approach2 {
    public int largestComponentSize(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>(); // Map<factor, Index>: nums[Index] has this factor

        UF uf = new UF(nums.length);
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            for (int fac = 2; fac * fac <= num; fac++) {
                if (num % fac != 0) continue;

                // fac is a factor of num
                // case 1: Union
                if (map.containsKey(fac)) {
                    uf.union(i, map.get(fac));
                }
                // case 2: found new prime factor
                else map.put(fac, i);

                // remove remaing fac of num
                while (num % fac == 0 && num > 0)
                    num /= fac;
            }

            // IMPORTANT! 
            // => can have remaining factor || nums[i] itself is a prime.
            // => prime factor can NOT be 1! Otherwise all nodes are connected.
            if (num > 1) {
                // case 1: Union
                if (map.containsKey(num)) {
                    uf.union(i, map.get(num));
                }
                // case 2: found new prime factor
                else map.put(num, i);
            }
        }

        return uf.maxSize;
    }
}

class UF {
    private int[] lead;
    private int[] size;
    private int[] rank;
    public int maxSize;
    
    public UF(int n) {
        lead = new int[n];
        size = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            lead[i] = i;
            size[i] = 1;
            maxSize = 1;
        }
    }

    private int find(int a) {
        return lead[a] = (lead[a] == a) ? a : find(lead[a]);
    }

    public void union(int a, int b) {
        int atopLead = find(a);
        int btopLead = find(b);
        if (atopLead == btopLead) return;

        // case 1: a's Union joins b's Union
        if (rank[atopLead] < rank[btopLead]) {
            lead[atopLead] = btopLead;
            size[btopLead] += size[atopLead];
            this.maxSize = Math.max(this.maxSize, size[btopLead]);
        }

        // case 2: b's Union joins a's Union
        else {
            lead[btopLead] = atopLead;
            size[atopLead] += size[btopLead];
            this.maxSize = Math.max(this.maxSize, size[atopLead]);
        }

        if (rank[atopLead] == rank[btopLead]) 
            rank[atopLead]++; // b's Union joins a's Union
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0952_LargestComponentSizeByCommonFactor_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0952_largest_component_size_by_common_factor/java/Solution0952_LargestComponentSizeByCommonFactor_Approach1Test.java)
- [`Solution0952_LargestComponentSizeByCommonFactor_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0952_largest_component_size_by_common_factor/java/Solution0952_LargestComponentSizeByCommonFactor_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
