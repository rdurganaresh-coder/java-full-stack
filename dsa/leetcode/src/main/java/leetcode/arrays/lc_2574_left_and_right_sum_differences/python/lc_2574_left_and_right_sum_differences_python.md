[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2574 — Left and Right Sum Differences (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `n`.

Define two arrays `leftSum` and `rightSum` where:

  * `leftSum[i]` is the sum of elements to the left of the index `i` in the array `nums`. If there is no such element, `leftSum[i] = 0`.
  * `rightSum[i]` is the sum of elements to the right of the index `i` in the array `nums`. If there is no such element, `rightSum[i] = 0`.



Return an integer array `answer` of size `n` where `answer[i] = |leftSum[i] - rightSum[i]|`.

**Example 1:**
    
    
    **Input:** nums = [10,4,8,3]
    **Output:** [15,1,11,22]
    **Explanation:** The array leftSum is [0,10,14,22] and the array rightSum is [15,11,3,0].
    The array answer is [|0 - 15|,|10 - 11|,|14 - 3|,|22 - 0|] = [15,1,11,22].
    

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** [0]
    **Explanation:** The array leftSum is [0] and the array rightSum is [0].
    The array answer is [|0 - 0|] = [0].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2574_LeftAndRightSumDifferences_Approach1_test.py`](../../../../../../test/python/arrays/lc_2574_left_and_right_sum_differences/Solution2574_LeftAndRightSumDifferences_Approach1_test.py) · [`Solution2574_LeftAndRightSumDifferences_Approach2_test.py`](../../../../../../test/python/arrays/lc_2574_left_and_right_sum_differences/Solution2574_LeftAndRightSumDifferences_Approach2_test.py) · [`Solution2574_LeftAndRightSumDifferences_Approach3_test.py`](../../../../../../test/python/arrays/lc_2574_left_and_right_sum_differences/Solution2574_LeftAndRightSumDifferences_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2574_LeftAndRightSumDifferences_Approach1.py`](./Solution2574_LeftAndRightSumDifferences_Approach1.py)

```python
class Solution2574_LeftAndRightSumDifferences_Approach1:
    def leftRightDifference(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ans = [0] * n

        left_sum = 0
        for i in range(n):
            ans[i] = left_sum
            left_sum += nums[i]

        right_sum = 0
        for i in range(n - 1, -1, -1):
            ans[i] = abs(ans[i] - right_sum)
            right_sum += nums[i]

        return ans
```

### 🐍 Python 2: Compute running sums & reuse nums->1-liner|beats 100% — [`Solution2574_LeftAndRightSumDifferences_Approach2.py`](./Solution2574_LeftAndRightSumDifferences_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**📺 Full Video Explanation**

Easy question.

Calculating left and right sums dynamically using a running total and the total array sum.

A varaiant reuses `nums`

Py3 is done by 1-liner
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. declare `vector<int> ans(n)` as the returning vector
3. let `lsum=0, rsum=sum(nums)` be given initially
4. Proceed the loop as follows:

5. return `ans`
6. Add a variant without using extra vector `ans` but just reusing the vector `nums`
7. Add Python 1-liner by using `accumulate` which computes the prefix sums
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(1)$
Py3 1-liner: $O(n)$
**Code|C++ 0ms**

**Variant|C++ 0ms**

**Py3 1-liner|0ms**

**Similar trick in Py3 1-liner can solve 2270. Number of Ways to Split Array**

It's interesting to refresh the medium problem [2270. Number of Ways to Split Array](https://leetcode.com/problems/number-of-ways-to-split-array/solutions/6220658/prefix-sum-with-o1-spacebeats-100-by-anw-q7hw/)
One presented method is also 1-liner which is similar to the one above.

_Explanation source: [original post](https://leetcode.com/problems/left-and-right-sum-differences/solutions/8316192/)_

```python
class Solution2574_LeftAndRightSumDifferences_Approach2:
    def leftRightDifference(self, nums: List[int]) -> List[int]:
        return (L:=list(accumulate(nums, initial=0))) and [abs(L[-1]-x-2*l) for l, x in zip(L, nums)]
```

### 🐍 Python 3: beats 100% | running left sum and right sum | video solution available — [`Solution2574_LeftAndRightSumDifferences_Approach3.py`](./Solution2574_LeftAndRightSumDifferences_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. as we know for index i=0, right_sum = total_sum - nums[0] and left_sum=0
2. so we first find right_sum = total_sum
3. then when we process each index,
- we do right_sum - nums[i], which gives the sum of all elements to the right of index i
- then we find abs(left_sum - right_sum)
- add nums[i] to the left_sum, so this will us the sum of all elements to the left of the next index

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/left-and-right-sum-differences/solutions/8316189/)_

```python
class Solution2574_LeftAndRightSumDifferences_Approach3:
    def leftRightDifference(self, nums: List[int]) -> List[int]:
        right_sum = sum(nums)

        left_sum = 0
        result = []

        for num in nums:
            right_sum -= num
            result.append(abs(left_sum - right_sum))
            left_sum += num

        return result
```
