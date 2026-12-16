<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1508 — Range Sum of Sorted Subarray Sums

### *Binary Search · Array, Two Pointers, Binary Search, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1508** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting, Prefix Sum | [`Solution1508_RangeSumOfSortedSubarraySums_Approach1.java`](./Solution1508_RangeSumOfSortedSubarraySums_Approach1.java) · [`Solution1508_RangeSumOfSortedSubarraySums_Approach2.java`](./Solution1508_RangeSumOfSortedSubarraySums_Approach2.java) · [`Solution1508_RangeSumOfSortedSubarraySums_Approach3.java`](./Solution1508_RangeSumOfSortedSubarraySums_Approach3.java) | [Open Problem](https://leetcode.com/problems/range-sum-of-sorted-subarray-sums/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the array `nums` consisting of `n` positive integers. You computed the sum of all non-empty continuous subarrays from the array and then sorted them in non-decreasing order, creating a new array of `n * (n + 1) / 2` numbers.

_Return the sum of the numbers from index_`left` _to index_`right` (**indexed from 1**)_, inclusive, in the new array._ Since the answer can be a huge number return it modulo `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4], n = 4, left = 1, right = 5
    **Output:** 13 
    **Explanation:** All subarray sums are 1, 3, 6, 10, 2, 5, 9, 3, 7, 4. After sorting them in non-decreasing order we have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 1 to ri = 5 is 1 + 2 + 3 + 3 + 4 = 13. 
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], n = 4, left = 3, right = 4
    **Output:** 6
    **Explanation:** The given array is the same as example 1. We have the new array [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]. The sum of the numbers from index le = 3 to ri = 4 is 3 + 3 = 6.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4], n = 4, left = 1, right = 10
    **Output:** 50
    

**Constraints:**

  * `n == nums.length`
  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 100`
  * `1 <= left <= right <= n * (n + 1) / 2`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1508_RangeSumOfSortedSubarraySums_Approach1.java`](./Solution1508_RangeSumOfSortedSubarraySums_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Sliding Window**

**Intuition**

We don\'t actually need to generate all possible subarrays, sort them, and then sum the required range. Such an approach would be highly inefficient.

Instead, we can use the properties of subarray sums and use a combination of sliding window and binary search techniques to solve this problem efficiently. The core ideas are:

1. We can calculate the sum of all subarrays ending at a particular index in linear time using a sliding window approach.
2. We can use binary search to find the Kth smallest subarray sum without actually generating and sorting all subarray sums.
3. We can use the principle of inclusion-exclusion to calculate the sum of subarrays in a given range.

The intuition behind using a sliding window is that as we move the window, we can efficiently update the sum of subarrays ending at the current index. This allows us to count the number of subarrays with sum less than or equal to a given threshold and calculate their total sum.

The binary search comes into play when we need to find the Kth smallest subarray sum. We can binary search on the possible sum values (from the minimum possible subarray sum to the maximum possible subarray sum) and use our sliding window method to count how many subarrays have a sum less than or equal to the current mid value.

Finally, the principle of inclusion-exclusion allows us to calculate the sum of subarrays from index left to right by subtracting the sum of the first (left-1) subarrays from the sum of the first right subarrays.

**Approach**

Let\'s break down the approach:

1. **Initialization:**
   - We define constants and instance variables:
     - `MODULUS`: The modulo value (10^9 + 7) to handle large sums.
     - `maxSubarraySum`: To store the maximum possible subarray sum.
     - `minSubarraySum`: To store the minimum possible subarray sum.

2. **countAndSumSubarrays method:**
   This method is the core of our sliding window approach. It counts the number of subarrays with sum less than or equal to a given threshold and calculates their total sum.

   - We use two pointers, `start` and `end`, to define our window.
   - As we move the `end` pointer:
     - We update `runningSum` which represents the sum of all subarrays ending at the current index.
     - We update `currentWindowSum` which is the sum of elements in the current window.
   - If `currentWindowSum` exceeds the threshold, we shrink the window from the left.
   - We count the number of valid subarrays ending at the current index and add their sums to `totalSum`.
   - Finally, we return a pair of the count and total sum.

3. **calculateSumOfFirstKSubarrays method:**
   This method uses binary search to find the Kth smallest subarray sum.

   - We perform binary search on the range from `minSubarraySum` to `maxSubarraySum`.
   - For each mid value, we use `countAndSumSubarrays` to check how many subarrays have sum less than or equal to mid.
   - We adjust our search range based on this count.
   - Once we find the correct threshold, we calculate the sum of the first K subarrays.

4. **rangeSum method:**
   This is our main method that puts everything together.

   - We initialize `minSubarraySum` and `maxSubarraySum`.
   - We calculate the sum of the first `right` subarrays and subtract the sum of the first `left-1` subarrays.
   - We handle the modulo arithmetic to avoid overflow.

Now, let\'s dive deeper into each of these components:

**countAndSumSubarrays:**
This method is the heart of our solution. It uses a sliding window technique to efficiently count and sum subarrays. Here\'s how it works:

1. We initialize variables:
   - `count`: to keep track of the number of subarrays with sum <= threshold
   - `totalSum`: to sum up all these subarrays
   - `currentWindowSum`: to maintain the sum of the current window
   - `runningSum`: to keep track of the sum of all subarrays ending at the current index

2. We use two pointers, `start` and `end`, to define our window.

3. As we move the `end` pointer:
   - We update `runningSum` by adding `array[end] * (end - start + 1)`. This is because for each new element, we\'re adding it to all existing subarrays ending at the previous index, plus creating a new subarray with just this element.
   - We add the current element to `currentWindowSum`.

4. If `currentWindowSum` exceeds the threshold, we need to shrink our window:
   - We subtract `currentWindowSum` from `runningSum` because all subarrays including the start element are now invalid.
   - We remove the start element from `currentWindowSum` and move the start pointer.

5. After adjusting the window, we know that all subarrays ending at the current index and starting from start to end are valid. So we add `end - start + 1` to our count.

6. We add `runningSum` to `totalSum` to account for all these valid subarrays.

7. Finally, we return a pair of the count and total sum.

This method allows us to count and sum subarrays in O(n) time complexity, which is crucial for the efficiency of our overall solution.

**calculateSumOfFirstKSubarrays:**
This method uses binary search to find the Kth smallest subarray sum. Here\'s a detailed explanation:

1. We set our search range from `minSubarraySum` to `maxSubarraySum`. These values represent the smallest and largest possible subarray sums respectively.

2. We perform binary search on this range:
   - Calculate the mid value.
   - Use `countAndSumSubarrays` to find how many subarrays have sum <= mid.
   - If this count is less than K, we know our target sum is higher, so we search in the upper half.
   - Otherwise, we search in the lower half.

3. Once the binary search converges, we have found the threshold where exactly K subarrays have sum <= threshold.

4. We then call `countAndSumSubarrays` one more time with this threshold to get the exact count and sum.

5. Finally, we need to adjust our sum. The sum we got includes some subarrays with sum equal to the threshold that we don\'t want. We subtract `threshold * (count - K)` to remove these extra subarrays.

This binary search approach allows us to find the Kth smallest sum in O(log(sum) * n) time, where sum is the total sum of the array. This is much more efficient than generating and sorting all possible subarray sums.

**rangeSum:**
This is our main method that orchestrates the entire solution:

1. We start by initializing `minSubarraySum` and `maxSubarraySum`:
   - `minSubarraySum` is set to the smallest element in the array.
   - `maxSubarraySum` is set to the sum of all elements in the array.

2. We then calculate our result using the principle of inclusion-exclusion:
   - We calculate the sum of the first `right` subarrays using `calculateSumOfFirstKSubarrays`.
   - We subtract from this the sum of the first `left-1` subarrays.
   - This gives us the sum of subarrays from index `left` to `right`.

3. We handle the modulo arithmetic carefully to avoid overflow:
   - We add `MODULUS` before taking the final modulo to ensure we don\'t end up with a negative result.

4. Finally, we cast the result to an int and return it.

This approach allows us to solve the problem without ever explicitly generating all possible subarray sums, which would be prohibitively expensive for large inputs.

**Complexity**

- **Time complexity: O(n * log(sum))**

  Where n is the length of the input array and sum is the total sum of all elements in the array.

  Let\'s break this down:
  - The `rangeSum` method itself is O(n) for initializing `minSubarraySum` and `maxSubarraySum`.
  - It then calls `calculateSumOfFirstKSubarrays` twice, which dominates the time complexity.
  - `calculateSumOfFirstKSubarrays` performs a binary search, which takes O(log(sum)) iterations.
  - In each iteration, it calls `countAndSumSubarrays`, which is O(n).
  - Thus, the overall time complexity is O(n * log(sum)).

  This is significantly better than the naive approach of generating all subarrays (O(n^2)), sorting them (O(n^2 * log(n))), and then summing a range (O(n^2)).

- **Space complexity: O(1)**

  The space complexity is constant because we only use a fixed number of variables regardless of the input size. We don\'t create any data structures that grow with the input size.

  Here\'s a breakdown of the space used:
  - A few long variables (`maxSubarraySum`, `minSubarraySum`, etc.)
  - A few int variables in various methods
  - The input array, which is not counted in the additional space complexity as it\'s part of the input

  Even in the `countAndSumSubarrays` method, which uses a sliding window approach, we only use a constant amount of extra space to keep track of counts and sums.

**Counting Sort**

**Intuition**

The initial thought might be to generate all possible subarrays, compute their sums, sort these sums, and then sum the required range. However a straightforward approach would be inefficient for larger inputs.

Upon closer examination, we can observe that the problem exhibits characteristics suitable for a counting-based solution. The subarrays have a limited range of possible sums, and we\'re more interested in the frequency and order of these sums rather than the specific subarrays that produce them.

This observation leads to the idea of using a counting sort approach, which can efficiently handle the sorting aspect without explicitly generating and storing all subarray sums.

**Approach**

1. **Maximum Sum Calculation:**
   The first step involves determining the maximum possible sum of any subarray. This is achieved by summing all elements in the input array. This maximum sum serves as an upper bound for our counting array.

2. **Frequency Counting of Subarray Sums:**
   Next, we generate all possible subarrays and count the frequency of each sum. This is done using a nested loop structure. The outer loop selects the starting index of the subarray, while the inner loop extends the subarray to all possible ending indices. As we compute each subarray sum, we increment its count in the frequency array.

3. **Cumulative Frequency Calculation:**
   After counting the frequencies, we convert the count array into a cumulative frequency array. This step is crucial as it allows us to determine the position of each sum in the sorted order of all subarray sums.

4. **Range Sum Computation:**
   Finally, we iterate through the possible sum values from 1 to maxSum. For each sum, we check if its position in the sorted order falls within our target range (left to right). If it does, we add it to our result. The variable k keeps track of the current position in the sorted order of all subarray sums.

This approach effectively "sorts" the subarray sums without explicitly generating and storing them all, which is the core optimization in this solution.

**Complexity**

- **Time complexity: O(n^2 + m)**

  The time complexity of this algorithm can be broken down into several parts:

  1. Finding the maximum sum: O(n)
  2. Counting frequencies of subarray sums: O(n^2)
     This is the dominant factor in the time complexity. We have two nested loops, each potentially iterating up to n times.
  3. Calculating cumulative frequencies: O(m)
     Where m is the maximum sum, which is at most n * max(nums[i]).
  4. Computing the range sum: O(m)
     In the worst case, we iterate through all possible sum values up to the maximum sum.

  Therefore, the overall time complexity is O(n^2 + m). While this might seem high, it\'s important to note that for the given constraints (n \u2264 1000 and nums[i] \u2264 100), this approach is quite efficient in practice.

- **Space complexity: O(m)**

  The space complexity is dominated by the count array, which has a size of maxSum + 1. In the worst case, maxSum could be n * max(nums[i]), giving us a space complexity of O(n * max(nums[i])).

  Given the problem constraints:
  - n \u2264 1000
  - nums[i] \u2264 100

  The maximum possible sum (and thus the maximum size of our count array) is 1000 * 100 = 100,000.

  This fixed upper bound means that in practice, the space complexity can be considered O(1) for the given constraints. However, if we consider the general case where n and nums[i] can be arbitrarily large, the space complexity would be O(n * max(nums[i])).

**Priority Queue**

**Intuition**

The core challenge in this problem is to efficiently generate and process subarray sums without explicitly creating all possible subarrays. Our solution uses a key insight: we can generate these sums in a sorted order on-the-fly, eliminating the need for a separate, costly sorting step.

This approach is based on the concept of lazy evaluation, where we only compute and consider subarray sums as we need them, rather than generating all possible sums upfront.

**Approach**

1. **Priority Queue Initialization:**
   - We use a priority queue (min-heap) to keep track of the smallest subarray sum at any given time.
   - The queue stores custom objects (`SubarraySum`) containing:
     - The current sum of the subarray
     - The start index of the subarray
     - The end index of the subarray
   - We initialize the queue with n elements, each representing a single-element subarray.

2. **Iterative Sum Generation:**
   - We iterate \'right\' times, each time:
     a. Extract the smallest sum from the queue (which is guaranteed to be the next smallest sum overall).
     b. If the iteration count is between \'left\' and \'right\', we add this sum to our result.
     c. If the extracted subarray doesn\'t end at the last element of the original array, we "grow" it:
        - Extend the subarray by one element to the right.
        - Recalculate the sum.
        - Insert this new subarray back into the priority queue.

3. **Result Accumulation:**
   - We keep a running total of the sums we\'ve seen between the \'left\' and \'right\' iterations.
   - This total is our final answer, which we return after applying the modulo operation.

**Key Optimizations**

1. **Space Efficiency:**
   - Instead of storing all possible subarrays (which would be O(n^2)), we only store at most n subarrays in the queue at any time.

2. **Time Efficiency:**
   - By using a priority queue, we always have access to the next smallest sum in O(log n) time.
   - We avoid sorting the entire list of all possible subarray sums, which would be O(n^2 log n).

3. **Lazy Evaluation:**
   - We only compute larger subarrays as needed, saving unnecessary computations.

 **Implementation Details**

The `SubarraySum` class is crucial for encapsulating the state of each subarray:
- `sum`: Stores the current sum of the subarray.
- `start` and `end`: Keep track of the subarray\'s boundaries, allowing us to extend it efficiently.

The `PriorityQueue` is initialized with a custom comparator that orders `SubarraySum` objects based on their `sum` value, ensuring we always extract the smallest sum first.

**Complexity Analysis**

**Time Complexity (TC):O(n^2 * log(n))**

1. Initialization: O(n)
   - Creating the PriorityQueue and initializing it with n elements (one for each number in nums) takes O(n) time.

2. Main loop: O(right * log(n))
   - The main loop runs \'right\' times.
   - In each iteration:
     a. Polling from the PriorityQueue: O(log(n))
     b. Potentially adding a new element to the PriorityQueue: O(log(n))
   - So, each iteration of the loop takes O(log(n)) time.

Therefore, the overall time complexity is O(n + right * log(n)).

In the worst case, where right = n * (n+1) / 2 (the total number of possible subarrays), the time complexity becomes O(n^2 * log(n)).

 **Explanation:**
   - The initialization phase takes O(n) time because we iterate through the input array once to create SubarraySum objects and add them to the PriorityQueue.
   - The main loop runs \'right\' times, which in the worst case could be n * (n+1) / 2 (total number of subarrays).
   - In each iteration of the main loop:
     * We poll from the PriorityQueue, which takes O(log(n)) time in a heap-based implementation.
     * We might add a new element to the PriorityQueue, which also takes O(log(n)) time.
   - These operations dominate the time complexity within the loop.

**Space Complexity (SC):O(n)**

1. PriorityQueue: O(n)
   - In the worst case, the PriorityQueue will contain all n elements from the input array.

2. SubarraySum objects: O(n)
   - We create at most n SubarraySum objects, one for each element in the input array.

3. Other variables: O(1)
   - The method uses a constant amount of additional space for variables like result, i, current, etc.

Therefore, the overall space complexity is O(n).

**Explanation:**
   - The PriorityQueue stores at most n SubarraySum objects at any given time. Even though we process more subarrays, we only keep track of at most n active subarrays simultaneously.
   - We create n SubarraySum objects initially, and reuse them throughout the algorithm.
   - The space used by other variables is constant and doesn\'t grow with the input size.

**Brute Force**

**Intuition**

We need to do a few things here:

1. Find all possible continuous subarrays from the given array.
2. Calculate the sum of each subarray.
3. Sort these sums.
4. Add up a specific range of these sorted sums.

As i have mentioned in my previous approach that at first glance, it seemed like a straightforward process, but potentially time-consuming for larger arrays.

**Approach**

Let\'s break down the solution step by step:

1. First, we create a list to store all the subarray sums. We call this list `subarraySums`.

2. We use two nested loops to generate all possible subarrays:
   - The outer loop (i) starts from the beginning of the array and represents the start of each subarray.
   - The inner loop (j) starts from i and goes to the end of the array, representing the end of each subarray.

3. As we go through these loops, we keep a running sum of the elements. Each time we add a new element to our current subarray, we add that sum to our `subarraySums` list.

4. After we\'ve found all subarray sums, we sort the `subarraySums` list in ascending order.

5. Finally, we sum up the elements in `subarraySums` from index `left-1` to `right-1` (remember, the problem uses 1-based indexing, but Java uses 0-based indexing, so we subtract 1).

6. As we sum these elements, we use the modulo operator (%) with 1000000007 (10^9 + 7) to keep the sum from getting too large, as specified in the problem.

**Complexity**

 **Time complexity: O(n^2 * log(n))**

Let\'s break this down:
1. Generating all subarrays takes O(n^2) time. For each element (n times), we potentially create a subarray going to the end of the array (another n times).
2. We create n*(n+1)/2 subarrays in total, which is O(n^2).
3. Sorting these O(n^2) sums takes O(n^2 * log(n^2)) time.
4. The final summation is at most O(n^2), which is overshadowed by the sorting time.

Therefore, the overall time complexity is dominated by the sorting step: We can simplify this: O(n^2 * log(n^2))

- log(n^2) = 2 * log(n)
- O(n^2 * log(n^2)) = O(n^2 * 2 * log(n)) = O(2 * n^2 * log(n))
- The constant 2 can be dropped in big O notation
- Thus, we arrive at the final time complexity: O(n^2 * log(n))

 **Space complexity: O(n^2)**

We store all subarray sums in a list. The number of subarrays is n*(n+1)/2, which is O(n^2).

_Explanation source: [original post](https://leetcode.com/problems/range-sum-of-sorted-subarray-sums/solutions/5583514/)_

```java
import java.util.*;

public class Solution1508_RangeSumOfSortedSubarraySums_Approach1 {

    public int rangeSum(int[] nums, int n, int left, int right) {
        ArrayList<Integer> storeSubarray = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            // Iterate through all indices ahead of the current index.
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                storeSubarray.add(sum);
            }
        }
        // Sort all subarray sum values in increasing order.
        Collections.sort(storeSubarray);

        // Find the sum of all values between left and right.
        int rangeSum = 0, mod = (int) 1e9 + 7;
        for (int i = left - 1; i <= right - 1; i++) {
            rangeSum = (rangeSum + storeSubarray.get(i)) % mod;
        }
        return rangeSum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1508_RangeSumOfSortedSubarraySums_Approach2.java`](./Solution1508_RangeSumOfSortedSubarraySums_Approach2.java)

```java
import java.util.*;

public class Solution1508_RangeSumOfSortedSubarraySums_Approach2 {

    public int rangeSum(int[] nums, int n, int left, int right) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            new Comparator<int[]>() {
                @Override
                public int compare(int[] o1, int[] o2) {
                    return o1[0] - o2[0];
                }
            }
        );
        for (int i = 0; i < n; i++) {
            pq.offer(new int[] { nums[i], i });
        }

        int ans = 0, mod = 1000000007;
        for (int i = 1; i <= right; i++) {
            int[] p = pq.poll();
            if (i >= left) ans = (ans + p[0]) % mod;
            if (p[1] < n - 1) {
                p[0] += nums[++p[1]];
                pq.offer(p);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1508_RangeSumOfSortedSubarraySums_Approach3.java`](./Solution1508_RangeSumOfSortedSubarraySums_Approach3.java)

```java
import java.util.*;

public class Solution1508_RangeSumOfSortedSubarraySums_Approach3 {

    private static final int MOD = 1000000007;

    public int rangeSum(int[] nums, int n, int left, int right) {
        long result =
            (sumOfFirstK(nums, n, right) - sumOfFirstK(nums, n, left - 1)) %
            MOD;
        // Ensure non-negative result
        return (int) ((result + MOD) % MOD);
    }

    // Helper function to count subarrays with sum <= target and their total sum.
    private Map.Entry<Integer, Long> countAndSum(
        int[] nums,
        int n,
        int target
    ) {
        int count = 0;
        long currentSum = 0, totalSum = 0, windowSum = 0;
        for (int j = 0, i = 0; j < n; ++j) {
            currentSum += nums[j];
            windowSum += nums[j] * (j - i + 1);
            while (currentSum > target) {
                windowSum -= currentSum;
                currentSum -= nums[i++];
            }
            count += j - i + 1;
            totalSum += windowSum;
        }
        return new AbstractMap.SimpleEntry<>(count, totalSum);
    }

    // Helper function to find the sum of the first k smallest subarray sums.
    private long sumOfFirstK(int[] nums, int n, int k) {
        int minSum = Arrays.stream(nums).min().getAsInt();
        int maxSum = Arrays.stream(nums).sum();
        int left = minSum, right = maxSum;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (countAndSum(nums, n, mid).getKey() >= k) right = mid - 1;
            else left = mid + 1;
        }
        Map.Entry<Integer, Long> result = countAndSum(nums, n, left);
        // There can be more subarrays with the same sum of left.
        return result.getValue() - left * (result.getKey() - k);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1508_RangeSumOfSortedSubarraySums_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1508_range_sum_of_sorted_subarray_sums/java/Solution1508_RangeSumOfSortedSubarraySums_Approach1Test.java)
- [`Solution1508_RangeSumOfSortedSubarraySums_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1508_range_sum_of_sorted_subarray_sums/java/Solution1508_RangeSumOfSortedSubarraySums_Approach2Test.java)
- [`Solution1508_RangeSumOfSortedSubarraySums_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1508_range_sum_of_sorted_subarray_sums/java/Solution1508_RangeSumOfSortedSubarraySums_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
