[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #238 — Product of Array Except Self (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0238_ProductOfArrayExceptSelf_Approach1_test.py`](../../../../../../test/python/arrays/lc_0238_product_of_array_except_self/Solution0238_ProductOfArrayExceptSelf_Approach1_test.py) · [`Solution0238_ProductOfArrayExceptSelf_Approach2_test.py`](../../../../../../test/python/arrays/lc_0238_product_of_array_except_self/Solution0238_ProductOfArrayExceptSelf_Approach2_test.py) · [`Solution0238_ProductOfArrayExceptSelf_Approach3_test.py`](../../../../../../test/python/arrays/lc_0238_product_of_array_except_self/Solution0238_ProductOfArrayExceptSelf_Approach3_test.py)

### 🐍 Python 1: 【Video】Looping the input array twice — [`Solution0238_ProductOfArrayExceptSelf_Approach1.py`](./Solution0238_ProductOfArrayExceptSelf_Approach1.py)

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

```python
class Solution0238_ProductOfArrayExceptSelf_Approach1:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        output = [1] * len(nums)

        left = 1
        for i in range(len(nums)):
            output[i] *= left
            left *= nums[i]

        right = 1
        for i in range(len(nums) - 1, -1, -1):
            output[i] *= right
            right *= nums[i]

        return output
```

### 🐍 Python 2: [VIDEO] Visualization and Explanation of O(n) Solution — [`Solution0238_ProductOfArrayExceptSelf_Approach2.py`](./Solution0238_ProductOfArrayExceptSelf_Approach2.py)

#### 📝 Explanation

The brute force method would be to manually calculate each product.  Since there are n products to calculate, and each product is made up of n-1 numbers, this runs in O(n<sup>2</sup>) time.

This method causes us to do the same calculations over and over again.  So instead, we'll calculate all the products to the left and right of any given element just once and reuse those calculations.  This allows us to reduce the runtime to O(n).

_Explanation source: [original post](https://leetcode.com/problems/product-of-array-except-self/solutions/3938575/)_

```python
class Solution0238_ProductOfArrayExceptSelf_Approach2:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        length = len(nums)
        products = [1] * length
        for i in range(1, length):
            products[i] = products[i-1] * nums[i-1]

        right = nums[-1]
        for i in range(length-2, -1, -1):
            products[i] *= right
            right *= nums[i]

        return products
```

### 🐍 Python 3: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution0238_ProductOfArrayExceptSelf_Approach3.py`](./Solution0238_ProductOfArrayExceptSelf_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

We are given an array:

We need to return:

---

**Example**

---

**⚙️ Approach 1: Prefix + Suffix Arrays**

**🔥 Key Idea**

For every index:

---

**How?**

We create 2 arrays:

---

**🔄 Algorithm (Approach 1)**

1️⃣ Build prefix:

2️⃣ Build suffix:

3️⃣ Final result:

---

**📌 Step-by-Step Example**

Prefix:

Suffix:

Result:

---

**⏱️ Complexity (Approach 1)**

---

**⚙️ Approach 2: Optimized (O(1) Space)**

**🔥 Key Idea**

We don’t need extra arrays.

We can:

---

**🔄 Algorithm (Approach 2)**

1️⃣ Build prefix in result:

2️⃣ Traverse from right:

---

**📌 Step-by-Step Example**

Step 1 (prefix in res):

Step 2 (suffix multiply):

Final:

---

**⏱️ Complexity (Approach 2)**

---

**💻 Code**

---

**✅ Key Idea**

👉 Most important interview takeaway:

---

_Explanation source: [original post](https://leetcode.com/problems/product-of-array-except-self/solutions/7909671/)_

```python
class Solution0238_ProductOfArrayExceptSelf_Approach3:
    def productExceptSelf(self, nums):

        n = len(nums)
        res = [0] * n

        pre = 1
        for i in range(n):
            res[i] = pre
            pre *= nums[i]

        suf = 1
        for i in range(n - 1, -1, -1):
            res[i] *= suf
            suf *= nums[i]

        return res
```
