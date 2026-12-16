<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1838 — Frequency of the Most Frequent Element

### *Binary Search · Array, Binary Search, Greedy, Sliding Window, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1838** | 🟡 Medium | Array, Binary Search, Greedy, Sliding Window, Sorting, Prefix Sum | [`Solution1838_FrequencyOfTheMostFrequentElement_Approach1.java`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach1.java) · [`Solution1838_FrequencyOfTheMostFrequentElement_Approach2.java`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach2.java) · [`Solution1838_FrequencyOfTheMostFrequentElement_Approach3.java`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach3.java) | [Open Problem](https://leetcode.com/problems/frequency-of-the-most-frequent-element/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **frequency** of an element is the number of times it occurs in an array.

You are given an integer array `nums` and an integer `k`. In one operation, you can choose an index of `nums` and increment the element at that index by `1`.

Return _the**maximum possible frequency** of an element after performing **at most** _`k` _operations_.

**Example 1:**
    
    
    **Input:** nums = [1,2,4], k = 5
    **Output:** 3**Explanation:** Increment the first element three times and the second element two times to make nums = [4,4,4].
    4 has a frequency of 3.

**Example 2:**
    
    
    **Input:** nums = [1,4,8,13], k = 5
    **Output:** 2
    **Explanation:** There are multiple optimal solutions:
    - Increment the first element three times to make nums = [4,4,8,13]. 4 has a frequency of 2.
    - Increment the second element four times to make nums = [1,8,8,13]. 8 has a frequency of 2.
    - Increment the third element five times to make nums = [1,4,13,13]. 13 has a frequency of 2.
    

**Example 3:**
    
    
    **Input:** nums = [3,9,6], k = 2
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1838_FrequencyOfTheMostFrequentElement_Approach1.java`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1st Method :- Two Pointers / Sliding Window\uD83D\uDD25**

**Intuition \uD83D\uDE80**

The goal of the problem is to find the maximum frequency of an element in an array after performing certain operations. The operations involve adding or subtracting a given value `k` to elements in the array. To achieve this, the code uses a sliding window approach.

The intuition behind the sliding window is to maintain a valid subarray (window) that satisfies the given condition. By adjusting the window based on the sum of elements and the condition, the code efficiently explores different subarrays to find the maximum frequency.

**Approach \uD83D\uDE80**

1. **Sorting:**
   - The array `nums` is sorted in ascending order. Sorting is crucial for the sliding window approach, as it allows us to efficiently adjust the window based on the current element.

2. **Sliding Window:**
   - Two pointers, `left` and `right`, are used to define the subarray. The `right` pointer is advanced to include elements in the current subarray, while the `left` pointer is adjusted to maintain a valid subarray.

3. **Subarray Sum and Adjustments:**
   - `currentSum` represents the sum of elements in the current subarray. The code adds the current element (`nums[right]`) to this sum.
   - A while loop checks if the current subarray violates the condition (`sum + k < nums[right] * length`). If it does, the code adjusts the subarray by removing the leftmost element and updating the sum. This ensures that the condition is satisfied.

4. **Update Maximum Frequency:**
   - The maximum frequency (`maxFrequency`) is updated by comparing it with the length of the current subarray (`right - left + 1`). The length represents the number of elements in the valid subarray.

5. **Return Result:**
   - The final result is the maximum frequency found after processing the entire array.

In summary, the approach involves efficiently exploring different subarrays using a sliding window and adjusting the window based on the sum of elements and the given condition. Sorting the array is a key step to simplify the sliding window process. The code efficiently finds the maximum frequency by maintaining a valid subarray and updating the frequency as the window moves through the array.

**\u2712\uFE0FCode**

**Complexity \uD83D\uDE81**

**\uD83C\uDFF9Time complexity: O(n log n)**

- The code sorts the array, which has a time complexity of O(n log n), where n is the length of the input array `nums`.
- The main loop iterates through each element in the sorted array once, so it has a time complexity of O(n), where n is the length of the input array.
- Overall, the dominant factor is the sorting operation, making the time complexity O(n log n).

**\uD83C\uDFF9Space complexity: O(1)**

- The space complexity is O(1) because the code uses a constant amount of extra space, regardless of the size of the input array. The additional space is used for variables like `maxFrequency`, `currentSum`, and loop variables (`left` and `right`), and it does not depend on the input size. Hence, the space complexity is constant.

---
**2nd Method :- Sliding Window & Greedy\uD83D\uDD25**

**Intuition \uD83D\uDE80**

The goal of the problem is to find the maximum frequency of any element in a subarray after performing operations on the array. The operations involve adjusting the subarray by removing elements to minimize the difference between the product of the element and the length of the subarray and the sum of the subarray.

**Approach \uD83D\uDE80**

1. **Counting Sort:**
   - The initial step involves sorting the array in non-decreasing order using counting sort. This step ensures that elements are processed in ascending order during the main iteration.

2. **Sliding Window:**
   - The code uses a sliding window approach with two pointers (`start` and `i`) to define the current subarray.
   - `start` represents the leftmost index of the subarray, and `i` represents the rightmost index.

3. **Product and Sum Calculation:**
   - For each element in the sorted array, the code calculates the product of the element and the length of the current subarray (`subarrayProduct = nums[i] * subarrayLength`).
   - It also maintains the sum of elements in the current subarray (`subarraySum += nums[i]`).

4. **Adjustment of Subarray:**
   - If the difference between the product and the sum of the subarray exceeds the given limit (`k`), the subarray is adjusted.
   - The adjustment involves removing elements from the left of the subarray (`subarraySum -= nums[start]`) and updating the subarray length until the condition is satisfied.

5. **Update Maximum Frequency:**
   - The code updates the maximum frequency (`maxFrequency`) by comparing it with the length of the current subarray.
   - The length of the subarray represents the frequency of the current element in the subarray.

6. **Iteration Through Array:**
   - The iteration through the array continues until all elements are processed.

7. **Return Result:**
   - The final result returned is the maximum frequency found after processing the entire array.

**Summary**

The approach involves maintaining a sliding window and adjusting it as needed to satisfy the given condition. The code efficiently finds the maximum frequency by considering the product of elements and the length of the subarray, with counting sort aiding in sorting the array initially. The sliding window adjusts to minimize the difference between the product and the sum of the subarray, ensuring an optimal solution to the problem.

**\u2712\uFE0FCode**

**Complexity \uD83D\uDE81**

**\uD83C\uDFF9Time complexity: O(N + K)**

- **Counting Sort (sorting step):** O(N + K), where N is the length of the input array `nums`, and K is the range of values (maximum element in `nums`).
  - Counting sort has a linear time complexity because it iterates through the input array once to count the occurrences of each element and then reconstructs the sorted array.

- **Main Loop (sliding window):** O(N), where N is the length of the input array `nums`.
  - The main loop iterates through each element of the sorted array once.

The overall time complexity is dominated by the counting sort step, making the total time complexity O(N + K).

**\uD83C\uDFF9Space complexity: O(K)**

- **Counting Sort (sorting step):** O(K), where K is the range of values (maximum element in `nums`).
  - The space required for counting sort is proportional to the range of values in the input array.

- **Other Variables:** O(1).
  - The space required for variables such as `start`, `subarraySum`, `maxFrequency`, etc., is constant and does not depend on the input size.

The overall space complexity is O(K), where K is the range of values in the input array.

Note: The space complexity of the counting sort step dominates the overall space complexity. If the range of values (K) is significantly smaller than the length of the input array (N), the space complexity can be considered linear (O(N)).

---
**3rd Method :- Binary Search with Prefix Sum\uD83D\uDD25**

**The least efficient approach**

**Intuition \uD83D\uDE80**

The problem requires finding the maximum frequency of an element in a subarray after performing certain operations. The operations involve changing the elements in the subarray to make the difference between the maximum and minimum elements within a specified limit (k). The provided solution tackles this problem using a binary search approach.

**Approach \uD83D\uDE80**

1. **Sort the Array:**
   - The array is sorted in ascending order. Sorting simplifies the calculation of differences between adjacent elements.

2. **Calculate Differences and Prefix Sums:**
   - Differences between adjacent elements are calculated and stored in the `differences` array.
   - Prefix sums of the differences are calculated and stored in the `prefixSums` array. This aids in efficiently computing the sum of differences in subarrays.

3. **Binary Search for Maximum Frequency:**
   - A binary search is employed to find the maximum frequency that satisfies the given conditions.
   - The search space is narrowed down by adjusting the low and high pointers.

4. **isPossible Function:**
   - The `isPossible` function checks if it\'s possible to achieve a certain frequency with the allowed difference `k`.
   - It initializes the `times` variable based on the frequency and the last element in the subarray.
   - It iterates through the array, updating the `times` variable by considering the difference in prefix sums and new differences.
   - The minimum `times` is tracked, and the function returns true if the minimum `times` is within the allowed difference `k`.

**Explanation of Binary Search**

The binary search in this context is applied to find the maximum frequency efficiently. The search space is the potential frequencies that we can achieve. The `isPossible` function checks whether it\'s possible to achieve a given frequency with the allowed difference. The binary search updates the search space based on the result of this check until it finds the maximum frequency.

**Overall**

The approach leverages sorting, prefix sums, and binary search to efficiently find the maximum frequency of an element in a subarray while considering the allowed difference. The `isPossible` function plays a crucial role in determining the feasibility of achieving a certain frequency. The binary search optimally explores the space of potential frequencies.

**\u2712\uFE0FCode**

**Complexity \uD83D\uDE81**

**\uD83C\uDFF9Time complexity: O(n log n)**

1. **Sorting:**
   - The initial sorting of the array takes O(n log n) time, where n is the length of the array.

2. **Differences and Prefix Sums:**
   - Calculating differences and prefix sums involves iterating through the array once, which takes O(n) time.

3. **Binary Search:**
   - The binary search iterates log(n) times.

4. **isPossible Function:**
   - The `isPossible` function iterates through the array once, making it O(n).

The overall time complexity is dominated by the sorting step, making it O(n log n).

**\uD83C\uDFF9Space complexity: O(n)**

1. **Differences and Prefix Sums:**
   - Additional space is used to store the arrays `differences` and `prefixSums`, each of size n. Therefore, the space complexity for these arrays is O(n).

2. **Other Variables:**
   - Other variables like `low`, `high`, `mid`, `times`, and `minTimes` use constant space.

The overall space complexity is O(n) due to the additional arrays created for differences and prefix sums.

**Up Vote Guys**

_Explanation source: [original post](https://leetcode.com/problems/frequency-of-the-most-frequent-element/solutions/4300738/)_

```java
import java.util.*;

public class Solution1838_FrequencyOfTheMostFrequentElement_Approach1 {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        int ans = 0;
        long curr = 0;
        
        for (int right = 0; right < nums.length; right++) {
            long target = nums[right];
            curr += target;
            
            while ((right - left + 1) * target - curr > k) {
                curr -= nums[left];
                left++;
            }
            
            ans = Math.max(ans, right - left + 1);
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1838_FrequencyOfTheMostFrequentElement_Approach2.java`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach2.java)

```java
import java.util.*;

public class Solution1838_FrequencyOfTheMostFrequentElement_Approach2 {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        long curr = 0;
        
        for (int right = 0; right < nums.length; right++) {
            long target = nums[right];
            curr += target;
            
            if ((right - left + 1) * target - curr > k) {
                curr -= nums[left];
                left++;
            }
        }
        
        return nums.length - left;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1838_FrequencyOfTheMostFrequentElement_Approach3.java`](./Solution1838_FrequencyOfTheMostFrequentElement_Approach3.java)

```java
import java.util.*;

public class Solution1838_FrequencyOfTheMostFrequentElement_Approach3 {
    public int check(int i, int k, int[] nums, long[] prefix) {
        int target = nums[i];
        int left = 0;
        int right = i;
        int best = i;
        
        while (left <= right) {
            int mid = (left + right) / 2;
            long count = i - mid + 1;
            long finalSum = count * target;
            long originalSum = prefix[i] - prefix[mid] + nums[mid];
            long operationsRequired = finalSum - originalSum;
            
            if (operationsRequired > k) {
                left = mid + 1;
            } else {
                best = mid;
                right = mid - 1;
            }
        }
        
        return i - best + 1;
    }
    
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        long[] prefix = new long[nums.length];
        prefix[0] = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }
        
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            ans = Math.max(ans, check(i, k, nums, prefix));
        }
        
        return ans;
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1838_FrequencyOfTheMostFrequentElement_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1838_frequency_of_the_most_frequent_element/java/Solution1838_FrequencyOfTheMostFrequentElement_Approach1Test.java)
- [`Solution1838_FrequencyOfTheMostFrequentElement_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1838_frequency_of_the_most_frequent_element/java/Solution1838_FrequencyOfTheMostFrequentElement_Approach2Test.java)
- [`Solution1838_FrequencyOfTheMostFrequentElement_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1838_frequency_of_the_most_frequent_element/java/Solution1838_FrequencyOfTheMostFrequentElement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
