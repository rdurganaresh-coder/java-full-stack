[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2202 — Maximize the Topmost Element After K Moves (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` representing the contents of a **pile** , where `nums[0]` is the topmost element of the pile.

In one move, you can perform **either** of the following:

  * If the pile is not empty, **remove** the topmost element of the pile.
  * If there are one or more removed elements, **add** any one of them back onto the pile. This element becomes the new topmost element.



You are also given an integer `k`, which denotes the total number of moves to be made.

Return _the**maximum value** of the topmost element of the pile possible after **exactly**_ `k` _moves_. In case it is not possible to obtain a non-empty pile after `k` moves, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [5,2,2,4,0,6], k = 4
    **Output:** 5
    **Explanation:**
    One of the ways we can end with 5 at the top of the pile after 4 moves is as follows:
    - Step 1: Remove the topmost element = 5. The pile becomes [2,2,4,0,6].
    - Step 2: Remove the topmost element = 2. The pile becomes [2,4,0,6].
    - Step 3: Remove the topmost element = 2. The pile becomes [4,0,6].
    - Step 4: Add 5 back onto the pile. The pile becomes [5,4,0,6].
    Note that this is not the only way to end with 5 at the top of the pile. It can be shown that 5 is the largest answer possible after 4 moves.
    

**Example 2:**
    
    
    **Input:** nums = [2], k = 1
    **Output:** -1
    **Explanation:** 
    In the first move, our only option is to pop the topmost element of the pile.
    Since it is not possible to obtain a non-empty pile after one move, we return -1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i], k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1_test.py`](../../../../../../test/python/arrays/lc_2202_maximize_the_topmost_element_after_k_moves/Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1_test.py) · [`Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach2_test.py`](../../../../../../test/python/arrays/lc_2202_maximize_the_topmost_element_after_k_moves/Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach2_test.py)

### 🐍 Python 1: Clean $O(N)$ Logic + All Test Cases included. — [`Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1.py`](./Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1.py)

#### 📝 Explanation

**The 24.1% Acceptance Trap: Why $n=1$ and $k=n$ are ruining your submissions (All Edge Cases Explained)**

---

**Intuition**

The logic is actually straightforward, but the low acceptance rate comes from tricky interactions between $k$ (moves) and $n$ (array length). At the $k$-th move, you effectively have two main strategies to maximize the top element:

1.  **Pop $k-1$ elements:** This leaves one move remaining. You use that last move to put the largest of those $k-1$ removed elements back on top.
2.  **Pop $k$ elements:** You remove exactly $k$ elements. In this case, the element originally at index $k$ (the $(k+1)$-th element) becomes the new top.

-----

**💡 The Logic Breakdown**

  * **The Impossible Case:** If the array has only **1 element** and $k$ is **odd**, you will always end up with an empty pile because the final move must be a "remove" action. Return `-1`.
  * **The "Take Everything" Case:** If $k > n$, you can remove every single element and still have moves left to "waste" (by pushing and popping) until you finally put the global maximum back on top. Return `max(nums)`.
  * **The General Case:** \* Find the maximum of the first $k-1$ elements.
      * If $k < n$, consider the element at `nums[k]` (the one right after the $k$ elements you could have popped).
      * The answer is the **maximum** of these two possibilities.

-----

**🔍 Why do these Test Cases result in these answers?**

| Test Case ($nums, k$) | Answer | The "Why" |
| :--- | :--- | :--- |
| `[2], k=10000000` | `2` | **$n=1$, $k$ is even.** You pop `2` (move 1), put it back (move 2), and repeat. Since $k$ is even, your last move is "putting it back." |
| `[2], k=99999999` | `-1` | **$n=1$, $k$ is odd.** With one element, your final move $k$ *must* be popping it, leaving the pile empty. |
| `[99, 95...], k=69` | `99` | **$k > n$.** You can remove everything and use remaining moves to ensure the global max (`99`) is on top. |
| `[91, 98, 17...], k=2` | `91` | **Small $k$.** You can pop `91` and put it back (Top = `91`) OR pop `91` and `98` (Top = `17`). `91` is larger. |
| `[68, 76...], k=1` | `76` | **$k=1$.** You have exactly one move; you **must** remove the first element. The new top is `nums[1]`. |
| `[0, 1, 2], k=3` | `1` | **$k = n$.** You can't pop all 3 (pile would be empty). You must pop $k-1$ elements (`0`, `1`) and use the 3rd move to put the max of those (`1`) back. |

-----

**Optimized Solution**

-----

**Time and Space Complexity**

1.  **Time Complexity:** $O(\min(n, k))$. We only iterate through the array up to the $k$-th element.
2.  **Space Complexity:** $O(1)$. We only use a few variables to track the maximum value.

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-topmost-element-after-k-moves/solutions/7762307/)_

```python
class Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach1:
    def maximumTop(self, nums: list[int], k: int) -> int:
        n = len(nums)

        # Edge case: One element, odd moves leaves it empty
        if n == 1 and k % 2 == 1:
            return -1

        # If k is 0, nothing changes
        if k == 0:
            return nums[0] if n > 0 else -1

        # We can only ever consider elements within the first k+1 positions
        # Take the max of the first k-1 elements
        max_seen = -1
        upper_limit = min(n, k - 1)
        for i in range(upper_limit):
            if nums[i] > max_seen:
                max_seen = nums[i]

        # If k < n, we can also choose to pop k elements and leave nums[k] on top
        if k < n:
            max_seen = max(max_seen, nums[k])

        return max_seen
```

### 🐍 Python 2: Very easy | Beat 100% | Python | Explanation 👌☠🦁 — [`Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach2.py`](./Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach2.py)

#### 📝 Explanation

**Intuition**

This question is more math than real algorithm logic. Just build the logic on the testcases you can write easy code than overthinking.

**Approach**

My approach is just conditional statement for all edge cases.
See the constraints below for k,nums[i].
For k possible values k=0 | k > len(nums) | k = len(nums) | k < len(nums)
For len(nums)>=1

-- easy but the order of the conditions are important that is the only thing you should remember.

For k
- k==0, just print the first element no need to pop out or insert.
- **len(nums)==1, for every odd you pop out and for every even you insert. so pop out makes list empty so -1. when insert it is the first element, so return it.**
- k==1, for sure you need to pop out and print second element, but here is the catch what if we only have one element so write len(nums)=1 condition above
- k==n we cannot pop out all elements and make the list empty, meaning we have [1,2,3] and k=3. first pop[1], later pop[2] and for third you should force to insert the max element to the existing.
- k>n , The most easy one just return the max element because you pop, insert many times but should end up with max element according to question.
- k<n just pop until nums[k-1] and check max(popped_elements_until now , nums[k])

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

**Please Upvote ⬆ if you got something from this.☺**

- Thank you Buddy ❣

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-topmost-element-after-k-moves/solutions/8100855/)_

```python
class Solution2202_MaximizeTheTopmostElementAfterKMoves_Approach2:
    def maximumTop(self, nums: List[int], k: int) -> int:

        n=len(nums)

        if k==0: 
            return nums[0]
        if n == 1:
            return -1 if k % 2 == 1 else nums[0]
        if k == 1:
            return nums[1]
        if k == n:
            return max(nums[:n-1])
        if k>n:
            return max(nums)
        if k<n:
            return max(max(nums[:k-1]),nums[k])
```
