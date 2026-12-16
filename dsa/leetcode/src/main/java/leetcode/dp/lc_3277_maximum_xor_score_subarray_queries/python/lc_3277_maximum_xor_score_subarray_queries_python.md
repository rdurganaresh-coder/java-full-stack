[← Back to Dynamic Programming](../../README.md)

# 🧩 #3277 — Maximum XOR Score Subarray Queries (Python)

## 📖 Problem Statement

You are given an array `nums` of `n` integers, and a 2D integer array `queries` of size `q`, where `queries[i] = [l_i, r_i]`.

For each query, you must find the **maximum XOR score** of any subarray of `nums[l_i..r_i]`.

The **XOR score** of an array `a` is found by repeatedly applying the following operations on `a` so that only one element remains, that is the **score** :

  * Simultaneously replace `a[i]` with `a[i] XOR a[i + 1]` for all indices `i` except the last one.
  * Remove the last element of `a`.



Return an array `answer` of size `q` where `answer[i]` is the answer to query `i`.

**Example 1:**

**Input:** nums = [2,8,4,32,16,1], queries = [[0,2],[1,4],[0,5]]

**Output:** [12,60,60]

**Explanation:**

In the first query, `nums[0..2]` has 6 subarrays `[2]`, `[8]`, `[4]`, `[2, 8]`, `[8, 4]`, and `[2, 8, 4]` each with a respective XOR score of 2, 8, 4, 10, 12, and 6. The answer for the query is 12, the largest of all XOR scores.

In the second query, the subarray of `nums[1..4]` with the largest XOR score is `nums[1..4]` with a score of 60.

In the third query, the subarray of `nums[0..5]` with the largest XOR score is `nums[1..4]` with a score of 60.

**Example 2:**

**Input:** nums = [0,7,3,2,8,5,1], queries = [[0,3],[1,5],[2,4],[2,6],[5,6]]

**Output:** [7,14,11,14,5]

**Explanation:**

Index | nums[l_i..r_i] | Maximum XOR Score Subarray | Maximum Subarray XOR Score  
---|---|---|---  
0 | [0, 7, 3, 2] | [7] | 7  
1 | [7, 3, 2, 8, 5] | [7, 3, 2, 8] | 14  
2 | [3, 2, 8] | [3, 2, 8] | 11  
3 | [3, 2, 8, 5, 1] | [2, 8, 5, 1] | 14  
4 | [5, 1] | [5] | 5  
  
**Constraints:**

  * `1 <= n == nums.length <= 2000`
  * `0 <= nums[i] <= 2^31 - 1`
  * `1 <= q == queries.length <= 10^5`
  * `queries[i].length == 2 `
  * `queries[i] = [l_i, r_i]`
  * `0 <= l_i <= r_i <= n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3277_MaximumXorScoreSubarrayQueries_test.py`](../../../../../../test/python/dp/lc_3277_maximum_xor_score_subarray_queries/Solution3277_MaximumXorScoreSubarrayQueries_test.py)

### 🐍 Python 1: Yang Hui Triangle. Linear space, O(n^2 + q) time — [`Solution3277_MaximumXorScoreSubarrayQueries.py`](./Solution3277_MaximumXorScoreSubarrayQueries.py)

#### 📝 Explanation

**Intuition**

Yang Hui Triangle contains all sub-arrays.

Each query should correspond to a certain node in the triangle.
The max XOR subarray score for a node that covers [l, r] is the largest XOR value in the sub-triangle rooted at this node.
So at each node, store the node's XOR value corresponding to its covered range, as well as the largest value in its sub-triangle.
As we build each node, if we see a query matches this node, update that query's answer.
We can build the triangle row-by-row so total memory is only O(n) for the triangle and O(q) for storing final result.

Time complexity: O(n^2 + q)

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
`O(n^2 + q)`

- Space complexity:
`O(n + q)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-score-subarray-queries/solutions/6493694/)_

```python
class Solution3277_MaximumXorScoreSubarrayQueries:
    def maximumSubarrayXor(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        cur_arr = [[v,v] for v in nums] # XOR val, max sub-array XOR val
        res = {tuple(q): 0 for q in queries}
        for l in range(1, n+1): # 1,2,..,n
            for i in range(n-l+1):
                j = i + l - 1
                if (i, j) in res:
                    res[(i, j)] = cur_arr[i][1]
            for i in range(len(cur_arr)-1):
                prev_max = max(cur_arr[i][1], cur_arr[i+1][1])
                cur_arr[i][0] = cur_arr[i][0] ^ cur_arr[i+1][0]
                cur_arr[i][1] = max(prev_max, cur_arr[i][0])
            cur_arr.pop()

        return [res[tuple(q)] for q in queries]
```
