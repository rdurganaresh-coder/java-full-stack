[← Back to Stacks & Queues](../../README.md)

# 🧩 #2866 — Beautiful Towers II (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `maxHeights` of `n` integers.

You are tasked with building `n` towers in the coordinate line. The `i^th` tower is built at coordinate `i` and has a height of `heights[i]`.

A configuration of towers is **beautiful** if the following conditions hold:

  1. `1 <= heights[i] <= maxHeights[i]`
  2. `heights` is a **mountain** array.



Array `heights` is a **mountain** if there exists an index `i` such that:

  * For all `0 < j <= i`, `heights[j - 1] <= heights[j]`
  * For all `i <= k < n - 1`, `heights[k + 1] <= heights[k]`



Return _the**maximum possible sum of heights** of a beautiful configuration of towers_.

**Example 1:**
    
    
    **Input:** maxHeights = [5,3,4,1,1]
    **Output:** 13
    **Explanation:** One beautiful configuration with a maximum sum is heights = [5,3,3,1,1]. This configuration is beautiful since:
    - 1 <= heights[i] <= maxHeights[i]  
    - heights is a mountain of peak i = 0.
    It can be shown that there exists no other beautiful configuration with a sum of heights greater than 13.

**Example 2:**
    
    
    **Input:** maxHeights = [6,5,3,9,2,7]
    **Output:** 22
    **Explanation:** One beautiful configuration with a maximum sum is heights = [3,3,3,9,2,2]. This configuration is beautiful since:
    - 1 <= heights[i] <= maxHeights[i]
    - heights is a mountain of peak i = 3.
    It can be shown that there exists no other beautiful configuration with a sum of heights greater than 22.

**Example 3:**
    
    
    **Input:** maxHeights = [3,2,5,5,2,3]
    **Output:** 18
    **Explanation:** One beautiful configuration with a maximum sum is heights = [2,2,5,5,2,2]. This configuration is beautiful since:
    - 1 <= heights[i] <= maxHeights[i]
    - heights is a mountain of peak i = 2. 
    Note that, for this configuration, i = 3 can also be considered a peak.
    It can be shown that there exists no other beautiful configuration with a sum of heights greater than 18.
    

**Constraints:**

  * `1 <= n == maxHeights.length <= 10^5`
  * `1 <= maxHeights[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2866_BeautifulTowersIi_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2866_beautiful_towers_ii/Solution2866_BeautifulTowersIi_Approach1_test.py) · [`Solution2866_BeautifulTowersIi_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2866_beautiful_towers_ii/Solution2866_BeautifulTowersIi_Approach2_test.py)

### 🐍 Python 1: 🏗️ Beautiful Towers II | How to form Mountains/Towers Efficiently | Monotonic Stack |  — [`Solution2866_BeautifulTowersIi_Approach1.py`](./Solution2866_BeautifulTowersIi_Approach1.py)

#### 📝 Explanation

**🤔 Intuition**

Every tower's final height must belong to a **mountain shape**: non-decreasing up to a peak `i`, then non-increasing. So for **every possible peak index `i`**:
- Max sum of a non-decreasing sequence ending at `i` (left side, bounded by `maxHeights`)
- Max sum of a non-increasing sequence starting at `i` (right side, bounded by `maxHeights`)

Combine both, subtract `maxHeights[i]` once (double-counted), and take the best over all `i`.

**🛠️ Approach**

1. **Left pass (monotonic increasing stack):** pop indices with `maxHeights[stack.top] > maxHeights[i]`.
   - Empty stack → `left[i] = (i+1) * maxHeights[i]`
   - Else `j = stack.top()` → `left[i] = left[j] + (i-j) * maxHeights[i]`
2. **Right pass:** mirror logic for `right[i]`.
3. **Answer:** `max(left[i] + right[i] - maxHeights[i])`.

**🧮 Dry Run**

`maxHeights = [6,5,3,9,2,7]` → peak at `i=3` gives `[3,3,3,9,2,2]`, sum = **22** ✅

**⏱️ Complexity**

- Time: `O(n)`, Space: `O(n)`

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/beautiful-towers-ii/solutions/8503250/)_

```python
class Solution2866_BeautifulTowersIi_Approach1:
    def maximumSumOfHeights(self, maxHeights: List[int]) -> int:
        n = len(maxHeights)
        left, right = [0]*n, [0]*n
        stk = []
        for i in range(n):
            while stk and maxHeights[stk[-1]] > maxHeights[i]:
                stk.pop()
            left[i] = (i+1)*maxHeights[i] if not stk else left[stk[-1]] + (i-stk[-1])*maxHeights[i]
            stk.append(i)
        stk = []
        for i in range(n-1, -1, -1):
            while stk and maxHeights[stk[-1]] > maxHeights[i]:
                stk.pop()
            right[i] = (n-i)*maxHeights[i] if not stk else right[stk[-1]] + (stk[-1]-i)*maxHeights[i]
            stk.append(i)
        return max(left[i]+right[i]-maxHeights[i] for i in range(n))
```

### 🐍 Python 2: monotonic stack — [`Solution2866_BeautifulTowersIi_Approach2.py`](./Solution2866_BeautifulTowersIi_Approach2.py)

#### 📝 Explanation

**Intuition**

We are given a list of building heights and asked to find the maximum possible sum of heights when choosing a building as the peak of a "mountain". The rule is: as we move away from the peak (both left and right), the heights must **not increase**.
To solve this, we simulate the shape of the mountain for every possible peak. For each index `i`:
- We compute the sum of heights to the left of `i`, ensuring they do not increase.
- We compute the sum of heights to the right of `i`, again ensuring they do not increase.
- Since the peak at `i` is counted twice (once in each direction), we subtract it once to get the correct total.

We repeat this for every index and return the maximum total found.

---

**Approach**

We use a **monotonic stack** to efficiently compute the constrained sum of heights from both directions. The stack helps us merge segments of buildings that violate the decreasing condition.

**Left Pass**

- Traverse from left to right.
- Maintain a stack of pairs `(height, count)` where `count` is how many positions this height spans.
- If the current height is smaller than the top of the stack, pop taller elements and merge their contribution.
- Add the current height multiplied by its span to the total.
- Store the cumulative total in `left[i]`.

**Right Pass + Combine**

- Traverse from right to left.
- Use the same stack logic to compute the constrained sum from the right.
- At each index `i`, combine `left[i]` and the current right sum, subtracting `heights[i]` once to avoid double-counting.
- Track the maximum result across all indices.

This approach avoids recomputation and leverages the stack to maintain valid segments efficiently.

---

**Complexity**

- **Time complexity:**
  $$O(n)$$
  Each element is pushed and popped at most once in each pass.

- **Space complexity:**
  $$O(n)$$
  We use the `left` array and a stack to store intermediate values.

---

_Explanation source: [original post](https://leetcode.com/problems/beautiful-towers-ii/solutions/7257179/)_

```python
class Solution2866_BeautifulTowersIi_Approach2:
    def maximumSumOfHeights(self, heights: List[int]) -> int:
        stack = []
        n = len(heights)
        left = [0] * n
        total = 0

        # Left pass
        for i in range(n):
            count = 1
            while stack and stack[-1][0] > heights[i]:
                h, c = stack.pop()
                total -= h * c
                count += c
            stack.append([heights[i], count])
            total += heights[i] * count
            left[i] = total

        # Right pass + combine
        stack.clear()
        total = 0
        result = 0
        for i in reversed(range(n)):
            count = 1
            while stack and stack[-1][0] > heights[i]:
                h, c = stack.pop()
                total -= h * c
                count += c
            stack.append([heights[i], count])
            total += heights[i] * count
            result = max(result, total + left[i] - heights[i])

        return result
```
