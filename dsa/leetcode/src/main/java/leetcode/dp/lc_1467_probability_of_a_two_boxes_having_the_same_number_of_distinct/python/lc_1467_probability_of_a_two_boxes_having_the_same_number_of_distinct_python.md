[← Back to Dynamic Programming](../../README.md)

# 🧩 #1467 — Probability of a Two Boxes Having The Same Number of Distinct Balls (Python)

## 📖 Problem Statement

Given `2n` balls of `k` distinct colors. You will be given an integer array `balls` of size `k` where `balls[i]` is the number of balls of color `i`.

All the balls will be **shuffled uniformly at random** , then we will distribute the first `n` balls to the first box and the remaining `n` balls to the other box (Please read the explanation of the second example carefully).

Please note that the two boxes are considered different. For example, if we have two balls of colors `a` and `b`, and two boxes `[]` and `()`, then the distribution `[a] (b)` is considered different than the distribution `[b] (a) `(Please read the explanation of the first example carefully).

Return _the probability_ that the two boxes have the same number of distinct balls. Answers within `10^-5` of the actual value will be accepted as correct.

**Example 1:**
    
    
    **Input:** balls = [1,1]
    **Output:** 1.00000
    **Explanation:** Only 2 ways to divide the balls equally:
    - A ball of color 1 to box 1 and a ball of color 2 to box 2
    - A ball of color 2 to box 1 and a ball of color 1 to box 2
    In both ways, the number of distinct colors in each box is equal. The probability is 2/2 = 1
    

**Example 2:**
    
    
    **Input:** balls = [2,1,1]
    **Output:** 0.66667
    **Explanation:** We have the set of balls [1, 1, 2, 3]
    This set of balls will be shuffled randomly and we may have one of the 12 distinct shuffles with equal probability (i.e. 1/12):
    [1,1 / 2,3], [1,1 / 3,2], [1,2 / 1,3], [1,2 / 3,1], [1,3 / 1,2], [1,3 / 2,1], [2,1 / 1,3], [2,1 / 3,1], [2,3 / 1,1], [3,1 / 1,2], [3,1 / 2,1], [3,2 / 1,1]
    After that, we add the first two balls to the first box and the second two balls to the second box.
    We can see that 8 of these 12 possible random distributions have the same number of distinct colors of balls in each box.
    Probability is 8/12 = 0.66667
    

**Example 3:**
    
    
    **Input:** balls = [1,2,1,2]
    **Output:** 0.60000
    **Explanation:** The set of balls is [1, 2, 2, 3, 4, 4]. It is hard to display all the 180 possible random shuffles of this set but it is easy to check that 108 of them will have the same number of distinct colors in each box.
    Probability = 108 / 180 = 0.6
    

**Constraints:**

  * `1 <= balls.length <= 8`
  * `1 <= balls[i] <= 6`
  * `sum(balls)` is even.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1_test.py`](../../../../../../test/python/dp/lc_1467_probability_of_a_two_boxes_having_the_same_number_of_distinct/Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1_test.py) · [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2_test.py`](../../../../../../test/python/dp/lc_1467_probability_of_a_two_boxes_having_the_same_number_of_distinct/Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2_test.py) · [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3_test.py`](../../../../../../test/python/dp/lc_1467_probability_of_a_two_boxes_having_the_same_number_of_distinct/Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1.py`](./Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1.py)

```python
class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1:
    def getProbability(self, balls: list[int]) -> float:
        n = len(balls)
        total = sum(balls)
        half = total // 2
        ways = comb(total, half)
        good = 0
        def dfs(i, taken, d1, d2, ways):
            nonlocal good
            if i == n:
                if taken == half and d1 == d2:
                    good += ways
                return
            for ball in range(balls[i] + 1):
                nt = taken + ball
                if nt > half:
                    break
                w = ways * comb(balls[i], ball)
                dfs(i+1, nt, d1 + (ball > 0), d2 + (balls[i]-ball > 0), w)
        dfs(0, 0, 0, 0, 1)
        return good/ways
```

### 🐍 Python 2: Pure Combinatorics + Cartesian Product | No Recursion, No DP — [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2.py`](./Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2.py)

#### 📝 Explanation

**Intuition**

We have `2n` balls that must be divided equally between two boxes. We need to calculate the probability that both boxes contain the same number of **distinct colors**.

Instead of using recursion, DFS, or dynamic programming, we can solve this problem directly using **combinatorics and a manually generated Cartesian product**.

The main idea is to generate possible allocations of balls, count how many of them satisfy our condition, and use combinations to calculate their probabilities.

**Approach**

**1. Mathematical formula**

Let:

- $b_i$ = total number of balls of color $i$.
- $x_i$ = number of balls of color $i$ placed in the first box.
- $k$ = number of distinct colors.
- $n$ = number of balls in each box.

For a particular color, choosing $x_i$ balls from $b_i$ balls can be done in:

$$
\binom{b_i}{x_i}
$$

ways.

For a complete allocation, we multiply the combinations for every color:

$$
\text{ways} = \prod_{i=1}^{k}\binom{b_i}{x_i}
$$

The total number of ways to select `n` balls for the first box from `2n` balls is:

$$
\text{total} = \binom{2n}{n}
$$

Therefore, the required probability is:

$$
\boxed{
P = \frac{\displaystyle\sum_{\text{valid allocations}}\prod_{i=1}^{k}\binom{b_i}{x_i}}{\binom{2n}{n}}
}
$$

An allocation is valid when:

1. The first box contains exactly `n` balls.
2. The second box also contains exactly `n` balls.
3. Both boxes contain the same number of distinct colors.

The second condition follows automatically from the first because there are `2n` balls in total.

**2. Generate the Cartesian product**

We start with:

This represents one empty allocation before processing any colors.

For each color, we generate all possible numbers of balls that can be placed in the first box.

For example, suppose:

We generate allocations for the first two colors:

Each list represents the number of balls of each processed color placed in the first box.

We exclude the last color because its allocation can be calculated directly.

**3. Calculate the last color**

The first box must contain exactly `n` balls.

Therefore:

$$
x_{\text{last}} = n - \sum_{i=1}^{k-1}x_i
$$

In code:

We check whether the required number of balls of the last color is available:

For example:

We need:

$$
\text{last} = 2 - (1+0) = 1
$$

So the complete allocation becomes `[1, 0, 1]`.

This avoids generating unnecessary possibilities for the last color.

**4. Count distinct colors in both boxes**

For every valid allocation, we count the number of distinct colors in each box.

Here:

- `f` counts colors present in the first box.
- `s` counts colors present in the second box.

A color appears in the first box when `lst[i] > 0`.

A color appears in the second box when `lst[i] < balls[i]`, since some balls of that color remain.

For example:

The first box contains colors 1 and 2, while the second contains colors 1 and 3.

Both boxes have two distinct colors, so this allocation satisfies our condition.

**5. Count the number of ways**

For each allocation, we calculate the product of combinations:

Mathematically:

$$
\text{ways} = \binom{b_1}{x_1}\times\binom{b_2}{x_2}\times\cdots\times\binom{b_k}{x_k}
$$

For example, if:

Then:

$$
\text{ways} = \binom21\times\binom11\times\binom10 = 2
$$

We only add these ways when the two boxes have the same number of distinct colors:

We count combinations rather than simply counting allocation lists because different allocations can occur in different numbers of equally likely selections.

**6. Calculate the probability**

Finally:

Using:

$$
\boxed{P = \frac{\text{favorable selections}}{\text{total selections}}}
$$

This gives the required probability.

**Complexity**

Let:

- $k$ = number of colors.
- $B$ = maximum number of balls of any color.

**Time complexity:**

$$
O(k(B+1)^{k-1})
$$

Each of the first `k-1` colors has at most `B+1` possible allocations, giving at most $(B+1)^{k-1}$ allocation lists.

For every complete allocation, we perform up to `k` operations to count distinct colors and calculate combinations.

**Space complexity:**

$$
O(k(B+1)^{k-1})
$$

We explicitly store the Cartesian product, which can contain up to $(B+1)^{k-1}$ lists, each of length `k-1`.

The constraints are small enough for this approach.

_Explanation source: [original post](https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/solutions/8579250/)_

```python
from math import comb

class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2:
    def getProbability(self, balls: list[int]) -> float:
        n = sum(balls) // 2
        ans = 0
        cart = [[]]

        for i in balls[:-1]:
            l = []
            for lst in cart:
                for j in range(i + 1):
                    l.append(lst + [j])
            cart = l

        for lst in cart:
            last = n - sum(lst)

            if 0 <= last <= balls[-1]:
                lst = lst + [last]
                f = 0
                s = 0
                ways = 1

                for i in range(len(balls)):
                    if lst[i] > 0:
                        f += 1
                    if lst[i] < balls[i]:
                        s += 1

                    ways *= comb(balls[i], lst[i])

                if f == s:
                    ans += ways

        return ans / comb(2 * n, n)
```

### 🐍 Python 3: Probability of a Two Boxes Having The Same Number of Distinct Balls. — [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3.py`](./Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/solutions/8044217/)_

```python
class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach3:
    def getProbability(self, balls: List[int]) -> float:

        nxt = lambda x, y: x | 1 << balls[y]    # function to update masks

        @lru_cache(None)
        def dp(i, cnt0, box0, box1):            #      i: current ball
                                                #   cnt0: count of balls in first box
                                                #   box0: mask of colors in first box
                                                #   box1: mask of colors in second box
            cnt1 = i - cnt0
            if cnt0 > sm//2 or cnt1 > sm//2: return 0       # a box has too many balls

            if i == len(balls):
                return box0.bit_count() == box1.bit_count() # each bit is a color

            return (dp(i+1, cnt0+1, nxt(box0, i), box1) +   # ball added to first box
                    dp(i+1, cnt0, box0, nxt(box1, i)))      # ball added to second box


        sm = sum(balls)
        balls = list(chain(*([i] * ball for i, ball in enumerate(balls))))

        return dp(0, 0, 0, 0) / comb(sm, sm//2)
```
