[← Back to Dynamic Programming](../../README.md)

# 🧩 #416 — Partition Equal Subset Sum (Python)

## 📖 Problem Statement

Given an integer array `nums`, return `true` _if you can partition the array into two subsets such that the sum of the elements in both subsets is equal or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [1,5,11,5]
    **Output:** true
    **Explanation:** The array can be partitioned as [1, 5, 5] and [11].
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,5]
    **Output:** false
    **Explanation:** The array cannot be partitioned into equal sum subsets.
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0416_PartitionEqualSubsetSum_Approach1_test.py`](../../../../../../test/python/dp/lc_0416_partition_equal_subset_sum/Solution0416_PartitionEqualSubsetSum_Approach1_test.py) · [`Solution0416_PartitionEqualSubsetSum_Approach2_test.py`](../../../../../../test/python/dp/lc_0416_partition_equal_subset_sum/Solution0416_PartitionEqualSubsetSum_Approach2_test.py) · [`Solution0416_PartitionEqualSubsetSum_Approach3_test.py`](../../../../../../test/python/dp/lc_0416_partition_equal_subset_sum/Solution0416_PartitionEqualSubsetSum_Approach3_test.py)

### 🐍 Python 1: 【Video】Detailed explanation with dynamic programming — [`Solution0416_PartitionEqualSubsetSum_Approach1.py`](./Solution0416_PartitionEqualSubsetSum_Approach1.py)

#### 📝 Explanation

**Intuition**

Using Dynamic Programming

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

First of all

---

Quetion?

How can we know total number of two subsets?

---

Simply, we will divide total of the input array by `2`.

If `(1 + 5 + 11 + 5)` is `odd number`, we should return `false` immediately, because we can't create two same totals.

In this case, if we create `11`, there is possibility that we can create two same total of subsets because we know that total of the input arary is `22`.

In this case, we have `11` at index `2`.

The difficulty of this question is that this is not subarray, so we can use any numbers such as `[1,5,5]` from `[1,5,11,5]`.

That's why we need to keep result of numbers we created so far.

For example, let's think about a simple example`[1,5]`.

At index `0`, we can create only `1` but at index `2`, we can create `5` and `6` because at index `0`, we created `1`, so `6` should be `1 + 5`.

Since we can create various totals with new numbers, dynamic programming is appropriate to keep track of those totals.

**What should we keep with dynamic programming?**

Simply, whether we can create each number. If we can create that number, we should have `true`.

Our goal is to find `11`(= index `11`), that's why if index `11` is `true`, we can return `true`.

Next

Are you sure? Yes, I'm sure.

That's because we have `true` at index `0` and index `1`, **that means we can create numbers with `0 + 5` and `1 + 5` which are total `5` and total `6`.** So next time we can create numbers like

Next, we find `11`.

`12`, `16` and `17` are out of bounds which means more than half of total, so we don't have care about the numbers.

And we found total `11`.

As you know, we can create `[11]` and `[1,5,5]`.

total of all numbers is `22` and we created `11` with only index `2`. That's why we can say the sum of the remaining numbers is definitely `11`.

Looks good!

---

**Complexity**

Based on Python. Other languages might be different.

- Time complexity: $$O(n * m)$$
`m` is length of `dp`

- Space complexity: $$O(m)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Compute the Total Sum**

- First, calculate the **total sum** of all elements in `nums`.

---

**Step 2: Check If the Sum Is Odd**

- If the total sum is **odd**, it's **impossible** to split it into two equal subsets, so return `False` immediately.

---

**Step 3: Define the Target Sum**

- Since we need two **equal** subsets, we set `target = total / 2`.
- Now, the problem reduces to **finding a subset whose sum is exactly `target`**.

---

**Step 4: Initialize the DP Array**

- **`dp[i]`** represents **whether it is possible to get a subset sum of `i`**.
- Initially, `dp[0] = True`, since a subset sum of `0` is always possible (by picking no elements).
- Other values are initialized to `False`.

---

**Step 5: Iterate Through the Numbers**

- Iterate over each number `n` in `nums` and update the `dp` array accordingly.

---

**Step 6: Update the DP Array from Right to Left**

- We iterate **backward** from `target` to `n`.
- **Why backward?**
  - If we update `dp[i]` from left to right, we might **reuse the same number multiple times** within the same iteration.
  - By iterating **backward**, we ensure each number is used only once in this step.

---

**Step 7: Check If We Can Form `i` Using `n`**

- If `dp[i]` is already `True`, we skip it (`continue`).
- Otherwise, if `dp[i - n]` was `True`, it means we can now reach `i` by adding `n`, so we set `dp[i] = True`.

---

**Step 8: Early Exit Optimization**

- **`dp[-1]` is `dp[target]`**, meaning we have already found a subset whose sum equals `target`.
- If `dp[target] == True`, return `True` immediately to save computation.

---

**Step 9: Final Result**

- If we finish iterating through all numbers and never reach `dp[target] = True`, return `False`.

---

Thank you for reading my post.

⭐️ Similar solution video

_Explanation source: [original post](https://leetcode.com/problems/partition-equal-subset-sum/solutions/6847382/)_

```python
class Solution0416_PartitionEqualSubsetSum_Approach1:
    def canPartition(self, nums: List[int]) -> bool:
        total = sum(nums)
        if total % 2 == 1:
            return False

        target = total // 2

        dp = [False] * (target + 1)
        dp[0] = True

        for n in nums:
            for i in range(len(dp) - 1, n - 1, -1):
                if dp[i]: continue
                if dp[i-n]: dp[i] = True
                if dp[-1]: return True

        return False
```

### 🐍 Python 2: [Python] DP & DFS Solutions - Easy-to-understand with Explanation — [`Solution0416_PartitionEqualSubsetSum_Approach2.py`](./Solution0416_PartitionEqualSubsetSum_Approach2.py)

#### 📝 Explanation

**Introduction**

We want to partition `nums` into two subsets such that their sums are equal. Intuitively, we can establish that the total sum of the elements in `nums` **has to be an even number** for this to be possible:

---

**Approach 1: DP (0/1 Knapsack Problem)**

This problem is a variant of the famous [Knapsack problem](https://en.wikipedia.org/wiki/Knapsack_problem). Essentially, if we were able to pick certain elements from `nums` to create one of the two subsets, which elements would we pick? This involves looping through combinations of elements to find one possible combination that satisfies our criteria, namely, that partitions `nums` such that their sums are equal.

We can perform this iteration on each element in `nums`. Since there only exists two choices - to select the current element or not - we can compute and store the obtained total sum for each case into an array.

We can further optimise this implementation by discarding all obtained sums that are greater than the target sum.

We can also replace the `dp` array with a `set()` instead, so that we don't need to store `False` for a value that has not yet been obtained.

**TC: $O(nS)$**, where $n$ is the number of elements in `nums` and $S$ is `sum(nums)`, due to the nested for loop.
**SC: $O(S)$**, for the `dp` array / set.

Finally, we can do away with having to loop through the range of possible total sums (credit to [@archit91](https://leetcode.com/archit91/) for the suggestion). From the set implementation, all we need to do is iterate through each sum that has already been obtained, and add the element's value to it. Our previous optimisation of limiting the obtained sum to the target sum (which is half of the total sum of elements in `nums`) now serves the purpose of preventing the set from growing exponentially.

**TC: $O(nS)$**; in the worst case, the `dp` set still contains (a factor of) $S$ elements.
**SC: $O(S)$**, due to the space optimisations as discussed above.

---

**Approach 2: DFS (Backtracking)**

Another way to approach this problem is to select each element in `nums` until the target sum is reached / exceeded. If we exceed the target sum, then we remove the previously-selected element and mark it as unselected before trying the next element. This continues until we either reach the target sum or until we have iterated through all possible combinations.

You could compress the code if you wanted, though I would not recommend doing so.

**TC: $O(nS)$**. There are at most $n$ `idx` values and $S$ `curr` values to consider for the `dfs` function. The cache stores pre-computed values, hence, once a value `dfs(idx, curr)` is computed, it will not be computed again.
**SC: $O(S)$**. The `cache` will most likely have to store each of the obtained sums, which will perform on par with the DP approach as discussed above.

---

_Explanation source: [original post](https://leetcode.com/problems/partition-equal-subset-sum/solutions/1624391/)_

```python
class Solution0416_PartitionEqualSubsetSum_Approach2:
    def canPartition(self, nums: List[int]) -> bool:
	    if sum(nums) % 2:
		    return False
		# main logic here
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0416_PartitionEqualSubsetSum_Approach3.py`](./Solution0416_PartitionEqualSubsetSum_Approach3.py)

#### 📝 Explanation

---

**Intuition**

The first idea is to determine whether it's possible to split the array into two subsets with equal sums. If the total sum is odd, it's immediately impossible. Otherwise, we just need to check if a subset exists whose sum is half the total sum.

**Approach**

This is a classic **0/1 Knapsack** problem. We use **dynamic programming** with a 1D boolean array `dp` where `dp[i]` represents whether a subset with sum `i` can be formed from the elements in the array.

1. Calculate the total sum of the array.
2. If it's odd, return false.
3. Define the target sum as `totalSum / 2`.
4. Initialize a `dp` array with size `target + 1`, where `dp[0] = true` because a zero sum can always be formed.
5. For each number in the input, update the `dp` array **from right to left** (to avoid using the same number multiple times).
6. Return the value of `dp[target]`.

**Complexity**

- **Time complexity:** $$O(n \cdot s)$$
  Where \( n \) is the number of elements and \( s \) is the target sum (`totalSum / 2`).

- **Space complexity:** $$O(s)$$
  We use a 1D array of size `target + 1`.

---

_Explanation source: [original post](https://leetcode.com/problems/partition-equal-subset-sum/solutions/6624509/)_

```python
class Solution0416_PartitionEqualSubsetSum_Approach3:
    def canPartition(self, nums: List[int]) -> bool:
        total = sum(nums)
        if total % 2 != 0:
            return False

        target = total // 2
        dp = [False] * (target + 1)
        dp[0] = True

        for num in nums:
            for i in range(target, num - 1, -1):
                dp[i] = dp[i] or dp[i - num]

        return dp[target]
```
