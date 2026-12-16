[← Back to Dynamic Programming](../../README.md)

# 🧩 #646 — Maximum Length of Pair Chain (Python)

## 📖 Problem Statement

You are given an array of `n` pairs `pairs` where `pairs[i] = [left_i, right_i]` and `left_i < right_i`.

A pair `p2 = [c, d]` **follows** a pair `p1 = [a, b]` if `b < c`. A **chain** of pairs can be formed in this fashion.

Return _the length longest chain which can be formed_.

You do not need to use up all the given intervals. You can select pairs in any order.

**Example 1:**
    
    
    **Input:** pairs = [[1,2],[2,3],[3,4]]
    **Output:** 2
    **Explanation:** The longest chain is [1,2] -> [3,4].
    

**Example 2:**
    
    
    **Input:** pairs = [[1,2],[7,8],[4,5]]
    **Output:** 3
    **Explanation:** The longest chain is [1,2] -> [4,5] -> [7,8].
    

**Constraints:**

  * `n == pairs.length`
  * `1 <= n <= 1000`
  * `-1000 <= left_i < right_i <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0646_MaximumLengthOfPairChain_test.py`](../../../../../../test/python/dp/lc_0646_maximum_length_of_pair_chain/Solution0646_MaximumLengthOfPairChain_test.py)

### 🐍 Python 1: Video Solution — [`Solution0646_MaximumLengthOfPairChain.py`](./Solution0646_MaximumLengthOfPairChain.py)

#### 📝 Explanation

**Intuition**

Sorting pairs with the seocond element.

**Solution Video**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

---

**Approach**

This is based on Python. Other might be different a bit.

1. **Sort the Pairs List Based on the Second Element:**
   - Main Point: The pairs list is sorted in ascending order based on the second element of each sub-list.
   - Explanation: Sorting the pairs based on the second element ensures that we process pairs in ascending order of their ending values, which is essential for finding the longest chain.

2. **Initialize Variables:**
   - Main Point: Initialize the variables `prev` and `res`.
   - Explanation: `prev` stores the current pair under consideration, and `res` counts the length of the longest chain.

3. **Iterate Through Sorted Pairs:**
   - Main Point: Iterate through the sorted pairs starting from the second pair.
   - Explanation: Starting from the second pair (index 1), compare each current pair (`cur`) with the previous pair (`prev`) to check if the current pair's starting value is greater than the previous pair's ending value.

4. **Check if Current Pair Extends the Chain:**
   - Main Point: Check if the starting value of the current pair is greater than the ending value of the previous pair.
   - Explanation: If the current pair's starting value is greater than the previous pair's ending value, it indicates that the current pair can be added to the chain without overlap. Therefore, increment the `res` counter and update `prev` to the current pair.

5. **Return the Result:**
   - Main Point: Return the value of the `res` variable.
   - Explanation: After iterating through all the pairs, the value of `res` will represent the length of the longest chain of non-overlapping pairs.

In summary, this algorithm sorts the pairs based on their second element, then iterates through the sorted pairs, adding each eligible pair to the chain, and finally returns the length of the longest chain. This approach guarantees the optimal solution by always selecting the non-overlapping pairs with the smallest ending values.

**Complexity**

- Time complexity: O(n log n)
We use sorting.

- Space complexity: O(1) or could be O(n)
Depends on language you use

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/maximum-length-of-pair-chain/solutions/6280315/)_

```python
class Solution0646_MaximumLengthOfPairChain:
    def findLongestChain(self, pairs: List[List[int]]) -> int:
        pairs.sort(key=lambda x: x[1])

        prev = pairs[0]
        res = 1

        for cur in pairs[1:]:
            if cur[0] > prev[1]:
                res += 1
                prev = cur

        return res
```
