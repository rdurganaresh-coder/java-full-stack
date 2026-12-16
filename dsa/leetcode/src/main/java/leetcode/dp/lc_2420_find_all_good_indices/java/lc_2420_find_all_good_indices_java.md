<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2420 — Find All Good Indices

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2420** | 🟡 Medium | Array, Dynamic Programming, Prefix Sum | [`Solution2420_FindAllGoodIndices_Approach1.java`](./Solution2420_FindAllGoodIndices_Approach1.java) · [`Solution2420_FindAllGoodIndices_Approach2.java`](./Solution2420_FindAllGoodIndices_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-all-good-indices/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `n` and a positive integer `k`.

We call an index `i` in the range `k <= i < n - k` **good** if the following conditions are satisfied:

  * The `k` elements that are just **before** the index `i` are in **non-increasing** order.
  * The `k` elements that are just **after** the index `i` are in **non-decreasing** order.



Return _an array of all good indices sorted in**increasing** order_.

**Example 1:**
    
    
    **Input:** nums = [2,1,1,1,3,4,1], k = 2
    **Output:** [2,3]
    **Explanation:** There are two good indices in the array:
    - Index 2. The subarray [2,1] is in non-increasing order, and the subarray [1,3] is in non-decreasing order.
    - Index 3. The subarray [1,1] is in non-increasing order, and the subarray [3,4] is in non-decreasing order.
    Note that the index 4 is not good because [4,1] is not non-decreasing.

**Example 2:**
    
    
    **Input:** nums = [2,1,1,2], k = 2
    **Output:** []
    **Explanation:** There are no good indices in this array.
    

**Constraints:**

  * `n == nums.length`
  * `3 <= n <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= k <= n / 2`

---

## ☕ Java Solutions

### 💡 Approach 1: You don’t need dynamic programming or prefix sums — [`Solution2420_FindAllGoodIndices_Approach1.java`](./Solution2420_FindAllGoodIndices_Approach1.java)

#### 📝 Explanation

**Intuition**

You don’t need dynamic programming or prefix sums.
Just a three-pointer sliding window and some greedy logic.
We track only the next possible valid center (t) and skip entire invalid windows efficiently.

**Approach**

We do a single pass and maintain three pointers:
	•	l: explores the left side of the window (should be non-increasing),
	•	r: explores the right side of the window (should be non-decreasing),
	•	t: is the current candidate center index (between l and r).

At each step:
	•	If both left and right conditions hold, we add t to the result.
	•	If either side fails, we jump t forward to skip checking invalid positions.

This avoids prefix arrays and keeps everything in constant space.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-all-good-indices/solutions/6970541/)_

```java
import java.util.*;

public class Solution2420_FindAllGoodIndices_Approach1 {
    public List<Integer> goodIndices(int[] nums, int k) {
        List<Integer> res = new ArrayList<>();
         
        for(int l = 0,  t = k, r = k + 1, n = nums.length -1; r <= n; l++, r++){
            if(l + 1 == t) res.add(t++);
            if(nums[l] < nums[l + 1] || nums[r] > nums[r == n? r: r + 1]) t = l + k + 1;
        }
        
        return res;
    }
}
```

### 💡 Approach 2: 100%Runtime✅ Java Easy Solution — [`Solution2420_FindAllGoodIndices_Approach2.java`](./Solution2420_FindAllGoodIndices_Approach2.java)

#### 📝 Explanation

**100% Runtime✅ Java Easy Solution**

**Approach**

<!-- Describe your approach to solving the problem. -->
BY creating 2 diferent arrays one for left side i.e. checking whether non-increasing or not.
Another one for right side i.e. checking whether non-decreasing or not.
- Increasing the previous left[i] by one because that number shows continuity that from e.g.5 from previous 5 element numbers are non-increasing and if 5>=k that means it satisfy condition.
- Similar for right one from last.
- Then compare and output result.

**Complexity**

- Time complexity : O(n) (linear)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity : O(n)

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-all-good-indices/solutions/6528879/)_

```java
import java.util.*;

public class Solution2420_FindAllGoodIndices_Approach2 {
    public List<Integer> goodIndices(int[] nums, int k) {
        List<Integer> li = new ArrayList<>();
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        //left one from starting of array
        for(int i=1;i<n ; i++){
            if(nums[i]<=nums[i-1]){
                left[i] = left[i-1]+1;
            }
        }

        //right one from last
        for(int i=n-2 ; i>=0 ; i--){
            if(nums[i+1]>=nums[i]){
                right[i] = right[i+1]+1;
            }
        }
        for(int i=k ; i<n-k ; i++){
            if(left[i-1]>=k-1 && right[i+1]>=k-1){
                li.add(i);
            }
        }
        return li;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2420_FindAllGoodIndices_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2420_find_all_good_indices/java/Solution2420_FindAllGoodIndices_Approach1Test.java)
- [`Solution2420_FindAllGoodIndices_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2420_find_all_good_indices/java/Solution2420_FindAllGoodIndices_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
