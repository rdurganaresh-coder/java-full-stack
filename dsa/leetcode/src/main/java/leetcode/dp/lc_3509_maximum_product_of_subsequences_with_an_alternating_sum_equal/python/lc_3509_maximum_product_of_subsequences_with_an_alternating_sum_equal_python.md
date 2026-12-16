[← Back to Dynamic Programming](../../README.md)

# 🧩 #3509 — Maximum Product of Subsequences With an Alternating Sum Equal to K (Python)

## 📖 Problem Statement

You are given an integer array `nums` and two integers, `k` and `limit`. Your task is to find a non-empty **subsequence** of `nums` that:

  * Has an **alternating sum** equal to `k`.
  * **Maximizes** the product of all its numbers _without the product exceeding_ `limit`.



Return the _product_ of the numbers in such a subsequence. If no subsequence satisfies the requirements, return -1.

The **alternating sum** of a **0-indexed** array is defined as the **sum** of the elements at **even** indices **minus** the **sum** of the elements at **odd** indices.

**Example 1:**

**Input:** nums = [1,2,3], k = 2, limit = 10

**Output:** 6

**Explanation:**

The subsequences with an alternating sum of 2 are:

  * `[1, 2, 3]`
    * Alternating Sum: `1 - 2 + 3 = 2`
    * Product: `1 * 2 * 3 = 6`
  * `[2]`
    * Alternating Sum: 2
    * Product: 2



The maximum product within the limit is 6.

**Example 2:**

**Input:** nums = [0,2,3], k = -5, limit = 12

**Output:** -1

**Explanation:**

A subsequence with an alternating sum of exactly -5 does not exist.

**Example 3:**

**Input:** nums = [2,2,3,3], k = 0, limit = 9

**Output:** 9

**Explanation:**

The subsequences with an alternating sum of 0 are:

  * `[2, 2]`
    * Alternating Sum: `2 - 2 = 0`
    * Product: `2 * 2 = 4`
  * `[3, 3]`
    * Alternating Sum: `3 - 3 = 0`
    * Product: `3 * 3 = 9`
  * `[2, 2, 3, 3]`
    * Alternating Sum: `2 - 2 + 3 - 3 = 0`
    * Product: `2 * 2 * 3 * 3 = 36`



The subsequence `[2, 2, 3, 3]` has the greatest product with an alternating sum equal to `k`, but `36 > 9`. The next greatest product is 9, which is within the limit.

**Constraints:**

  * `1 <= nums.length <= 150`
  * `0 <= nums[i] <= 12`
  * `-10^5 <= k <= 10^5`
  * `1 <= limit <= 5000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1_test.py`](../../../../../../test/python/dp/lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal/Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1_test.py) · [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2_test.py`](../../../../../../test/python/dp/lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal/Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2_test.py) · [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3_test.py`](../../../../../../test/python/dp/lc_3509_maximum_product_of_subsequences_with_an_alternating_sum_equal/Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3_test.py)

### 🐍 Python 1: [Python] Memo DP, Limit + 1 trick — [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1.py`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1.py)

#### 📝 Explanation

Memoized DP.

Our current state `(i, sign, altsum, prod, taken)`:

We are considering `A[i:]`,
The sign of the next addend is `sign`
The current alternating sum is `altsum`
The current product is `prod`
`taken` is true iff we have added an element to the subsequence

The trick is we can cut all the cases involving zero by truncating the product to a ceiling of `limit + 1`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/solutions/6620567/)_

```python
class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach1:
    def maxProduct(self, A: List[int], K: int, limit: int) -> int:
        N = len(A)

        @cache
        def dp(i, sign, altsum, prod, taken):
            if i == N:
                if altsum == K and taken and prod <= limit:
                    return prod
                return -1

            return max(
                dp(i + 1, sign, altsum, prod, taken),
                dp(i + 1, sign * -1, altsum + sign * A[i], min(limit + 1, prod * A[i]), 1),
            )

        ans = dp(0, 1, 0, 1, 0)
        dp.cache_clear()
        return ans
```

### 🐍 Python 2: 🚀 Best Python Solution | Beats 100% Solutions | Beginner Friendly | Clean Code + Explanation — [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2.py`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

We are given a list of integers and need to form an alternating sum `(like a - b + c - d + ...)` such that the total sum equals a target `k`, and the product of selected numbers is maximized while staying within a given limit.

This problem resembles a subset sum variation, but with alternating signs and a product constraint. Since operations depend on the parity (odd or even number of elements in the expression), we maintain separate records for sums formed with even and odd lengths.

**🧭 Approach**

We use two `defaultdict(set)` structures:

- `odd_sums`: stores sets of possible products for a given alternating sum ending in an odd count of numbers.

- `even_sums`: similarly, for even-length expressions.

For each number in the input:

- We update new `odd_sums` by taking each current `even_sum` and adding the number to its sum, and multiplying product accordingly.

- We update new `even_sums` by subtracting the number from existing `odd_sum` entries.

- We handle zero values carefully, since multiplying by 0 can still be valid.

- Finally, we add the current number itself as a standalone odd sum.

After processing all numbers:

- We check both `odd_sums[k]` and `even_sums[k]` for the maximum valid product.
**⏱️ Complexity**

- **Time Complexity:**
Worst case is hard to bound precisely, but it’s roughly exponential in size due to the subset/product combinations. However, early pruning with `limit` helps constrain growth.

- **Space Complexity**:
Also exponential in worst case, due to storing many sum-product combinations.

⚠️ The code is highly optimized with pruning using `limit`, but due to the nature of subset problems with products, it can still be large.

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/solutions/6620581/)_

```python
class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach2:
    def maxProduct(self, nums: List[int], k: int, limit: int) -> int:
        n = len(nums)
        odd_inds = n >> 1
        even_inds = n - odd_inds
        if not (-12 * odd_inds <= k <= 12 * even_inds):
            return -1

        odd_sums = collections.defaultdict(set)
        even_sums = collections.defaultdict(set)

        for val in nums:
            new_odd_sums = collections.defaultdict(set)
            for curr in even_sums:
                new_odd_sums[curr + val] = {i * val for i in even_sums[curr] if i * val <= limit}
                if val == 0:
                    new_odd_sums[curr + val].add(0)
            new_even_sums = collections.defaultdict(set)
            for curr in odd_sums:
                new_even_sums[curr - val] = {i * val for i in odd_sums[curr] if i * val <= limit}
                if val == 0:
                    new_even_sums[curr + val].add(0)

            for i in new_odd_sums:
                odd_sums[i].update(new_odd_sums[i])
            for i in new_even_sums:
                even_sums[i].update(new_even_sums[i])

            if val <= limit:
                odd_sums[val].add(val)
        print(odd_sums)
        print(even_sums)
        #for i in range(-12 * odd_inds, 12 * even_inds + 1):
        #    print(i, max(max(odd_sums[i]) if len(odd_sums[i]) else -1, max(even_sums[i]) if len(even_sums[i]) else -1))

        ans = -1
        if len(odd_sums[k]):
            ans = max(ans, max(odd_sums[k]))
        if len(even_sums[k]):
            ans = max(ans, max(even_sums[k]))

        return ans
```

### 🐍 Python 3: Simple dp solution with clear instructions and optimisations. ✅|| Beats 93% ✅ — [`Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3.py`](./Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- This is a typical `take/not` take dp problem.
- Since the maximum value is 12 therefore the alternating sum can't be `less` then `-12 * number of odd elements` or `greater` then `12 * number of even elements`.

**Approach**

<!-- Describe your approach to solving the problem. -->
- We keep track of alternating sum, product and sign for each dp state.
- We add the number to `alt_sum` if sign is positive else subtract the number from it.
- Since the subsequence need to be non-empty, we also use a variable named `taken` to track if any number is used.
- When `product > limit` we replace `product` by `limit + 1` instead of product. This has two reasons.
    - To take account for cases where final product equals zero.
    - Fore above case if we run the dp with product instead of limit + 1. This will leads to more branches in recursive function leading to `MLE(Memory Limit Exceeded)`.
- We clear the cache of `dp` function to prevent `MLE`.

**Complexity**

- Time complexity: $$O(2^N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-subsequences-with-an-alternating-sum-equal-to-k/solutions/6623136/)_

```python
class Solution3509_MaximumProductOfSubsequencesWithAnAlternatingSumEqualToK_Approach3:
    def maxProduct(self, nums: List[int], k: int, limit: int) -> int:

        if k < -12 * len(nums) // 2 or k > 12 * (len(nums) - len(nums) // 2 ):
            return -1

        @cache
        def dp(index, sign, product, alt_sum, taken):

            if index == len(nums):
                if taken and alt_sum == k and product <= limit :
                    return product 
                return -1

            return max(
                dp(index+1, sign, product, alt_sum, taken),
                dp(
                    index + 1, sign * - 1, min(limit+1,product*nums[index]), 
                    alt_sum + sign * nums[index], 1
                    )
                )
            return max(take,skip)


        ans = dp(0, 1, 1, 0, 0)
        dp.cache_clear()

        return ans
```
