<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2607 — Make K-Subarray Sums Equal

### *Bit Manipulation & Math · Array, Math, Greedy, Sorting, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2607** | 🟡 Medium | Array, Math, Greedy, Sorting, Number Theory | [`Solution2607_MakeKSubarraySumsEqual_Approach1.java`](./Solution2607_MakeKSubarraySumsEqual_Approach1.java) · [`Solution2607_MakeKSubarraySumsEqual_Approach2.java`](./Solution2607_MakeKSubarraySumsEqual_Approach2.java) | [Open Problem](https://leetcode.com/problems/make-k-subarray-sums-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `arr` and an integer `k`. The array `arr` is circular. In other words, the first element of the array is the next element of the last element, and the last element of the array is the previous element of the first element.

You can do the following operation any number of times:

  * Pick any element from `arr` and increase or decrease it by `1`.



Return _the minimum number of operations such that the sum of each**subarray** of length _`k` _is equal_.

A **subarray** is a contiguous part of the array.

**Example 1:**
    
    
    **Input:** arr = [1,4,1,3], k = 2
    **Output:** 1
    **Explanation:** we can do one operation on index 1 to make its value equal to 3.
    The array after the operation is [1,3,1,3]
    - Subarray starts at index 0 is [1, 3], and its sum is 4 
    - Subarray starts at index 1 is [3, 1], and its sum is 4 
    - Subarray starts at index 2 is [1, 3], and its sum is 4 
    - Subarray starts at index 3 is [3, 1], and its sum is 4 
    

**Example 2:**
    
    
    **Input:** arr = [2,5,5,7], k = 3
    **Output:** 5
    **Explanation:** we can do three operations on index 0 to make its value equal to 5 and two operations on index 3 to make its value equal to 5.
    The array after the operations is [5,5,5,5]
    - Subarray starts at index 0 is [5, 5, 5], and its sum is 15
    - Subarray starts at index 1 is [5, 5, 5], and its sum is 15
    - Subarray starts at index 2 is [5, 5, 5], and its sum is 15
    - Subarray starts at index 3 is [5, 5, 5], and its sum is 15 
    

**Constraints:**

  * `1 <= k <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy to understand | DSU + Median | Group Connected Indices | O(n log n) | Java — [`Solution2607_MakeKSubarraySumsEqual_Approach1.java`](./Solution2607_MakeKSubarraySumsEqual_Approach1.java)

#### 📝 Explanation

**Intuition**

If every circular subarray of length `k` has the same sum, then comparing two consecutive subarrays gives a useful observation.

Let:

- `sum(i ... i + k - 1) = X`
- `sum(i + 1 ... i + k) = X`

Subtracting these equations cancels all common elements, leaving:

`arr[i] = arr[(i + k) % n]`

This means indices connected by repeatedly jumping `k` positions in the circular array must have the same value. We can model these relationships as connected components using Disjoint Set Union (DSU).

Once the components are formed, all values inside a component must become equal. The minimum number of operations is obtained by converting every value in the component to its median.

**Approach**

1. Create a DSU of size `n`.
2. For every index `i`, union `i` with `(i + k) % n`.
3. Group array values according to their DSU parent.
4. For each component:
   - Sort its values.
   - Choose the median.
   - Add the absolute difference of every value from the median.
5. Return the total cost.

**Complexity**

- **Time complexity:** `O(n log n)`
  - DSU operations take nearly constant time.
  - Sorting all components dominates the complexity.

- **Space complexity:** `O(n)`
  - DSU and the HashMap storing component values require linear extra space.

_Explanation source: [original post](https://leetcode.com/problems/make-k-subarray-sums-equal/solutions/8421216/)_

```java
import java.util.*;

class DSU{
    List<Integer> par=new ArrayList<>();
    List<Integer> size=new ArrayList<>();

    DSU(int n){
        for(int i=0;i<n;i++){
            par.add(i);
            size.add(1);
        }
    }
    int findUlp(int node){
        if(par.get(node)==node) return node;
        int ulp=findUlp(par.get(node));
        par.set(node,ulp);
        return par.get(node);
    }
    void unionBySize(int u,int v){
        int ulp_u=findUlp(u);
        int ulp_v=findUlp(v);
        if(ulp_u==ulp_v) return;
        else if(size.get(ulp_u)<size.get(ulp_v)){
            size.set(ulp_v,size.get(ulp_u)+size.get(ulp_v));
            par.set(ulp_u,ulp_v);
        }
        else{
            size.set(ulp_u,size.get(ulp_u)+size.get(ulp_v));
            par.set(ulp_v,ulp_u);
        }
    }
}
public class Solution2607_MakeKSubarraySumsEqual_Approach1 {
    public long makeSubKSumEqual(int[] arr, int k) {
        int n=arr.length;
        DSU ds=new DSU(n);
        for(int i=0;i<n;i++){
            int u=i,v=(i+k)%n;
            ds.unionBySize(u,v);
        }
        HashMap<Integer,List<Integer>> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int ulp=ds.findUlp(i);
            List<Integer> li=mp.get(ulp);
            mp.computeIfAbsent(ulp, x -> new ArrayList<>()).add(arr[i]);
        }
        long ans=0;
        for(Map.Entry<Integer,List<Integer>> e: mp.entrySet()){
            List<Integer> values=e.getValue();
            Collections.sort(values);
            int size=values.size();
            int mid=values.get(size/2);
            long cost=0;
            for(int i=0;i<size;i++){
                cost+=Math.abs(values.get(i)-mid);
            }
            ans+=cost;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Easy & Simple JAVA Solution — [`Solution2607_MakeKSubarraySumsEqual_Approach2.java`](./Solution2607_MakeKSubarraySumsEqual_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n*logn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/make-k-subarray-sums-equal/solutions/7438423/)_

```java
import java.util.*;

public class Solution2607_MakeKSubarraySumsEqual_Approach2 {
    public long makeSubKSumEqual(int[] arr, int k) {
        long opr=0;
        boolean visited[] = new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            if(visited[i]){
                continue;
            }
            List<Integer>list = new ArrayList<>();

            int j=i;
            while(!visited[j]){
                list.add(arr[j]);
                visited[j]=true;
                j = (j+k)%arr.length;
            }

            Collections.sort(list);
            int median = list.get(list.size()/2);

            for(int h : list){
                opr+=Math.abs(h-median);
            }
        }

        return opr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2607_MakeKSubarraySumsEqual_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2607_make_k_subarray_sums_equal/java/Solution2607_MakeKSubarraySumsEqual_Approach1Test.java)
- [`Solution2607_MakeKSubarraySumsEqual_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2607_make_k_subarray_sums_equal/java/Solution2607_MakeKSubarraySumsEqual_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
