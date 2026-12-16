<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2035 — Partition Array Into Two Arrays to Minimize Sum Difference

### *Dynamic Programming · Array, Two Pointers, Binary Search, Dynamic Programming, Bit Manipulation, Meet in the Middle, Sorting, Ordered Set, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2035** | 🔴 Hard | Array, Two Pointers, Binary Search, Dynamic Programming, Bit Manipulation, Meet in the Middle, Sorting, Ordered Set, Bitmask | [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference.java`](./Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference.java) | [Open Problem](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of `2 * n` integers. You need to partition `nums` into **two** arrays of length `n` to **minimize the absolute difference** of the **sums** of the arrays. To partition `nums`, put each element of `nums` into **one** of the two arrays.

Return _the**minimum** possible absolute difference_.

**Example 1:**

![example-1](./images/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference_img1.png)
    
    
    **Input:** nums = [3,9,7,3]
    **Output:** 2
    **Explanation:** One optimal partition is: [3,9] and [7,3].
    The absolute difference between the sums of the arrays is abs((3 + 9) - (7 + 3)) = 2.
    

**Example 2:**
    
    
    **Input:** nums = [-36,36]
    **Output:** 72
    **Explanation:** One optimal partition is: [-36] and [36].
    The absolute difference between the sums of the arrays is abs((-36) - (36)) = 72.
    

**Example 3:**

![example-3](./images/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference_img2.png)
    
    
    **Input:** nums = [2,-1,0,4,-2,-9]
    **Output:** 0
    **Explanation:** One optimal partition is: [2,4,-9] and [-1,0,-2].
    The absolute difference between the sums of the arrays is abs((2 + 4 + -9) - (-1 + 0 + -2)) = 0.
    

**Constraints:**

  * `1 <= n <= 15`
  * `nums.length == 2 * n`
  * `-10^7 <= nums[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: The only solution you will understand | Not Easy | But Detailed — [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference.java`](./Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference.java)

#### 📝 Explanation

**Please upvote, this was a difficult one.**

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/solutions/7140543/)_

```java
import java.util.*;

public class Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifference {
    public int minimumDifference(int[] nums) {

       /*
            Problem Statement:
            -----------------
            We are given an array of length 2n (where n ∈ [1, 15]).
            Each number in the array lies within the range [-1e7, 1e7].

            What we need to do:
            -------------------
            - Split the array into two partitions of equal size (n elements each).
            - Our goal is to minimize the difference between the sums of the two partitions.
            - In mathematical terms, we want to minimize:
                    | sum(partition1) - sum(partition2) |

            Initial Thoughts (Brute Force):
            -------------------------------
            - One naive approach is to directly try every possible way of choosing n elements out of 2n.
            - That means we would need to evaluate 2nCn subsets.
            - Example: If n = 15, then we must compute 30C15 ≈ 155 million (~10^8) possibilities.
            - Clearly, this number is far too large to handle within reasonable time constraints.
            - Hence, brute force is NOT possible here.

            Key Observations:
            -----------------
            1. The total sum of all elements is fixed.
            So, if we know the sum of one chosen partition, the other partition's sum is automatically determined.
            This means we don’t need to explicitly compute both partitions separately.

            2. What we are really minimizing is:
                    | totalSum - 2 * chosenSubsetSum |
            Because if one subset has sum = chosenSubsetSum,
            then the other subset’s sum = totalSum - chosenSubsetSum.

            3. This leads us to the idea that we only need to focus on finding a subset sum that is
            as close as possible to totalSum / 2.

            Refined Approach: Meet-in-the-Middle
            ------------------------------------
            - Since n ≤ 15, we can split the array into two halves of size n each.
            - Each half has at most 2^15 = 32768 subsets → small enough to enumerate exhaustively.
            - For each half:
                → Generate all possible subset sums.
                → Additionally, group them according to the number of elements chosen
                (because finally we must choose exactly n elements in total).

            - After this preprocessing, we proceed as follows:
                1. For each possible count of elements chosen from the left half (say k),
                we must complement it with (n - k) elements chosen from the right half.
                2. For every subset sum S1 from the left half with k elements,
                look into the right half's subset sums of size (n - k).
                3. Our target is to find the S2 such that (S1 + S2) is as close as possible to totalSum / 2.
                Because this minimizes the final difference.

            - To achieve this efficiently, we sort the subset sums of each group from the right half.
            - Then, for each S1 from the left, we perform binary search on the right group's sorted sums
            to find the closest S2.
            - With this, we can calculate:
                    | totalSum - 2 * (S1 + S2) |
            and keep track of the global minimum.

            Complexity Analysis:
            --------------------
            Subset Generation:
                - Each half has 2^(n/2) subsets, and for each subset we may process up to n elements.
                - This gives O(n * 2^(n/2)) time.

            Sorting:
                - We sort each group of subset sums.
                - Sorting all groups together is bounded by O(2^(n/2) * log(2^(n/2))) ≈ O(2^(n/2) * n).

            Binary Search:
                - For every subset sum on the left (≈ 2^(n/2)), we perform binary search on the right sums.
                - This gives O(2^(n/2) * log(2^(n/2))).

            Overall Time Complexity:
                - O(n * 2^(n/2)) + O(2^(n/2) * log(2^(n/2)))
                - For n = 15, this is well within computational limits.

            Space Complexity:
            -----------------
            - Each half stores up to 2^(n/2) subset sums.
            - Thus, total space = O(2^(n/2)), which is feasible.
        */


        int n = nums.length / 2 ;

        List<List<Integer>> leftSide = calculateSubsetSum(0, n - 1, nums, n) ;
        List<List<Integer>> rightSide = calculateSubsetSum(n, 2 * n - 1, nums, n) ; 

        int totalSum = 0 ;
        for (int num : nums) totalSum += num ;

        int halfSum = totalSum / 2 ;

        int res = Integer.MAX_VALUE ;

        for (int i = 0 ; i <= n ; i ++) 
        {
            for (int S1 : leftSide.get(i)) 
            {
                int target = halfSum - S1 ;

                int S2 = binary(rightSide.get(n - i), target) ;

                int sum = S1 + S2 ;

                res = Math.min(res, Math.abs(2 * sum - totalSum)) ;
            }
        }

        return res ;
    }

    
    List<List<Integer>> calculateSubsetSum(int left, int right, int[] nums, int n) 
    {
        List<List<Integer>> res = new ArrayList<>() ;
        for (int i = 0 ; i <= n ; i ++) res.add(new ArrayList<>()) ;

        int len = right - left + 1 ;

        int total = 1 << len ;

        for (int mask = 0 ; mask < total ; mask ++) 
        {
            int sum = 0 ;

            int bits = 0 ;

            for (int j = 0 ; j < len ; j ++) 
            {
                if ((mask & (1 << j)) != 0) 
                {
                    sum += nums[left + j] ;
                    bits++ ;
                }
            }
            res.get(bits).add(sum);
        }

        for (int i = 0 ; i <= n ; i ++) Collections.sort(res.get(i)) ;

        return res ; 
    }

    int binary(List<Integer> list, int target) 
    {
        Integer r1 = binaryUp(list, target) ;

        Integer r2 = binaryDown(list, target); 

        if (r1 == null) return r2 ;
        if (r2 == null) return r1 ;

        return Math.abs(target - r1) > Math.abs(target - r2) ? r2 : r1;
    }

    Integer binaryUp(List<Integer> list, int target) 
    {
        int low = 0 ;

        int high = list.size() - 1 ;

        Integer ans = null ;

        while (low <= high) 
        {
            int mid = low + (high - low) / 2 ;

            if (list.get(mid) >= target) 
            {
                ans = list.get(mid);
                high = mid - 1;
            } 
            else 
            {
                low = mid + 1 ;
            }
        }
        return ans ;
    }

    Integer binaryDown(List<Integer> list, int target) 
    {
        int low = 0 ;

        int high = list.size() - 1 ;

        Integer ans = null ;

        while (low <= high) 
        {
            int mid = low + (high - low) / 2 ;

            if (list.get(mid) <= target) 
            {
                ans = list.get(mid) ;
                low = mid + 1 ;
            } 
            else 
            {
                high = mid - 1 ;
            }
        }
        
        return ans ;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifferenceTest.java`](../../../../../../test/java/leetcode/dp/lc_2035_partition_array_into_two_arrays_to_minimize_sum_difference/java/Solution2035_PartitionArrayIntoTwoArraysToMinimizeSumDifferenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
