<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #689 — Maximum Sum of 3 Non-Overlapping Subarrays

### *Dynamic Programming · Array, Dynamic Programming, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#689** | 🔴 Hard | Array, Dynamic Programming, Sliding Window, Prefix Sum | [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1.java`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1.java) · [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2.java`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2.java) · [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3.java`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, find three non-overlapping subarrays of length `k` with maximum sum and return them.

Return the result as a list of indices representing the starting position of each interval (**0-indexed**). If there are multiple answers, return the lexicographically smallest one.

**Example 1:**
    
    
    **Input:** nums = [1,2,1,2,6,7,5,1], k = 2
    **Output:** [0,3,5]
    **Explanation:** Subarrays [1, 2], [2, 6], [7, 5] correspond to the starting indices [0, 3, 5].
    We could have also taken [2, 1], but an answer of [1, 3, 5] would be lexicographically larger.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,1,2,1,2,1,2,1], k = 2
    **Output:** [0,2,4]
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i] < 2^16`
  * `1 <= k <= floor(nums.length / 3)`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1.java`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**📝 Proof**

---

---

**💡 Intuition**

---
<!-- Describe your first thoughts on how to solve this problem. -->
**To solve the problem, we need to find three non-overlapping subarrays of length `k` that yield the `maximum` possible `sum`. The challenge lies in ensuring that the selected `subarrays` do not overlap and that we return the `lexicographically smallest indices` in case of ties.**

---

**🧠 Approach**

---
<!-- Describe your approach to solving the problem. -->
**1. Calculate Subarray Sums**

- First, we compute the sums of all possible subarrays of length `k`. - This can be done efficiently using a sliding window technique.
**2. Track Maximum Indices: We maintain two arrays**

- `maxAtLeft[i]`: This array stores the index of the maximum subarray sum from the `left` up to index `i`.
- `maxAtRight[i]`: This array stores the index of the maximum subarray sum from the `right` starting from index `i`.
**3. Find Maximum Sum of Three Subarrays**

- We iterate through the possible starting indices for the middle subarray and use the `maxAtLeft` and `maxAtRight` arrays to find the best combination of three `subarrays`.
- We keep track of the `maximum sum` and the corresponding indices.
**4. Return Result**

- Finally, we return the indices of the three subarrays that yield the `maximum sum`.

---

**🌟 Complexity**

---
**1. Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- The overall time complexity is $$(O(n))$$, where $$(n)$$ is the length of the input array nums. This is because we make a `constant number of passes` through the array.
---
**2. Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- The space complexity is $$(O(n))$$ due to the additional arrays used to store `subarray sums` and indices.

---

**🏷️ Concet of Tags Used**

---
**1. Sliding Window Technique**

- **Concept**: Efficiently calculates the `sum` of contiguous `subarrays` by maintaining a running `sum`.
- **Usage**: Used to compute sums of all subarrays of length `k` in $$(O(n))$$ time.
**2. Dynamic Programming**

- **Concept**: Breaks down problems into simpler subproblems and stores results to avoid redundant calculations.
- **Usage**: `maxAtLeft` and `maxAtRight` arrays store indices of `maximum subarray sums` from the left and right.
**3. Greedy Algorithm**

- **Concept**: Makes a series of local optimum choices with the hope of finding a global optimum.
- **Usage**: Iteratively selects the best non-overlapping `subarrays` based on `maximum sums`.
**4. Array Manipulation**

- **Concept**: Uses arrays to store and manage data efficiently.
- **Usage**: `subSum`, `maxAtLeft`, and `maxAtRight` arrays hold intermediate results for final calculations.
**5. Lexicographical Order**

- **Concept**: Arranges sequences based on alphabetical order.
- **Usage**: Ensures that the first valid combination of indices found is the smallest in `lexicographical` order.

---

**📒 Code**

---

---

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/solutions/6195310/)_

```java
import java.util.*;

public class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1 {

    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        // Number of possible subarray starting positions
        int n = nums.length - k + 1;

        // Calculate sum of all possible k-length subarrays
        int[] sums = new int[n];
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        sums[0] = windowSum;

        // Sliding window to calculate remaining sums
        for (int i = k; i < nums.length; i++) {
            windowSum = windowSum - nums[i - k] + nums[i];
            sums[i - k + 1] = windowSum;
        }

        // memo[i][j]: max sum possible starting from index i with j subarrays remaining
        int[][] memo = new int[n][4];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        List<Integer> indices = new ArrayList<>();

        // First find optimal sum using DP
        dp(sums, k, 0, 3, memo);

        // Then reconstruct the path to find indices
        dfs(sums, k, 0, 3, memo, indices);

        int[] result = new int[3];
        for (int i = 0; i < 3; i++) {
            result[i] = indices.get(i);
        }

        return result;
    }

    // DP function to find maximum possible sum
    private int dp(int[] sums, int k, int idx, int rem, int[][] memo) {
        if (rem == 0) return 0;
        if (idx >= sums.length) {
            return rem > 0 ? Integer.MIN_VALUE : 0;
        }

        if (memo[idx][rem] != -1) {
            return memo[idx][rem];
        }

        // Try taking current subarray vs skipping it
        int withCurrent = sums[idx] + dp(sums, k, idx + k, rem - 1, memo);
        int skipCurrent = dp(sums, k, idx + 1, rem, memo);

        memo[idx][rem] = Math.max(withCurrent, skipCurrent);
        return memo[idx][rem];
    }

    // DFS to reconstruct the solution path
    private void dfs(
        int[] sums,
        int k,
        int idx,
        int rem,
        int[][] memo,
        List<Integer> indices
    ) {
        if (rem == 0) return;
        if (idx >= sums.length) return;

        int withCurrent = sums[idx] + dp(sums, k, idx + k, rem - 1, memo);
        int skipCurrent = dp(sums, k, idx + 1, rem, memo);

        // Choose path that gave optimal result in DP
        if (withCurrent >= skipCurrent) { // Take current subarray
            indices.add(idx);
            dfs(sums, k, idx + k, rem - 1, memo, indices);
        } else { // Skip current subarray
            dfs(sums, k, idx + 1, rem, memo, indices);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2.java`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2.java)

```java
import java.util.*;

public class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2 {

    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;

        // Prefix sum array to calculate sum of any subarray in constant time
        int[] prefixSum = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i - 1];
        }

        // Arrays to store the best sum and starting indices for up to 3 subarrays
        int[][] bestSum = new int[4][n + 1];
        int[][] bestIndex = new int[4][n + 1];

        // Compute the best sum and indices for 1, 2, and 3 subarrays
        for (int subarrayCount = 1; subarrayCount <= 3; subarrayCount++) {
            for (int endIndex = k * subarrayCount; endIndex <= n; endIndex++) {
                int currentSum =
                    prefixSum[endIndex] -
                    prefixSum[endIndex - k] +
                    bestSum[subarrayCount - 1][endIndex - k];

                // Check if the current configuration gives a better sum
                if (currentSum > bestSum[subarrayCount][endIndex - 1]) {
                    bestSum[subarrayCount][endIndex] = currentSum;
                    bestIndex[subarrayCount][endIndex] = endIndex - k;
                } else {
                    bestSum[subarrayCount][endIndex] =
                        bestSum[subarrayCount][endIndex - 1];
                    bestIndex[subarrayCount][endIndex] =
                        bestIndex[subarrayCount][endIndex - 1];
                }
            }
        }

        // Trace back the indices of the three subarrays
        int[] result = new int[3];
        int currentEnd = n;
        for (int subarrayIndex = 3; subarrayIndex >= 1; subarrayIndex--) {
            result[subarrayIndex - 1] = bestIndex[subarrayIndex][currentEnd];
            currentEnd = result[subarrayIndex - 1];
        }

        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3.java`](./Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3.java)

```java
import java.util.*;

public class Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3 {

    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        int n = nums.length;
        int maxSum = 0;

        // Prefix sum array to calculate sum of any subarray
        int[] prefixSum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }

        // Arrays to store the best starting index for the left and right subarrays
        int[] leftMaxIndex = new int[n];
        int[] rightMaxIndex = new int[n];

        // Result array to store the starting indices of the three subarrays
        int[] result = new int[3];

        // Calculate the best starting index for the left subarray for each position
        for (
            int i = k, currentMaxSum = prefixSum[k] - prefixSum[0];
            i < n;
            i++
        ) {
            if (prefixSum[i + 1] - prefixSum[i + 1 - k] > currentMaxSum) {
                leftMaxIndex[i] = i + 1 - k;
                currentMaxSum = prefixSum[i + 1] - prefixSum[i + 1 - k];
            } else {
                leftMaxIndex[i] = leftMaxIndex[i - 1];
            }
        }

        // Calculate the best starting index for the right subarray for each position
        rightMaxIndex[n - k] = n - k;
        for (
            int i = n - k - 1, currentMaxSum = prefixSum[n] - prefixSum[n - k];
            i >= 0;
            i--
        ) {
            if (prefixSum[i + k] - prefixSum[i] >= currentMaxSum) {
                rightMaxIndex[i] = i;
                currentMaxSum = prefixSum[i + k] - prefixSum[i];
            } else {
                rightMaxIndex[i] = rightMaxIndex[i + 1];
            }
        }

        // Iterate over the middle subarray and calculate the total sum for all valid combinations
        for (int i = k; i <= n - 2 * k; i++) {
            int leftIndex = leftMaxIndex[i - 1];
            int rightIndex = rightMaxIndex[i + k];
            int totalSum =
                (prefixSum[i + k] - prefixSum[i]) +
                (prefixSum[leftIndex + k] - prefixSum[leftIndex]) +
                (prefixSum[rightIndex + k] - prefixSum[rightIndex]);

            if (totalSum > maxSum) {
                maxSum = totalSum;
                result[0] = leftIndex;
                result[1] = i;
                result[2] = rightIndex;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0689_maximum_sum_of_3_non_overlapping_subarrays/java/Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach1Test.java)
- [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0689_maximum_sum_of_3_non_overlapping_subarrays/java/Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach2Test.java)
- [`Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0689_maximum_sum_of_3_non_overlapping_subarrays/java/Solution0689_MaximumSumOf3NonOverlappingSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
