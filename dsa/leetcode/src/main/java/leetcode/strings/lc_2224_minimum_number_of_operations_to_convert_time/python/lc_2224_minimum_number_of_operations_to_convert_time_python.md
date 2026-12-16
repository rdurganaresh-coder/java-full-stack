[← Back to Strings](../../README.md)

# 🧩 #2224 — Minimum Number of Operations to Convert Time (Python)

## 📖 Problem Statement

You are given two strings `current` and `correct` representing two **24-hour times**.

24-hour times are formatted as `"HH:MM"`, where `HH` is between `00` and `23`, and `MM` is between `00` and `59`. The earliest 24-hour time is `00:00`, and the latest is `23:59`.

In one operation you can increase the time `current` by `1`, `5`, `15`, or `60` minutes. You can perform this operation **any** number of times.

Return _the**minimum number of operations** needed to convert _`current` _to_`correct`.

**Example 1:**
    
    
    **Input:** current = "02:30", correct = "04:35"
    **Output:** 3
    **Explanation:** We can convert current to correct in 3 operations as follows:
    - Add 60 minutes to current. current becomes "03:30".
    - Add 60 minutes to current. current becomes "04:30".
    - Add 5 minutes to current. current becomes "04:35".
    It can be proven that it is not possible to convert current to correct in fewer than 3 operations.

**Example 2:**
    
    
    **Input:** current = "11:00", correct = "11:01"
    **Output:** 1
    **Explanation:** We only have to add one minute to current, so the minimum number of operations needed is 1.
    

**Constraints:**

  * `current` and `correct` are in the format `"HH:MM"`
  * `current <= correct`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2224_MinimumNumberOfOperationsToConvertTime_test.py`](../../../../../../test/python/strings/lc_2224_minimum_number_of_operations_to_convert_time/Solution2224_MinimumNumberOfOperationsToConvertTime_test.py)

### 🐍 Python 1: leetcodedaybyday - Beats 100% with C++ and Python3 — [`Solution2224_MinimumNumberOfOperationsToConvertTime.py`](./Solution2224_MinimumNumberOfOperationsToConvertTime.py)

#### 📝 Explanation

**Intuition**

The problem requires determining the minimum number of operations needed to convert one time to another. The operations can only add fixed intervals (60, 15, 5, or 1 minute). By leveraging the greedy algorithm, we can maximize the use of larger intervals first to minimize the total operations.

**Approach**

1. **Convert Time to Minutes**:
   - Both the `current` and `correct` times are converted to their total minutes since the start of the day. This simplifies calculations.

2. **Calculate the Difference**:
   - Compute the difference in minutes between `current` and `correct`.

3. **Greedy Algorithm**:
   - Use the largest possible time step (60, 15, 5, or 1) to cover the difference.
   - For each step:
     - Determine how many times the step can fit into the difference.
     - Reduce the difference by the amount covered.
   - Continue until the difference is 0.

4. **Return the Count**:
   - Sum up the operations needed for all steps and return the total.

**Complexity**

- **Time Complexity**:
  - \(O(1)\): The algorithm performs a constant number of calculations, independent of input size.

- **Space Complexity**:
  - \(O(1)\): Uses a fixed amount of space for variables and the steps list.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-convert-time/solutions/6184590/)_

```python
class Solution2224_MinimumNumberOfOperationsToConvertTime:
    def convertTime(self, current: str, correct: str) -> int:
        cur = 60 * int(current[:2]) + int(current[3:])
        target = 60 * int(correct[:2]) + int(correct[3:])
        diff = target - cur
        count = 0
        steps = [60, 15, 5, 1]
        for step in steps:
            count += diff // step
            diff %= step
        return count
```
