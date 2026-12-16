[← Back to Backtracking](../../README.md)

# 🧩 #1849 — Splitting a String Into Descending Consecutive Values (Python)

## 📖 Problem Statement

You are given a string `s` that consists of only digits.

Check if we can split `s` into **two or more non-empty substrings** such that the **numerical values** of the substrings are in **descending order** and the **difference** between numerical values of every two **adjacent** **substrings** is equal to `1`.

  * For example, the string `s = "0090089"` can be split into `["0090", "089"]` with numerical values `[90,89]`. The values are in descending order and adjacent values differ by `1`, so this way is valid.
  * Another example, the string `s = "001"` can be split into `["0", "01"]`, `["00", "1"]`, or `["0", "0", "1"]`. However all the ways are invalid because they have numerical values `[0,1]`, `[0,1]`, and `[0,0,1]` respectively, all of which are not in descending order.



Return `true` _if it is possible to split_ `s`​​​​​​ _as described above_ _, or_`false` _otherwise._

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "1234"
    **Output:** false
    **Explanation:** There is no valid way to split s.
    

**Example 2:**
    
    
    **Input:** s = "050043"
    **Output:** true
    **Explanation:** s can be split into ["05", "004", "3"] with numerical values [5,4,3].
    The values are in descending order with adjacent values differing by 1.
    

**Example 3:**
    
    
    **Input:** s = "9080701"
    **Output:** false
    **Explanation:** There is no valid way to split s.
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `s` only consists of digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach1_test.py`](../../../../../../test/python/backtracking/lc_1849_splitting_a_string_into_descending_consecutive_values/Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach1_test.py) · [`Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2_test.py`](../../../../../../test/python/backtracking/lc_1849_splitting_a_string_into_descending_consecutive_values/Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2_test.py)

### 🐍 Python 1: In python time complexity O(n) and Space complexity O(1) — [`Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach1.py`](./Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach1.py)

#### 📝 Explanation

**Intuition**

I initially approached this problem by thinking of it as a list, where solving a question in O(n) is often feasible. Recognizing that substrings can be treated like subarrays, I applied the same logic, allowing me to proceed with an efficient approach.

**Approach**

Instead of generating new substrings repeatedly, I used a two-pointer technique to manipulate indices directly, optimizing the process and reducing unnecessary computations. To ensure efficiency, I tracked the start and end of potential splits using multiple pointers (e, i, j), while also maintaining a reference (z) to minimize redundant backtracking.

I started by modifying the string (s += "0") to handle edge cases smoothly. As I iterated through the string, I extracted two numbers (num1 and num2) dynamically and checked whether they formed a valid consecutive sequence (num1 - num2 == 1). If a valid split was found, I advanced the pointers accordingly; otherwise, I adjusted the search range efficiently to avoid unnecessary recomputation. Special cases like single-digit numbers or "0" were handled upfront to prevent unnecessary processing. Finally, if the sequence was successfully validated (k == 1), the function returned True; otherwise, it returned False

**Complexity**

- Time complexity:
O(n)

Explanation:
The time complexity of this solution is O(n), where n is the length of the input string. Initially, the string is modified with s += "0", which is an O(1) operation, and variables are initialized in constant time. The conversion h = int(s) takes O(n) in the worst case, but since it is performed only once, it does not significantly impact the overall complexity. The main computation occurs inside the while loop, which ensures that the pointers e, i, j progress through the string efficiently. Although integer conversions like int(s[e:i+1]) and int(s[i+1:j+1]) occur, they are performed in a controlled manner without redundant recomputation. The key optimization is that each character in the string is processed at most a few times, preventing unnecessary backtracking. Additionally, the use of z helps store the last valid split point, minimizing excessive revisits. Since the loop ensures a single pass over the string with controlled pointer movements, the worst-case time complexity remains O(n), making this approach efficient and well-optimized.

- Space complexity:
O(1)

Explanation:
The space complexity of this solution is O(1), meaning it uses a constant amount of extra space regardless of the input size. The algorithm only utilizes a fixed number of integer variables (e, i, j, k, z, h), which occupy a constant amount of memory. While the solution performs substring operations (int(s[e:i+1]), int(s[i+1:j+1])), these conversions do not create new data structures or consume additional space beyond the existing input. The input string s is modified with s += "0", but this only adds a single character, which does not impact asymptotic space complexity. Since no additional arrays, lists, or recursive calls are used, the space usage remains independent of the input size. Therefore, the overall space complexity is O(1), making this solution highly space-efficient.

_Explanation source: [original post](https://leetcode.com/problems/splitting-a-string-into-descending-consecutive-values/solutions/6586795/)_

```python
class Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach1:
    def splitString(self, s: str) -> bool:
        s += "0"
        n = len(s)
        e, i, j, k, z = 0, 0, 1, 0, 0
        h = int(s)

        if n == 2 or h == 0:
            return False

        while j < n - 1:
            num1 = int(s[e:i + 1])
            num2 = int(s[i + 1:j + 1])

            k = num1 - num2
            if num1 == 0 and num2 == 0:
                k = 1

            if k == 1:
                if e == 0:
                    z = i
                e, i, j = i + 1, j, j + 1
            elif k > 1 and j != n - 2:
                j += 1
            else:
                e, i, z, j = 0, z + 1, z + 1, z + 2

        if k==1:
            return True
        else:
            return False
```

### 🐍 Python 2: NeetCode Python — [`Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2.py`](./Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2.py)

```python
class Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach2:
    def splitString(self, s: str) -> bool:
        
        def dfs(index, prev):
            if index == len(s):
                return True
        
            for j in range(index, len(s)):
                val = int(s[index:j+1])
                if val + 1 == prev and dfs(j+1, val):
                    return True
            return False
    
        for i in range(len(s) - 1):
            val = int(s[:i + 1])
            if dfs(i+1, val): return True
                
        return False
```
