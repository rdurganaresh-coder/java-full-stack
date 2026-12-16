<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1509 — Minimum Difference Between Largest and Smallest Value in Three Moves

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1509** | 🟡 Medium | Array, Greedy, Sorting | [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1.java`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1.java) · [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2.java`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2.java) · [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach3.java`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

In one move, you can choose one element of `nums` and change it to **any value**.

Return _the minimum difference between the largest and smallest value of`nums` **after performing at most three moves**_.

**Example 1:**
    
    
    **Input:** nums = [5,3,2,4]
    **Output:** 0
    **Explanation:** We can make at most 3 moves.
    In the first move, change 2 to 3. nums becomes [5,3,3,4].
    In the second move, change 4 to 3. nums becomes [5,3,3,3].
    In the third move, change 5 to 3. nums becomes [3,3,3,3].
    After performing 3 moves, the difference between the minimum and maximum is 3 - 3 = 0.
    

**Example 2:**
    
    
    **Input:** nums = [1,5,0,10,14]
    **Output:** 1
    **Explanation:** We can make at most 3 moves.
    In the first move, change 5 to 0. nums becomes [1,0,0,10,14].
    In the second move, change 10 to 0. nums becomes [1,0,0,0,14].
    In the third move, change 14 to 1. nums becomes [1,0,0,0,1].
    After performing 3 moves, the difference between the minimum and maximum is 1 - 0 = 1.
    It can be shown that there is no way to make the difference 0 in 3 moves.

**Example 3:**
    
    
    **Input:** nums = [3,100,20]
    **Output:** 0
    **Explanation:** We can make at most 3 moves.
    In the first move, change 100 to 7. nums becomes [3,7,20].
    In the second move, change 20 to 7. nums becomes [3,7,7].
    In the third move, change 3 to 7. nums becomes [7,7,7].
    After performing 3 moves, the difference between the minimum and maximum is 7 - 7 = 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1.java`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Topic** :  Greedy, Sort

**I remember solving this Google OA problem three years ago.**
___

**Solution 1**

If the length of the input array is 4 or fewer, the answer is 0 because we can make all numbers equal with up to 3 moves.

Three moves means that **we can remove 3 numbers from the input array to make the remaining numbers equal to any number in the array**.

If we have more than 4 numbers, the **greedy intuition** suggests that excluding a total of 3 elements from both the leftmost and rightmost ends of the sorted array minimizes the difference between the maximum and minimum values remaining in the array.

This can simply be proven by contradiction. If we do not remove such numbers (three from both the leftmost and rightmost sides), then either the maximum or minimum of the array might be among the first three or last three numbers after sorting, potentially increasing the difference between them.

The solution involves iterating through the number of elements removed from the leftmost side. If we choose `i` elements from the leftmost side, then we must choose `3 - i` elements from the right side to remove.

**Complexity**:
* Time Complexity : `O(n log n)`
* Space Complexity : `O(1)`

<br/><br/>
**Solution 2**

Another approach involves computing the difference between the maximum and minimum values within each sliding window of size `len(nums) - 3`. This approach simplifies the implementation and enhances readability compared to the previous method.

**Complexity**:
* Time Complexity : `O(n log n)`
* Space Complexity : `O(1)`

<br/>

**Bonus**

We only need the first four numbers and the last four numbers, so there\'s no need to sort the entire array. We can use an array of size 4 to keep track of both the top 4 largest and the top 4 smallest elements.

Here is the simple and clean implementation:

Illustration of the above logic :

**Complexity**:
* Time Complexity : `O(n)`
* Space Complexity : `O(1)`

**Feel free to leave a comment if something is confusing, or if you have any suggestions on how I can improve the post.**

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/solutions/5406010/)_

```java
import java.util.*;

public class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1 {

    public int minDifference(int[] nums) {
        int numsSize = nums.length;

        // If the array has 4 or fewer elements, return 0
        if (numsSize <= 4) return 0;

        Arrays.sort(nums);

        int minDiff = Integer.MAX_VALUE;

        // Four scenarios to compute the minimum difference
        for (int left = 0, right = numsSize - 4; left < 4; left++, right++) {
            minDiff = Math.min(minDiff, nums[right] - nums[left]);
        }

        return minDiff;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2.java`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2.java)

```java
import java.util.*;

public class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2 {

    public int minDifference(int[] nums) {
        int numsSize = nums.length;
        if (numsSize <= 4) {
            return 0;
        }

        // Find the four smallest elements using a fixed-size max heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            Collections.reverseOrder()
        );
        for (int num : nums) {
            maxHeap.offer(num);
            if (maxHeap.size() > 4) {
                maxHeap.poll();
            }
        }
        List<Integer> smallestFour = new ArrayList<>(maxHeap);
        Collections.sort(smallestFour);

        // Find the four largest elements using a fixed-size min heap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > 4) {
                minHeap.poll();
            }
        }
        List<Integer> largestFour = new ArrayList<>(minHeap);
        Collections.sort(largestFour);

        int minDiff = Integer.MAX_VALUE;
        // Four scenarios to compute the minimum difference
        for (int i = 0; i < 4; i++) {
            minDiff = Math.min(
                minDiff,
                largestFour.get(i) - smallestFour.get(i)
            );
        }

        return minDiff;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach3.java`](./Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach3.java)

```java
import java.util.*;

public class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach3 {
    public int minDifference(int[] nums) {
        if(nums.length <= 4)
            return 0;

        Arrays.sort(nums);
        int res = Integer.MAX_VALUE;
        for(int l = 0; l < 4; l++){
            int r = nums.length - 4 + l;
            res = Math.min(res, nums[r] - nums[l]);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1509_minimum_difference_between_largest_and_smallest_value_in_three/java/Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1Test.java)
- [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1509_minimum_difference_between_largest_and_smallest_value_in_three/java/Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2Test.java)
- [`Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1509_minimum_difference_between_largest_and_smallest_value_in_three/java/Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
