<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3381 — Maximum Subarray Sum With Length Divisible by K

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3381** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1.java`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1.java) · [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2.java`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2.java) · [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3.java`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `k`.

Return the **maximum** sum of a subarray of `nums`, such that the size of the subarray is **divisible** by `k`.

**Example 1:**

**Input:** nums = [1,2], k = 1

**Output:** 3

**Explanation:**

The subarray `[1, 2]` with sum 3 has length equal to 2 which is divisible by 1.

**Example 2:**

**Input:** nums = [-1,-2,-3,-4,-5], k = 4

**Output:** -10

**Explanation:**

The maximum sum subarray is `[-1, -2, -3, -4]` which has length equal to 4 which is divisible by 4.

**Example 3:**

**Input:** nums = [-5,1,2,-3,4], k = 2

**Output:** 4

**Explanation:**

The maximum sum subarray is `[1, 2, -3, 4]` which has length equal to 4 which is divisible by 2.

**Constraints:**

  * `1 <= k <= nums.length <= 2 * 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1.java`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1.java)

```java
import java.util.*;

public class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1 {

    public long maxSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long prefixSum = 0;
        long maxSum = Long.MIN_VALUE;
        long[] kSum = new long[k];
        for (int i = 0; i < k; i++) {
            kSum[i] = Long.MAX_VALUE / 2;
        }
        kSum[k - 1] = 0;
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            maxSum = Math.max(maxSum, prefixSum - kSum[i % k]);
            kSum[i % k] = Math.min(kSum[i % k], prefixSum);
        }
        return maxSum;
    }
}
```

### 💡 Approach 2: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2.java`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We need to find a contiguous subarray (a continuous block of elements) where the length of this subarray is divisible by k, and the sum of its elements is the maximum possible.

**Key Insight:** Instead of checking all possible subarrays (which would be too slow), we use prefix sums and modular arithmetic to efficiently find the solution.

---

The trick is that if two positions in the prefix sum array have the same remainder when divided by k, then the distance between them is automatically divisible by k. This means we can group positions by their remainders and find the maximum difference within each group.

> We calculate prefix sums (running totals), then for each position, we look at its remainder when divided by k. We keep track of the smallest prefix sum we've seen for each remainder group. The maximum difference between the current prefix sum and the smallest prefix sum in the same group gives us our answer.

We start with a "virtual" prefix sum of 0 for the last remainder group, which allows us to consider subarrays starting from the very beginning.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Processing:**
- i=0: sum=1, r=0%1=0, res=max(-∞,1-0)=1, minPref[0]=min(0,1)=0
- i=1: sum=3, r=1%1=0, res=max(1,3-0)=3, minPref[0]=min(0,3)=0
- **Answer: 3** (subarray [1,2] with length 2)

**💠 **Example 2**

**Processing:**
- We find the subarray [-1,-2,-3,-4] with sum -10 and length 4
- **Answer: -10**

**💠 **Example 3**

**Processing:**
- We find the subarray [1,2,-3,4] with sum 4 and length 4
- **Answer: 4**

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZING THE MINIMUM PREFIX ARRAY</span>**

**What this does:**
- `minPref = new long[k]` → Creates an array to track the minimum prefix sum for each remainder group (0, 1, 2, ..., k-1)
- `Arrays.fill(minPref, Long.MAX_VALUE / 2)` → Fills all positions with a very large number (so they don't affect our calculations initially)
- `minPref[k - 1] = 0` → Sets the last position to 0 (this is our "virtual" starting point before the array begins)

**Why this matters:**
- The large numbers ensure we don't accidentally use uninitialized values
- The 0 in the last position represents the prefix sum before we start processing the array
- This setup allows us to consider subarrays that start from the very beginning

---

**<span style="color:#1E90FF">STEP 2: INITIALIZING TRACKING VARIABLES</span>**

**What this does:**
- `sum = 0` → Tracks the running total (prefix sum) as we process each element
- `res = Long.MIN_VALUE` → Stores our final answer (maximum subarray sum found)

**Why this matters:**
- We start with no elements processed (sum = 0)
- We initialize the result to the smallest possible value so any valid subarray sum will be larger

---

**<span style="color:#1E90FF">STEP 3: PROCESSING EACH ELEMENT</span>**

**What this does:**
- `sum += nums[i]` → Adds the current element to our running total
- `int r = i % k` → Calculates which remainder group the current position belongs to

**Why this matters:**
- The prefix sum after processing i elements represents the total from the start to position i
- The remainder tells us which "group" this position belongs to
- Positions in the same group are separated by distances divisible by k
---

**<span style="color:#1E90FF">STEP 4: UPDATING THE MAXIMUM SUM</span>**

**What this does:**
- `sum - minPref[r]` → Calculates the sum of a subarray that starts after the position stored in minPref[r] and ends at current position i
- `Math.max(res, ...)` → Updates our answer if we found a larger sum

**Why this matters:**
- This finds the maximum sum subarray ending at position i with length divisible by k
- The subtraction works because: sum = prefix[i+1], minPref[r] = prefix[j], so sum - minPref[r] = sum of elements from j to i

---

**<span style="color:#1E90FF">STEP 5: UPDATING THE MINIMUM PREFIX</span>**

**What this does:**
- Updates the minimum prefix sum for the current remainder group
- Keeps track of the smallest prefix sum we've seen in this group so far

**Why this matters:**
- By keeping the smallest prefix sum, we maximize the difference when we subtract later
- This ensures we always have the best possible starting point for future subarrays

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/solutions/7377594/)_

```java
import java.util.*;

public class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2 {
    public long maxSubarraySum(int[] nums, int k) {
        long[] minPref = new long[k];
        Arrays.fill(minPref, Long.MAX_VALUE / 2);
        minPref[k - 1] = 0;
        
        long sum = 0, res = Long.MIN_VALUE;
        
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int r = i % k;
            res = Math.max(res, sum - minPref[r]);
            minPref[r] = Math.min(minPref[r], sum);
        }
        
        return res;
    }
}
```

### 💡 Approach 3: min prefix sum for i%k|beats 100% — [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3.java`](./Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Fairly easy if you know the Kadane's algorithm.
compute the prefix sum & record the values for min of prefix sums for each congruence i%k .
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. declare `minS(k, LLONG_MAX/2)` where `minS[i%k]=`the  min of prefix sums up to indices r with the equivalent relation `r%k=i%k`; it's to note when `r=r'(mod k) with r'>r` prefix[r']-prefix[r] is the sum of the subarray `nums[r+1..r']` with length of k-multiple.
3. let `prefix=0, ans=LLONG_MIN`
4. Set `minS[k-1]`=0. It's to note the 1st subarray with length k-multiple is `nums[0..k-1]`
5. Proceed the loop

6. return `ans`
7. Add C code
8. Add Python code
9. Add Java
10. Add Rust
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(k)$
**Code|C++ Rust 0ms**

**Solution to the Similar question cf [974. Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/solutions/5281688/array-for-prefix-sum-mod-k-sum-vs-recurs-2hh5/)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/solutions/7376601/)_

```java
import java.util.*;

public class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3 {
    public long maxSubarraySum(int[] nums, int k) {
        final long n=nums.length, INF=Long.MAX_VALUE/2;
        long [] minS=new long[k];
        for(int i=0; i<k-1; i++) minS[i]=INF;
        minS[k-1]=0;
        long prefix=0, ans=-INF;
        for(int i=0; i<n; i++){
            prefix+=nums[i];
            int ik=i%k;
            ans=Math.max(ans, prefix-minS[ik]);
            minS[ik]=Math.min(prefix, minS[ik]);  
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3381_maximum_subarray_sum_with_length_divisible_by_k/java/Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach1Test.java)
- [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3381_maximum_subarray_sum_with_length_divisible_by_k/java/Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2Test.java)
- [`Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3381_maximum_subarray_sum_with_length_divisible_by_k/java/Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
