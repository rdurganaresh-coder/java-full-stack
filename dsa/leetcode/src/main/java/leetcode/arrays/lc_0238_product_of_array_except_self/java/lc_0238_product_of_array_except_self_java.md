<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #238 — Product of Array Except Self

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#238** | 🟡 Medium | Array, Prefix Sum | [`Solution0238_ProductOfArrayExceptSelf_Approach1.java`](./Solution0238_ProductOfArrayExceptSelf_Approach1.java) · [`Solution0238_ProductOfArrayExceptSelf_Approach2.java`](./Solution0238_ProductOfArrayExceptSelf_Approach2.java) · [`Solution0238_ProductOfArrayExceptSelf_Approach3.java`](./Solution0238_ProductOfArrayExceptSelf_Approach3.java) | [Open Problem](https://leetcode.com/problems/product-of-array-except-self/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _an array_ `answer` _such that_ `answer[i]` _is equal to the product of all the elements of_ `nums` _except_ `nums[i]`.

The product of any prefix or suffix of `nums` is **guaranteed** to fit in a **32-bit** integer.

You must write an algorithm that runs in `O(n)` time and without using the division operation.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** [24,12,8,6]
    

**Example 2:**
    
    
    **Input:** nums = [-1,1,0,-3,3]
    **Output:** [0,0,9,0,0]
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `-30 <= nums[i] <= 30`
  * The input is generated such that `answer[i]` is **guaranteed** to fit in a **32-bit** integer.



**Follow up:** Can you solve the problem in `O(1)` extra space complexity? (The output array **does not** count as extra space for space complexity analysis.)

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Looping the input array twice — [`Solution0238_ProductOfArrayExceptSelf_Approach1.java`](./Solution0238_ProductOfArrayExceptSelf_Approach1.java)

#### 📝 Explanation

**Intuition**

Looping the input array twice.

---

**Solution Video**

**[⭐️ Product of Array Except Self video is available from here](https://youtu.be/lGOUZo6rBVk)**

Thank you for your support!

---

**Approach**

In this case,

Let's think about `24`. To make `24`, we need index `1`, `2` and `3`. Seems like if we iterate through from the end, we can easily create `24`, **because the three numbers are next to each other without a skip.**

Let's think about `12`. we need index `0`, `2` and `3`. In this case, seems like we can easily get index `0` from beginning and we can easily get index `2` and `3` from the end, **because the two numbers are next to each other without a skip.**

We have the same reason for `8` and `6`.

---

⭐️ Points

Based on the example above, it seems that by looping twice, once from the left and once from the right, the calculation can be simplified. **The sum of the numbers to the left of an index can be calculated during the left-to-right loop, and the sum of the numbers to the right can be calculated during the right-to-left loop.** This way, it seems possible to perform the calculation without skipping over the current index.

---

Let's see how it works!

We initialize `output` with `1` because `1` doesn't affect a result of multiplication. `left` is a total of multiplication on the left side.

First of all, multiply the `left` number to index `0`. (= `1 * 1`)
Then multiply index `0` to `left`(= `1 * 1`), **because at index `1`, index `0` is one of left numbers.** In the end,

Next, we multiply `left` to index `1`.(= `1 * 1`)
Then mulptiply index `1` in nums to `left` (= `2 * 1`) for the same reason above, In the end

Next, we multiply `left` to index `2`.(= `1 * 2`)
Then mulptiply index `2` in nums to `left` (= `2 * 3`) for the same reason above, In the end

Next, we multiply `left` to index `3`.(= `1 * 6`)
Then mulptiply index `3` in nums to `left` (= `6 * 4`) for the same reason above, In the end

Then Finish left-to-right loop. Let's think about what index number we use at each index.

At index `3`, we successfully create `6` that is consisted of index `0`, `1` and `2`. It's one of outputs.

Let's start right-to-left loop. We will do the same thing from right to left.

First of all, multiply `right` to index `3`. Nothing will happen because right number is now `1`.

Then multiply index `3` in `nums` to `right`.

Next, first of all multiply `right` to index `2`.

Let's think about what index number we use for index `2`.

`right number 4` is coming from index `3` and we multiplied `4` to index `2`. That means we use index `0`, `1` and `3` for index `2`. Looks good.

Let's continue. Don't forget to multiply `3` to `right` which is now `12`.

At first, we multiply `right` to index `1` in `output`. Then multiply `2` in `nums` to `right`.

Now, `12` is coming from index `2` and `3` in `nums`.

Before we multiply the right number, don't forget to multiply index `1` in `nums` to the `right` number.

Then multiply `24` to index `0`.

Let's think about what index numbers we use for index `0`. `24` is consisted of index `1`, `2` and `3`.

We finish right-to-left loop.

Looks good!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. Initialize the `output` array**

- **Explanation**: The `output` array is initialized with 1's, and its length is the same as `nums`. This array will store the final product of all elements except the current one for each index. Initially, every element is set to 1, because we will multiply values into this array later.

**2. Initialize the `left` variable**

- **Explanation**: The `left` variable will store the product of all elements to the left of the current element during the left-to-right pass. It starts as 1, since there are no elements to the left of the first index.

**3. Left-to-right loop (calculate left-side products)**

- **Explanation**:
    - **`output[i] *= left`**: At each index `i`, the `output[i]` is multiplied by the current value of `left`, which holds the product of all elements to the left of index `i`. Initially, `left` is 1, so this step doesn't affect the first element of `output`, but as we move forward, it accumulates the product of the left-side elements.
    - **`left *= nums[i]`**: After updating `output[i]`, `left` is multiplied by `nums[i]` to include the current element in the left-side product for the next iteration. This ensures that `left` holds the product of all elements to the left of the next index.

**4. Initialize the `right` variable**

- **Explanation**: Similar to `left`, the `right` variable is initialized to store the product of all elements to the right of the current element during the right-to-left pass. It starts as 1 because there are no elements to the right of the last index.

**5. Right-to-left loop (calculate right-side products)**

- **Explanation**:
    - **`output[i] *= right`**: At each index `i`, the `output[i]` is multiplied by the current value of `right`, which holds the product of all elements to the right of index `i`. This step combines the left-side product (calculated in the previous loop) and the right-side product into `output[i]`.
    - **`right *= nums[i]`**: After updating `output[i]`, `right` is multiplied by `nums[i]` to include the current element in the right-side product for the next iteration. This ensures that `right` holds the product of all elements to the right of the next index.

**6. Return the `output` array**

- **Explanation**: The final `output` array contains the product of all elements in `nums` except the one at each index. This array is returned as the result.

---

Thank you for reading my post.

**⭐️ Similar Questions - #42 Trapping Rain Water**

**⭐️ Please upvote it and don't forget to subscribe to my channel!**

_Explanation source: [original post](https://leetcode.com/problems/product-of-array-except-self/solutions/8509769/)_

```java
import java.util.*;

public class Solution0238_ProductOfArrayExceptSelf_Approach1 {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            output[i] = 1;
        }

        int left = 1;
        for (int i = 0; i < nums.length; i++) {
            output[i] *= left;
            left *= nums[i];
        }

        int right = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            output[i] *= right;
            right *= nums[i];
        }

        return output;        
    }
}
```

### 💡 Approach 2: Beats 100% | 3-Approach | JAVA | Well Explained  — [`Solution0238_ProductOfArrayExceptSelf_Approach2.java`](./Solution0238_ProductOfArrayExceptSelf_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem asks us to return an array such that each element at index `i` is the product of all elements in the array except `nums[i]`.
Since division is not allowed, a direct approach would involve computing the product for each index by iterating over the array, but that leads to an **O(n²)** brute-force solution, which is inefficient for large inputs.

A better way to solve this problem is to split the product computation into two parts:
1. Compute the **prefix product** (product of all elements before the current element).
2. Compute the **suffix product** (product of all elements after the current element).

By combining these prefix and suffix products, we can compute the result for each index in **O(n)** time without using division.

---

**Approach 1: ***Brute-force Approach (will Results TLE)**

   - For each element `nums[i]`, compute the product of all other elements in the array by iterating through the array twice.
   - This results in **O(n²)** time complexity, which is too slow.

---

**Complexity**

- **Time complexity**:
  $$O(n^2)$$
  We make two passes through the array, once for computing prefix products and once for suffix products.

- **Space complexity**:
  $$O(1)$$ (excluding the result array).
  The solution uses constant space for the running suffix product.

---

Here’s the equivalent code for **Brute Force** approach in different languages:

---

**Approach 2: ***Optimized Approach using Prefix and Suffix Arrays**

   - Create two arrays:
     - **Prefix array**: Each element `prefix[i]` stores the product of all elements before `i`.
     - **Suffix array**: Each element `suffix[i]` stores the product of all elements after `i`.
   - The result for each index `i` is given by `prefix[i] * suffix[i]`.
---

**Complexity**

- **Time complexity**:
  $$O(n)$$
  We make two passes through the array, once for computing prefix products and once for suffix products.

- **Space complexity**:
  $$O(n)$$ (excluding the result array).
  The solution uses constant space for the running suffix product.
---
Here’s the equivalent code for Optimized approach using prefix and suffix array in different languages:

---

**Approach 3: ***Optimal Approach with Constant Space**

   - Instead of separate prefix and suffix arrays, directly store prefix products in the result array `ans`.
   - Maintain a running suffix product (`prevSuffix`) while iterating backward through the array and update `ans` in place.

---

**Complexity**

- **Time complexity**:
  $$O(n)$$
  We make two passes through the array, once for computing prefix products and once for suffix products.

- **Space complexity**:
  $$O(1)$$ (excluding the result array).
  The solution uses constant space for the running suffix product.

---

Here’s the equivalent code for the **Optimal Solution** in different languages (using a single result array and updating it with both prefix and suffix products):

---

_Explanation source: [original post](https://leetcode.com/problems/product-of-array-except-self/solutions/6226524/)_

```java
import java.util.*;

public class Solution0238_ProductOfArrayExceptSelf_Approach2 {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        Arrays.fill(ans, 1);
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    ans[i] *= nums[j];
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0238_ProductOfArrayExceptSelf_Approach3.java`](./Solution0238_ProductOfArrayExceptSelf_Approach3.java)

```java
import java.util.*;

//Just store the left and right product (Try doing this with extra space first)
//This one is constant space because we are returning the array we created
//In first pass calculate the left product except self and in second calculate the right

public class Solution0238_ProductOfArrayExceptSelf_Approach3 {

    public int[] productExceptSelf(int[] nums) {
        int[] arr = new int[nums.length];
        int right = 1, left = 1;
        for (int i = 0; i < nums.length; i++) {
            arr[i] = left;
            left *= nums[i];
        }
        for (int i = nums.length - 1; i >= 0; i--) {
            arr[i] *= right;
            right *= nums[i];
        }
        return arr;
    }

    public int[] productExceptSelfNumsAsPrefix(int[] nums) {
        int[] output = new int[nums.length];
        output[0] = 1;

        for (int i = 0; i < nums.length - 1; i++) output[i + 1] =
            output[i] * nums[i];

        for (int i = nums.length - 2; i >= 0; i--) {
            output[i] = nums[i + 1] * output[i];
            nums[i] = nums[i] * nums[i + 1];
        }
        return output;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0238_ProductOfArrayExceptSelf_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0238_product_of_array_except_self/java/Solution0238_ProductOfArrayExceptSelf_Approach1Test.java)
- [`Solution0238_ProductOfArrayExceptSelf_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0238_product_of_array_except_self/java/Solution0238_ProductOfArrayExceptSelf_Approach2Test.java)
- [`Solution0238_ProductOfArrayExceptSelf_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0238_product_of_array_except_self/java/Solution0238_ProductOfArrayExceptSelf_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
