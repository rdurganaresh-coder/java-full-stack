[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #925 — Long Pressed Name (Python)

## 📖 Problem Statement

Your friend is typing his `name` into a keyboard. Sometimes, when typing a character `c`, the key might get _long pressed_ , and the character will be typed 1 or more times.

You examine the `typed` characters of the keyboard. Return `True` if it is possible that it was your friends name, with some characters (possibly none) being long pressed.

**Example 1:**
    
    
    **Input:** name = "alex", typed = "aaleex"
    **Output:** true
    **Explanation:** 'a' and 'e' in 'alex' were long pressed.
    

**Example 2:**
    
    
    **Input:** name = "saeed", typed = "ssaaedd"
    **Output:** false
    **Explanation:** 'e' must have been pressed twice, but it was not in the typed output.
    

**Constraints:**

  * `1 <= name.length, typed.length <= 1000`
  * `name` and `typed` consist of only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0925_LongPressedName_test.py`](../../../../../../test/python/two_pointers/lc_0925_long_pressed_name/Solution0925_LongPressedName_test.py)

### 🐍 Python 1: Two pointers (with explanation) — [`Solution0925_LongPressedName.py`](./Solution0925_LongPressedName.py)

#### 📝 Explanation

**Approach**

1. Use 2 pointers, i for the name and j for the typed string.

2. Check if the current characters of name and typed match.
- If they do, move both pointers forward.
- If the characters do not match, check if the current character in typed is the same as the previous character.
- - If it is not, that means the character was not long pressed, and we return False.

3. After the loop, check if we have gone through the entire name.
- If i = the length of name, it means all characters in name were accounted for in typed, and we return True.
- Otherwise, we return False.

**Example**

name = "alex"
typed = "aaleex"

Initialize pointers: i = 0, j = 0.
1. Compare name[i] (which is 'a') with typed[j] (which is also 'a').
- They match, so increment both pointers: i = 1, j = 1.

2. Compare name[i] (which is 'l') with typed[j] (which is 'a').
- They do not match, but typed[j] is the same as typed[j-1] (both are 'a'), so increment j: j = 2.

3. Compare name[i] (which is 'l') with typed[j] (which is 'l').
- They match, so increment both pointers: i = 2, j = 3.

4. Compare name[i] (which is 'e') with typed[j] (which is 'e').
- They match, so increment both pointers: i = 3, j = 4.

5. Compare name[i] (which is 'x') with typed[j] (which is 'e').
- They do not match, but typed[j] is the same as typed[j-1] (both are 'e'), so increment j: j = 5.

6. Compare name[i] (which is 'x') with typed[j] (which is 'x').
- They match, so increment both pointers: i = 4, j = 6.

7. Now i = the length of name, and we have processed all characters in typed.
- Since all characters in name have been accounted for in typed, the function returns True.

**Complexity**

- Time complexity:
$$O(n)$$, where n is the length of the typed string. This is because of a single loop that iterates through the typed string.

- Space complexity:
$$O(1)$$. The solution uses a constant amount of space for the pointers i and j, and does not use any additional data structures that grow with the input size.

_Explanation source: [original post](https://leetcode.com/problems/long-pressed-name/solutions/6970397/)_

```python
class Solution0925_LongPressedName:
    def isLongPressedName(self, name: str, typed: str) -> bool:
        i, j = 0, 0

        while j < len(typed):
            if i < len(name) and name[i] == typed[j]:
                i += 1
            elif j == 0 or typed[j] != typed[j - 1]:
                return False
            j += 1

        return i == len(name)
```
