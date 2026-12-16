[← Back to Dynamic Programming](../../README.md)

# 🧩 #1458 — Max Dot Product of Two Subsequences (Python)

## 📖 Problem Statement

Given two arrays `nums1` and `nums2`.

Return the maximum dot product between **non-empty** subsequences of nums1 and nums2 with the same length.

A subsequence of an array is a new array which is formed from the original array by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (ie, `[2,3,5]` is a subsequence of `[1,2,3,4,5]` while `[1,5,3]` is not).

**Example 1:**
    
    
    **Input:** nums1 = [2,1,-2,5], nums2 = [3,0,-6]
    **Output:** 18
    **Explanation:** Take subsequence [2,-2] from nums1 and subsequence [3,-6] from nums2.
    Their dot product is (2*3 + (-2)*(-6)) = 18.

**Example 2:**
    
    
    **Input:** nums1 = [3,-2], nums2 = [2,-6,7]
    **Output:** 21
    **Explanation:** Take subsequence [3] from nums1 and subsequence [7] from nums2.
    Their dot product is (3*7) = 21.

**Example 3:**
    
    
    **Input:** nums1 = [-1,-1], nums2 = [1,1]
    **Output:** -1
    **Explanation:** Take subsequence [-1] from nums1 and subsequence [1] from nums2.
    Their dot product is -1.

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 500`
  * `-1000 <= nums1[i], nums2[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1458_MaxDotProductOfTwoSubsequences_Approach1_test.py`](../../../../../../test/python/dp/lc_1458_max_dot_product_of_two_subsequences/Solution1458_MaxDotProductOfTwoSubsequences_Approach1_test.py) · [`Solution1458_MaxDotProductOfTwoSubsequences_Approach2_test.py`](../../../../../../test/python/dp/lc_1458_max_dot_product_of_two_subsequences/Solution1458_MaxDotProductOfTwoSubsequences_Approach2_test.py)

### 🐍 Python 1: Simple Choice Taking — [`Solution1458_MaxDotProductOfTwoSubsequences_Approach1.py`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach1.py)

#### 📝 Explanation

**LeetCode 1458 — Max Dot Product of Two Subsequences**

**🧠 Intuition**

Imagine you have **two rows of partners**, each standing in a fixed order:

- `nums1` on the left
- `nums2` on the right

Each person has a value. When you pair one person from `nums1` with one from `nums2`, you earn a ** score** equal to: `nums1[i] × nums2[j]`

Your goal is to form **two non-empty subsequences** (one from each list) such that the **sum of products of paired elements is maximized**.

---

**🔒 Rules / Constraints**

1. **Order Must Be Preserved (Subsequence Rule)**
   - If you pair `nums1[i]` with `nums2[j]`, the next pair must use indices strictly greater than `i` and `j`.
   - You cannot go backward in either list.

2. **At Least One Pair Is Mandatory**
   - You cannot choose an empty subsequence.
   - This is crucial when all numbers are negative — the answer may be a single pair.

3. **Skipping Is Allowed**
   - You may skip elements from either array if pairing them is not beneficial.

---

**🤔 Core Challenge**

The main difficulty is that:
- Adding more pairs does **not always** increase the score.
- Negative values can reduce the total sum.
- Sometimes the optimal answer is to **start and end** with a single pair.

So at every step, we must carefully choose between:
- pairing,
- skipping,
- or stopping.

---

**💡 Approach — Dynamic Programming (Memoization)**

We solve this using **Dynamic Programming with Memoization** to avoid recomputing overlapping subproblems.

---

**🔑 DP Definition**

Let: `dp(i, j)`

be the **maximum dot product** obtainable using subsequences from:
- `nums1[i:]`
- `nums2[j:]`

---

**🔄 Choices at State (i, j)**

At each position `(i, j)`, we have **four possible actions**:

**1️⃣ Pair and Continue**

Pair the current elements and continue with the remaining arrays:

`nums1[i] × nums2[j] + dp(i+1, j+1)`

This ensures we always select **at least one pair**, even when continuing would reduce the score.

---

**3️⃣ Skip Element from `nums1`**

Ignore `nums1[i]` and move forward:

`dp(i+1, j)`
---

**4️⃣ Skip Element from `nums2`**

Ignore `nums2[j]` and move forward:
`dp(i, j+1)`

---

**✅ State Transition**

We take the **maximum** of all four options:

`dp(i, j) = max(
nums1[i] × nums2[j] + dp(i+1, j+1),
nums1[i] × nums2[j],
dp(i+1, j),
dp(i, j+1)
)`

Each `(i, j)` result is stored in a memo table so it is computed **only once**.

---

**🧮 Complexity Analysis**

**⏱ Time Complexity**

- There are `N × M` unique `(i, j)` states.
- Each state is computed exactly once. `(OxN)`

---

**💾 Space Complexity**

- Memoization table stores results for each `(i, j)`.

---

**🎯 Key Takeaways**

- Handles **negative values** correctly
- Guarantees **non-empty subsequences**
- Efficient due to memoization
- Classic example of **DP on two sequences**
- Common pattern in medium–hard interview problems

---

**🚀 Final Thought**

If you understand this problem, you’ve learned a powerful DP technique:
**choosing between extending, restarting, or skipping while preserving order**.

This pattern appears frequently in advanced dynamic programming problems.

_Explanation source: [original post](https://leetcode.com/problems/max-dot-product-of-two-subsequences/solutions/7476666/)_

```python
class Solution1458_MaxDotProductOfTwoSubsequences_Approach1:
    def maxDotProduct(self, nums1: List[int], nums2: List[int]) -> int:

        memo = {}

        # max dot product of two subsequences starting at i,j
        def dp(i,j):

            if i == len(nums1) or j == len(nums2):
                return float("-inf") # if we are passed the boundary, dont pick anything from there.

            if (i,j) in memo:
                return memo[(i,j)]

            take = nums1[i] * nums2[j]
            res = max(
            # take i,j. move forward
                take + dp(i+1, j+1),

            # take this subsequence and just end.
                take,

            # skip i: i+1,j
                dp(i+1,j),

            # skip j: i,j+1
                dp(i,j+1),
            )

            memo[(i,j)] = res

            return memo[(i,j)]

        return dp(0,0)
```

### 🐍 Python 2: ✅ Four Simple Lines of Code — [`Solution1458_MaxDotProductOfTwoSubsequences_Approach2.py`](./Solution1458_MaxDotProductOfTwoSubsequences_Approach2.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

_Explanation source: [original post](https://leetcode.com/problems/max-dot-product-of-two-subsequences/solutions/7477740/)_

```python
class Solution1458_MaxDotProductOfTwoSubsequences_Approach2:
    def maxDotProduct(self, a: List[int], b: List[int]) -> int:
        for a,b in (a,b),(b,a):
            if all(v<0 for v in a) and all(v>0 for v in b): return max(a)*min(b)

        return (f:=cache(lambda i,j:i<len(a) and j<len(b) 
            and max(a[i]*b[j]+f(i+1,j+1),f(i+1,j),f(i,j+1))))(0,0)
```
