<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1186 — Maximum Subarray Sum with One Deletion

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1186** | 🟡 Medium | Array, Dynamic Programming | [`Solution1186_MaximumSubarraySumWithOneDeletion_Approach1.java`](./Solution1186_MaximumSubarraySumWithOneDeletion_Approach1.java) · [`Solution1186_MaximumSubarraySumWithOneDeletion_Approach2.java`](./Solution1186_MaximumSubarraySumWithOneDeletion_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers, return the maximum sum for a **non-empty** subarray (contiguous elements) with at most one element deletion. In other words, you want to choose a subarray and optionally delete one element from it so that there is still at least one element left and the sum of the remaining elements is maximum possible.

Note that the subarray needs to be **non-empty** after deleting one element.

**Example 1:**
    
    
    **Input:** arr = [1,-2,0,3]
    **Output:** 4
    **Explanation:** Because we can choose [1, -2, 0, 3] and drop -2, thus the subarray [1, 0, 3] becomes the maximum value.

**Example 2:**
    
    
    **Input:** arr = [1,-2,-2,3]
    **Output:** 3
    **Explanation:** We just choose [3] and it's the maximum sum.
    

**Example 3:**
    
    
    **Input:** arr = [-1,-1,-1,-1]
    **Output:** -1
    **Explanation:** The final subarray needs to be non-empty. You can't choose [-1] and delete -1 from it, then get an empty subarray to make the sum equals to 0.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `-10^4 <= arr[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Kadane's Algorithm | Easy Explanation | Java | Python | JS | C++| O(N) Time & O(1) Space — [`Solution1186_MaximumSubarraySumWithOneDeletion_Approach1.java`](./Solution1186_MaximumSubarraySumWithOneDeletion_Approach1.java)

#### 📝 Explanation

**Intuition 🧠**

The problem is a variation of the classic **Kadane’s Algorithm**. The twist is that we are allowed to "delete" at most one element to maximize the sum.

Imagine you have a **"Deletion Ticket."** At any index $i$, you have two states:
1. **State A (**`maxNoDelete`**)**: You haven't used your ticket yet. You are doing a standard Kadane's sum.
2. **State B (**`maxOneDelete`**)**: You have already used your ticket (either in the past or exactly at this index).

The goal is to transition between these states while keeping the sum as high as possible.

**Approach🚶**

We iterate through the array once and maintain two variables representing our states:
1. `maxNoDelete`: The max sum ending at $i$ without any deletions.
   -  *Decision*: Either extend the previous sum or start fresh at $arr[i]$.
   - `maxNoDelete = Math.max(maxNoDelete + arr[i], arr[i])`

2. `maxOneDelete`: The max sum ending at $i$ with exactly one deletion.

   - **Option 1 (Keep current):** You already used the deletion ticket earlier. To stay in this state, you must add the current `arr[i]`.

   - **Option 2 (Delete current):** You use your deletion ticket right now on `arr[i]`. This means your sum is simply whatever the max sum was at $i-1$ without any deletions (`prevMaxNoDelete`).
   - `maxOneDelete = Math.max(maxOneDelete + arr[i], prevMaxNoDelete)`
**Complexity**

- Time complexity:
$O(N)$ — We traverse the array exactly once.

- Space complexity:
$O(1)$ — We only use three variables to track state, regardless of array size.

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/solutions/7468607/)_

```java
import java.util.*;

public class Solution1186_MaximumSubarraySumWithOneDeletion_Approach1 {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        if (n == 1) {
            return arr[0];
        }
        // maxNoDelete: Maximum subarray sum ending at index i with ZERO elements deleted.
        // This is the standard Kadane's algorithm state.
        int maxNoDelete = arr[0]; 

        // maxOneDelete: Maximum subarray sum ending at index i with EXACTLY ONE element deleted.
        // Initialized to arr[0] because at index 1, one option is to delete arr[1] 
        // and keep only arr[0].
        int maxOneDelete = arr[0];
        int result = arr[0];

        for (int i = 1; i < n; i++) {
            // We store the 'no-delete' result from the previous index (i-1).
            int prevNoDelete = maxNoDelete;
            /* Standard Kadane's logic: 
               Either extend the previous subarray or start a new one at the current index.
            */
            maxNoDelete = Math.max(maxNoDelete + arr[i], arr[i]);

            /* Two options for a subarray with one deletion:
               Option 1: (maxOneDelete + arr[i]) 
                         We already used our deletion on an earlier element. 
                         Therefore, we MUST include the current element arr[i].
               
               Option 2: (prevNoDelete) 
                         We choose to delete the current element arr[i] right now. 
                         The sum becomes the max sum ending at the previous index (i-1) 
                         where no elements were deleted.
            */
            maxOneDelete = Math.max(maxOneDelete + arr[i], prevNoDelete);
            // The answer is the best sum found across all indices, 
            // whether we deleted an element or not.
            result = Math.max(result, Math.max(maxNoDelete, maxOneDelete));
        }       
        return result;
    }
}
```

### 💡 Approach 2: Java | With Explanation | Kadan's — [`Solution1186_MaximumSubarraySumWithOneDeletion_Approach2.java`](./Solution1186_MaximumSubarraySumWithOneDeletion_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem is a variation of Kadane's algorithm, which finds the maximum sum of a contiguous subarray. The added complexity is the ability to delete at most one element. This suggests a dynamic programming approach where we track two possibilities at each step: either no element has been deleted yet, or exactly one element has been deleted.

Our first thought should be: If we consider a subarray ending at the current index i, what are the ways to achieve the maximum sum with at most one deletion?

No deletion occurred in this subarray. This is the standard Kadane's maximum subarray sum.

Exactly one deletion occurred in this subarray. This deletion could be arr[i] itself, or it could be some element before arr[i].

This leads to maintaining two states for optimal substructure.

**Approach**

We use dynamic programming with two variables (to optimize space complexity from O(N) to O(1)):

1. max_ending_here_no_del: This variable stores the maximum sum of a contiguous subarray that ends at the current element arr[i] and has no elements deleted within it. This is essentially the core logic of Kadane's algorithm.

    Transition: max_ending_here_no_del = max(arr[i], max_ending_here_no_del + arr[i])

    This means, either we start a new subarray from arr[i] (if arr[i] is greater than max_ending_here_no_del + arr[i]), or we extend the previous max_ending_here_no_del by adding arr[i].

2. max_ending_here_with_del: This variable stores the maximum sum of a contiguous subarray that ends at the current element arr[i] and has exactly one element deleted within it.

    - Transition: max_ending_here_with_del = max(max_ending_here_no_del_prev, max_ending_here_with_del + arr[i])

     - max_ending_here_no_del_prev refers to the max_ending_here_no_del value from the previous iteration (i.e., dp_no_deletion[i-1] if thinking in terms of DP arrays). This case represents deleting the current element arr[i] itself, so the sum is the max sum ending at i-1 without any deletion.

   - max_ending_here_with_del + arr[i] represents that the deletion occurred before the current element arr[i], and we are simply extending that already-deleted subarray by including arr[i].

We iterate through the array from the second element (i=1) onwards. At each step, after calculating the current max_ending_here_no_del and max_ending_here_with_del, we update a global overall_max_sum by taking the maximum of overall_max_sum, max_ending_here_no_del, and max_ending_here_with_del.

The overall_max_sum is initialized with arr[0] as a single element is a valid non-empty subarray.

**Complexity**

- Time complexity:
O(n)

We iterate through the array once, performing constant time operations (comparisons and additions) at each step.

- Space complexity:
O(1)

We only use a few constant extra variables to store the maximum sums, regardless of the input array size.

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-sum-with-one-deletion/solutions/6965072/)_

```java
import java.util.*;

public class Solution1186_MaximumSubarraySumWithOneDeletion_Approach2 {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        
        // Handle edge case for empty array (though problem states non-empty subarray)
        if (n == 0) {
            return 0; // Or handle as per problem's specific constraints for empty array
        }
        
        // max_ending_here_no_del: Max sum of subarray ending at current index, with no deletions.
        // This is the standard Kadane's.
        int max_ending_here_no_del = arr[0];
        
        // max_ending_here_with_del: Max sum of subarray ending at current index, with exactly one deletion.
        // For the first element, if we consider a deletion, it leaves an empty array,
        // which is not allowed. So, it's effectively max sum ending at arr[0] without deletion,
        // or a very small number if we assume deletion leads to non-empty result only for longer subarrays.
        // Initializing with arr[0] means "no deletion considered yet, current subarray sum is arr[0]".
        int max_ending_here_with_del = arr[0]; 
        
        // overall_max_sum: The global maximum sum found so far, considering both states.
        // Initialize with arr[0] as a single element is a valid non-empty subarray.
        int overall_max_sum = arr[0];

        for (int i = 1; i < n; i++) {
            // To calculate max_ending_here_with_del for current index i:
            // Option 1: Delete arr[i]. The sum comes from max_ending_here_no_del from the previous index (i-1).
            // Option 2: Don't delete arr[i]. The deletion happened somewhere before i, so extend the previous
            // max_ending_here_with_del by adding arr[i].
            max_ending_here_with_del = Math.max(max_ending_here_no_del, max_ending_here_with_del + arr[i]);

            // Calculate max_ending_here_no_del for current index i (standard Kadane's logic):
            // Option 1: Start a new subarray with arr[i] (if arr[i] is greater than extending the previous).
            // Option 2: Extend the previous max_ending_here_no_del by adding arr[i].
            max_ending_here_no_del = Math.max(arr[i], max_ending_here_no_del + arr[i]);
            
            // Update the overall maximum sum. It could be either a subarray without deletion
            // or a subarray with one deletion.
            overall_max_sum = Math.max(overall_max_sum, max_ending_here_no_del);
            overall_max_sum = Math.max(overall_max_sum, max_ending_here_with_del);
        }

        return overall_max_sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1186_MaximumSubarraySumWithOneDeletion_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1186_maximum_subarray_sum_with_one_deletion/java/Solution1186_MaximumSubarraySumWithOneDeletion_Approach1Test.java)
- [`Solution1186_MaximumSubarraySumWithOneDeletion_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1186_maximum_subarray_sum_with_one_deletion/java/Solution1186_MaximumSubarraySumWithOneDeletion_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
