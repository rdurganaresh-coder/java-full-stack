<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3584 — Maximum Product of First and Last Elements of a Subsequence

### *Sliding Window & Two Pointers · Array, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3584** | 🟡 Medium | Array, Two Pointers | [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1.java`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1.java) · [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2.java`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2.java) · [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3.java`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `m`.

Return the **maximum** product of the first and last elements of any **subsequence** of `nums` of size `m`.

**Example 1:**

**Input:** nums = [-1,-9,2,3,-2,-3,1], m = 1

**Output:** 81

**Explanation:**

The subsequence `[-9]` has the largest product of the first and last elements: `-9 * -9 = 81`. Therefore, the answer is 81.

**Example 2:**

**Input:** nums = [1,3,-5,5,6,-4], m = 3

**Output:** 20

**Explanation:**

The subsequence `[-5, 6, -4]` has the largest product of the first and last elements.

**Example 3:**

**Input:** nums = [2,-1,2,-6,5,2,-5,7], m = 2

**Output:** 35

**Explanation:**

The subsequence `[5, 7]` has the largest product of the first and last elements.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`
  * `1 <= m <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/C++/Python] Sliding Window, O(1) Space  — [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1.java`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1.java)

#### 📝 Explanation

**✅ Key Insight**

In a subsequence of size `m`, we only care about the **first** and **last** elements. The middle `m - 2` elements can be **any** elements between them (as long as the order is preserved).

So for any pair `(i, j)` such that `j - i + 1 ≥ m`, we can pick:
- `nums[i]` as the **first**
- `nums[j]` as the **last**

And that forms a valid subsequence of length `m`.

**✅ Goal**

Find the **maximum value of** `nums[i] * nums[j]`
where `j - i + 1 ≥ m`.

**✅ Line-by-Line Explanation**

`ma` keeps the maximum start value of a potential subsequence.

`mi` keeps the minimum start value (needed because of negative numbers).

Start looping from `i = m` to the end of the array:

`A[i - m + 1]` is the first element of a valid subsequence of size m ending at A[i].

Update ma and mi with this value.

Check both `ma * A[i]` and `mi * A[i]`, and update the result.

**⏱️ Complexity**

Time: `O(n - m)`
Space: `O(1)`

**More Similar Sliding Window Problems**

Here are some similar sliding window problems.
Also find more explanations and discussion.
Good luck and have fun.

- [3584. Maximum Product of First and Last Elements of a Subsequence](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/solutions/6844678/javacpython-sliding-window-by-lee215-s9e0/)
- [3413. Maximum Coins From K Consecutive Bags](https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/solutions/6232195/javacpython-sliding-window-by-lee215-3418/)
- [3347. Maximum Frequency of an Element After Performing Operations II](https://leetcode.com/problems/maximum-frequency-of-an-element-after-performing-operations-ii/discuss/6027259/JavaC%2B%2BPython-Two-cases)
- [2958. Length of Longest Subarray With at Most K Frequency](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/solutions/4382698/java-c-python-sliding-window/)
- [2831. Find the Longest Equal Subarray](https://leetcode.com/problems/find-the-longest-equal-subarray/discuss/3934172/JavaC%2B%2BPython-One-Pass-Sliding-Window-O(n))
- [2799. Count Complete Subarrays in an Array](https://leetcode.com/problems/count-complete-subarrays-in-an-array/discuss/3836137/JavaC%2B%2BPython-Sliding-Window-O(n))
- [2779. Maximum Beauty of an Array After Applying Operation](https://leetcode.com/problems/maximum-beauty-of-an-array-after-applying-operation/discuss/3771308/JavaC%2B%2BPython-Sliding-Window)
- [2730. Find the Longest Semi-Repetitive Substring](https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/discuss/3629621/JavaC%2B%2BPython-Sliding-Window)
- [2555. Maximize Win From Two Segments](https://leetcode.com/problems/maximize-win-from-two-segments/discuss/3141449/JavaC%2B%2BPython-DP-%2B-Sliding-Segment-O(n))
- [2537. Count the Number of Good Subarrays](https://leetcode.com/problems/count-the-number-of-good-subarrays/discuss/3052559/C%2B%2BPython-Sliding-Window)
- [2401. Longest Nice Subarray](https://leetcode.com/problems/longest-nice-subarray/discuss/2527496/Python-Sliding-Window)
- [2398. Maximum Number of Robots Within Budget](https://leetcode.com/problems/maximum-number-of-robots-within-budget/discuss/2524838/Python-Sliding-Window-O(n))
- [2024. Maximize the Confusion of an Exam](https://leetcode.com/problems/maximize-the-confusion-of-an-exam/discuss/1499049/JavaC%2B%2BPython-Sliding-Window-strict-O(n))
- [1838. Frequency of the Most Frequent Element](https://leetcode.com/problems/frequency-of-the-most-frequent-element/discuss/1175090/JavaC%2B%2BPython-Sliding-Window)
- [1493. Longest Subarray of 1's After Deleting One Element](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/discuss/708112/JavaC%2B%2BPython-Sliding-Window-at-most-one-0)
- [1425. Constrained Subsequence Sum](https://leetcode.com/problems/constrained-subsequence-sum/discuss/597751/JavaC++Python-O(N)-Decreasing-Deque)
- [1358. Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/discuss/516977/JavaC++Python-Easy-and-Concise)
- [1248. Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/discuss/419378/JavaC%2B%2BPython-Sliding-Window-atMost(K)-atMost(K-1))
- [1234. Replace the Substring for Balanced String](https://leetcode.com/problems/replace-the-substring-for-balanced-string/discuss/408978/javacpython-sliding-window/)
- [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/discuss/247564/JavaC%2B%2BPython-Sliding-Window)
- [930. Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/discuss/186683/)
- [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/discuss/523136/JavaC%2B%2BPython-Sliding-Window)
- [904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/discuss/170740/Sliding-Window-for-K-Elements)
- [862. Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/discuss/143726/C%2B%2BJavaPython-O(N)-Using-Deque)
- [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/discuss/278271/JavaC%2B%2BPython-Sliding-Window-just-O(n))
- [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/discuss/433123/JavaC++Python-Sliding-Window)

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/solutions/6844678/)_

```java
import java.util.*;

public class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1 {
    public long maximumProduct(int[] A, int m) {
            long ma = A[0], mi = A[0], res = 1L * A[0] * A[m - 1];
            for (int i = m; i < A.length; ++i) {
                ma = Math.max(ma, A[i - m + 1]);
                mi = Math.min(mi, A[i - m + 1]);
                res = Math.max(res, Math.max(mi * A[i], ma * A[i]));
            }
            return res;
        }
}
```

### 💡 Approach 2: Explanation With Example ||Optimal || Easy Approach || Beats 100%|| C++|| Java|| Python  — [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2.java`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2.java)

#### 📝 Explanation

**💥 Problem: Maximum Product of First and Last in a Subsequence of Size `m`**

**🧠 Intuition**

The problem requires us to find the **maximum product of the first and last elements** of any **subsequence** of size `m` in an array. Since the subsequence must retain the original order, it suffices to consider all **contiguous subarrays** of size `m` and compute the product of the first and last elements for each.

We must also handle **negative numbers**, as multiplying the smallest (most negative) number with a negative last number could yield a large positive product.

---

**✅ Approach**

* Iterate over all windows (subarrays) of size `m`.
* For each window, track:

  * The **maximum** and **minimum** of the *first* element across windows.
  * Multiply the `first` and `last` elements of the window in two ways:

    * `max_first * last`
    * `min_first * last`
  * Keep updating the overall maximum product `ans`.

---

**💡 Key Observations**

* Since we're only interested in the product of the **first and last elements** in any subarray of size `m`, we don't need to store or process the entire subarray.
* The product of two numbers is maximized either when both are large positives, or both are large negatives.

---

**🧪 Example**

Check all subarrays of size `m=3`:

* `[-1, -9, 2]` → first = -1, last = 2 → product = -2
* `[-9, 2, 3]` → first = -9, last = 3 → product = -27
* `[2, 3, -2]` → first = 2, last = -2 → product = -4
* `[3, -2, -3]` → first = 3, last = -3 → product = -9

But we also consider minimum first elements too:

* `[3, -2, -3]` → min\_first = 2, max\_first = 3, last = -3 → 2 \* -3 = -6, 3 \* -3 = -9 → max = -6

The overall maximum is `-2`.

So output: `-2`.

---

**🧮 Time and Space Complexity**

* **Time Complexity:** `O(n)`

  * We iterate once through the array while maintaining the max and min for the starting element of each subarray.
* **Space Complexity:** `O(1)`

  * Only a constant number of variables are used.

---

**🔍 Code Explanation**

---

**🧱 Edge Cases to Consider**

1. **When `m == 1`:**

   * The product becomes the square of any element.
   * We must return the maximum square value in the array.

2. **Array with all negative values:**

   * Since negative × negative = positive, it's important to consider `min * last` for large positive results.

3. **Array with all positive values:**

   * Maximum product will likely be the largest first and last combination.

4. **Mixed positive and negative values:**

   * Both max and min need to be tracked carefully.

5. **`nums` of size less than `m`:**

   * In this implementation, it's assumed that `n >= m`. If not, the function might behave incorrectly or need a check to return 0 or an error.

6. **Duplicates and zeros:**

   * Cases like `[0, 0, 0]` or repeated values need to be handled as they might yield a zero maximum.

---

**🙌 Found this helpful?**

**Give it an upvote!**

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/solutions/6844680/)_

```java
import java.util.*;

public class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2 {
    public long maximumProduct(int[] nums, int m) {
        int n = nums.length;
        long ans = Long.MIN_VALUE;

        if (m == 1) {
            for (int x : nums) {
                ans = Math.max(ans, 1L * x * x);
            }
            return ans;
        }

        long maxi = Long.MIN_VALUE;
        long mini = Long.MAX_VALUE;

        for (int j = m - 1; j < n; j++) {
            int i = j - m + 1;
            maxi = Math.max(maxi, nums[i]);
            mini = Math.min(mini, nums[i]);

            long prod1 = maxi * nums[j];
            long prod2 = mini * nums[j];
            ans = Math.max(ans, Math.max(prod1, prod2));
        }

        return ans;
    }
}
```

### 💡 Approach 3: EASY TWO POINTER APPROACH - BEATS 100% — [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3.java`](./Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to maximize our product, Forget about the subsequence thing, it doesn't really matter. So lets focus on selecting two numbers - maximizing it and its obvious for us to pick :
-  negative * negative
-  positive * positive

**Approach**

So with the understanding of our intuition we just have to traverse every m segments (we just need the start and end indices of the segment, so no worries) and need to keep track of the least negative value or the largest positive value to obtain our maximized result. And even if one among the two values' concept just get ruled out when there's no negative/positive element present in the array, anyways we can get our result with no sweat.

- Initialize `left` to n - m and `right` to n - 1.
(Since n-m is the start index of the last m-th segment and n-1 is the end index of the last m-th segment, Now remember we only consider the start index of a segment - `left` and end index of a segment - `right`)

- Set `min_val` to positive infinity and `max_val` to negative infinity,By doing this we can easily update and actually get the minimum value and maximum value by the upcoming processes.

- Initialize `result` to negative infinity.(same reason as above)

- Loop until `left` is greater than or equal to 0  (Until we iterate every m segements' first indices)

- Update `min_val` to be the minimum of previously obtained `min_val` and the value at index right.

- Update `max_val` to be the maximum of `max_val` and the value at index right.

- Compute the product of the value at index left with both `min_val` and `max_val`.

- Update `result` with the maximum of its current value and the two products.

- Decrease both left and right by 1, so we can move to another segment.

- Return `result` as the final answer.

You might ask why go each segment backwards where you can go forward?? Yeah you can iterate forward too but just iterating backwards made me feel like Michael Jackson doing a moonwalk which should be backward and not **forward!!!**.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(m)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/solutions/6844917/)_

```java
import java.util.*;

public class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3 {
    public long maximumProduct(int[] nums, int m) {
        int n = nums.length;
        int left = n - m;
        int right = n - 1;

        long minVal = Long.MAX_VALUE;
        long maxVal = Long.MIN_VALUE;
        long result = Long.MIN_VALUE;

        while (left >= 0) {
            minVal = Math.min(minVal, nums[right]);
            maxVal = Math.max(maxVal, nums[right]);

            long num = nums[left];
            long prod1 = num * minVal;
            long prod2 = num * maxVal;

            result = Math.max(result, Math.max(prod1, prod2));

            left--;
            right--;
        }

        return result;
    }
};
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence/java/Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach1Test.java)
- [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence/java/Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach2Test.java)
- [`Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence/java/Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
