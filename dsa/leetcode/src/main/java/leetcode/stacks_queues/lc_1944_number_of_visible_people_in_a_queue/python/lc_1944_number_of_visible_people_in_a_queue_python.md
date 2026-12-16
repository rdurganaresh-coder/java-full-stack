[← Back to Stacks & Queues](../../README.md)

# 🧩 #1944 — Number of Visible People in a Queue (Python)

## 📖 Problem Statement

There are `n` people standing in a queue, and they numbered from `0` to `n - 1` in **left to right** order. You are given an array `heights` of **distinct** integers where `heights[i]` represents the height of the `i^th` person.

A person can **see** another person to their right in the queue if everybody in between is **shorter** than both of them. More formally, the `i^th` person can see the `j^th` person if `i < j` and `min(heights[i], heights[j]) > max(heights[i+1], heights[i+2], ..., heights[j-1])`.

Return _an array_`answer` _of length_`n` _where_`answer[i]`_is the**number of people** the _`i^th` _person can**see** to their right in the queue_.

**Example 1:**

![](../java/images/lc_1944_number_of_visible_people_in_a_queue_img1.jpg)
    
    
    **Input:** heights = [10,6,8,5,11,9]
    **Output:** [3,1,2,1,1,0]
    **Explanation:**
    Person 0 can see person 1, 2, and 4.
    Person 1 can see person 2.
    Person 2 can see person 3 and 4.
    Person 3 can see person 4.
    Person 4 can see person 5.
    Person 5 can see no one since nobody is to the right of them.
    

**Example 2:**
    
    
    **Input:** heights = [5,1,2,3,10]
    **Output:** [4,1,1,1,0]
    

**Constraints:**

  * `n == heights.length`
  * `1 <= n <= 10^5`
  * `1 <= heights[i] <= 10^5`
  * All the values of `heights` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1944_NumberOfVisiblePeopleInAQueue_test.py`](../../../../../../test/python/stacks_queues/lc_1944_number_of_visible_people_in_a_queue/Solution1944_NumberOfVisiblePeopleInAQueue_test.py)

### 🐍 Python 1: 🔥🚀 Beats 100% | Easy to Understand 👍 — [`Solution1944_NumberOfVisiblePeopleInAQueue.py`](./Solution1944_NumberOfVisiblePeopleInAQueue.py)

#### 📝 Explanation

**Intuition**

Each person can see others to their right, but a taller (or equal-height) person blocks the view of everyone behind them. If we scan from right to left and keep a stack of heights that are still "visible candidates," then for the current person we can pop everyone shorter than or equal to them (they are visible and now blocked), and if a taller person remains on top of the stack, that taller person is visible too.

**Approach**

Process the array from right to left. Maintain a **monotonic decreasing stack** of heights to the right.

For each person `i` (scanning right to left):

1. If the stack is empty, nobody is to the right, so the answer is `0`. Push `heights[i]`.
2. Otherwise:
   - Pop every height from the stack that is `<= heights[i]`. Each popped person is shorter than (or equal to) the current person, so the current person can see them. Increment the count for each pop.
   - If the stack is still non-empty after popping, the person on top is taller than the current person and is the nearest taller person to the right, so they are visible too — increment the count by `1`.
   - Push `heights[i]` onto the stack.

Because we scan right to left and prepend counts, reverse the result at the end.

**Worked example**

`heights = [10, 6, 8, 5, 11, 9]`

Scan right to left:

| i   | heights[i] | Stack before (bottom→top) | Popped (<= h[i]) | Taller on top? | Count | Stack after | ans (reversed later) |
| --- | ---------- | ------------------------- | ---------------- | -------------- | ----- | ----------- | -------------------- |
| 5   | 9          | []                        | —                | no             | 0     | [9]         | 0                    |
| 4   | 11         | [9]                       | 9                | no             | 1     | [11]        | 1                    |
| 3   | 5          | [11]                      | —                | yes (11)       | 1     | [11, 5]     | 1                    |
| 2   | 8          | [11, 5]                   | 5                | yes (11)       | 2     | [11, 8]     | 2                    |
| 1   | 6          | [11, 8]                   | —                | yes (8)        | 1     | [11, 8, 6]  | 1                    |
| 0   | 10         | [11, 8, 6]                | 6, 8             | yes (11)       | 3     | [11, 10]    | 3                    |

Reverse the collected counts → `[3, 1, 2, 1, 1, 0]`.

ASCII view of person 0 (`h=10`) looking right:

Person 0 sees persons 1, 2, and 4 → count = 3.

**Complexity**

- Time complexity: $$O(n)$$ — each index is pushed and popped at most once.
- Space complexity: $$O(n)$$ — the stack and the answer array each hold up to $$n$$ elements.

_Explanation source: [original post](https://leetcode.com/problems/number-of-visible-people-in-a-queue/solutions/8606381/)_

```python
# Python
class Solution1944_NumberOfVisiblePeopleInAQueue:
    def canSeePersonsCount(self, heights: List[int]) -> List[int]:
        ans = []
        st = []

        for i in range(len(heights) - 1, -1, -1):
            if not st:
                st.append(heights[i])
                ans.append(0)
            else:
                count = 0

                while st and st[-1] <= heights[i]:
                    st.pop()
                    count += 1

                if st:
                    count += 1

                st.append(heights[i])
                ans.append(count)

        return ans[::-1]
```
