<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3347 — Maximum Frequency of an Element After Performing Operations II

### *Binary Search · Array, Binary Search, Sliding Window, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3347** | 🔴 Hard | Array, Binary Search, Sliding Window, Sorting, Prefix Sum | [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1.java`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1.java) · [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2.java`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2.java) · [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3.java`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two integers `k` and `numOperations`.

You must perform an **operation** `numOperations` times on `nums`, where in each operation you:

  * Select an index `i` that was **not** selected in any previous operations.
  * Add an integer in the range `[-k, k]` to `nums[i]`.



Return the **maximum** possible frequency of any element in `nums` after performing the **operations**.

**Example 1:**

**Input:** nums = [1,4,5], k = 1, numOperations = 2

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`, after which `nums` becomes `[1, 4, 5]`.
  * Adding -1 to `nums[2]`, after which `nums` becomes `[1, 4, 4]`.



**Example 2:**

**Input:** nums = [5,11,20,20], k = 5, numOperations = 1

**Output:** 2

**Explanation:**

We can achieve a maximum frequency of two by:

  * Adding 0 to `nums[1]`.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`
  * `0 <= numOperations <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1.java`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1.java)

```java
import java.util.*;

public class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1 {

    public int maxFrequency(int[] nums, int k, int numOperations) {
        Arrays.sort(nums);
        int ans = 0;
        Map<Integer, Integer> numCount = new HashMap<>();
        Set<Integer> modes = new TreeSet<>();

        Consumer<Integer> addMode = value -> {
            modes.add(value);
            if (value - k >= nums[0]) {
                modes.add(value - k);
            }
            if (value + k <= nums[nums.length - 1]) {
                modes.add(value + k);
            }
        };

        int lastNumIndex = 0;
        for (int i = 0; i < nums.length; ++i) {
            if (nums[i] != nums[lastNumIndex]) {
                numCount.put(nums[lastNumIndex], i - lastNumIndex);
                ans = Math.max(ans, i - lastNumIndex);
                addMode.accept(nums[lastNumIndex]);
                lastNumIndex = i;
            }
        }

        numCount.put(nums[lastNumIndex], nums.length - lastNumIndex);
        ans = Math.max(ans, nums.length - lastNumIndex);
        addMode.accept(nums[lastNumIndex]);

        IntUnaryOperator leftBound = value -> {
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                int mid = (left + right) / 2;
                if (nums[mid] < value) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            return left;
        };

        IntUnaryOperator rightBound = value -> {
            int left = 0;
            int right = nums.length - 1;
            while (left < right) {
                int mid = (left + right + 1) / 2;
                if (nums[mid] > value) {
                    right = mid - 1;
                } else {
                    left = mid;
                }
            }
            return left;
        };

        for (int mode : modes) {
            int l = leftBound.applyAsInt(mode - k);
            int r = rightBound.applyAsInt(mode + k);
            int tempAns;
            if (numCount.containsKey(mode)) {
                tempAns = Math.min(
                    r - l + 1,
                    numCount.get(mode) + numOperations
                );
            } else {
                tempAns = Math.min(r - l + 1, numOperations);
            }
            ans = Math.max(ans, tempAns);
        }

        return ans;
    }
}
```

### 💡 Approach 2: Clear Explaination || Binary Search || C++ || Java || Python — [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2.java`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2.java)

#### 📝 Explanation

**Intuition**

The goal is to maximize the frequency of any number in the array after performing at most `numOperations`, where in each operation we can add or subtract any value between `-k` and `k` to a distinct element.
Essentially, we want to make as many numbers as possible equal (or within a range that can be made equal using the allowed modifications).

**Approach**

1. **Sorting**:
   First, sort the array `nums` to efficiently find numbers within a given range using binary search.

2. **Checking frequency around each number**:
   For every number `n` in the sorted array, we find how many elements can be converted to `n` using at most `numOperations` operations, with each operation changing a value within the range `[-k, k]`.

3. **Binary search for range**:
   - Using `lower_bound` and `upper_bound`, we find the indices of numbers within `[n - k, n + k]`.
   - The number of elements that can be changed to `n` depends on how many are already equal to `n`, and how many nearby values fall within the allowable range (limited by the remaining operations).

4. **Maximize answer**:
   We test this logic for three cases for each number:
   - Using `n` itself as the target value.
   - Using `n - k` as the potential lower target.
   - Using `n + k` as the potential higher target.

   The result is the maximum frequency achievable.

**Complexity**

- **Time complexity:**
  Sorting takes \(O(n \log n)\), and for each element, binary search operations take \(O(\log n)\).
  Overall: **\(O(n \log n)\)**

- **Space complexity:**
  Only a few extra variables are used, so **\(O(1)\)** additional space.

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/solutions/7291056/)_

```java
import java.util.*;

public class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2 {
    private int check(int[] nums, int n, int t, int m) {
        long nL = n;
        long tL = t;
        int l = lowerBound(nums, nL);
        int h = upperBound(nums, nL);
        int ll = lowerBound(nums, nL - tL);
        int hh = upperBound(nums, nL + tL);
        int res = (hh - h) + (l - ll);
        return Math.min(m, res) + (h - l);
    }

    private int lowerBound(int[] arr, long target) {
        int l = 0, r = arr.length;
        while (l < r) {
            int mid = (l + r) / 2;
            if (arr[mid] < target) l = mid + 1;
            else r = mid;
        }
        return l;
    }

    private int upperBound(int[] arr, long target) {
        int l = 0, r = arr.length;
        while (l < r) {
            int mid = (l + r) / 2;
            if (arr[mid] <= target) l = mid + 1;
            else r = mid;
        }
        return l;
    }

    public int maxFrequency(int[] nums, int k, int numOperations) {
        int m = numOperations;
        Arrays.sort(nums);
        int ans = 1;
        for (int i = 0; i < nums.length - 1; i++) {
            ans = Math.max(ans, check(nums, nums[i], k, m));
            ans = Math.max(ans, check(nums, nums[i] - k, k, m));
            ans = Math.max(ans, check(nums, nums[i] + k, k, m));
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🌟 191 ms | Beats 75.83% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3.java`](./Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. Sort `nums`. Sorting helps find ranges quickly with binary search or two pointers.
2. Precompute frequency of each value (using a map or contiguous counts) so we immediately know how many are already equal to a candidate `v`.
3. **Case A (existing value `v` as target):**

   * For each distinct value `v`, find `L = lower_bound(nums, v - k)` and `R = upper_bound(nums, v + k)`.
   * `total_in_range = R - L` are the indices that can be converted to `v` (including those already equal).
   * `already_equal = freq[v]`.
   * `need = total_in_range - already_equal` is how many indices require one operation to become `v`.
   * I can convert at most `min(need, numOperations)` of them. So achieved frequency = `already_equal + min(need, numOperations)`. Update answer.
4. **Case B (non-existing meeting point; window length `2*k`):**

   * Use a two-pointer sliding window: for each left `i`, move right `j` while `nums[j] - nums[i] <= 2*k`.
   * Window size `w = j - i` means there are `w` elements that can meet to some common value (not necessarily an existing value). But we can only convert at most `numOperations` indexes (if none are already equal); so achievable frequency is `min(w, numOperations)` **—** actually if we already have duplicates inside window we don't need operations for those. To be safe and simple we take `min(w, numOperations)` as a candidate too (it covers the case `[5,64]` where no duplicates exist but with 2 operations we can bring both to same).
   * Combine this with results from Case A and pick the maximum.
5. Return max frequency.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/solutions/7291828/)_

```java
import java.util.*;

public class Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3 {
    public int maxFrequency(int[] nums, int k, int numOperations) {
        int n = nums.length;
        if (n == 0) return 0;
        Arrays.sort(nums);

        Map<Long, Integer> freq = new HashMap<>();
        for (int x : nums) freq.put((long)x, freq.getOrDefault((long)x, 0) + 1);

        int ans = 1;

        for (Map.Entry<Long, Integer> entry : freq.entrySet()) {
            long v = entry.getKey();
            int already = entry.getValue();

            long lowVal = v - k;
            long highVal = v + k;
            int L = lowerBound(nums, lowVal);
            int R = upperBound(nums, highVal);
            int totalInRange = R - L;
            int need = totalInRange - already;
            int canFix = Math.min(need, numOperations);
            ans = Math.max(ans, already + canFix);
        }

        int l = 0;
        for (int r = 0; r < n; ++r) {
            while (l <= r && (long)nums[r] - nums[l] > 2L * k) l++;
            int w = r - l + 1;
            ans = Math.max(ans, Math.min(w, numOperations));
        }

        return ans;
    }

    private int lowerBound(int[] arr, long target) {
        int l = 0, r = arr.length;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if ((long)arr[mid] < target) l = mid + 1;
            else r = mid;
        }
        return l;
    }

    private int upperBound(int[] arr, long target) {
        int l = 0, r = arr.length;
        while (l < r) {
            int mid = (l + r) >>> 1;
            if ((long)arr[mid] <= target) l = mid + 1;
            else r = mid;
        }
        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii/java/Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach1Test.java)
- [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii/java/Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach2Test.java)
- [`Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3347_maximum_frequency_of_an_element_after_performing_operations_ii/java/Solution3347_MaximumFrequencyOfAnElementAfterPerformingOperationsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
