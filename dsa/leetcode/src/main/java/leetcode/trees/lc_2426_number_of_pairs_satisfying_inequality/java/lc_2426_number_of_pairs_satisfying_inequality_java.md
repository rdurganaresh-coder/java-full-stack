<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2426 — Number of Pairs Satisfying Inequality

### *Trees & Tries · Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2426** | 🔴 Hard | Array, Binary Search, Divide and Conquer, Binary Indexed Tree, Segment Tree, Merge Sort, Ordered Set | [`Solution2426_NumberOfPairsSatisfyingInequality_Approach1.java`](./Solution2426_NumberOfPairsSatisfyingInequality_Approach1.java) · [`Solution2426_NumberOfPairsSatisfyingInequality_Approach2.java`](./Solution2426_NumberOfPairsSatisfyingInequality_Approach2.java) · [`Solution2426_NumberOfPairsSatisfyingInequality_Approach3.java`](./Solution2426_NumberOfPairsSatisfyingInequality_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-pairs-satisfying-inequality/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2`, each of size `n`, and an integer `diff`. Find the number of **pairs** `(i, j)` such that:

  * `0 <= i < j <= n - 1` **and**
  * `nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff`.



Return _the**number of pairs** that satisfy the conditions._

**Example 1:**
    
    
    **Input:** nums1 = [3,2,5], nums2 = [2,2,1], diff = 1
    **Output:** 3
    **Explanation:**
    There are 3 pairs that satisfy the conditions:
    1. i = 0, j = 1: 3 - 2 <= 2 - 2 + 1. Since i < j and 1 <= 1, this pair satisfies the conditions.
    2. i = 0, j = 2: 3 - 5 <= 2 - 1 + 1. Since i < j and -2 <= 2, this pair satisfies the conditions.
    3. i = 1, j = 2: 2 - 5 <= 2 - 1 + 1. Since i < j and -3 <= 2, this pair satisfies the conditions.
    Therefore, we return 3.
    

**Example 2:**
    
    
    **Input:** nums1 = [3,-1], nums2 = [-2,2], diff = -1
    **Output:** 0
    **Explanation:**
    Since there does not exist any pair that satisfies the conditions, we return 0.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `2 <= n <= 10^5`
  * `-10^4 <= nums1[i], nums2[i] <= 10^4`
  * `-10^4 <= diff <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: [Video 🎦] Easy to Understand | Segment Tree O(N log N) | C++ / Java / Python / JavaScript / Go — [`Solution2426_NumberOfPairsSatisfyingInequality_Approach1.java`](./Solution2426_NumberOfPairsSatisfyingInequality_Approach1.java)

#### 📝 Explanation

**Intuition**

* `nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff` is equivalent of `nums1[i] - nums2[i] <= nums1[j] - nums2[j] + diff`
* When iterating to index `j` , we want to count the number of `diffAt[i] <= diffAt[j] + diff` (`diffAt[i] = nums[i] - nums[j]`)
* Use a segment tree `st` to store `diffAt` seen so far
* Iterate over `j: 0 -> nums1.length - 1`
    * `result += st.rangeQuery(0, diffAt[j] + diff)`
    * Increase count of `diffAt[j]` by 1

**Coordinate Compression**

Maintain a hashmap from num to its index in sorted(unique(nums)).

Thereby making segment tree refers to rank instead of raw value.

Benefit
* Handle negative values
* Not wasting memory on absent values. (e.g. input range is $[-2^{31}, 2^{31}-1]$, but not all of them show up in nums). Also we can't allocate this much memory.

**Video**

**Complexity**

- Time complexity: $O(N \log N)$
- Space complexity: $O(N)$

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-satisfying-inequality/solutions/7232155/)_

```java
import java.util.*;

class SegmentTree {
    private class Node {
        int l, r;
        int sum;
        Node lChild;
        Node rChild;
        
        Node(int l, int r) {
            this.l = l;
            this.r = r;
            this.sum = 0;
            this.lChild = null;
            this.rChild = null;
        }
    }
    
    private Node root;
    
    private Node build(int[] nums, int l, int r) {
        Node node = new Node(l, r);
        
        if (l == r) {
            node.sum = nums[l];
            return node;
        }
        
        int mid = (l + r) / 2;
        node.lChild = build(nums, l, mid);
        node.rChild = build(nums, mid + 1, r);
        node.sum = node.lChild.sum + node.rChild.sum;
        
        return node;
    }
    
    private void pointUpdate(Node node, int index, int value) {
        if (node.l == node.r) {
            node.sum = value;
            return;
        }
        
        int mid = (node.l + node.r) / 2;
        if (index <= mid) {
            pointUpdate(node.lChild, index, value);
        } else {
            pointUpdate(node.rChild, index, value);
        }
        node.sum = node.lChild.sum + node.rChild.sum;
    }
    
    private int rangeQuery(Node node, int l, int r) {
        if (l > node.r || r < node.l) {
            return 0;
        }
        
        if (l <= node.l && r >= node.r) {
            return node.sum;
        }
        
        return rangeQuery(node.lChild, l, r) + rangeQuery(node.rChild, l, r);
    }
    
    public SegmentTree(int[] nums) {
        root = build(nums, 0, nums.length - 1);
    }
    
    public void update(int index, int val) {
        pointUpdate(root, index, val);
    }
    
    public int rangeQuery(int left, int right) {
        return rangeQuery(root, left, right);
    }
}

public class Solution2426_NumberOfPairsSatisfyingInequality_Approach1 {
    public Map<Integer, Integer> valueToIndexMap(List<Integer> input) {
        List<Integer> unique_vals = new ArrayList<>(input);
        Collections.sort(unique_vals);
        unique_vals = unique_vals.stream().distinct().collect(Collectors.toList());
        
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < unique_vals.size(); i++) {
            map.put(unique_vals.get(i), i);
        }
        return map;
    }
    
    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int n = nums1.length;
        int[] diff_arr = new int[n];
        for (int i = 0; i < n; i++) {
            diff_arr[i] = nums1[i] - nums2[i];
        }
        
        List<Integer> all_vals = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            all_vals.add(diff_arr[i]);
            all_vals.add(diff_arr[i] + diff);
        }
        
        Map<Integer, Integer> valueMap = valueToIndexMap(all_vals);
        int m = valueMap.size();
        int[] tree_vals = new int[m];
        SegmentTree st = new SegmentTree(tree_vals);
        
        long result = 0;
        for (int j = 0; j < n; j++) {
            int target = diff_arr[j] + diff;
            int target_idx = valueMap.get(target);
            result += st.rangeQuery(0, target_idx);
            
            int curr_idx = valueMap.get(diff_arr[j]);
            st.update(curr_idx, st.rangeQuery(curr_idx, curr_idx) + 1);
        }
        
        return result;
    }
}
```

### 💡 Approach 2: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊 — [`Solution2426_NumberOfPairsSatisfyingInequality_Approach2.java`](./Solution2426_NumberOfPairsSatisfyingInequality_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

We are given a condition:

Rewriting it:

Now define:

So the condition becomes:

👉 This means for every i, we want to count how many values on the right side (j > i) satisfy:

---
**⚙️ Approach (Your Idea)**

1. Transform the array
    * Convert both arrays into a single array:

2. Sort the array
    * This allows us to use binary search to efficiently count valid elements.
3. Iterate over each element
    * For every i, treat arr[i] as the current value (gap)
4. Find valid pairs using binary search
    * We need elements ≥ gap - diff
    * Use binaryInc() to find the first index where:

    * All elements after this index are valid
5. Avoid counting the same element
    * Since the sorted list contains all elements (including current one), we:
        * Find its index using binaryExact()
        * Remove it temporarily
        * Adjust answer to avoid self-counting
6. Accumulate answer
    * Add number of valid elements for each i
---
**🔍 Key Observations**

* Sorting helps convert a pair comparison problem → binary search problem
* Instead of checking all pairs (i, j), we:
    * Fix one value
    * Count valid partners in log(n) time

* Removing the current element ensures:
    * We don’t count (i, i)
    * We only count valid pairs
---
**🧾 Short Explanation (for posting)**

You can paste this directly 👇

> Approach:
Convert the problem into a single array where arr[i] = nums1[i] - nums2[i].
The condition becomes arr[i] - diff <= arr[j].

>Sort the array, and for each element, use binary search to find how many elements are ≥ arr[i] - diff.

> Since the array contains the current element itself, temporarily remove it to avoid self-pairing. Then count valid elements using binary search and accumulate the result.

> This reduces pair checking using sorting + binary search instead of brute force.
---
**🎯 One-liner Insight**

> Transform → Sort → Fix one value → Binary search valid partners
---

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-satisfying-inequality/solutions/7900251/)_

```java
import java.util.*;

public class Solution2426_NumberOfPairsSatisfyingInequality_Approach2 {
    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int len = nums1.length;
        
        ArrayList<Integer> lst = new ArrayList<>();
        for(int i = 0; i < len; i++){
            lst.add(nums1[i]-nums2[i]);
        }
        Collections.sort(lst);
        
        long ans = 0;
        for(int i = 0; i < len-1; i++){
            int gap = nums1[i]-nums2[i];
            int sz = lst.size();
            int indOri = binaryExact(lst, gap, 0, sz-1);
            
            int indInc = binaryInc(lst, gap-diff, 0, sz-1);
            lst.remove(indOri);
            ans += (sz-indInc);
            if(gap-diff <= gap) ans--;
        }
        
        return ans;
    }
    
    public int binaryExact(ArrayList<Integer> lst, int tar, int st, int ed){
        while(st<=ed){
            int mid = st+(ed-st)/2;
            if(lst.get(mid) == tar) return mid;
            else if(lst.get(mid) < tar) st = mid+1;
            else ed = mid-1;
        }
        
        return -1;
    }
    
    public int binaryInc(ArrayList<Integer> lst, int tar, int st, int ed){
        while(st<=ed){
            int mid = st+(ed-st)/2;
            if(lst.get(mid) < tar) st = mid+1;
            else ed = mid-1;
        }
        
        return st;
    }
}
```

### 💡 Approach 3: Fenwick Tree | Coordinate Compression — [`Solution2426_NumberOfPairsSatisfyingInequality_Approach3.java`](./Solution2426_NumberOfPairsSatisfyingInequality_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
 In these type of Qs Fenwick/Segment Tree are useful data structures but for using Fenwick tree we need to ensure that our equation should look like this => one variable on other side(i) and second variable(j) on other side if both are mixing on both sides then we can't apply Fenwick tree.

So rearrange it like this -> nums1[i] - nums2[i] <= nums1[j] - nums2[j] + diff
now to apply Fenwick tree we can Find a difference array and then we can use it .
But this difference can be negative so Coordinate Compression is required.

Now this Q becomes
kitne i < j hain jinke liye:
A[i] <= A[j] + diff

**Approach**

<!-- Describe your approach to solving the problem. -->
1. First rearrange the equation to this =>    nums1[i] - nums2[i] <= nums1[j] - nums2[j] + diff
2. now we can preCompute this Difference array nums1[k] - nums2[k]
3. now since difference array can contain negative values so coordinate compression is required.(set and unique list is doing compression).If u dont know about coordinate compression then u can take help of GPT, it is pretty easy.
4. Now for each difference[j]  we can just find freq of difference[i] which satisfy the rearranged equation difference[i] <= difference[j] + diff.
5. If u have any doubt feel free to discuss. Good luck

PS : I have managed to solve this Q because i have solved Q 327 which involves same concept of rearranging.(i highly recommend you to solve that Q)

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-satisfying-inequality/solutions/7624429/)_

```java
import java.util.*;

//After solving Q 327 it is easy
public class Solution2426_NumberOfPairsSatisfyingInequality_Approach3 {
    int[] bit;
    int len;

    public int query(int idx){
        int sum = 0;
        while(idx > 0){
            sum += bit[idx];
            idx -= (idx & -idx);
        }
        return sum;
    }
    public void update(int idx,int value){
        while(idx <= len){
            bit[idx] += value;
            idx += (idx & -idx);
        }
    }

    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int n = nums1.length;
        int[] difference = new int[n];
        for(int i = 0; i < n; i++){
            difference[i] = nums1[i] - nums2[i];
        }
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            set.add(difference[i]);
            set.add(difference[i] + diff);
        }
        List<Integer> unique = new ArrayList<>(set);
        this.len = unique.size();
        bit = new int[len+1];
        Collections.sort(unique);

        long ans = 0;
        for(int i = 0; i < n; i++){
            int compressIdx = getCompressedIdx(difference[i] + diff, unique);
            ans += query(compressIdx);
            int idxForUpdation = getCompressedIdx(difference[i],unique);
            update(idxForUpdation, 1);
        }
        return ans;
    }
    private int getCompressedIdx(int value,List<Integer> unique){
        int l = 0;
        int r = unique.size()-1;

        while(l <= r){
            int mid = l + (r - l)/2;

            if(unique.get(mid) == value)return mid+1;
            if(unique.get(mid) < value){
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2426_NumberOfPairsSatisfyingInequality_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2426_number_of_pairs_satisfying_inequality/java/Solution2426_NumberOfPairsSatisfyingInequality_Approach1Test.java)
- [`Solution2426_NumberOfPairsSatisfyingInequality_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2426_number_of_pairs_satisfying_inequality/java/Solution2426_NumberOfPairsSatisfyingInequality_Approach2Test.java)
- [`Solution2426_NumberOfPairsSatisfyingInequality_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2426_number_of_pairs_satisfying_inequality/java/Solution2426_NumberOfPairsSatisfyingInequality_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
