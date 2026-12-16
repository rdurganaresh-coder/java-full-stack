[← Back to Strings](../../README.md)

# 🧩 #1585 — Check If String Is Transformable With Substring Sort Operations (Python)

## 📖 Problem Statement

Given two strings `s` and `t`, transform string `s` into string `t` using the following operation any number of times:

  * Choose a **non-empty** substring in `s` and sort it in place so the characters are in **ascending order**. 
    * For example, applying the operation on the underlined substring in `"1 _4234_ "` results in `"1 _2344_ "`.



Return `true` if _it is possible to transform`s` into `t`_. Otherwise, return `false`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "84532", t = "34852"
    **Output:** true
    **Explanation:** You can transform s into t using the following sort operations:
    "84 _53_ 2" (from index 2 to 3) -> "84 _35_ 2"
    "_843_ 52" (from index 0 to 2) -> "_348_ 52"
    

**Example 2:**
    
    
    **Input:** s = "34521", t = "23415"
    **Output:** true
    **Explanation:** You can transform s into t using the following sort operations:
    "_3452_ 1" -> "_2345_ 1"
    "234 _51_ " -> "234 _15_ "
    

**Example 3:**
    
    
    **Input:** s = "12345", t = "12435"
    **Output:** false
    

**Constraints:**

  * `s.length == t.length`
  * `1 <= s.length <= 10^5`
  * `s` and `t` consist of only digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach1_test.py`](../../../../../../test/python/strings/lc_1585_check_if_string_is_transformable_with_substring_sort_operation/Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach1_test.py) · [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2_test.py`](../../../../../../test/python/strings/lc_1585_check_if_string_is_transformable_with_substring_sort_operation/Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2_test.py) · [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach3_test.py`](../../../../../../test/python/strings/lc_1585_check_if_string_is_transformable_with_substring_sort_operation/Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach3_test.py)

### 🐍 Python 1: Check If String Is Transformable With Substring Sort Operations. — [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach1.py`](./Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/solutions/8096263/)_

```python
class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach1:
    def isTransformable(self, s: str, t: str) -> bool:
        if sorted(s) != sorted(t): return False # edge case 

        pos = [deque() for _ in range(10)]
        for i, ss in enumerate(s): pos[int(ss)].append(i)

        for tt in t: 
            i = pos[int(tt)].popleft()
            for ii in range(int(tt)): 
                if pos[ii] and pos[ii][0] < i: return False # cannot swap 
        return True
```

### 🐍 Python 2: Python (Simple HashMap) — [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2.py`](./Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/solutions/7531526/)_

```python
class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach2:
    def isTransformable(self, s, t):
        d_s, d_t = Counter(s), Counter(t)

        if d_s != d_t:
            return False

        dict1 = defaultdict(deque)

        for i,x in enumerate(s):
            dict1[int(x)].append(i)

        for x in t:
            idx = dict1[int(x)].popleft()
            for i in range(int(x)):
                if dict1[i] and dict1[i][0] < idx:
                    return False 

        return True
```

### 🐍 Python 3: 1585. Check If String Is Transformable With Substring Sort Operations — [`Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach3.py`](./Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-string-is-transformable-with-substring-sort-operations/solutions/6275100/)_

```python
from collections import defaultdict

class Solution1585_CheckIfStringIsTransformableWithSubstringSortOperations_Approach3:
    def isTransformable(self, s: str, t: str) -> bool:
        digits_positions = defaultdict(list)
        for i in range(len(s)-1, -1, -1):
            digits_positions[int(s[i])].append(i)

        for char in t:
            digit = int(char)
            if not digits_positions[digit]:
                return False
            position = digits_positions[digit].pop()
            for smaller_digit in range(digit):
                if digits_positions[smaller_digit] and digits_positions[smaller_digit][-1] < position:
                    return False
        return True
```
