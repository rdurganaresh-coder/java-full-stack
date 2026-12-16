[← Back to Dynamic Programming](../../README.md)

# 🧩 #2086 — Minimum Number of Food Buckets to Feed the Hamsters (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `hamsters` where `hamsters[i]` is either:

  * `'H'` indicating that there is a hamster at index `i`, or
  * `'.'` indicating that index `i` is empty.



You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if there is at least one food bucket to its left or to its right. More formally, a hamster at index `i` can be fed if you place a food bucket at index `i - 1` **and/or** at index `i + 1`.

Return _the minimum number of food buckets you should**place at empty indices** to feed all the hamsters or _`-1` _if it is impossible to feed all of them_.

**Example 1:**

![](../java/images/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters_img1.png)
    
    
    **Input:** hamsters = "H..H"
    **Output:** 2
    **Explanation:** We place two food buckets at indices 1 and 2.
    It can be shown that if we place only one food bucket, one of the hamsters will not be fed.
    

**Example 2:**

![](../java/images/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters_img2.png)
    
    
    **Input:** hamsters = ".H.H."
    **Output:** 1
    **Explanation:** We place one food bucket at index 2.
    

**Example 3:**

![](../java/images/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters_img3.png)
    
    
    **Input:** hamsters = ".HHH."
    **Output:** -1
    **Explanation:** If we place a food bucket at every empty index as shown, the hamster at index 2 will not be able to eat.
    

**Constraints:**

  * `1 <= hamsters.length <= 10^5`
  * `hamsters[i]` is either`'H'` or `'.'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1_test.py`](../../../../../../test/python/dp/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters/Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1_test.py) · [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2_test.py`](../../../../../../test/python/dp/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters/Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2_test.py) · [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3_test.py`](../../../../../../test/python/dp/lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters/Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1.py`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1.py)

```python
class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach1:
    def minimumBuckets(self, hamsters: str) -> int:
        n = len(hamsters)
        i = ans = 0
        while i < n:
            if hamsters[i] == "H":
                if i + 1 < n and hamsters[i + 1] == ".":
                    ans += 1
                    # Skip the next two positions.
                    i += 2
                elif i - 1 >= 0 and hamsters[i - 1] == ".":
                    ans += 1
                else:
                    return -1
            i += 1
        return ans
```

### 🐍 Python 2: ✅ Sharing Is Caring | 1 Line | Beats 100% — [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2.py`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2.py)

#### 📝 Explanation

**When It Is Impossible**

A hamster stays hungry when a bucket fits on neither side of it: each side is another hamster or the edge of the string.

**A hamster wall.**
An edge is as useless as a hamster, so put an  on both sides. Now every hungry case is the same picture, three hamsters in a row.

**How Many Buckets**

**One bucket per hamster, minus the shared ones.**
Every hamster now has an empty cell next to it, so one bucket each is always enough. A bucket feeds two hamsters only when it stands between them: each  saves one bucket.

**Which pairs share?**
In a chain like  the middle hamster can't save a bucket twice. Pair them from the left: the first with the second, and the third gets its own. That is what  does: it takes matches from the left without overlaps.

**Complexity**

**Time** $$O(n)$$ and **Space** $$O(n)$$ for the padded copy.

**O(1) Memory**

**Bonus: One-Liners**

**Counting by replacing.**
Only Python has a substring count, so the other languages measure lengths. Replacing every  with two spaces makes the string one shorter per shared bucket, and removing every  makes it one shorter per hamster. The difference of the two lengths is hamsters minus shared buckets.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/solutions/8636910/)_

```python
class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2:
    def minimumBuckets(self, hamsters: str) -> int:
        if 'HHH' in f'H{hamsters}H':
            return -1
        return hamsters.count('H') - hamsters.count('H.H')
```

### 🐍 Python 3: 🎯 Lookahead Greedy: Easy Method ✅ — [`Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3.py`](./Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3.py)

#### 📝 Explanation

**Prioritizing Forward Sharing**

To minimize buckets, share each bucket between two hamsters whenever possible. When scanning left to right, placing a bucket at index $i + 1$ satisfies hamster $i$ and can also cover index $i + 2$, whereas placing at $i - 1$ helps no future positions.

**Dual Coverage Mechanism**

Placing at index 1 feeds both hamsters at indices 0 and 2 at once.

**Right-First Greedy Selection**

Maintain pointer $i$ across string length $n$. When `hamsters[i] == 'H'`:
- Try right: if $i + 1 < n$ and `hamsters[i + 1] == '.'`, place a bucket and skip ahead:
$$i \leftarrow i + 2$$
- Otherwise try left: if $i > 0$ and `hamsters[i - 1] == '.'`, place a bucket.
- If neither neighbor is empty, return `-1`.

> **Invariant and Optimality**
>
> Because all hamsters before index $i$ are already fed, choosing the right cell is never worse than the left cell and safely covers any hamster at index $i + 2$ skipped by the jump.

**Tracing .H.H.**

**Input:** `hamsters = ".H.H."`

- Index $i = 0$: empty cell `.`, advance to $1$.
- Index $i = 1$: hamster `H` sees empty right cell at index $2$; place bucket, increment count to $1$, and advance $i$ by $2$ to $3$.
- Loop increments to $i = 4$: empty cell `.`, scan finishes.

**Output:** `1`

*A single bucket at index 2 feeds both hamsters, allowing index 3 to be bypassed.*

**⏱️ Complexity**

| | Cost | Why |
|---|---|---|
| Time | $O(n)$ | Each index of the string of length n is visited at most once. |
| Space | $O(1)$ | Only constant scalar variables are allocated. |

**Reference implementation**

**Key Insight** — Biasing greedy decisions toward unprocessed elements maximizes potential resource reuse without sacrificing previously satisfied constraints.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/solutions/8636893/)_

```python
class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach3:
    def minimumBuckets(self, hamsters: str) -> int:
        n = len(hamsters)
        buckets = 0
        i = 0
        while i < n:
            if hamsters[i] != 'H':
                i += 1
                continue
            if i + 1 < n and hamsters[i + 1] == '.':
                buckets += 1
                i += 2
            elif i > 0 and hamsters[i - 1] == '.':
                buckets += 1
            else:
                return -1
            i += 1
        return buckets
```
