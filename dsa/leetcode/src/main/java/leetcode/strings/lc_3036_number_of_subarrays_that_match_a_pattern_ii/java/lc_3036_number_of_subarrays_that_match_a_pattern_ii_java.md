<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3036 — Number of Subarrays That Match a Pattern II

### *Strings · Array, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3036** | 🔴 Hard | Array, Rolling Hash, String Matching, Hash Function | [`Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach1.java`](./Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach1.java) · [`Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2.java`](./Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `n`, and a **0-indexed** integer array `pattern` of size `m` consisting of integers `-1`, `0`, and `1`.

A subarray `nums[i..j]` of size `m + 1` is said to match the `pattern` if the following conditions hold for each element `pattern[k]`:

  * `nums[i + k + 1] > nums[i + k]` if `pattern[k] == 1`.
  * `nums[i + k + 1] == nums[i + k]` if `pattern[k] == 0`.
  * `nums[i + k + 1] < nums[i + k]` if `pattern[k] == -1`.



Return _the**count** of subarrays in_ `nums` _that match the_ `pattern`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6], pattern = [1,1]
    **Output:** 4
    **Explanation:** The pattern [1,1] indicates that we are looking for strictly increasing subarrays of size 3. In the array nums, the subarrays [1,2,3], [2,3,4], [3,4,5], and [4,5,6] match this pattern.
    Hence, there are 4 subarrays in nums that match the pattern.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,4,1,3,5,5,3], pattern = [1,0,-1]
    **Output:** 2
    **Explanation:** Here, the pattern [1,0,-1] indicates that we are looking for a sequence where the first number is smaller than the second, the second is equal to the third, and the third is greater than the fourth. In the array nums, the subarrays [1,4,4,1], and [3,5,5,3] match this pattern.
    Hence, there are 2 subarrays in nums that match the pattern.
    

**Constraints:**

  * `2 <= n == nums.length <= 10^6`
  * `1 <= nums[i] <= 10^9`
  * `1 <= m == pattern.length < n`
  * `-1 <= pattern[i] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: [ C++ | Java | Kotlin | Python ] Simple rolling hash solution, O(n) time, detailed explanation — [`Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach1.java`](./Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach1.java)

#### 📝 Explanation

**Intuition**

The key insight is that we can use a rolling hash algorithm to efficiently check for matching subarrays. Instead of comparing each subarray element by element, we can convert the pattern and subarrays into a hash value and compare those hashes. This is particularly efficient for large arrays.

The solution transforms both the pattern and the sliding window of nums into a sequence of -1, 0, and 1 (shifted by +1 to be 0, 1, 2 for better hash computation) based on the comparison between adjacent elements.

**Approach**

1. **Hash Function**
   - We implement a custom hash function that computes a rolling hash using BASE = 3 (since we have 3 possible values: 0, 1, 2)
   - The hash is computed as: `h = (h * BASE + value) % MOD` for each value in the sequence
   - We use a large prime MOD to minimize hash collisions

2. **Pattern Processing**
   - Convert the pattern array into a sequence of numbers by adding 1 to each value
   - Compute the target hash value for this pattern

3. **Computing Base Power**
   - Calculate BASE^(n-1) % MOD which is needed for rolling hash updates
   - This value is used to remove the leftmost element's contribution when sliding the window

4. **Array Processing**
   - Convert the input array into a sequence of comparisons between adjacent elements
   - For each pair (a, b):
     * If b > a, store 2 (original 1 + 1)
     * If b == a, store 1 (original 0 + 1)
     * If b < a, store 0 (original -1 + 1)

5. **Rolling Hash Window**
   - Compute the initial hash for the first window
   - For each subsequent window:
     * Remove the leftmost element: `hash = hash - leftmost * BASE^(n-1)`
     * Shift left: `hash = hash * BASE`
     * Add new rightmost element: `hash = hash + new_element`
     * All operations are done modulo MOD
   - Increment answer when current hash matches target hash

**Complexity**

- Time Complexity: $$O(n)$$ where n is the length of nums
  * Converting nums to hills array: $$O(n)$$
  * Computing initial hash: $$O(m)$$ where `m` is pattern length
  * Rolling hash window: $$O(n)$$

- Space Complexity: $$O(n)$$
  * We store the `hills` array which has length `n-1`
  * Other variables use constant space

The rolling hash approach is much more efficient than naive pattern matching which would require $$O(n*m)$$ comparisons. By using hashing, we reduce the comparison to $$O(1)$$ for each window.

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-ii/solutions/6412200/)_

```java
import java.util.*;

public class Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach1 {
    private static final long BASE = 3L;
    private static final long MOD = 1_000_000_000_000_000L - 11;
    
    private long hash(List<Integer> list, int start, int end) {
        long h = 0L;
        for (int i = start; i < end; i++) {
            h = (h * BASE % MOD + list.get(i)) % MOD;
        }
        return h;
    }
    
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        int n = pattern.length;
        
        List<Integer> patternList = new ArrayList<>();
        for (int num : pattern) {
            patternList.add(num + 1);
        }
        long targetHash = hash(patternList, 0, patternList.size());
        
        long basePow = 1L;
        for (int i = 0; i < n - 1; i++) {
            basePow = basePow * BASE % MOD;
        }
        
        List<Integer> hills = new ArrayList<>();
        for (int i = 0; i < nums.length - 1; i++) {
            hills.add(Integer.compare(nums[i + 1], nums[i]) + 1);
        }
        
        long currentHash = hash(hills, 0, n);
        int ans = (targetHash == currentHash) ? 1 : 0;
        
        for (int i = n; i < hills.size(); i++) {
            currentHash = ((currentHash + MOD - hills.get(i - n) * basePow % MOD) % MOD * BASE % MOD + hills.get(i)) % MOD;
            ans += (targetHash == currentHash) ? 1 : 0;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Linear Solution with Z-Function — [`Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2.java`](./Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Use z-function.
**Approach**

See code.
**Complexity**

- Time complexity:
O(m + n)
- Space complexity:
O(m + n)

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-ii/solutions/7182703/)_

```java
import java.util.*;

public class Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2 {
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        int len = nums.length, lenM = len - 1, size = pattern.length;
        int[] diffs = new int[lenM];
        for (int i = 0; i < lenM; i++) {
            int a = nums[i], b = nums[i + 1];
            if (a < b)  diffs[i] = 1;
            else if (a > b) diffs[i] = -1;
            else    diffs[i] = 0;
        }


        int total = size + len;
        int[] overall = new int[total];
        for (int i = 0; i < size; i++) {
            overall[i] = pattern[i];
        }
            
        overall[size] = 3;

        int sizeP = 1 + size;
        for (int j = 0; j < lenM; j++) {
            overall[j + sizeP] = diffs[j];
        }

        int[] z = new int[total];
        int result = 0;
        int ub = total - size + 1;
        int low = 0, high = 0;
        for (int i = 1; i < ub; i++) {
            int outcome = 0;
            if (i < high) {
                outcome = Math.min(high - i, z[i - low]);
            }

            while (i + outcome < total && overall[outcome] == overall[i + outcome])
                outcome++;
            
            if (i + outcome > high) {
                low = i;
                high = low + outcome;
            }

            if (outcome == size)
                result++;

            z[i] = outcome;
        }


        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3036_number_of_subarrays_that_match_a_pattern_ii/java/Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach1Test.java)
- [`Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3036_number_of_subarrays_that_match_a_pattern_ii/java/Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
