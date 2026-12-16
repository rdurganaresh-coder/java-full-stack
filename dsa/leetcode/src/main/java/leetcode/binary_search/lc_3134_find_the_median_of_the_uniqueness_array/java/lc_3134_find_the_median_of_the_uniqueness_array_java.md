<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3134 — Find the Median of the Uniqueness Array

### *Binary Search · Array, Hash Table, Binary Search, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3134** | 🔴 Hard | Array, Hash Table, Binary Search, Sliding Window | [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach1.java`](./Solution3134_FindTheMedianOfTheUniquenessArray_Approach1.java) · [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach2.java`](./Solution3134_FindTheMedianOfTheUniquenessArray_Approach2.java) · [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach3.java`](./Solution3134_FindTheMedianOfTheUniquenessArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. The **uniqueness array** of `nums` is the sorted array that contains the number of distinct elements of all the subarrays of `nums`. In other words, it is a sorted array consisting of `distinct(nums[i..j])`, for all `0 <= i <= j < nums.length`.

Here, `distinct(nums[i..j])` denotes the number of distinct elements in the subarray that starts at index `i` and ends at index `j`.

Return the **median** of the **uniqueness array** of `nums`.

**Note** that the **median** of an array is defined as the middle element of the array when it is sorted in non-decreasing order. If there are two choices for a median, the **smaller** of the two values is taken.

**Example 1:**

**Input:** nums = [1,2,3]

**Output:** 1

**Explanation:**

The uniqueness array of `nums` is `[distinct(nums[0..0]), distinct(nums[1..1]), distinct(nums[2..2]), distinct(nums[0..1]), distinct(nums[1..2]), distinct(nums[0..2])]` which is equal to `[1, 1, 1, 2, 2, 3]`. The uniqueness array has a median of 1. Therefore, the answer is 1.

**Example 2:**

**Input:** nums = [3,4,3,4,5]

**Output:** 2

**Explanation:**

The uniqueness array of `nums` is `[1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3]`. The uniqueness array has a median of 2. Therefore, the answer is 2.

**Example 3:**

**Input:** nums = [4,3,5,4]

**Output:** 2

**Explanation:**

The uniqueness array of `nums` is `[1, 1, 1, 1, 2, 2, 2, 3, 3, 3]`. The uniqueness array has a median of 2. Therefore, the answer is 2.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Search + Sliding Window - O(Nlog(N)) — [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach1.java`](./Solution3134_FindTheMedianOfTheUniquenessArray_Approach1.java)

#### 📝 Explanation

**Intuition**

The idea is median of the uniqueness array k can actually be used to find number of sub arrays which has at most k elements. As it is the median of the array then this is the minimum value which satisfies total number of sub arrays which has at most k unique elements >= total sub arrays / 2.

**Approach**

Sliding window can be used to find number of sub arrays which has At most k elements. Binary search finds the feasibility and the minimum of it.
feasibility condition will be
atMost(k) >= total number of sub arrays / 2. because it is the middle element.

**Complexity**

- Time complexity:
- As we itirate the array log(N) times and each itiration takes O(N).
- overall complexity O(Nlog(N))

- Space complexity:
- As we are using a map which can be of maximum size N.
- O(N) is the final space complexity.

_Explanation source: [original post](https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/solutions/8332401/)_

```java
import java.util.*;

public class Solution3134_FindTheMedianOfTheUniquenessArray_Approach1 {
    long atMost(int k, int[] nums){
        int i = 0, unqNums = 0;
        long res = 0;
        Map<Integer, Integer> count = new HashMap();
        for(int j = 0; j < nums.length; j++){
            int cNum = nums[j];
            //updates count
            count.put(cNum, count.getOrDefault(cNum, 0) + 1);
            if(count.get(cNum) == 1){
                unqNums++;
            }
            //move i to reach valid space
            while(unqNums > k){
                int startNum = nums[i];
                count.put(startNum, count.get(startNum) - 1);
                if(count.get(startNum) == 0){
                    unqNums--;
                }
                i++;
            }
            //count of subArrays ending at j = (j - i + 1)
            res += j - i + 1;
        }
        return res;

    }
    boolean check(int mid, int[] nums, int length, long totalElements){
        //total Number of sub arrays, so total number of entries in the 
        //uniquness array
        long nOfSubAsWthAtmKUnqNums = atMost(mid, nums);
        if(nOfSubAsWthAtmKUnqNums * 2 >= totalElements) return true;
        return false;
    }
    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        long totalElements = (long)(n) * (n + 1) / 2;
        //search space, number of unique elements will be in the range 1 to n.
        int low = 1, hi = n;
        while(low < hi){
            //k of our calculation
            int mid = low + (hi - low) / 2;
            if(check(mid, nums, n, totalElements)){
                hi = mid;
            }else{
                low = mid + 1;
            }
        }
        return low;
    }
}
```

### 💡 Approach 2: Java | Explained | Sliding Window + Binary search — [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach2.java`](./Solution3134_FindTheMedianOfTheUniquenessArray_Approach2.java)

#### 📝 Explanation

**Intuition**

We want to find a value (median of uniqueness) such that at least half of all subarrays contain at most that many distinct elements. Each subarray has a "uniqueness" count equal to the number of distinct elements it contains. If we count all subarrays with uniqueness ≤ x, we want to find the smallest x where this count reaches at least half of all possible subarrays.

**Approach**

- Use binary search for the uniqueness value x in the range [1, n], where n is the array length.

- For a given x, count how many subarrays have at most x distinct elements.

- To count this efficiently, use the two pointers/sliding window approach:

    - Expand the right pointer while keeping track of element frequencies.

    - If distinct element count exceeds x, move the left pointer until it doesn't.

    - Add the length of the current valid window to the result.

- Since the total number of subarrays is n*(n+1)/2, find the smallest x so that the count of subarrays with uniqueness ≤ x is at least half of the total.
**Complexity**

- Time complexity:
O(nlogn), where n is the length of the array. The binary search runs in
O(logn) and for each step we do and O(n) sliding window count.

- Space complexity:
O(n) for the frequency HashMap in the worst case when all elements are distinct.

_Explanation source: [original post](https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/solutions/7015418/)_

```java
import java.util.*;

public class Solution3134_FindTheMedianOfTheUniquenessArray_Approach2 {
    int len;

    public int medianOfUniquenessArray(int[] nums) {
        this.len = nums.length;
        long totalSubarrays = (long) len * (len + 1) / 2; // total number of subarrays

        int left = 1, right = len;
        // Binary search on the uniqueness value
        while (left < right) {
            int mid = (left + right) / 2;
            // Check if count of subarrays with uniqueness ≤ mid is at least half
            if (countSubarraysWithAtMost(nums, mid) * 2 >= totalSubarrays) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    // Helper to count subarrays where distinct elements ≤ target
    private long countSubarraysWithAtMost(int[] nums, int target) {
        int left = 0, right = 0;
        HashMap<Integer, Integer> freq = new HashMap<>();
        long count = 0;

        while (right < len) {
            // Increment frequency of current element
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            // If distinct count exceeds target, shrink from left
            while (freq.size() > target) {
                freq.put(nums[left], freq.get(nums[left]) - 1);
                if (freq.get(nums[left]) == 0) {
                    freq.remove(nums[left]);
                }
                left++;
            }

            // Add number of valid subarrays ending at right
            count += right - left + 1;
            right++;
        }
        return count;
    }
}
```

### 💡 Approach 3: java easy binary search+2 pointer — [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach3.java`](./Solution3134_FindTheMedianOfTheUniquenessArray_Approach3.java)

#### 📝 Explanation

**Intuition**

whenever we see something like find the nth number or find the kth number indirectly find the median etc . One thing that hit hard into my mind is the question is talking about binary search on answers
**Approach**

so i will binary swarch on the candidate answers since we have total of n*(n+1)/2 arrays we have n*(n+1)/2 entries in the uniqueness array and we are supposed to give the middle one .
we will calculate the number of subarrays having unique elements less than equal to mid for this we make use of hashmap and sliding window technique if from l to r we have an array satsfying condition that number of distinct elements less than equal to k then subarray from l+1 to r l+2 to r and so on from r to r is also satisfying the consraint if constraint is voilated increase the l pointer until the constraint is satisfied .

**Complexity**

- Time complexity:
O(nlogn)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/solutions/6547788/)_

```java
import java.util.*;

import java.util.HashMap;

public class Solution3134_FindTheMedianOfTheUniquenessArray_Approach3 {
    public long countSubbarrays(int nums[], int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        long cnt = 0; // Use long to prevent overflow
        int i = 0;

        for (int j = 0; j < nums.length; j++) {
            int curr = nums[j];
            map.put(curr, map.getOrDefault(curr, 0) + 1);

            while (map.size() > k) {
                int c = nums[i++];
                map.put(c, map.get(c) - 1);
                if (map.get(c) == 0) {
                    map.remove(c);
                }
            }
            cnt += (j - i + 1); 
        }
        return cnt;
    }

    public int medianOfUniquenessArray(int[] nums) {
        int n = nums.length;
        long s = (long) n * (n + 1) / 2;  
        int low = 1, high = nums.length, ans = 0;  

        while (low <= high) {
            int mid = (low + high) / 2;
            long cnt = countSubbarrays(nums, mid);

            if (cnt * 2 >= s) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution3134_FindTheMedianOfTheUniquenessArray_Approach3();
        int[] nums = {1, 2, 3, 1, 2, 3};
        System.out.println(sol.medianOfUniquenessArray(nums)); // Example test
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3134_find_the_median_of_the_uniqueness_array/java/Solution3134_FindTheMedianOfTheUniquenessArray_Approach1Test.java)
- [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3134_find_the_median_of_the_uniqueness_array/java/Solution3134_FindTheMedianOfTheUniquenessArray_Approach2Test.java)
- [`Solution3134_FindTheMedianOfTheUniquenessArray_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3134_find_the_median_of_the_uniqueness_array/java/Solution3134_FindTheMedianOfTheUniquenessArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
