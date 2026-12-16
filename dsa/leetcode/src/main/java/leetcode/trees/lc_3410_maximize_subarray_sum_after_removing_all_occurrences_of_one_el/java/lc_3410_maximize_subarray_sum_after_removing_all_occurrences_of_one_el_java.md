<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3410 — Maximize Subarray Sum After Removing All Occurrences of One Element

### *Trees & Tries · Array, Hash Table, Divide and Conquer, Dynamic Programming, Segment Tree, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3410** | 🔴 Hard | Array, Hash Table, Divide and Conquer, Dynamic Programming, Segment Tree, Prefix Sum | [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1.java`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1.java) · [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2.java`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2.java) · [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3.java`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

You can do the following operation on the array **at most** once:

  * Choose **any** integer `x` such that `nums` remains **non-empty** on removing all occurrences of `x`.
  * Remove **all** occurrences of `x` from the array.



Return the **maximum** subarray sum across **all** possible resulting arrays.

**Example 1:**

**Input:** nums = [-3,2,-2,-1,3,-2,3]

**Output:** 7

**Explanation:**

We can have the following arrays after at most one operation:

  * The original array is `nums = [-3, 2, -2, -1, _**3, -2, 3**_]`. The maximum subarray sum is `3 + (-2) + 3 = 4`.
  * Deleting all occurences of `x = -3` results in `nums = [2, -2, -1, **_3, -2, 3_**]`. The maximum subarray sum is `3 + (-2) + 3 = 4`.
  * Deleting all occurences of `x = -2` results in `nums = [-3, **_2, -1, 3, 3_**]`. The maximum subarray sum is `2 + (-1) + 3 + 3 = 7`.
  * Deleting all occurences of `x = -1` results in `nums = [-3, 2, -2, **_3, -2, 3_**]`. The maximum subarray sum is `3 + (-2) + 3 = 4`.
  * Deleting all occurences of `x = 3` results in `nums = [-3, _**2**_ , -2, -1, -2]`. The maximum subarray sum is 2.



The output is `max(4, 4, 7, 4, 2) = 7`.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 10

**Explanation:**

It is optimal to not perform any operations.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^6 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution using Segment Tree — [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1.java`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1.java)

```java
import java.util.*;

public class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1 {

    class SegmentData {
        long totalSum, prefixSum, suffixSum, maxSum;

        public SegmentData() {
            totalSum = 0;
            maxSum = Integer.MIN_VALUE;
            prefixSum = Integer.MIN_VALUE;
            suffixSum = Integer.MIN_VALUE;
        }

        public SegmentData(int value) {
            totalSum = value;
            maxSum = value;
            prefixSum = value;
            suffixSum = value;
        }
    }

    private List<SegmentData> segmentTree;

    private SegmentData merge(SegmentData left, SegmentData right) {
        SegmentData result = new SegmentData();
        result.totalSum = left.totalSum + right.totalSum;
        result.prefixSum = Math.max(left.prefixSum, left.totalSum + right.prefixSum);
        result.suffixSum = Math.max(right.suffixSum, right.totalSum + left.suffixSum);
        result.maxSum = Math.max(left.maxSum, right.maxSum);
        result.maxSum = Math.max(result.maxSum, result.prefixSum);
        result.maxSum = Math.max(result.maxSum, result.suffixSum);
        result.maxSum = Math.max(result.maxSum, left.suffixSum + right.prefixSum);
        return result;
    }

    private void buildTree(int left, int right, int index, int[] arr) {
        if (left == right) {
            segmentTree.set(index, new SegmentData(arr[left]));
            return;
        }
        int mid = (left + right) / 2;
        buildTree(left, mid, 2 * index + 1, arr);
        buildTree(mid + 1, right, 2 * index + 2, arr);
        segmentTree.set(index, merge(segmentTree.get(2 * index + 1), segmentTree.get(2 * index + 2)));
    }

    private void updateTree(int left, int right, int index, int position, int value) {
        if (position < left || position > right) return;
        if (left == right && position == left) {
            segmentTree.get(index).totalSum = segmentTree.get(index).prefixSum = segmentTree.get(index).suffixSum = segmentTree.get(index).maxSum = value;
            return;
        }
        int mid = (left + right) / 2;
        updateTree(left, mid, 2 * index + 1, position, value);
        updateTree(mid + 1, right, 2 * index + 2, position, value);
        segmentTree.set(index, merge(segmentTree.get(2 * index + 1), segmentTree.get(2 * index + 2)));
    }

    public long maxSubarraySum(int[] arr) {
        int n = arr.length;
        segmentTree = new ArrayList<>(4 * n);
        for (int i = 0; i < 4 * n; i++) {
            segmentTree.add(new SegmentData());
        }

        // Using TreeMap to store indices by value
        TreeMap<Integer, List<Integer>> valueToIndices = new TreeMap<>();
        buildTree(0, n - 1, 0, arr);
        long maxSubarraySum = segmentTree.get(0).maxSum;

        for (int i = 0; i < n; i++) {
            valueToIndices.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }

        // If the largest value in the map is negative, return that value
        if (!valueToIndices.isEmpty() && valueToIndices.lastEntry().getKey() < 0) {
            return valueToIndices.lastEntry().getKey();
        }

        for (Map.Entry<Integer, List<Integer>> entry : valueToIndices.entrySet()) {
            int value = entry.getKey();
            List<Integer> indices = entry.getValue();
            if (indices.size() == n) continue;

            // Set elements at indices to 0 temporarily
            for (int idx : indices) updateTree(0, n - 1, 0, idx, 0);
            maxSubarraySum = Math.max(maxSubarraySum, segmentTree.get(0).maxSum);

            // Restore original values
            for (int idx : indices) updateTree(0, n - 1, 0, idx, value);
        }

        return maxSubarraySum;
    }
}
```

### 💡 Approach 2: Good Question Segment Tree  — [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2.java`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
since in this question we have to find the max subarray sum after deletion of one elmenets and all its occurence so for this we go with segement tree where we store max sum pref max suff max and total sum these all need when we merge left and right child and for each idx we remove all occrence and compute max sum and then again assign that idx for next element check
**Approach**

<!-- Describe your approach to solving the problem. -->
so we build segement tree where we build node class and also build update and merge function and in main function we go for deletion and then checking max and then update again with that val for next idx check
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
since we build segement tree so O(N) and also for n element we query and update so Overall Tc O(n*logn)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
since we take a node array and map so Overall Sc O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/solutions/8625522/)_

```java
import java.util.*;

public class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2 {
    public long maxSubarraySum(int[] nums) {
        int n=nums.length;
        long maxEle=Integer.MIN_VALUE;
        HashMap<Integer,List<Integer>>map=new HashMap<>();
        for(int i=0;i<n;i++){
            maxEle=Math.max(maxEle,nums[i]);
            if(nums[i]<0){
                map.computeIfAbsent(nums[i],k->new ArrayList<>()).add(i);
            }
        }
        if(maxEle<=0){
            return maxEle;
        }
        Segment sg=new Segment(nums);
        long ans=sg.getmax();
        for(int a:map.keySet()){
            List<Integer>ll=map.get(a);
            for(int idx:ll){
                sg.update(1,0,n-1,idx,0);
            }
            ans=Math.max(ans,sg.getmax());
            for(int idx:ll){
                sg.update(1,0,n-1,idx,a);
            }
        }
        return ans;
    }
    public static class Segment{
         public class Node{
            long totalSum;
            long Prefmax;
            long Suffmax;
            long maxSub;
            Node(long val){
                this.totalSum=val;
                this.Prefmax=val;
                this.Suffmax=val;
                this.maxSub=val;
            }
         }
            Node[]tree;
            int n;
            Segment(int[]nums){
                this.n=nums.length;
                this.tree=new Node[4*n];
                build(1,0,n-1,nums);
            }
            public void build(int node,int start,int end,int []nums){
                if(start==end){
                    tree[node]=new Node(nums[start]);
                    return;
                }
                int mid=start+(end-start)/2;
                build(2*node,start,mid,nums);
                build(2*node+1,mid+1,end,nums);
                tree[node]=merge(tree[2*node],tree[2*node+1]);
            }
            public void update(int idx,int val){
                update(1,0,n-1,idx,val);
            }
            private void update(int node,int start,int end,int idx,int val){
                if(start==end){
                    tree[node]=new Node(val);
                    return;
                }
                int mid=start+(end-start)/2;
                if(idx<=mid){
                    update(2*node,start,mid,idx,val);
                }
                else{
                    update(2*node+1,mid+1,end,idx,val);
                }
                tree[node]=merge(tree[2*node],tree[2*node+1]);
            }
            public long getmax(){
                return tree[1].maxSub;
            }
            public Node merge(Node left,Node right){
                Node parent=new Node(0);
                parent.totalSum=left.totalSum+right.totalSum;
                parent.Prefmax=Math.max(left.Prefmax,left.totalSum+right.Prefmax);
                parent.Suffmax=Math.max(left.Suffmax+right.totalSum,right.Suffmax);
                parent.maxSub=Math.max(Math.max(left.maxSub,right.maxSub),left.Suffmax+right.Prefmax);
                return parent;
            }
         }
    }
```

### 💡 Approach 3: 3410. Maximize Subarray Sum After Removing All Occurrences of One Element — [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3.java`](./Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/solutions/6234072/)_

```java
import java.util.*;

import java.util.HashMap;
import java.util.Map;

public class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3 {
    public long maxSubarraySum(int[] nums) {
        Map<Integer, Long> map = new HashMap<>();
        map.put(0, 0L);

        long result = Long.MIN_VALUE;
        long prefixSum = 0;
        long lowest = 0;
        for (int num : nums) {
            prefixSum += num;
            result = Math.max(result, prefixSum - lowest);
            if (num < 0) {
                map.put(num, num + Math.min(map.getOrDefault(num, 0L), map.get(0)));
                lowest = Math.min(lowest, map.get(num));
            }
            long negativePrefixSum = map.get(0);
            map.put(0, Math.min(negativePrefixSum, prefixSum));
            lowest = Math.min(lowest, negativePrefixSum);
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el/java/Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach1Test.java)
- [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el/java/Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2Test.java)
- [`Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el/java/Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
