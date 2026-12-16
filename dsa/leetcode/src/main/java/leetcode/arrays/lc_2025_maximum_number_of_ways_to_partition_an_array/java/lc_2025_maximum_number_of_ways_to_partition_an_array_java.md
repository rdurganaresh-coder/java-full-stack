<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2025 — Maximum Number of Ways to Partition an Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Counting, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2025** | 🔴 Hard | Array, Hash Table, Counting, Enumeration, Prefix Sum | [`Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1.java`](./Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1.java) · [`Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2.java`](./Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-ways-to-partition-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`. The number of ways to **partition** `nums` is the number of `pivot` indices that satisfy both conditions:

  * `1 <= pivot < n`
  * `nums[0] + nums[1] + ... + nums[pivot - 1] == nums[pivot] + nums[pivot + 1] + ... + nums[n - 1]`



You are also given an integer `k`. You can choose to change the value of **one** element of `nums` to `k`, or to leave the array **unchanged**.

Return _the**maximum** possible number of ways to **partition** _`nums` _to satisfy both conditions after changing**at most** one element_.

**Example 1:**
    
    
    **Input:** nums = [2,-1,2], k = 3
    **Output:** 1
    **Explanation:** One optimal approach is to change nums[0] to k. The array becomes [**_3_** ,-1,2].
    There is one way to partition the array:
    - For pivot = 2, we have the partition [3,-1 | 2]: 3 + -1 == 2.
    

**Example 2:**
    
    
    **Input:** nums = [0,0,0], k = 1
    **Output:** 2
    **Explanation:** The optimal approach is to leave the array unchanged.
    There are two ways to partition the array:
    - For pivot = 1, we have the partition [0 | 0,0]: 0 == 0 + 0.
    - For pivot = 2, we have the partition [0,0 | 0]: 0 + 0 == 0.
    

**Example 3:**
    
    
    **Input:** nums = [22,4,-25,-20,-15,15,-16,7,19,-10,0,-13,-14], k = -33
    **Output:** 4
    **Explanation:** One optimal approach is to change nums[2] to k. The array becomes [22,4,_**-33**_ ,-20,-15,15,-16,7,19,-10,0,-13,-14].
    There are four ways to partition the array.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 10^5`
  * `-10^5 <= k, nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Prefix Sums with Indexed Pivot Lookup — [`Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1.java`](./Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1.java)

#### 📝 Explanation

**Intuition**

A pivot is valid when the sum on its left equals the sum on its right.

If the total array sum is `totalSum`, then a pivot `p` is valid when:

$$
prefixSum[p] = \frac{totalSum}{2}
$$

where `prefixSum[p]` is the sum of the first `p` elements.

Changing `nums[j]` to `k` affects a pivot differently depending on whether `j` lies before or after that pivot.

**Approach**

1. Calculate the original `totalSum`.

2. Store every prefix sum in a map:

3. First count valid pivots without changing any element.

4. For every index `j`, consider changing `nums[j]` to `k`:

If `newTotal` is odd, no valid pivot is possible for this replacement.

5. Divide the pivots into two cases:

   * `pivot <= j`: `nums[j]` is on the right side, so the left prefix remains unchanged.

   * `pivot > j`: `nums[j]` is on the left side, so the left prefix changes by `difference`.

6. Use binary search on the stored pivot lists to count:

   * Pivots `<= j` with prefix sum `newTarget`.
   * Pivots `> j` with prefix sum `newTarget - difference`.

7. Take the maximum count among all replacements and the unchanged case.

**Important Observations**

* Do not return `0` merely because the original total is odd. Changing one element may make the new total even.
* Pivots must be counted separately for each replacement; results from different replacements cannot be combined.
* Use `long` for sums to avoid integer overflow.
* The pivot lists are automatically sorted because pivots are inserted in increasing order.

**Complexity**

* Time complexity: \(O(n\log n)\)

  We build the prefix map in \(O(n)\), then perform two binary searches for every index.

* Space complexity: \(O(n)\)

  Every possible pivot is stored exactly once.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-ways-to-partition-an-array/solutions/8526518/)_

```java
import java.util.*;

public class Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1 {

    public int waysToPartition(int[] nums, int k) {
        int n = nums.length;

        /*
         * prefixToPivots[sum] contains all pivots having
         * the given left-side sum.
         *
         * For pivot p:
         * left side = nums[0 ... p - 1]
         */
        Map<Long, List<Integer>> prefixToPivots = new HashMap<>();

        long prefixSum = 0;

        for (int pivot = 1; pivot < n; pivot++) {
            prefixSum += nums[pivot - 1];

            prefixToPivots
                    .computeIfAbsent(prefixSum, x -> new ArrayList<>())
                    .add(pivot);
        }
        long totalSum = prefixSum + nums[n - 1];
        int maxWays = 0;

        // Case 1: Do not change any element.
        if ((totalSum &1) == 0) {
            List<Integer> pivots = prefixToPivots.get(totalSum >>1);
            if (pivots != null) {
                maxWays = pivots.size();
            }
        }

        // Case 2: Change nums[j] to k.
        for (int j = 0; j < n; j++) {
            long difference = (long) k - nums[j];
            long newTotalSum = totalSum + difference;

            if ((newTotalSum&1) != 0) {
                continue;
            }

            long newTarget = (newTotalSum >>1);
            int ways = 0;

            /*
             * For pivot <= j, the original prefix sum remains unchanged.
             */
            var leftPivots = prefixToPivots.get(newTarget);
          
            /*
             * For pivot > j, originalPrefix + difference = newTarget
             * Therefore: Look for originalPrefix = newTarget - difference
             */
            var rightPivots = prefixToPivots.get(newTarget - difference);
            if (leftPivots != null)
                ways += countLessThanOrEqual(leftPivots, j);
            if (rightPivots != null)
                ways += rightPivots.size() - countLessThanOrEqual(rightPivots, j);

            maxWays = Math.max(maxWays, ways);
        }

        return maxWays;
    }

    /*
     * Returns the number of values <= target.
     *
     * Since pivot indices were inserted in increasing order,
     * each list is already sorted.
     */
    private int countLessThanOrEqual(List<Integer> indices, int target) {
        int left = 0;
        int right = indices.size();
        while (left < right) {
            int mid = ((left + right) >>1);
            if (indices.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Java O(n) Solution — [`Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2.java`](./Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem involves partitioning an array into two equal sum subarrays and determining the maximum number of ways to achieve this by modifying at most one element. The key insight is that changing a single element affects all partitions, so we must efficiently track how differences change across all possible pivot points.

**Approach**

1. **Precompute Prefix and Suffix Sums**:
   - Use two arrays, `prefix` and `suffix`, to store the cumulative sum from the left and right, respectively.
   - This helps efficiently compute the difference between the left and right partitions at any pivot point.

2. **Track Initial Valid Partitions**:
   - Use a `right` map to store the counts of prefix-suffix differences before a pivot `(j<pivot)`
   - Iterate through all valid pivot points to determine the initial count of partitions.

3. **Try Modifying Each Element**:
   - Use a `left` map to store the counts of prefix-suffix differences after a pivot `(j>=pivot)`
   - For each index `j`, compute the change `diff = k - nums[j]`.
   - Adjust `left` and `right` maps as we move the pivot.
   - The best possible partition count is determined by checking how many partitions can be formed by adding `diff` to a prefix-suffix difference.

4. **Update the Maximum Partition Count**:
   - Compute the maximum number of ways by considering both `right.get(-diff)` and `left.get(diff)` values.

**Complexity**

- **Time complexity**: O(n)

- **Space complexity**: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-ways-to-partition-an-array/solutions/6550704/)_

```java
import java.util.*;

public class Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2 {
    public int waysToPartition(int[] nums, int k) {
        int n = nums.length;
        long prefix[] = new long[n];
        long suffix[] = new long[n];
        prefix[0] = nums[0];
        suffix[n - 1] = nums[n - 1];

        // Compute prefix and suffix sums
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        Map<Long, Long> left = new HashMap<>();  // Stores differences for left part
        Map<Long, Long> right = new HashMap<>(); // Stores differences for right part

        long initialCount = 0;
        long zero = 0;

        // Compute initial partition differences and store in `right`
        for (int i = 1; i < n; i++) {
            Long diff = prefix[i - 1] - suffix[i];
            right.put(diff, right.getOrDefault(diff, zero) + 1);
            if (diff == 0) {
                initialCount++;
            }
        }

        long maxCount = initialCount;
        long pivotCount;

        // Iterate through each index to simulate modifying nums[j]
        for (int j = 0; j < n; j++) {
            long diff = k - nums[j];

            if (j > 0) {
                long prevDiff = prefix[j - 1] - suffix[j];
                right.put(prevDiff, right.get(prevDiff) - 1);
                if (right.get(prevDiff) == 0) {
                    right.remove(prevDiff);
                }
                left.put(prevDiff, left.getOrDefault(prevDiff, zero) + 1);
            }

            pivotCount = right.getOrDefault(-diff, zero) + left.getOrDefault(diff, zero);
            maxCount = Math.max(maxCount, pivotCount);
        }

        return (int) maxCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2025_maximum_number_of_ways_to_partition_an_array/java/Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach1Test.java)
- [`Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2025_maximum_number_of_ways_to_partition_an_array/java/Solution2025_MaximumNumberOfWaysToPartitionAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
