[← Back to Dynamic Programming](../../README.md)

# 🧩 #3428 — Maximum and Minimum Sums of at Most Size K Subsequences (Python)

## 📖 Problem Statement

You are given an integer array `nums` and a positive integer `k`. Return the sum of the **maximum** and **minimum** elements of all **subsequences** of `nums` with **at most** `k` elements.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 24

**Explanation:**

The subsequences of `nums` with at most 2 elements are:

**Subsequence** | Minimum | Maximum | Sum  
---|---|---|---  
`[1]` | 1 | 1 | 2  
`[2]` | 2 | 2 | 4  
`[3]` | 3 | 3 | 6  
`[1, 2]` | 1 | 2 | 3  
`[1, 3]` | 1 | 3 | 4  
`[2, 3]` | 2 | 3 | 5  
**Final Total** |  |  | 24  
  
The output would be 24.

**Example 2:**

**Input:** nums = [5,0,6], k = 1

**Output:** 22

**Explanation:**

For subsequences with exactly 1 element, the minimum and maximum values are the element itself. Therefore, the total is `5 + 5 + 0 + 0 + 6 + 6 = 22`.

**Example 3:**

**Input:** nums = [1,1,1], k = 2

**Output:** 12

**Explanation:**

The subsequences `[1, 1]` and `[1]` each appear 3 times. For all of them, the minimum and maximum are both 1. Thus, the total is 12.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `1 <= k <= min(70, nums.length)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1_test.py`](../../../../../../test/python/dp/lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences/Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1_test.py) · [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2_test.py`](../../../../../../test/python/dp/lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences/Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2_test.py) · [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3_test.py`](../../../../../../test/python/dp/lc_3428_maximum_and_minimum_sums_of_at_most_size_k_subsequences/Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3_test.py)

### 🐍 Python 1: python simple O(nlogn) — [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1.py`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1.py)

#### 📝 Explanation

**Solution**

Optimal DP combinatorics solution.

Time complexity: $O(n \log n)$ - since we sort the array
Space complexity: $O(1)$

**Explanation**

Consider the following example from the problem description. Instead of going through all subsequences and computing the sum of all minimum and maximums, the intuition here is to take each number, say 1, and count the `quantity` of combinations in the table where 1 is the minimum. Then the `quantity * number` will be the contribution that number makes to the total sum.

**Input:** `nums = [1,2,3]`, `k = 2`
**Output:** `24`

| Subsequence | Minimum | Maximum | Sum |
|-------------|----------|---------|-----|
| [1]         | 1        | 1       | 2   |
| [2]         | 2        | 2       | 4   |
| [3]         | 3        | 3       | 6   |
| [1, 2]      | 1        | 2       | 3   |
| [1, 3]      | 1        | 3       | 4   |
| [2, 3]      | 2        | 3       | 5   |

In our example above 1 appears 3 times as the minimum so it has a total contribution of 3 as the minimum. 2 appears twice so it has a total contribution of 4 as the minimum and so on.

We compute the contribution of a given number as follows. First sort the array so we can start with the smallest numbers first. In our example `nums` is already sorted. Consider the number 1, for a subsequence of size 2 we can make $\binom{2}{1}$ subsequences that have 1 as a minimum for a conbtribution of $\binom{2}{1} \cdot 1$. That's because we have two numbers in our array that are larger than 1, hence the two in $\binom{2}{1}$, and we only need 1 more number to make a subsequence of size 2, hence the 1 in $\binom{2}{1}$.

We can generalize this contribution across all numbers and all subsequences sizes to $\sum_{i=1}^n\sum_{s=1}^k \binom{n - i - 1}{s} \cdot \text{nums}_i$. Here $s$ is the size of our subsequence, n is the size of `nums` and $n - i - 1$ are the number of items larger than the current number in our sorted array (it's just the length of the array minus the current index). This formula is the entire solution to this problem, it computes the total contribution of each number for every size but only for the minimum. Flip it and you can compute all contributions for the maximum. However it's a little slow, given it operates in $O(nk)$ time.

We optimize our solution with dynamic programming, by working backwards. We can only make 1 subsequence with the last number as the minimum and the first number as the maximum, so we start with `quantity = 1` in our code. Then for each subsequent number we double the number of subsequences we can make up until k.

Let's revisit our code now. `total_sums += quantity * (nums[i] + nums[-i - 1])` is adding the contribution made from the maximum and minimum number. Then `quantity = 2 * quantity` is doing this doubling of subsequences with our given number as the min/max but after i exceeds k we have to adjust for the fact that we can't make subsequences longer than k and sutract all subsequences longer than k from the quantity hence the `- comb(i, k - 1)`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/solutions/6300831/)_

```python
class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach1:
    def minMaxSums(self, nums: List[int], k: int) -> int:
        nums.sort()
        total_sums = 0
        quantity = 1

        for i in range(len(nums)):
            total_sums += quantity * (nums[i] + nums[-i - 1])
            quantity = 2 * quantity - comb(i, k - 1)

        return total_sums % (10 ** 9 + 7)
```

### 🐍 Python 2: Python O(nlogn), works on any large k — [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2.py`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2.py)

#### 📝 Explanation

**Intuition**

For each number, count how many times it **contributes** as a max or min number, just multiply the times by the value.

**Approach**

Intuitively, first sort it. For each number `nums[i]`, we can pick at most `k-1` numbers in `nums[:i]` to construct the sequences in which `nums[i]` is the largest one.

The count of such sequences can be calculated as follows:

$$ \sum_{t = 0}^{k-1} {i \choose t} =  {i \choose 0} + {i \choose 1} + \cdots + {i \choose k-1} $$

where ${i \choose t}$ means the number of ways to pick `t` numbers from `i` numbers, we'll use `comb(i, t)` to represent it in our code.

To calculate the maximum value `nums[i]` contributes, the only thing we need is to multiply this count $\sum_{t = 0}^{k-1} {i \choose t}$ by `nums[i]`. Therefore, the sum of maximum values in all qualified sequences can be obtained by enumerating and summing up all $\sum_{t = 0}^{k-1} {i \choose t} \times nums[i]$. For the sum of minimum values, it is similar. In the following part, we'll only show how to calculate the sum of maximum values.

The most tricky part is about how to get the sum of ${i \choose t}$ quickly. If we insist on calculating it directly, it will be very slow with the time complexity of $O(nk)$ to sum up all maximum values. However, we can find a **recursive formula** to calculate ${i \choose t}$ quickly, which is,

$$ \sum_{t = 0}^{k-1} {i+1 \choose t} = 2 \times \sum_{t = 0}^{k-1} {i \choose t} - {i \choose k-1} $$

*(To prove or reduce it as a practice, you can ask chatgpt for the details. Hint: try staggered subtraction)*

Thus, we can maintain $\sum_{t = 0}^{k-1} {i+1 \choose t}$ during the iteration, and update it by the formula above, which costs only $O(1)$ time in each loop.

If you have difficulty with handling the combination number under modulo, you can refer to [my personal blog](https://lctemplates.readthedocs.io/en/latest/tips.html#modulo-10-9-7).

**Complexity**

- Time complexity:

$$O(n \log n)$$

where `n` is the length of `nums`, bottlenecked by the sorting.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/solutions/6301536/)_

```python
from itertools import accumulate

M = 10 ** 9 + 7

frac = list(accumulate(range(1, 10**5 + 1), lambda x, y: x * y % M, initial=1))


def comb(n, k):
    if n < k:
        return 0
    return frac[n] * pow(frac[k], -1, M) * pow(frac[n - k], -1, M) % M


class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach2:
    def minMaxSums(self, nums: List[int], k: int) -> int:
        nums.sort()
        n = len(nums)
        res = 0
        s = 1  # sum_{t = 0}^{k - 1} comb(m, t) => S_m
        # S_m = 2 * S_{m - 1} - comb(m-1, k-1)
        for i in range(n):
            res += (nums[i] + nums[n - i - 1]) * s
            res %= M
            s = (2 * s - comb(i, k-1)) % M
        return res
```

### 🐍 Python 3: The math behind | Clear explanation | Two Approaches | O(N log N) | My first solution write-up ^_^ — [`Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3.py`](./Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3.py)

#### 📝 Explanation

**APPROACH-1**

**Intuition Overview**

i) **How sorting might help in**
    - choosing max (from left to right)
    - and min (from right to left)

ii) **Observe the symmetry**
and understand how many times a **particular number is being counted as max while moving left to right** and **it's counterpart is being counted as min while moving right to left**.

**More Explanation on Code Level**

i) **SORT THE ARRAY**.

In the sorted array, if we consider **SubArrays** including **num[i]** where **i** is the last index of *SubArray*, it will always be **MAXIMUM** and similarly while considering **SubArrays** in the descending order/right to left, including **num[N-1-i]** where **N-1-i** is the last index of *SubArray*, it will always be **MINIMUM**. So, from this observation, we conclude that **the number of times** where **num[i] is MAXIMUM** is **same as** where **num[N-1-i] is MINIMUM**.
So,

ii) **FOCUS ON  variable `t` FOR EACH i**.

As the **Maximum SubArray length** is k. That means we can have SubArrays of any length between 0 and k, right?

If I include **i-th** index everytime, that means I have to choose **atmost k-1** values from first **i numbers** of consideration. Which I can do in $$\sum_{j=0}^{k-1} iCj$$  ways

For **0-indexed**, **i-th index** symbolizes **i+1 numbers so far**. So, there are **i numbers at the left of i-th indexed number**.

When I am considering i-th index, that means I have already worked on i numbers.

**Complexity**

- Time complexity:
    - Sorting: $O (N \log N)$
    - Loops: $O (NK)$

- Space complexity: $O (NK)$

**APPROACH-2 - More efficient**

**Intuition**

idea is still same but we will calculate variable `t` in a different way now.

this works because of the underlying mathematical property:

$$
\sum_{t=0}^{k-1} \binom{i+1}{t} = 2 \times \sum_{t=0}^{k-1} \binom{i}{t} - \binom{i}{k-1}.
$$

**Let's prove this property**

**Recall Pascal’s identity**

$$
\binom{i+1}{t} = \binom{i}{t} + \binom{i}{t-1}
$$

**Apply sum to both sides**

$$
\sum_{t=0}^{k-1} \binom{i+1}{t} = \sum_{t=0}^{k-1} \left( \binom{i}{t} + \binom{i}{t-1} \right)
$$
$$
\sum_{t=0}^{k-1} \binom{i+1}{t} = \sum_{t=0}^{k-1} \binom{i}{t} + \sum_{t=0}^{k-1} \binom{i}{t-1}
$$

**Adjust the Index in the Second Sum**

In the second summation, let’s shift the index of summation by setting $ t' = t-1 $. When $ t = 0 $, $ t' = -1 $, and when $ t = k-1 $, $ t' = k-2 $. Thus: $
\sum_{t=0}^{k-1} \binom{i}{t-1} = \sum_{t'=-1}^{k-2} \binom{i}{t'}
$

For binomial coefficients, $\binom{i}{t'} = 0$ when $t' < 0$.
So we can safely remove the $t' = -1$ term
and rewrite the summation as: $
\sum_{t=0}^{k-1} \binom{i}{t-1} = \sum_{t=0}^{k-2} \binom{i}{t}
$

**Combining the Two Summations**

$$
\sum_{t=0}^{k-1} \binom{i+1}{t} = \sum_{t=0}^{k-1} \binom{i}{t} + \sum_{t=0}^{k-2} \binom{i}{t}.
$$

Notice that the first summation includes terms from $t=0$ to $t=k-1$, while the second summation includes terms from $t=0$ to $t=k-2$. Combine these to rewrite the result:

$$
\sum_{t=0}^{k-1} \binom{i+1}{t} = 2 \sum_{t=0}^{k-2} \binom{i}{t} + \binom{i}{k-1}.
$$

**Substituting the Complement**

$$
\sum_{t=0}^{k-1} \binom{i}{t} = \sum_{t=0}^{k-2} \binom{i}{t} + \binom{i}{k-1}.
$$

$$
\sum_{t=0}^{k-2} \binom{i}{t} = \sum_{t=0}^{k-1} \binom{i}{t} - \binom{i}{k-1}.
$$

$$
\sum_{t=0}^{k-1} \binom{i+1}{t} = 2 \left( \sum_{t=0}^{k-1} \binom{i}{t} - \binom{i}{k-1} \right) + \binom{i}{k-1}.
$$

So, $$
\sum_{t=0}^{k-1} \binom{i+1}{t} = 2 \sum_{t=0}^{k-1} \binom{i}{t} - \binom{i}{k-1}.
$$

Now to use the formula for $$ \sum_{j=0}^{k-1} \binom{i}{j} $$ recursively but with iteration, we set $ t = \binom{0}{0} = 1$ for $i = 0$, and in the next iterations where **i value increments** we have previous **t** value as $\sum_{j=0}^{k-1} \binom{i}{j}$. So, next **t value** equals to **2 * (previous t) - C[i][k-1]** thanks to the property $$
\sum_{t=0}^{k-1} \binom{i+1}{t} = 2 \times \sum_{t=0}^{k-1} \binom{i}{t} - \binom{i}{k-1}.
$$

**Complexity**

- Time complexity:
    - Sorting: $O (N \log N)$
    - Loops: $O (N)$
    - Overall: $O (N \log N)$

- Space complexity: $O (1)$

---
Hope this solution write-up helped you. Thank you for bearing with me. Suggestions for improvement are always appreciated

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subsequences/solutions/6304784/)_

```python
MOD = 1000000007

class Solution3428_MaximumAndMinimumSumsOfAtMostSizeKSubsequences_Approach3:
    def minMaxSums(self, nums: List[int], k: int) -> int:

        nums.sort() 
        N = len(nums)

        # DP with Pascal's Triangle for nCr
        C = [[0] * (k + 1) for _ in range(N + 1)]
        C[0][0] = 1

        for n in range(1, N + 1):
            C[n][0] = 1
            for r in range(1, k + 1):
                C[n][r] = (C[n - 1][r - 1] + C[n - 1][r]) % MOD

        ans = 0
        # adding the iCj sum for j from 0 upto k-1
        # as i-th indexed number is k-th number
        # of consideration all the time
        for i in range(N):
            t = 0
            for j in range(k):
                if j <= i: # if i < j the iCj = 0
                    t += C[i][j] % MOD 

            ans += (t * (nums[i] + nums[N - 1 - i])) % MOD

        return ans
```
