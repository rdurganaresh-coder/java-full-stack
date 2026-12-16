[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3379 — Transformed Array (Python)

## 📖 Problem Statement

You are given an integer array `nums` that represents a circular array. Your task is to create a new array `result` of the **same** size, following these rules:

For each index `i` (where `0 <= i < nums.length`), perform the following **independent** actions: 

  * If `nums[i] > 0`: Start at index `i` and move `nums[i]` steps to the **right** in the circular array. Set `result[i]` to the value at the index where you land.
  * If `nums[i] < 0`: Start at index `i` and move `abs(nums[i])` steps to the **left** in the circular array. Set `result[i]` to the value at the index where you land.
  * If `nums[i] == 0`: Set `result[i]` to `nums[i]`.



Return the new array `result`.

**Note:** Since `nums` is circular, moving past the last element wraps around to the beginning, and moving before the first element wraps back to the end.

**Example 1:**

**Input:** nums = [3,-2,1,1]

**Output:** [1,1,1,3]

**Explanation:**

  * For `nums[0]` that is equal to 3, If we move 3 steps to right, we reach `nums[3]`. So `result[0]` should be 1.
  * For `nums[1]` that is equal to -2, If we move 2 steps to left, we reach `nums[3]`. So `result[1]` should be 1.
  * For `nums[2]` that is equal to 1, If we move 1 step to right, we reach `nums[3]`. So `result[2]` should be 1.
  * For `nums[3]` that is equal to 1, If we move 1 step to right, we reach `nums[0]`. So `result[3]` should be 3.



**Example 2:**

**Input:** nums = [-1,4,-1]

**Output:** [-1,-1,4]

**Explanation:**

  * For `nums[0]` that is equal to -1, If we move 1 step to left, we reach `nums[2]`. So `result[0]` should be -1.
  * For `nums[1]` that is equal to 4, If we move 4 steps to right, we reach `nums[2]`. So `result[1]` should be -1.
  * For `nums[2]` that is equal to -1, If we move 1 step to left, we reach `nums[1]`. So `result[2]` should be 4.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3379_TransformedArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_3379_transformed_array/Solution3379_TransformedArray_Approach1_test.py) · [`Solution3379_TransformedArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_3379_transformed_array/Solution3379_TransformedArray_Approach2_test.py) · [`Solution3379_TransformedArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_3379_transformed_array/Solution3379_TransformedArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3379_TransformedArray_Approach1.py`](./Solution3379_TransformedArray_Approach1.py)

```python
class Solution3379_TransformedArray_Approach1:
    def constructTransformedArray(self, nums):
        n = len(nums)
        return [nums[((i + nums[i]) % n + n) % n] for i in range(n)]
```

### 🐍 Python 2: Step by Step 🦉 — [`Solution3379_TransformedArray_Approach2.py`](./Solution3379_TransformedArray_Approach2.py)

#### 📝 Explanation

**The problem sounds confusing at first.**

**What the problem is asking**

Given $nums$ of length $n$ generate array $result$, also of length $n$, where:
For each position $i$, we find position $j$, where $j$ is basically the end destination if we move $nums[i]$ units away from position $i$ in a circular array indexed from $0$ to $n-1$, and we set $result[i]=nums[j]$.

**The Array is Circular**

From index $i$, if you move $nums[i]$ steps, the “raw” landing spot is $i + nums[i]$.

The only problem is that $i + nums[i]$ might fall outside $0$...$(n-1)$.

**The modulo**

To bring it back onto the circle, we *“wrap”* it: every time you move $n$(or $-n$) steps, you’re back where you started. So we only care about the remainder after dividing by $n$ - but that is just a modulo operation!

So the from position $i$ landing index $j$ is:

In Java/C++ you just add the normalization so it never stays negative:

**If you haven't encountered modulo**

Here is a little excercises that is strongly related to modulo.

*If it’s currently **3 PM** and someone asks what time it will be $49$ hours from now, you’d say:*
After $24$ hours, it will be **3 PM** again. After $48$ hours ($2 * 24$), it will still be **3 PM**. One more hour after that makes it **4 PM** (in the same time zone).

Now let’s look at a slightly more complicated example:
*If it’s currently **3 PM**, what time will it be after $58$ hours?*
Using the same idea, after $48$ hours $(2 * 24)$ it will still be **3 PM**. So we only need to add the remaining $58 − 48 = 10$ hours.

Adding $10$ hours to **3 PM** doesn’t give “**13 PM**” - we wrap around a 12-hour clock. Instead it gives **1 AM**.

_Explanation source: [original post](https://leetcode.com/problems/transformed-array/solutions/7553311/)_

```python
class Solution3379_TransformedArray_Approach2:
    def constructTransformedArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        return [nums[(i + x) % n] for i, x in enumerate(nums)]
```

### 🐍 Python 3: My sample code->1 liner vs In-place|beats 100% — [`Solution3379_TransformedArray_Approach3.py`](./Solution3379_TransformedArray_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Why is my ranking going down under "top" as a guy appears?
Even my votes are more than his; that's also for other authors.
Several times.
A downvote-attack? what else?

---

Easy question. Write a branchless code. The sample code with 0ms  is mine. Let me explain in short.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. Declare `vector<int> ans(n)` as the returning vector
3. A loop will do the job:

4. return `ans`
5. Add a Python code. It's to note that `% n` the modular operation in Python is the same as in Math `(mod n)`, always giving the values among [0,..n-1], which is different from other language
6. Since @Jordinario has mentioned in-place code, add a in-place C++ code. For negative numbers, In-place needs 3 passes.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|0ms**

**Python**

**mask -1 trick is explained for solving [1513. Number of Substrings With Only 1s](https://leetcode.com/problems/number-of-substrings-with-only-1s/solutions/7351052/single-loopbeats-100-by-anwendeng-a9u4/)**

[Please turn the English subtitles if necessary]
**C++ In-place|0ms**

_Explanation source: [original post](https://leetcode.com/problems/transformed-array/solutions/7553310/)_

```python
class Solution3379_TransformedArray_Approach3:
    def constructTransformedArray(self, nums: List[int]) -> List[int]:
        return [nums[(i+nums[i])%len(nums)] for i  in range(len(nums))]
```
