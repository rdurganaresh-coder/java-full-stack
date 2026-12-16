[← Back to Binary Search](../../README.md)

# 🧩 #1894 — Find the Student that Will Replace the Chalk (Python)

## 📖 Problem Statement

There are `n` students in a class numbered from `0` to `n - 1`. The teacher will give each student a problem starting with the student number `0`, then the student number `1`, and so on until the teacher reaches the student number `n - 1`. After that, the teacher will restart the process, starting with the student number `0` again.

You are given a **0-indexed** integer array `chalk` and an integer `k`. There are initially `k` pieces of chalk. When the student number `i` is given a problem to solve, they will use `chalk[i]` pieces of chalk to solve that problem. However, if the current number of chalk pieces is **strictly less** than `chalk[i]`, then the student number `i` will be asked to **replace** the chalk.

Return _the**index** of the student that will **replace** the chalk pieces_.

**Example 1:**
    
    
    **Input:** chalk = [5,1,5], k = 22
    **Output:** 0
    **Explanation:** The students go in turns as follows:
    - Student number 0 uses 5 chalk, so k = 17.
    - Student number 1 uses 1 chalk, so k = 16.
    - Student number 2 uses 5 chalk, so k = 11.
    - Student number 0 uses 5 chalk, so k = 6.
    - Student number 1 uses 1 chalk, so k = 5.
    - Student number 2 uses 5 chalk, so k = 0.
    Student number 0 does not have enough chalk, so they will have to replace it.

**Example 2:**
    
    
    **Input:** chalk = [3,4,1,2], k = 25
    **Output:** 1
    **Explanation:** The students go in turns as follows:
    - Student number 0 uses 3 chalk so k = 22.
    - Student number 1 uses 4 chalk so k = 18.
    - Student number 2 uses 1 chalk so k = 17.
    - Student number 3 uses 2 chalk so k = 15.
    - Student number 0 uses 3 chalk so k = 12.
    - Student number 1 uses 4 chalk so k = 8.
    - Student number 2 uses 1 chalk so k = 7.
    - Student number 3 uses 2 chalk so k = 5.
    - Student number 0 uses 3 chalk so k = 2.
    Student number 1 does not have enough chalk, so they will have to replace it.
    

**Constraints:**

  * `chalk.length == n`
  * `1 <= n <= 10^5`
  * `1 <= chalk[i] <= 10^5`
  * `1 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1894_find_the_student_that_will_replace_the_chalk/Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach1_test.py) · [`Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1894_find_the_student_that_will_replace_the_chalk/Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach1.py`](./Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach1.py)

```python
class Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach1:
    def chalkReplacer(self, chalk: List[int], k: int) -> int:
        # Find the sum of all elements.
        sum_chalk = 0
        for i in range(len(chalk)):
            sum_chalk += chalk[i]
            if sum_chalk > k:
                break
        # Find modulo of k with sum.
        k = k % sum_chalk
        for i in range(len(chalk)):
            if k < chalk[i]:
                return i
            k -= chalk[i]
        return 0
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2.py`](./Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2.py)

```python
class Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2:
    def chalkReplacer(self, chalk: List[int], k: int) -> int:
        n = len(chalk)

        prefix_sum = [0] * n
        prefix_sum[0] = chalk[0]
        for i in range(1, n):
            prefix_sum[i] = prefix_sum[i - 1] + chalk[i]

        sum_chalk = prefix_sum[n - 1]
        remaining_chalk = k % sum_chalk

        return self.__binary_search(prefix_sum, remaining_chalk)

    def __binary_search(self, arr, tar):
        low = 0
        high = len(arr) - 1

        while low < high:
            mid = low + (high - low) // 2

            if arr[mid] <= tar:
                low = mid + 1
            else:
                high = mid

        return high
```
