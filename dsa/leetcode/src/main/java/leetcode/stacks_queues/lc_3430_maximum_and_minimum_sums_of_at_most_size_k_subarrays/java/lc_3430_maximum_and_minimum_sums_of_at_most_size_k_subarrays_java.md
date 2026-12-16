<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3430 — Maximum and Minimum Sums of at Most Size K Subarrays

### *Stacks & Queues · Array, Math, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3430** | 🔴 Hard | Array, Math, Stack, Monotonic Stack | [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1.java`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1.java) · [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2.java`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2.java) · [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3.java`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`. Return the sum of the **maximum** and **minimum** elements of all subarrays with **at most** `k` elements.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 20

**Explanation:**

The subarrays of `nums` with at most 2 elements are:

**Subarray** | Minimum | Maximum | Sum  
---|---|---|---  
`[1]` | 1 | 1 | 2  
`[2]` | 2 | 2 | 4  
`[3]` | 3 | 3 | 6  
`[1, 2]` | 1 | 2 | 3  
`[2, 3]` | 2 | 3 | 5  
**Final Total** |  |  | 20  
  
The output would be 20.

**Example 2:**

**Input:** nums = [1,-3,1], k = 2

**Output:** -6

**Explanation:**

The subarrays of `nums` with at most 2 elements are:

**Subarray** | Minimum | Maximum | Sum  
---|---|---|---  
`[1]` | 1 | 1 | 2  
`[-3]` | -3 | -3 | -6  
`[1]` | 1 | 1 | 2  
`[1, -3]` | -3 | 1 | -2  
`[-3, 1]` | -3 | 1 | -2  
**Final Total** |  |  | -6  
  
The output would be -6.

**Constraints:**

  * `1 <= nums.length <= 80000`
  * `1 <= k <= nums.length`
  * `-10^6 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Mono Stack | O(n) | Runtime: 60ms | Beats 100% — [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1.java`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem can be approached using the Mono Stack technique, which is also used in LeetCode problems like [907 - Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/description/) and [2104 - Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/description/). It would be helpful to practice solving these two problems first.

The additional condition in this problem is that the size of the subarray cannot exceed `k`. Therefore, when calculating the number of subarrays that have a particular element as the minimum or maximum, we need to consider `k` and exclude subarrays that are too large.

---

**Approach**

**1. Mono Stack for Finding Boundaries**

We can use a mono stack to find the left and right boundaries for each element in the array, considering it as either the maximum or minimum of the subarray.

---

**2. Finding Valid Subarrays (SubarrayCount)**

For each element `nums[middle]`, we need to count all subarrays that contain this element as the extreme value, and their length does not exceed `k`.

First of all, let's calcualte the left boundary and right boundary for the
subarrays:

$$minLeft = max(left,middle − k + 1)$$
$$maxRight = min(middle + k - 1, right)$$

>Note: `left` and `right` means the leftmost and rightmost index of the subarrays when the min or max value is `nums[middle]`, it can be determined by the monotonic stack and do not yet account for the constraint imposed by `k`.
>
>For example, `nums` = [0,5,4,3,2,`1`,2,3,2,-3,2], `k` = `3`
When `middle` is index `5` (the value `1`):
`left` = `1` (because nums[0] < nums[middle])
`right` = `8` (because nums[9] < nums[middle])
>
>After considering `k`, we can get
`minLeft` = `3`
`maxRight` = `7`

There are 2 cases for `minLeft` and `maxRight`:

---

Case 1: $$maxRight - minLeft < k$$

In this case, we can ignore `k` because any subarrays within this window will be shorter then `k`.

So, we can easily count the number of subarrys:
$$subArrayCount$$
$$ = (number of left elements + 1) * (number of right elements + 1)$$
$$ = (middle - minLeft + 1) * (maxRight - middle + 1)$$

---

Case 2: $$maxRight - minLeft ≥ k$$

In this case, we can use two methods to compute the valid subarrays:

**Method 1**: Using the Starting Position as pivot**

We calculate the leftmost starting index of the subarrays:

$$minLeft=max(left,middle−k+1)$$

The rightmost starting index is clearly `middle`. For each possible starting position  `l`, we calculate the number of valid subarrays by determining how many valid end positions `r` exist:

**Method 2**: Using the Ending Position as pivot**

Similarly, we can pivot around the end position `r` and sum the subarrays for each `r`.

---

> Method 1 vs. Method 2, which one should we choose?

Both methods can retrieve the same result. However, selecting the wrong method could lead to a performance bottleneck.

Let’s compare the time complexities of them:
Method1: $$O(middle - minLeft)$$
Method2: $$O(maxRight - middle)$$

In some specific cases (e.g., when `minLeft == middle` and `maxRight == middle + k`),  the difference in performance between the two methods could be `O(k)`. Therefore, it is important to dynamically choose the method based on the window boundaries (`minLeft` and `maxRight`) in order to minimize the overall computation.

---

**Complexity**

- Time complexity: $$O(n)$$

Suppose the length of the array nums is $$n$$. We will perform n stack operations (push and pop), which gives a time complexity of `O(n)`.

For each stack pop, we need to calculate the number of subarrays where the element at middle is the minimum or maximum.

Case 1: $$maxRight - minLeft < k$$
We can calculate subarray count in O(1)

Case 2: $$maxRight - minLeft ≥ k$$
This part depends on the number of pivots:

$$min(middle−minLeft,maxRight−middle)$$
In the worst case, this will be `O(k)`. However, this is just when we look at a single cell randomly. But when the worst-case scenario occurs, it actually reduces the computational load of surrounding cells to O(1).

> When does the overall worst-case scenario occur?

Using the example of calculating the sum of the minimum value in subarrays:

Assume `k = 5` and `nums` is a repeating sequence of the following numbers:
$$[a_0,a_1,a_2,a_3,0,a_5,a_6,a_7,a_8,0,...]$$, $$a_i > 0$$

Then, when calculating the `subarrayCount` for the cell considered as the minimum, the number of iterations required for each cell is as follows:

$$[1,1,1,1,5,1,1,1,1,5,...]$$

The total number of iterations is:

$$(1*4 + 5) * n/5$$
$$= (k-1 + k) * n/k$$
$$≈2n$$

Apart from the calculation of subarray count, the time complexity for other parts is `O(n)`. Therefore, the worst-case time complexity for this approach is `O(n + 2n)` = `O(n)`.

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/solutions/6301639/)_

```java
import java.util.*;

public class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1 {
    public long minMaxSubarraySum(int[] nums, int k) {
        return minOrMaxSum(nums, k, true) + minOrMaxSum(nums, k, false);
    }

    private long minOrMaxSum(int[] nums, int k, boolean isMin) {
        long sum = 0L;
        int n = nums.length;
        LinkedList<Integer> stack = new LinkedList<>();
        stack.addFirst(-1);

        for (int i = 0; i <= n; i++) {
            while (stack.peekFirst() != -1 &&
                (i == n ||
                 (isMin && nums[stack.peekFirst()] >= nums[i]) || 
                 (!isMin && nums[stack.peekFirst()] <= nums[i]))) {
                
                int middle = stack.removeFirst();
                int left = stack.peekFirst() + 1;
                int right = i - 1;
                int minLeft = Math.max(left, middle - k + 1);
                int maxRight = Math.min(middle + k - 1, right);
                long subArrayCount = 0L;

                if (maxRight - minLeft < k) {
                    // Can ignore k in this case
                    // => subArrayCount = (numOfLeftElements + 1) * (numOfRightElements + 1)
                    subArrayCount = (middle - minLeft + 1L) * (maxRight - middle + 1L);
                } else {
                    // To optimize performance, compare the number of possible left boundaries and
                    // right boundaries. Choose the side with fewer elements to minimize computation.
                    if (middle - minLeft < maxRight - middle) {
                        // Count subarrays starting from l
                        for (int l = minLeft; l <= middle; l++) {
                            int maxR = Math.min(right, l + k - 1);
                            subArrayCount += Math.max(maxR - middle + 1, 0);
                        }
                    } else {
                        // Count subarrays ending at r
                        for (int r = middle; r <= maxRight; r++) {
                            int minL = Math.max(r - k + 1, left);
                            subArrayCount += Math.max(middle - minL + 1, 0);
                        }
                    }
                }

                sum += subArrayCount * nums[middle];
            }
            stack.addFirst(i);
        }

        return sum;
    }
}
```

### 💡 Approach 2: Java , Python & Javascript solution || Beats 100 % || Detailed Explanation Given || — [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2.java`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2.java)

#### 📝 Explanation

**Intuition**

The core idea is to calculate the sum of contributions for each array element, where the contribution is based on the number of valid subarrays that the element participates in, considering the constraints imposed by k. The contributions are calculated separately for:

Maximum Values (LMax and RMax): Counts how many subarrays include the element as the maximum value.
Minimum Values (LMin and RMin): Counts how many subarrays include the element as the minimum value.<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

**Simple Approach in 8 Steps**

1. **Initialize Variables 🏗️**:
   - Set up a stack and initialize variables to calculate contributions ("L", "R" for both max and min).
   - Separate logic for maximum and minimum contributions (via a flag in Java or function in Python).

---

2. **Traverse the Array for Maximum Range 🔼**:
   - Use a **monotonic decreasing stack** to calculate left ("LMax") and right ("RMax") ranges:
     - If the current element is greater than or equal to the top of the stack, pop the stack.
     - Compute the left and right boundaries for each element.
   - This identifies subarrays where the element is the **maximum**.

---

3. **Traverse the Array for Minimum Range 🔽**:
   - Use a **monotonic increasing stack** to calculate left ("LMin") and right ("RMin") ranges:
     - If the current element is smaller than or equal to the top of the stack, pop the stack.
     - Compute the left and right boundaries for each element.
   - This identifies subarrays where the element is the **minimum**.

---

4. **Adjust Range Based on "k" 🔢**:
   - For both maximum and minimum calculations:
     - Compute valid subarray sizes ("L * R").
     - Exclude contributions from subarrays larger than "k" using mathematical adjustments.

---

5. **Calculate Element Contribution ➕**:
   - For each element:
     - Add its contribution to the sum of subarrays where it is the maximum.
     - Add its contribution to the sum of subarrays where it is the minimum.

---

6. **Combine Maximum and Minimum Contributions 🔄**:
   - Sum up the contributions from both maximum and minimum calculations for all elements.

---

7. **Optimize Space 🧹**:
   - Avoid using auxiliary arrays ("LMax", "RMax", "LMin", "RMin") by calculating ranges on-the-fly during stack processing.

---

8. **Return the Result 🎯**:
   - Return the total sum of contributions for all elements as the final result.

---

**Summary with Emojis**

🏗️ **Initialize** → 🔼 **Max Range** → 🔽 **Min Range** → 🔢 **Adjust for "k"** → ➕ **Add Contributions** → 🔄 **Combine Results** → 🧹 **Optimize Space** → 🎯 **Return Result**<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:

(Java ) :- O(n)+O(n)+O(n)=O(n)
( Python ) :- O(n)+O(n)+O(n)=O(n)<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
( Java ) :- O(n)
( Python ) :- O(n) <!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/solutions/6300975/)_

```java
import java.util.*;

public class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2 {
    public long minMaxSubarraySum(int[] nums, int k) {
        int n = nums.length;
        return process(nums, k, true) + process(nums, k, false);
    }

    private long process(int[] nums, int k, boolean isMax) {
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long result = 0;

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || (isMax ? nums[stack.peek()] <= nums[i] : nums[stack.peek()] >= nums[i]))) {
                int curr = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long L = curr - left;
                long R = right - curr;

                result += nums[curr] * calculateContribution(L, R, k);
            }
            if (i < n) stack.push(i);
        }

        return result;
    }

    private long calculateContribution(long L, long R, int k) {
        if (L <= 0 || R <= 0) return 0;

        long total = 0;
        long X0 = (long) k - R;

        long leftCount = 0;
        if (X0 >= 0) {
            leftCount = Math.min(L, X0 + 1);
        }
        total += R * leftCount;

        long startX = leftCount;
        long endX = L - 1;
        if (startX <= endX) {
            long realEnd = Math.min(endX, (long) k - 1);
            if (startX <= realEnd) {
                long count = realEnd - startX + 1;
                long a = startX;
                long b = realEnd;
                long sumX = (b * (b + 1) / 2) - ((a - 1) * a / 2);
                total += (long) k * count - sumX;
            }
        }

        return Math.max(total, 0);
    }
}
```

### 💡 Approach 3: (Monotonic Stack + Mathematical Counting) — O(n) Time, O(n) Space O(n) — [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3.java`](./Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3.java)

#### 📝 Explanation

**3430. Maximum and Minimum Sums of at Most Size K Subarrays**
**Hard**
--------

**Problem Restatement**

Given an integer array `nums` of length `n` and a positive integer `k`, compute the total sum of

**over **every** contiguous subarray whose length is **at most** `k`. Return that total.**

**Key Insights**

1. **Separate maxima and minima**

   $$
     \sum_{|s|\le k}(\max s + \min s)
     = (\sum \max s) + (\sum \min s).
   $$

2. **Sum of all subarray maxima in O(n)**

   * For each index `i`, find:

     * `left[i]`  = nearest index to the left with `A[left[i]] ≥ A[i]`
     * `right[i]` = nearest index to the right with `A[right[i]] >  A[i]`
   * In the open interval `(left[i], right[i])`, `A[i]` is the **unique maximum**.
   * Let

     Total span = `L + R`. To enforce subarray length ≤ `k`, define:

   Then the count of valid subarrays containing `i` as max is:

   Contribution to sum of maxima:

3. **Sum of all subarray minima**
   Repeat the same steps on the **negated** array `B = [-x for x in nums]`, since
   `min(subarray) = - max(-subarray)`.

---

**Complete Solution**

python

java

c++

---

**Example & Dry Run**

1. Compute `left` and `right`:

2. For each `i`, let `L = i - left[i]`, `R = right[i] - i`, `span = L+R`:

   * i=0 (A=1): L=1, R=1, span=2 → cnt = f(2)-f(1)-f(1)=1 → contrib=1×1=1
   * i=1 (A=2): L=2, R=2, span=4 → cnt = 3−1−1=1 → contrib=1×2=2
   * i=2 (A=2): L=1, R=1, span=2 → cnt = 1−0−0=1 → contrib=1×2=2
   * i=3 (A=3): L=4, R=1, span=5 → cnt = 6−3−0=3 → contrib=3×3=9
3. **Sum of maxima** = 1+2+2+9 = 14
4. **Sum of minima** on `[-1,-2,-2,-3]` =  −(14 on negated) = ???
5. **Answer** = sum\_max − sum\_max(negated) = …

---

**Complexity**

* **Time:** O(n)
* **Space:** O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/solutions/6974995/)_

```java
import java.util.*;

public class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3 {
    public long minMaxSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long totalMax = sumOfExtremes(nums, k, true);
        long totalMin = sumOfExtremes(nums, k, false);
        return totalMax + totalMin;
    }

    private long sumOfExtremes(int[] A, int k, boolean isMax) {
        int n = A.length;
        int[] left = new int[n], right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && (isMax ? A[stack.peek()] < A[i] : A[stack.peek()] > A[i])) {
                right[stack.pop()] = i;
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        Arrays.fill(right, n);
        long res = 0;
        for (int i = 0; i < n; i++) {
            int L = i - left[i], R = right[i] - i;
            long cnt = count(L + R, k) - count(L, k) - count(R, k);
            res += cnt * (isMax ? A[i] : -A[i]);
        }
        return isMax ? res : res;
    }

    private long count(int x, int k) {
        if (x <= k) return (long)x * (x - 1) / 2;
        return (long)(x - 1 + x - k) * k / 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays/java/Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach1Test.java)
- [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays/java/Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach2Test.java)
- [`Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays/java/Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
