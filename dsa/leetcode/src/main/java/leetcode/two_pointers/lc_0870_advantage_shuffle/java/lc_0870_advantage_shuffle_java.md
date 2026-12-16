<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #870 — Advantage Shuffle

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#870** | 🟡 Medium | Array, Two Pointers, Greedy, Sorting | [`Solution0870_AdvantageShuffle_Approach1.java`](./Solution0870_AdvantageShuffle_Approach1.java) · [`Solution0870_AdvantageShuffle_Approach2.java`](./Solution0870_AdvantageShuffle_Approach2.java) · [`Solution0870_AdvantageShuffle_Approach3.java`](./Solution0870_AdvantageShuffle_Approach3.java) | [Open Problem](https://leetcode.com/problems/advantage-shuffle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` both of the same length. The **advantage** of `nums1` with respect to `nums2` is the number of indices `i` for which `nums1[i] > nums2[i]`.

Return _any permutation of_`nums1` _that maximizes its**advantage** with respect to _`nums2`.

**Example 1:**
    
    
    **Input:** nums1 = [2,7,11,15], nums2 = [1,10,4,11]
    **Output:** [2,11,7,15]
    

**Example 2:**
    
    
    **Input:** nums1 = [12,24,8,32], nums2 = [13,25,32,11]
    **Output:** [24,32,8,12]
    

**Constraints:**

  * `1 <= nums1.length <= 10^5`
  * `nums2.length == nums1.length`
  * `0 <= nums1[i], nums2[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0870_AdvantageShuffle_Approach1.java`](./Solution0870_AdvantageShuffle_Approach1.java)

```java
import java.util.*;

public class Solution0870_AdvantageShuffle_Approach1 {
    public int[] advantageCount(int[] A, int[] B) {
        int[] sortedA = A.clone();
        Arrays.sort(sortedA);
        int[] sortedB = B.clone();
        Arrays.sort(sortedB);

        // assigned[b] = list of a that are assigned to beat b
        Map<Integer, Deque<Integer>> assigned = new HashMap();
        for (int b: B) assigned.put(b, new LinkedList());

        // remaining = list of a that are not assigned to any b
        Deque<Integer> remaining = new LinkedList();

        // populate (assigned, remaining) appropriately
        // sortedB[j] is always the smallest unassigned element in B
        int j = 0;
        for (int a: sortedA) {
            if (a > sortedB[j]) {
                assigned.get(sortedB[j++]).add(a);
            } else {
                remaining.add(a);
            }
        }

        // Reconstruct the answer from annotations (assigned, remaining)
        int[] ans = new int[B.length];
        for (int i = 0; i < B.length; ++i) {
            // if there is some a assigned to b...
            if (assigned.get(B[i]).size() > 0)
                ans[i] = assigned.get(B[i]).pop();
            else
                ans[i] = remaining.pop();
        }
        return ans;
    }
}
```

### 💡 Approach 2: simple binary search approach(beats 98.37%) — [`Solution0870_AdvantageShuffle_Approach2.java`](./Solution0870_AdvantageShuffle_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
given two arrays nums1 and nums2,we need to find permutation of nums1 with maximum advantage(nums1[i]>nums2[i])

so for every element in nums2 we find first largest numsber(ceil of x),if present we add it in ans else we search for first smallest number which is not used

**Approach**

<!-- Describe your approach to solving the problem. -->
1.Sort nums1.
2.For every element in nums2, use binary search to find the smallest element in nums1 that is strictly greater than it.
3.Keep a boolean[] array to track which elements of nums1 are already used.
4.If the greater element is already used, move to the next unused element.
5.If no greater unused element exists, use the smallest unused element.
6.Store the selected value in the corresponding position of ans.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
binary search - O(n logn) + for finding next element -O(n)
O(n^2)-in worst case

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)-used array

_Explanation source: [original post](https://leetcode.com/problems/advantage-shuffle/solutions/8474731/)_

```java
import java.util.*;

public class Solution0870_AdvantageShuffle_Approach2 {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] ans = new int[n];
        boolean[] check = new boolean[n];
        Arrays.sort(nums1);
        for(int i=0;i<n;i++){
            int ind = ceil(nums2[i],nums1,n);
            while(ind<n && check[ind]){
                ind++;
            }
            if(ind==n){
                int k=0;
                while(check[k]==true){
                    k++;
                }
                check[k]=true;
                ans[i]=nums1[k];
            }
            else{
                check[ind]=true;
                ans[i]=nums1[ind];
            }
        }
        return ans;
    }
    int ceil(int x,int[] nums,int n){
        int l=0,r=n-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(x<nums[mid]){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return r+1;
    }
}
```

### 💡 Approach 3: 🔍 Think Smart, Not Hard – Clean Greedy for Maximum Advantage — [`Solution0870_AdvantageShuffle_Approach3.java`](./Solution0870_AdvantageShuffle_Approach3.java)

#### 📝 Explanation

**Intuition**

- My idea was to always try and beat the largest element in nums2 using the largest possible element from nums1.
- If I can't beat it, then I'll sacrifice the smallest element from nums1 — because there's no point in wasting a good one.

- Now the challenge is:
Where do I place this element in the result array?

Since we’re processing values out of order (not left to right), I needed a way to track both the value and its original index from nums2.
That's why I used a PriorityQueue (Max Heap) — it always gives me the largest nums2 value along with its original index.

We can't use a HashMap here because if nums2 has duplicate values, we'd lose the earlier indices. A map can only store one index per value — the last one.

**Approach**

- Sort nums1 in ascending order.
- Use a max heap to process elements in nums2 from largest to smallest, keeping track of their original indices.
- For each element popped from the heap:
    - If the largest remaining number in nums1 is greater than the current nums2 value, assign it to that position.
    - Otherwise, assign the smallest remaining number in nums1 (sacrifice it).

This way, we always try to win if we can — and minimize the damage when we can’t.

**Complexity**

- **Time complexity:**
O(nlogn)
Sorting nums1: O(n log n)
Building and processing the priority queue: O(n log n)

- **Space complexity:**
O(n)
Priority queue stores up to n elements
Result array stores n values

_Explanation source: [original post](https://leetcode.com/problems/advantage-shuffle/solutions/6635473/)_

```java
import java.util.*;

public class Solution0870_AdvantageShuffle_Approach3 {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        // Max heap to store elements of nums2 along with their original indices
        // Sorted by value in descending order so we can try to beat the largest nums2 elements first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);

        // Fill the priority queue with (value, index) pairs from nums2
        for (int i = 0; i < nums2.length; i++) {
            pq.offer(new int[]{nums2[i], i});
        }

        // Sort nums1 so we can pick the smallest or largest element greedily
        Arrays.sort(nums1);
        int l = 0; // Left pointer - points to the smallest available element in nums1
        int r = nums1.length - 1; // Right pointer - points to the largest available element in nums1

        int[] ans = new int[nums1.length]; // Result array to store the final permutation

        // Process nums2 values in decreasing order
        while (!pq.isEmpty()) {
            int[] curr = pq.poll(); // Get the largest unprocessed value from nums2
            int val = curr[0];      // Value of nums2
            int ind = curr[1];      // Original index of this value in nums2

            // If the largest available nums1 element can beat this nums2 element
            if (nums1[r] > val) {
                ans[ind] = nums1[r--]; // Use it and move the right pointer
            } else {
                // Otherwise, sacrifice the smallest available nums1 element
                ans[ind] = nums1[l++]; // Use it and move the left pointer
            }
        }

        return ans; // Return the final result
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0870_AdvantageShuffle_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0870_advantage_shuffle/java/Solution0870_AdvantageShuffle_Approach1Test.java)
- [`Solution0870_AdvantageShuffle_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0870_advantage_shuffle/java/Solution0870_AdvantageShuffle_Approach2Test.java)
- [`Solution0870_AdvantageShuffle_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0870_advantage_shuffle/java/Solution0870_AdvantageShuffle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
