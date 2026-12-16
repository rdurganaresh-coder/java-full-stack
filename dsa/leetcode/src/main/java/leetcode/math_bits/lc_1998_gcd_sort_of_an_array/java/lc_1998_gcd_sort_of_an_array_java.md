<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1998 — GCD Sort of an Array

### *Bit Manipulation & Math · Array, Math, Union-Find, Sorting, Number Theory, Prime Factorization, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1998** | 🔴 Hard | Array, Math, Union-Find, Sorting, Number Theory, Prime Factorization, Euclidean Algorithm, Greatest Common Divisor | [`Solution1998_GcdSortOfAnArray_Approach1.java`](./Solution1998_GcdSortOfAnArray_Approach1.java) · [`Solution1998_GcdSortOfAnArray_Approach2.java`](./Solution1998_GcdSortOfAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/gcd-sort-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`, and you can perform the following operation **any** number of times on `nums`:

  * Swap the positions of two elements `nums[i]` and `nums[j]` if `gcd(nums[i], nums[j]) > 1` where `gcd(nums[i], nums[j])` is the **greatest common divisor** of `nums[i]` and `nums[j]`.



Return `true` _if it is possible to sort_`nums` _in**non-decreasing** order using the above swap method, or _`false` _otherwise._

**Example 1:**
    
    
    **Input:** nums = [7,21,3]
    **Output:** true
    **Explanation:** We can sort [7,21,3] by performing the following operations:
    - Swap 7 and 21 because gcd(7,21) = 7. nums = [_**21**_ ,_**7**_ ,3]
    - Swap 21 and 3 because gcd(21,3) = 3. nums = [_**3**_ ,7,_**21**_]
    

**Example 2:**
    
    
    **Input:** nums = [5,2,6,2]
    **Output:** false
    **Explanation:** It is impossible to sort the array because 5 cannot be swapped with any other element.
    

**Example 3:**
    
    
    **Input:** nums = [10,5,9,3,15]
    **Output:** true
    We can sort [10,5,9,3,15] by performing the following operations:
    - Swap 10 and 15 because gcd(10,15) = 5. nums = [_**15**_ ,5,9,3,_**10**_]
    - Swap 15 and 3 because gcd(15,3) = 3. nums = [_**3**_ ,5,9,_**15**_ ,10]
    - Swap 10 and 15 because gcd(10,15) = 5. nums = [3,5,9,_**10**_ ,_**15**_]
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `2 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: GCD Sort Of An Array - Do check this out — [`Solution1998_GcdSortOfAnArray_Approach1.java`](./Solution1998_GcdSortOfAnArray_Approach1.java)

#### 📝 Explanation

**Intuition**

At first this looks like a sorting problem with a strange condition: we can only swap two numbers if their **GCD is greater than 1**.

The key realization is this:
If two numbers share a **common prime factor**, they can be connected (directly or indirectly) through swaps.

That means the array forms **groups (components)** where numbers inside the same group can freely rearrange among themselves.

So the real question becomes:

👉 After grouping elements by shared prime factors, can each group rearrange itself to match the sorted array?

If yes → sorting is possible.
If not → sorting is impossible.

**Approach**

We follow three main steps:

**1️⃣ Build connections using prime factors**

For every number:

* Find its **unique prime factors**.
* Any two indices sharing a prime factor belong to the same connected component.

We build a graph where:

* Nodes = indices
* Edge = they share a prime factor

**2️⃣ Find connected components**

Using DFS, we gather indices that belong to the same component.

Inside a component, we are allowed to freely reorder values.

**3️⃣ Validate each component**

* Create a sorted version of the array.
* For each connected component:

  * Collect original values
  * Collect target (sorted) values at the same indices
  * Sort both lists
  * If they match → this component can be fixed
  * If not → answer is false

If all components pass this check → return true.

**Complexity**

* **Time complexity:**
  Roughly $$O(n \sqrt{max(nums[i])})$$ due to prime factorization and DFS.

* **Space complexity:**
  $$O(n)$$ for graph and visited arrays.

_Explanation source: [original post](https://leetcode.com/problems/gcd-sort-of-an-array/solutions/7571059/)_

```java
import java.util.*;

public class Solution1998_GcdSortOfAnArray_Approach1 {
    public boolean gcdSort(int[] nums) {
        int n = nums.length;

        // Map prime factor -> list of indices
        Map<Integer, List<Integer>> primeToIndices = new HashMap<>();

        for (int i = 0; i < n; i++) {
            Set<Integer> primes = getPrimeFactors(nums[i]);
            for (int p : primes) {
                primeToIndices
                    .computeIfAbsent(p, k -> new ArrayList<>())
                    .add(i);
            }
        }

        // Build adjacency list
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();

        for (List<Integer> list : primeToIndices.values()) {
            for (int i = 0; i < list.size() - 1; i++) {
                int u = list.get(i);
                int v = list.get(i + 1);
                adj[u].add(v);
                adj[v].add(u);
            }
        }

        boolean[] visited = new boolean[n];
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> component = new ArrayList<>();
                dfs(i, adj, visited, component);

                List<Integer> original = new ArrayList<>();
                List<Integer> target = new ArrayList<>();

                for (int idx : component) {
                    original.add(nums[idx]);
                    target.add(sorted[idx]);
                }

                Collections.sort(original);
                Collections.sort(target);

                if (!original.equals(target)) return false;
            }
        }

        return true;
    }

    private void dfs(int node, List<Integer>[] adj,
                     boolean[] visited, List<Integer> comp) {
        visited[node] = true;
        comp.add(node);

        for (int nei : adj[node]) {
            if (!visited[nei]) dfs(nei, adj, visited, comp);
        }
    }

    private Set<Integer> getPrimeFactors(int n) {
        Set<Integer> primes = new HashSet<>();

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                primes.add(i);
                while (n % i == 0) n /= i;
            }
        }

        if (n > 1) primes.add(n);

        return primes;
    }
}
```

### 💡 Approach 2: Java | DSU | SORTING — [`Solution1998_GcdSortOfAnArray_Approach2.java`](./Solution1998_GcdSortOfAnArray_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/gcd-sort-of-an-array/solutions/7601444/)_

```java
import java.util.*;

public class Solution1998_GcdSortOfAnArray_Approach2 {
    int parent[];
    int rank[];
    public boolean gcdSort(int[] nums) {
        parent=new int[nums.length];
        rank=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            parent[i]=i;
            rank[i]=1;
        }
        int k=0;
        HashMap<Integer,List<Integer>> adj=new HashMap<>();
        //Map primeFactor with indices
        for(Integer num:nums){
            List<Integer> primeFactor=getPrimeFactor(num);
            for(Integer it:primeFactor){
                List<Integer> cur=adj.getOrDefault(it,new ArrayList<>());
                cur.add(k);
                adj.put(it,cur);
            }
            k++;
        }
        //Union all in same primeFactor
        for(Map.Entry<Integer,List<Integer>> entry:adj.entrySet()){
            List<Integer> al=entry.getValue();
            for(int i=0;i<al.size()-1;i++){
                union(al.get(i),al.get(i+1));
            }
        }
        HashMap<Integer,List<Integer>> hs=new HashMap<>();
        int finalAns[]=new int[nums.length];
        //Create a map of all indices having same parent
        for(int i=0;i<nums.length;i++){
            int parent=find(i);
            List<Integer> cur=hs.getOrDefault(parent,new ArrayList<>());
            cur.add(i);
            hs.put(parent,cur);
        }
        //Sort all by indices and place them there
        for(Map.Entry<Integer,List<Integer>> entry:hs.entrySet()){
            List<Integer> cur=entry.getValue();
            Collections.sort(cur);
            List<Integer> val=new ArrayList<>();
            for(Integer cu:cur){
                val.add(nums[cu]);
            }
            Collections.sort(val);
            for(int i=0;i<cur.size();i++){
                finalAns[cur.get(i)]=val.get(i);
            }
        }

        //Check if array is sorted
        for(int i=0;i<nums.length-1;i++){
            if(finalAns[i]>finalAns[i+1])
                return false;
        }
        return true;
    }
    public List<Integer> getPrimeFactor(int num){
        List<Integer> ans=new ArrayList<>();
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                ans.add(i);
                while (num % i == 0) num /= i;
            }
        }

        if (num > 1) ans.add(num);
        return ans;
    }
    public int find(int x){
        if(x==parent[x])
            return x;
        return parent[x]=find(parent[x]);
    }
    public void union(int x,int y){
        int parent_x=find(x);
        int parent_y=find(y);
        if(parent_x==parent_y)
            return;
        if(rank[parent_x]>rank[parent_y]){
            parent[parent_y]=parent_x;
        }
        else if(rank[parent_x]<rank[parent_y]){
            parent[parent_x]=parent_y;
        }
        else{
            parent[parent_y]=parent_x;
            rank[parent_x]++;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1998_GcdSortOfAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1998_gcd_sort_of_an_array/java/Solution1998_GcdSortOfAnArray_Approach1Test.java)
- [`Solution1998_GcdSortOfAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1998_gcd_sort_of_an_array/java/Solution1998_GcdSortOfAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
