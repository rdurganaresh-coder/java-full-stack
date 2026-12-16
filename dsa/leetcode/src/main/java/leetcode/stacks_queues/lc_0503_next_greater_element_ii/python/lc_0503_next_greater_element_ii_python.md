[← Back to Stacks & Queues](../../README.md)

# 🧩 #503 — Next Greater Element II (Python)

## 📖 Problem Statement

Given a circular integer array `nums` (i.e., the next element of `nums[nums.length - 1]` is `nums[0]`), return _the**next greater number** for every element in_ `nums`.

The **next greater number** of a number `x` is the first greater number to its traversing-order next in the array, which means you could search circularly to find its next greater number. If it doesn't exist, return `-1` for this number.

**Example 1:**
    
    
    **Input:** nums = [1,2,1]
    **Output:** [2,-1,2]
    Explanation: The first 1's next greater number is 2; 
    The number 2 can't find next greater number. 
    The second 1's next greater number needs to search circularly, which is also 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,3]
    **Output:** [2,3,4,-1,4]
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^9 <= nums[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0503_NextGreaterElementIi_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0503_next_greater_element_ii/Solution0503_NextGreaterElementIi_Approach1_test.py) · [`Solution0503_NextGreaterElementIi_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0503_next_greater_element_ii/Solution0503_NextGreaterElementIi_Approach2_test.py) · [`Solution0503_NextGreaterElementIi_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0503_next_greater_element_ii/Solution0503_NextGreaterElementIi_Approach3_test.py)

### 🐍 Python 1: Optimized solution 🔥 Easy JAVA 🔥 Stack implementation 🔥 — [`Solution0503_NextGreaterElementIi_Approach1.py`](./Solution0503_NextGreaterElementIi_Approach1.py)

#### 📝 Explanation

**Intuition**

<To solve the problem, we need to find the next greater element for each number in the circular array. A monotonic stack is ideal for this task, as it allows us to efficiently track the next greater elements while iterating. By traversing the array twice (to simulate its circular nature), we can ensure all elements are covered.

**Approach**

1. Simulate Circular Array:
* To handle the circular nature of the array, iterate over it twice using i % len(nums) to access elements.
2. Use a Monotonic Stack:
* Maintain a stack to store elements in decreasing order. This helps efficiently find the next greater element.
* As we traverse, pop elements from the stack that are smaller than or equal to the current element because they can’t be the next greater element.
3. Result Array:
* Initialize a result array res with -1 to represent elements with no next greater value.
* Update res[i] with the top of the stack when the next greater element is found.
4. Push to Stack:
* Add the current element to the stack for future comparisons.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-ii/solutions/6422098/)_

```python
class Solution0503_NextGreaterElementIi_Approach1:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        result = [-1] * n  # Initialize result array with -1
        stack = []  # Stack to store indices

        # Traverse the array twice to handle circular nature
        for i in range(2 * n):
            while stack and nums[stack[-1]] < nums[i % n]:
                result[stack.pop()] = nums[i % n]
            if i < n:
                stack.append(i)

        return result
```

### 🐍 Python 2: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution0503_NextGreaterElementIi_Approach2.py`](./Solution0503_NextGreaterElementIi_Approach2.py)

#### 📝 Explanation

**Next Greater Element II**

**🧠 Intuition**

In this problem, the array is **circular**, which means that after reaching the last element, we can continue from the beginning of the array.

For every element, we need to find the first greater element encountered while moving to the right. If no greater element exists, we return `-1`.

Your solution uses a **Monotonic Stack** and a clever technique: traversing the array twice without actually creating a doubled array.

The key idea is:

- We traverse from index `2 * n - 1` down to `0`.
- We use `i % n` to map the doubled traversal back to the original array.
- We use the stack to find the next greater element efficiently.
- We store answers only when `i < n`, avoiding unnecessary assignments during the extra traversal.

This allows us to handle the circular nature of the array in **O(n) time**.

**Example**

**Input:**

**Output:**

**Explanation:**

- For `1` at index `0`, the next greater element is `2`.
- For `2` at index `1`, no greater element exists, even after wrapping around, so the answer is `-1`.
- For `1` at index `2`, we wrap around to the beginning and find `2`.

Therefore, the answer is `[2, -1, 2]`.

---

**⚙️ Approach 1: Brute Force**

**💡 Intuition**

For every element, we can check the elements to its right one by one.

Since the array is circular, if we reach the end, we continue checking from index `0`.

We examine at most `n - 1` other elements for each position. If we find an element greater than the current number, we store it. Otherwise, we store `-1`.

**🔄 Algorithm**

1. Create an answer array of size `n`.
2. For each index `i`, initialize its answer to `-1`.
3. Check the next `n - 1` elements using `(i + j) % n`.
4. If an element is greater than `nums[i]`, store it and stop searching.
5. Return the answer array.

**📌 Step-by-Step Example**

**Input:** `nums = [1, 2, 1]`

- For index `0`, the next element is `2`, which is greater than `1`. Answer: `2`.
- For index `1`, check `1`, then wrap around and check `1`. Neither is greater than `2`. Answer: `-1`.
- For index `2`, wrap around to index `0`, where `1` is not greater, then reach `2`. Answer: `2`.

**Output:** `[2, -1, 2]`

**⏱️ Complexity**

- **Time Complexity:** `O(n²)` because we may examine almost the entire array for every element.
- **Space Complexity:** `O(1)` auxiliary space, excluding the output array.

**💻 Code**

---

**⚙️ Approach 2: Optimal — Monotonic Stack with Circular Traversal**

**💡 Intuition**

Your solution avoids repeatedly searching for the next greater element.

Instead, it uses a stack to keep track of possible greater elements.

The main challenge is handling the circular array without creating another array of twice the size.

Your code solves this by simulating two traversals.

**🔑 Understanding the Important Parts of Your Code**

**1. Why do we iterate from `2 * n - 1` to `0`?**

We simulate traversing the array twice.

For example, if:

Then `i` takes these values:

This gives us two passes over the circular array, allowing elements at the beginning to act as potential next greater elements for elements near the end.

**2. Why do we use `i % n`?**

The modulo operator maps the doubled traversal back to the original array indices.

For `n = 3`:

| `i` | `i % n` | Actual Index |
|---:|---:|---:|
| 5 | 2 | 2 |
| 4 | 1 | 1 |
| 3 | 0 | 0 |
| 2 | 2 | 2 |
| 1 | 1 | 1 |
| 0 | 0 | 0 |

This simulates circular traversal without creating a doubled array.

**3. Why do we pop elements from the stack?**

We remove elements that are smaller than or equal to the current element.

Why?

Suppose the current element is `4` and the stack's top is `2`.

The value `2` cannot be the next greater element for `4`, because `2` is not greater than `4`.

Therefore, we pop it.

We continue until:
- The stack becomes empty, or
- We find an element greater than the current element.

**4. Why do we store answers only when `i < n`?**

The first half of the simulated traversal prepares the stack with possible greater elements from the circular portion of the array.

We do not need to store answers during that preparation pass.

When `i < n`, we are processing the original array positions for which we need to record the answers.

**5. Why do we push the current element?**

The current element might be the next greater element for some smaller element to its left, so we add it to the stack.

**🔄 Algorithm**

1. Find the length of the array, `n`.
2. Create an answer array of size `n`.
3. Create an empty stack.
4. Traverse from `2 * n - 1` down to `0`.
5. Calculate the original index using `i % n`.
6. Pop elements smaller than or equal to the current number.
7. If `i < n`, store the stack's top as the answer, or `-1` if the stack is empty.
8. Push the current number onto the stack.
9. Return the answer array.

**📌 Step-by-Step Example**

**Input:**

Initially:

We process indices from `5` down to `0`.

**Step 1: `i = 5`**

The stack is empty, so we push `1`.

We do not store an answer because `i >= n`.

**Step 2: `i = 4`**

The top is `1`, and `1 <= 2`, so we pop it.

The stack becomes empty. Push `2`.

We do not store an answer because `i >= n`.

**Step 3: `i = 3`**

The stack's top is `2`, which is greater than `1`.

Push `1`.

We do not store an answer because `i >= n`.

**Step 4: `i = 2`**

The top is `1`. Since `1 <= 1`, pop it.

The top is now `2`, which is greater than `1`.

Store `2`:

Push `1`.

**Step 5: `i = 1`**

Pop `1` because `1 <= 2`.

Then pop `2` because `2 <= 2`.

The stack becomes empty, so:

Push `2`.

**Step 6: `i = 0`**

The stack's top is `2`, which is greater than `1`.

Store `2`:

Push `1`.

The final answer is:

**💻 Code**

---

**⏱️ Complexity Analysis**

**Time Complexity: `O(n)`**

Although the loop runs `2n` times, this simplifies to `O(n)`.

Each element is pushed onto the stack during each simulated pass, and each pushed element can be popped at most once before it is removed.

Therefore, the total number of stack operations is linear in the array size.

**Space Complexity: `O(n)`**

- The answer array requires `O(n)` space.
- The stack can contain up to `O(n)` elements.

Therefore, the overall auxiliary space complexity is **`O(n)`**.

---

**🏆 Comparison**

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Brute Force | `O(n²)` | `O(1)` excluding output |
| Monotonic Stack | `O(n)` | `O(n)` |

**✅ Key Idea**

Your solution is optimal because it combines a **monotonic stack** with a **simulated double traversal**.

Remember these three things:

1. `i % n` simulates the circular array.
2. Popping elements smaller than or equal to the current element ensures that the stack's top, if present, is greater than the current element.
3. `if (i < n)` ensures answers are recorded only during the required pass.

**Your solution is an optimal `O(n)` time approach with `O(n)` auxiliary space.**

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-ii/solutions/8592534/)_

```python
class Solution0503_NextGreaterElementIi_Approach2:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ans = [-1] * n

        for i in range(n):
            for j in range(1, n):
                idx = (i + j) % n

                if nums[idx] > nums[i]:
                    ans[i] = nums[idx]
                    break

        return ans
```

### 🐍 Python 3: 🚀 Elegant Python3 Solution | Monotonic Stack | Beats 99.41% 🔥 — [`Solution0503_NextGreaterElementIi_Approach3.py`](./Solution0503_NextGreaterElementIi_Approach3.py)

#### 📝 Explanation

[](https://leetcode.com/problems/next-greater-element-ii/submissions/1498746841/)

**Intuition**

To solve the problem, we need to find the next greater element for each number in the circular array. A **monotonic stack** is ideal for this task, as it allows us to efficiently track the next greater elements while iterating. By traversing the array twice (to simulate its circular nature), we can ensure all elements are covered.

---

**Approach**

1. **Simulate Circular Array**:
   - To handle the circular nature of the array, iterate over it twice using `i % len(nums)` to access elements.
2. **Use a Monotonic Stack**:
   - Maintain a stack to store elements in decreasing order. This helps efficiently find the next greater element.
   - As we traverse, pop elements from the stack that are smaller than or equal to the current element because they can’t be the next greater element.
3. **Result Array**:
   - Initialize a result array `res` with `-1` to represent elements with no next greater value.
   - Update `res[i]` with the top of the stack when the next greater element is found.
4. **Push to Stack**:
   - Add the current element to the stack for future comparisons.

---

**Complexity**

- **Time complexity**:
  $$O(n)$$
  Each element is pushed and popped from the stack at most once, where \(n\) is the length of the array.

- **Space complexity**:
  $$O(n)$$
  The stack may store up to \(n\) elements in the worst case.

---

_Explanation source: [original post](https://leetcode.com/problems/next-greater-element-ii/solutions/6235629/)_

```python
class Solution0503_NextGreaterElementIi_Approach3:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [-1] * n  # Initialize the result array with -1
        stack = []      # Monotonic stack to track next greater elements

        # Iterate through the array twice to simulate circularity
        for i in range(2 * n - 1, -1, -1):
            num = nums[i % n]  # Current element (handle circular index)

            # Remove elements from the stack that are <= the current element
            while stack and stack[-1] <= num:
                stack.pop()

            # If the stack is not empty, the top of the stack is the next greater element
            if stack:
                res[i % n] = stack[-1]

            # Push the current element onto the stack
            stack.append(num)

        return res
```
