<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1090 — Largest Values From Labels

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1090** | 🟡 Medium | Array, Hash Table, Greedy, Sorting, Counting | [`Solution1090_LargestValuesFromLabels_Approach1.java`](./Solution1090_LargestValuesFromLabels_Approach1.java) · [`Solution1090_LargestValuesFromLabels_Approach2.java`](./Solution1090_LargestValuesFromLabels_Approach2.java) · [`Solution1090_LargestValuesFromLabels_Approach3.java`](./Solution1090_LargestValuesFromLabels_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-values-from-labels/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `n` item's value and label as two integer arrays `values` and `labels`. You are also given two integers `numWanted` and `useLimit`.

Your task is to find a subset of items with the **maximum sum** of their values such that:

  * The number of items is **at most** `numWanted`.
  * The number of items with the same label is **at most** `useLimit`.



Return the maximum sum.

**Example 1:**

**Input:** values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1

**Output:** 9

**Explanation:**

The subset chosen is the first, third, and fifth items with the sum of values 5 + 3 + 1.

**Example 2:**

**Input:** values = [5,4,3,2,1], labels = [1,3,3,3,2], numWanted = 3, useLimit = 2

**Output:** 12

**Explanation:**

The subset chosen is the first, second, and third items with the sum of values 5 + 4 + 3.

**Example 3:**

**Input:** values = [9,8,8,7,6], labels = [0,0,0,1,1], numWanted = 3, useLimit = 1

**Output:** 16

**Explanation:**

The subset chosen is the first and fourth items with the sum of values 9 + 7.

**Constraints:**

  * `n == values.length == labels.length`
  * `1 <= n <= 2 * 10^4`
  * `0 <= values[i], labels[i] <= 2 * 10^4`
  * `1 <= numWanted, useLimit <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: EASIEST JAVA SOLUTION!!! — [`Solution1090_LargestValuesFromLabels_Approach1.java`](./Solution1090_LargestValuesFromLabels_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-values-from-labels/solutions/8372575/)_

```java
import java.util.*;

public class Solution1090_LargestValuesFromLabels_Approach1 {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int n = values.length;
        int arr[][]=new int[n][2];
        int map[]=new int[20001];
        for(int i=0;i<n;i++)
        {
            arr[i][0]=values[i];
            arr[i][1]=labels[i];

            map[labels[i]]++;
        }
        for(int i=0;i<n;i++)
        {
            map[labels[i]]=Math.min(map[labels[i]],useLimit);
        }
        Arrays.sort(arr,(a,b)->(a[0]-b[0]));
        int k = n;
        int sum=0;
        while(--k>=0 && numWanted>0)
        {
            int f = map[arr[k][1]];
            if(f>0)
            {
                sum+=arr[k][0];
                map[arr[k][1]]--;
                numWanted--;
            }
        }
        return sum;
    }
}
```

### 💡 Approach 2: Largest Values from Labels | Frequency map | Greedy | Arrays sort — [`Solution1090_LargestValuesFromLabels_Approach2.java`](./Solution1090_LargestValuesFromLabels_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-values-from-labels/solutions/8035071/)_

```java
import java.util.*;

public class Solution1090_LargestValuesFromLabels_Approach2 {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int m = values.length;
        int[][] mat = new int[m][2];
        int[] map = new int[20001];

        for (int i = 0; i < m; i++) {
            mat[i][0] = values[i]; mat[i][1] = labels[i];

            map[labels[i]]++;
        } 

        boolean[] boo = new boolean[m];
        for (int i = 0; i < m; i++) {
            int f = labels[i];

            if (!boo[i]) {
                map[f] = Math.min(map[f], useLimit);
                boo[i] = true;
            } 
        }

        Arrays.sort(mat, (x, y) -> (x[0] - y[0])); 

        int u = m, sum = 0;
        while ((--u >= 0) && (numWanted > 0)) {
            int f = map[mat[u][1]];

            if (f > 0) {
                sum += mat[u][0];
                numWanted--;
                map[mat[u][1]]--;
            }
        }

        return sum;
    }
}
```

### 💡 Approach 3: Easy Solution using HashTable , PriorityQueue and Oops Concept || JAVA — [`Solution1090_LargestValuesFromLabels_Approach3.java`](./Solution1090_LargestValuesFromLabels_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-values-from-labels/solutions/7226129/)_

```java
import java.util.*;

public class Solution1090_LargestValuesFromLabels_Approach3 {
    class Pair implements Comparable<Pair>{
        int val;
        int lab;
        Pair(int val , int lab){
            this.val = val;
            this.lab = lab;
        }
        @Override
        public int compareTo(Pair p){
            return p.val-this.val;
        }
    }
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int n = values.length;
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i=0;i<n;i++){
            pq.add(new Pair(values[i] , labels[i]));
        }
        HashMap<Integer , Integer> map = new HashMap<>();
        int sum =0 ;
        while(!pq.isEmpty() && numWanted != 0){
            Pair p = pq.poll();
            if(!map.containsKey(p.lab) || map.get(p.lab) < useLimit){
               sum += p.val;
                map.put(p.lab , map.getOrDefault(p.lab , 0)+1);
                numWanted--;
            }
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1090_LargestValuesFromLabels_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1090_largest_values_from_labels/java/Solution1090_LargestValuesFromLabels_Approach1Test.java)
- [`Solution1090_LargestValuesFromLabels_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1090_largest_values_from_labels/java/Solution1090_LargestValuesFromLabels_Approach2Test.java)
- [`Solution1090_LargestValuesFromLabels_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1090_largest_values_from_labels/java/Solution1090_LargestValuesFromLabels_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
