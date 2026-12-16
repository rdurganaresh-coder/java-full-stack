[← Back to Dynamic Programming](../../README.md)

# 🧩 #3007 — Maximum Number That Sum of the Prices Is Less Than or Equal to K (Python)

## 📖 Problem Statement

You are given an integer `k` and an integer `x`. The price of a number `num` is calculated by the count of set bits at positions `x`, `2x`, `3x`, etc., in its binary representation, starting from the least significant bit. The following table contains examples of how price is calculated.

x | num | Binary Representation | Price  
---|---|---|---  
1 | 13 | _0_ _0_ _0_ _0_ _0_** _1_**** _1_** _0_** _1_** | 3  
2 | 13 | 0 _0_ 0 _0_ 0** _1_** 1 _0_ 1 | 1  
2 | 233 | 0** _1_** 1** _1_** 0** _1_** 0 _0_ 1 | 3  
3 | 13 | _0_ 00 _0_ 01** _1_** 01 | 1  
3 | 362 | **_1_** 01** _1_** 01 _0_ 10 | 2  
  
The **accumulated price** of `num` is the **total** price of numbers from `1` to `num`. `num` is considered **cheap** if its accumulated price is less than or equal to `k`.

Return the **greatest** cheap number.

**Example 1:**

**Input:** k = 9, x = 1

**Output:** 6

**Explanation:**

As shown in the table below, `6` is the greatest cheap number.

x | num | Binary Representation | Price | Accumulated Price  
---|---|---|---|---  
1 | 1 | _0_ _0_** _1_** | 1 | 1  
1 | 2 | _0_** _1_** _0_ | 1 | 2  
1 | 3 | _0_** _1_**** _1_** | 2 | 4  
1 | 4 | **_1_** _0_ _0_ | 1 | 5  
1 | 5 | **_1_** _0_** _1_** | 2 | 7  
1 | 6 | **_1_**** _1_** _0_ | 2 | 9  
1 | 7 | **_1_**** _1_**** _1_** | 3 | 12  
  
**Example 2:**

**Input:** k = 7, x = 2

**Output:** 9

**Explanation:**

As shown in the table below, `9` is the greatest cheap number.

x | num | Binary Representation | Price | Accumulated Price  
---|---|---|---|---  
2 | 1 | _0_ 0 _0_ 1 | 0 | 0  
2 | 2 | _0_ 0** _1_** 0 | 1 | 1  
2 | 3 | _0_ 0** _1_** 1 | 1 | 2  
2 | 4 | _0_ 1 _0_ 0 | 0 | 2  
2 | 5 | _0_ 1 _0_ 1 | 0 | 2  
2 | 6 | _0_ 1** _1_** 0 | 1 | 3  
2 | 7 | _0_ 1** _1_** 1 | 1 | 4  
2 | 8 | **_1_** 0 _0_ 0 | 1 | 5  
2 | 9 | **_1_** 0 _0_ 1 | 1 | 6  
2 | 10 | **_1_** 0** _1_** 0 | 2 | 8  
  
**Constraints:**

  * `1 <= k <= 10^15`
  * `1 <= x <= 8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK_test.py`](../../../../../../test/python/dp/lc_3007_maximum_number_that_sum_of_the_prices_is_less_than_or_equal_to/Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK_test.py)

### 🐍 Python 1: [Python3] Binary search with explaination — [`Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK.py`](./Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK.py)

#### 📝 Explanation

**Intuition**

We need to return greatest `num` such that the sum of prices of all numbers from 1 to num is less than or equal to k.
**What is price of a number?**

> The price of a number num is the number of i's such that i % x == 0 and s[i] is a set bit.

In a binary representation, we only care about the index `i` that `i` is a multiple of `x`.

For example, given `17852` and `x = 3`:

The binary representation of `17852` is `100010110111100`.
We only care about the `i` that is a multiple of `3` (index starts with 1 and starts from the right)

So when `x = 3`, the price of `17852` is `1 + 0 + 1 + 1 + 1 = 4`

**How to find the sum of prices of a number?**

Let's take a look at a small number, `14` for example.
Given `x = 2`, we only count ones in column `2` and `4`

For `column 2`, from the top to the bottom (to `14`), it's `001100110011001`.
We can easily find that there exists a pattern which is `0011` for the `column 2`, we call it a "full block" here.

For the `column 2` of the number `14`, there are 3 full blocks `0011` and `001` at the tail. Then we will have the number of ones in
- full blocks: there are $$\lfloor\frac{num+1}{B}\rfloor = \lfloor\frac{13+1}{4}\rfloor = 3$$ full blocks ($$num+1$$because we start with 0 at the top), where $$B=2^c$$. $$B$$ is the size of a full blocks, here is `4` because a full block is `0011`, and $$c$$ is the target column, here is `2` So the total count of ones in all full blocks is the number of full blocks multiply by the number of ones in a full block, which is $$3*\frac{B}{2}=6$$
- tail: the tail will always a shorter full block pattern. We can get the result by it's length. The length of the tail is $$(num+1)\%B=(14+1)%4=3$$. So we know the tail is `001`. Hence the count of ones in the tail is `max(0, tail_length - (B/2))`, that is $$max(0, 3 - (\frac{B}{2}))=max(0, 3-(2))=1$$.

Then we have $$6+1=7$$ for `column 2`

---

Same as `column 4`, here we have the block size $$B=2^4=16$$:
- full blocks: there are no full block here because $$\lfloor\frac{num+1}{B}\rfloor=0$$, all bits for `column 4` is in tail.
- tail: `000000001111111`, $$max(0, 15 - (\frac{B}{2}))=max(0, 15-(8))=7$$

Then we have $$0+7=7$$ for `column 4`

So the sum of price of `14` with `x = 2` is $$7+7=14$$

**Approach**

1. Define a function `priceSum(num, x)` to calculate the sum of prices of `num` with `x`
    1. Find the `left_most_bit` so that we can know the boundary of the for loop.
    2. Add `1` to `num` because we start with `0`
    3. For loop starts from `x` (the first column we care), to `left_most_bit` (inclusive, so add `1` to it), the step is `x`.
    4. Follow the algorithm we mentioned above to build the for loop.
6. Use binary search to find the answer

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/solutions/4564468/)_

```python
class Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK:
    def findMaximumNumber(self, k: int, x: int) -> int:
        def priceSum(num, x):
            left_most_bit = int(log(num, 2) + 1)
            num += 1
            result = 0

            for i in range(x, left_most_bit+1, x):
                block_size = 2 ** i
                number_of_full_block = num // block_size
                full_blocks_ones = number_of_full_block * (block_size // 2)
                rest_ones = max(0, (num % block_size) - (block_size // 2))
                result += full_blocks_ones + rest_ones
            return result

        l = 1
        r = 10 ** 15

        while l <= r:
            mid = (l + r) // 2
            cur_cost = priceSum(mid, x)
            if cur_cost <= k:
                l = mid + 1
            elif cur_cost > k:
                r = mid - 1
        return l - 1
```
