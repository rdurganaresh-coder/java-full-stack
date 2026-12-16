[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #605 — Can Place Flowers (Python)

## 📖 Problem Statement

You have a long flowerbed in which some of the plots are planted, and some are not. However, flowers cannot be planted in **adjacent** plots.

Given an integer array `flowerbed` containing `0`'s and `1`'s, where `0` means empty and `1` means not empty, and an integer `n`, return `true`  _if_ `n` _new flowers can be planted in the_ `flowerbed` _without violating the no-adjacent-flowers rule and_ `false` _otherwise_.

**Example 1:**
    
    
    **Input:** flowerbed = [1,0,0,0,1], n = 1
    **Output:** true
    

**Example 2:**
    
    
    **Input:** flowerbed = [1,0,0,0,1], n = 2
    **Output:** false
    

**Constraints:**

  * `1 <= flowerbed.length <= 2 * 10^4`
  * `flowerbed[i]` is `0` or `1`.
  * There are no two adjacent flowers in `flowerbed`.
  * `0 <= n <= flowerbed.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0605_CanPlaceFlowers_Approach1_test.py`](../../../../../../test/python/arrays/lc_0605_can_place_flowers/Solution0605_CanPlaceFlowers_Approach1_test.py) · [`Solution0605_CanPlaceFlowers_Approach2_test.py`](../../../../../../test/python/arrays/lc_0605_can_place_flowers/Solution0605_CanPlaceFlowers_Approach2_test.py) · [`Solution0605_CanPlaceFlowers_Approach3_test.py`](../../../../../../test/python/arrays/lc_0605_can_place_flowers/Solution0605_CanPlaceFlowers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0605_CanPlaceFlowers_Approach1.py`](./Solution0605_CanPlaceFlowers_Approach1.py)

```python
class Solution0605_CanPlaceFlowers_Approach1:
    def canPlaceFlowers(self, flowerbed: List[int], n: int) -> bool:
        count = 0
        for i in range(len(flowerbed)):
            # Check if the current plot is empty.
            if flowerbed[i] == 0:
                # Check if the left and right plots are empty.
                empty_left_plot = (i == 0) or (flowerbed[i - 1] == 0)
                empty_right_lot = (i == len(flowerbed) - 1) or (flowerbed[i + 1] == 0)

                # If both plots are empty, we can plant a flower here.
                if empty_left_plot and empty_right_lot:
                    flowerbed[i] = 1
                    count += 1

        return count >= n
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0605_CanPlaceFlowers_Approach2.py`](./Solution0605_CanPlaceFlowers_Approach2.py)

```python
class Solution0605_CanPlaceFlowers_Approach2:
    def canPlaceFlowers(self, flowerbed: List[int], n: int) -> bool:
        count = 0
        for i in range(len(flowerbed)):
            # Check if the current plot is empty.
            if flowerbed[i] == 0:
                # Check if the left and right plots are empty.
                empty_left_plot = (i == 0) or (flowerbed[i - 1] == 0)
                empty_right_lot = (i == len(flowerbed) - 1) or (flowerbed[i + 1] == 0)

                # If both plots are empty, we can plant a flower here.
                if empty_left_plot and empty_right_lot:
                    flowerbed[i] = 1
                    count += 1
                    if count >= n:
                        return True

        return count >= n
```

### 🐍 Python 3: 【Video】Check 3 plots — [`Solution0605_CanPlaceFlowers_Approach3.py`](./Solution0605_CanPlaceFlowers_Approach3.py)

#### 📝 Explanation

**Intuition**

Check 3 plots.

---

**Solution Video**

**[⭐️ #605. Can Place Flowers video is available from here](https://youtu.be/VK0siutcv0Q)**

**[](https://youtu.be/VK0siutcv0Q)**

Thank you for your support!

---

**Approach**

We have a rule. It says " flowers cannot be planted in adjacent plots". Let's think about these question with 2 examples below.

**Example 1**

We will plant one flower at index `1`, `2` or `3`. Let's see one by one.

Simply, we can judge if we can plant the flower at current plot or not with this check.

---

⭐️ Points

Check left of current plot and right of current plot

---

At index `1`.

At index `2`.

At index `3`.

**Example 2**

We have `0` at index `0` and `1`.

At index `1`, we cannnot plant the flower because `right` plot(= index `2`) has a flower.

How about index `0`. The `right` plot is okay because it's `0`. For `left` plot, it's out of bounds.

---

⭐️ Points

We can consider out of bounds as `unplanted`.

---

At index `0`

We can apply idea of Example `2` to the last index. The `right` plot of the last index is out of bounds.

More precisely,

---
When current index `0`, `left` plot is always `True`.
When current index is the last index, `right` plot is always `True`.

---

**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Loop through each plot in the flowerbed**:
   - The loop iterates through each plot in the flowerbed.

2. **Check if the current plot and its adjacent plots are empty**:
   - Determine if the left plot and right plot of the current plot are empty. If the current plot is at the edge of the flowerbed, consider the adjacent plot as empty.
   - The condition `left` checks if the left plot is empty.
   - The condition `right` checks if the right plot is empty.

3. **Check if it's possible to plant a flower in the current plot**:
   - If the left plot, right plot, and current plot are all empty, it's possible to plant a flower.
   - If all conditions are met, plant a flower in the current plot by changing its value to 1 and decrement the number of flowers remaining to be planted (`n`).

4. **Check if all flowers have been planted**:
   - After iterating through all plots, check if the number of flowers remaining to be planted (`n`) is less than or equal to 0. If so, return `True`, indicating that all flowers have been successfully planted without violating the adjacency rule. Otherwise, return `False`.

So, the algorithm iterates through each plot in the flowerbed, checks if it's possible to plant a flower in that plot, and updates the flowerbed accordingly. Finally, it returns `True` if all flowers have been successfully planted, and `False` otherwise.

---

**⭐️ Subscribe URL**

---

**[⭐️ Two Sum video is available from here](https://youtu.be/WB2SZ3_QK28)**

**Includes both a solution explanation and the interview-oriented problem-solving approach.**

_Explanation source: [original post](https://leetcode.com/problems/can-place-flowers/solutions/6744148/)_

```python
class Solution0605_CanPlaceFlowers_Approach3:
    def canPlaceFlowers(self, flowerbed: List[int], n: int) -> bool:

        for i in range(len(flowerbed)):
            left = i == 0 or flowerbed[i-1] == 0
            right = i == len(flowerbed) - 1 or flowerbed[i+1] == 0

            if left and right and flowerbed[i] == 0:
                flowerbed[i] = 1
                n -= 1

        return n <= 0
```
