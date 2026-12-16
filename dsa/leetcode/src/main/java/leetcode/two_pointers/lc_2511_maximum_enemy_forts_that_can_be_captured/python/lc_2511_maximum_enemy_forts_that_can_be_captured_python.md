[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2511 — Maximum Enemy Forts That Can Be Captured (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `forts` of length `n` representing the positions of several forts. `forts[i]` can be `-1`, `0`, or `1` where:

  * `-1` represents there is **no fort** at the `i^th` position.
  * `0` indicates there is an **enemy** fort at the `i^th` position.
  * `1` indicates the fort at the `i^th` the position is under your command.



Now you have decided to move your army from one of your forts at position `i` to an empty position `j` such that:

  * `0 <= i, j <= n - 1`
  * The army travels over enemy forts **only**. Formally, for all `k` where `min(i,j) < k < max(i,j)`, `forts[k] == 0.`



While moving the army, all the enemy forts that come in the way are **captured**.

Return _the**maximum** number of enemy forts that can be captured_. In case it is **impossible** to move your army, or you do not have any fort under your command, return `0` _._

**Example 1:**
    
    
    **Input:** forts = [1,0,0,-1,0,0,0,0,1]
    **Output:** 4
    **Explanation:**
    - Moving the army from position 0 to position 3 captures 2 enemy forts, at 1 and 2.
    - Moving the army from position 8 to position 3 captures 4 enemy forts.
    Since 4 is the maximum number of enemy forts that can be captured, we return 4.
    

**Example 2:**
    
    
    **Input:** forts = [0,0,1,-1]
    **Output:** 0
    **Explanation:** Since no enemy fort can be captured, 0 is returned.
    

**Constraints:**

  * `1 <= forts.length <= 1000`
  * `-1 <= forts[i] <= 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2511_maximum_enemy_forts_that_can_be_captured/Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1_test.py) · [`Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2511_maximum_enemy_forts_that_can_be_captured/Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach2_test.py)

### 🐍 Python 1: Two Pointers Approach | Beats 100% | Easy to Understand 🔥🔥🔥 — [`Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1.py`](./Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1.py)

#### 📝 Explanation

**💡Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We're scanning a line of forts to find opposing pairs (your fort vs enemy fort), and counting how many empty forts (0s) are between them. We keep track of the maximum stretch where a capture can happen.

**🧠Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize count to track the max number of forts captured.

1. Use two pointers:

    - left tracks the last non-zero fort seen.

    - right scans forward to find the next fort.

1. If forts[left] and forts[right] are opposite types (1 and -1), calculate the number of zeros between and update count.

1. Always update left = right when a non-zero is found.

1. Return the maximum count.

**🕒Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**🔥Two Pointers**

_Explanation source: [original post](https://leetcode.com/problems/maximum-enemy-forts-that-can-be-captured/solutions/6663057/)_

```python
class Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach1:
    def captureForts(self, forts: List[int]) -> int:
        count = 0
        left = 0
        for right in range(len(forts)):
            if forts[right] != 0:
                if (forts[left] == 1 and forts[right] == -1) or (forts[left] == -1 and forts[right] ==1):
                    count = max(count, right - left - 1)
                left = right
        return count
```

### 🐍 Python 2: leetcodedaybyday - Beats 100% with C++ and Beats 100% with Python3 — [`Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach2.py`](./Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires finding the **maximum number of enemy forts** that can be captured between two **opposite forts** (`1` and `-1`).
A fort at position `i` can only be captured if:
1. There is a **starting fort** (`1` or `-1`).
2. There is an **ending fort** (`-1` or `1`).
3. All forts in between are **empty (`0`)**.

To efficiently solve this, we use a **two-pointer approach** to scan the array and calculate the maximum distance between two opposite forts.

---

**Approach**

1. **Initialize Two Pointers:**
   - `left` → Tracks the last position where a **fort (`1` or `-1`)** was found.
   - `right` → Iterates through the list.

2. **Scan the Array:**
   - When `forts[right]` is `1` or `-1`:
     - If `forts[left]` and `forts[right]` are **opposite forts**, compute the number of captured forts as `right - left - 1`.
     - Update `maxCapture` with the highest value.
     - Move `left` to `right` to track the new fort.

3. **Continue Iteration Until the End of the Array.**

---

**Complexity**

- **Time Complexity:**
  - **O(n)** → We traverse the array once using two pointers.

- **Space Complexity:**
  - **O(1)** → Uses only integer variables for tracking values.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-enemy-forts-that-can-be-captured/solutions/6372454/)_

```python
class Solution2511_MaximumEnemyFortsThatCanBeCaptured_Approach2:
    def captureForts(self, forts: List[int]) -> int:
        left, right = 0, 0
        maxCapture = 0
        n = len(forts)
        while right < n:
            if forts[right] == 1 or forts[right] == -1:
                if (forts[left] == 1 and forts[right] == -1) or (forts[left] == -1 and forts[right] == 1):
                    diff = right - left - 1
                    maxCapture = max(maxCapture, diff)
                left = right
            right += 1
        return maxCapture
```
