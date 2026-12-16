[← Back to Dynamic Programming](../../README.md)

# 🧩 #1014 — Best Sightseeing Pair (Python)

## 📖 Problem Statement

You are given an integer array `values` where values[i] represents the value of the `i^th` sightseeing spot. Two sightseeing spots `i` and `j` have a **distance** `j - i` between them.

The score of a pair (`i < j`) of sightseeing spots is `values[i] + values[j] + i - j`: the sum of the values of the sightseeing spots, minus the distance between them.

Return _the maximum score of a pair of sightseeing spots_.

**Example 1:**
    
    
    **Input:** values = [8,1,5,2,6]
    **Output:** 11
    **Explanation:** i = 0, j = 2, values[i] + values[j] + i - j = 8 + 5 + 0 - 2 = 11
    

**Example 2:**
    
    
    **Input:** values = [1,2]
    **Output:** 2
    

**Constraints:**

  * `2 <= values.length <= 5 * 10^4`
  * `1 <= values[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1014_BestSightseeingPair_Approach1_test.py`](../../../../../../test/python/dp/lc_1014_best_sightseeing_pair/Solution1014_BestSightseeingPair_Approach1_test.py) · [`Solution1014_BestSightseeingPair_Approach2_test.py`](../../../../../../test/python/dp/lc_1014_best_sightseeing_pair/Solution1014_BestSightseeingPair_Approach2_test.py) · [`Solution1014_BestSightseeingPair_Approach3_test.py`](../../../../../../test/python/dp/lc_1014_best_sightseeing_pair/Solution1014_BestSightseeingPair_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1014_BestSightseeingPair_Approach1.py`](./Solution1014_BestSightseeingPair_Approach1.py)

```python
class Solution1014_BestSightseeingPair_Approach1:
    def maxScoreSightseeingPair(self, values):
        n = len(values)
        # Initialize a list to store the maximum left scores up to each index.
        max_left_score = [0] * n
        # The left score at the first index is just the value of the first element.
        max_left_score[0] = values[0]

        max_score = 0

        for i in range(1, n):
            current_right_score = values[i] - i
            # Update the maximum score by combining the best left score so far with the current right score.
            max_score = max(
                max_score, max_left_score[i - 1] + current_right_score
            )

            current_left_score = values[i] + i
            # Update the maximum left score up to the current index.
            max_left_score[i] = max(max_left_score[i - 1], current_left_score)

        return max_score
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1014_BestSightseeingPair_Approach2.py`](./Solution1014_BestSightseeingPair_Approach2.py)

```python
class Solution1014_BestSightseeingPair_Approach2:
    def maxScoreSightseeingPair(self, values):
        n = len(values)

        # The left score is initially just the value of the first element.
        max_left_score = values[0]

        max_score = 0

        for i in range(1, n):
            current_right_score = values[i] - i
            # Update the maximum score by combining the best left score so far with the current right score.
            max_score = max(max_score, max_left_score + current_right_score)

            current_left_score = values[i] + i
            # Update the maximum left score up to the current index.
            max_left_score = max(max_left_score, current_left_score)

        return max_score
```

### 🐍 Python 3: Only Suffix Array  O(n) 100% Beats — [`Solution1014_BestSightseeingPair_Approach3.py`](./Solution1014_BestSightseeingPair_Approach3.py)

#### 📝 Explanation

**🌟 Intuition**

To maximize the sightseeing pair score, we need to recognize the key components in the formula:

score = values[i] + values[j] + i - j

We can rearrange this to:

score = (values[i] + i) + (values[j] - j)

This shows that:
- The first part, `values[i] + i`, is the **left part** of the score.
- The second part, `values[j] - j`, is the **right part** of the score.

**🧠 Key Insight**

We can **precompute** the **right part** (`values[j] - j`) for all `j` and use this precomputed information when calculating the score for any `i`. This allows us to maximize the score efficiently without checking every pair.

---

**🚀 Approach**

**1. **Suffix Array** 📊**

To efficiently track the maximum of `values[j] - j` for all possible `j > i`, we use a **suffix array**:
- This array holds the maximum value of `values[j] - j` for each index `j` starting from the end of the array.

**2. **Iterate and Calculate** 🔄**

For each index `i`, calculate the score using the precomputed values from the suffix array:
- For each `i`, the score is the sum of `values[i] + i` (the left part) and `suffixMax[i + 1]` (the right part).

By combining these two parts, we can find the maximum score for the sightseeing pair.

**3. **Edge Cases** ⚠️**

Handle cases with fewer than 2 elements by returning the score directly for the pair `(values[0], values[1])`.

---

**🧠 Complexity**

**Time Complexity ⏱️**

- **O(n)**: We make two passes through the array:
  1. One pass to compute the `suffixMax` array.
  2. Another pass to calculate the maximum score.

**Space Complexity 💾**

- **O(n)**: We store the `suffixMax` array to keep track of the maximum values of `values[j] - j`.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/best-sightseeing-pair/solutions/6191106/)_

```python
class Solution1014_BestSightseeingPair_Approach3:
    def maxScoreSightseeingPair(self, values: List[int]) -> int:
        n = len(values)
        suffixMax = [0] * n
        suffixMax[n - 1] = values[n - 1] - (n - 1)

        for i in range(n - 2, -1, -1):
            suffixMax[i] = max(suffixMax[i + 1], values[i] - i)

        maxScore = float('-inf')

        for i in range(n - 1):
            maxScore = max(maxScore, values[i] + i + suffixMax[i + 1])

        return maxScore
```
