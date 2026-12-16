[← Back to Stacks & Queues](../../README.md)

# 🧩 #2116 — Check if a Parentheses String Can Be Valid (Python)

## 📖 Problem Statement

A parentheses string is a **non-empty** string consisting only of `'('` and `')'`. It is valid if **any** of the following conditions is **true** :

  * It is `()`.
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are valid parentheses strings.
  * It can be written as `(A)`, where `A` is a valid parentheses string.



You are given a parentheses string `s` and a string `locked`, both of length `n`. `locked` is a binary string consisting only of `'0'`s and `'1'`s. For **each** index `i` of `locked`,

  * If `locked[i]` is `'1'`, you **cannot** change `s[i]`.
  * But if `locked[i]` is `'0'`, you **can** change `s[i]` to either `'('` or `')'`.



Return `true` _if you can make`s` a valid parentheses string_. Otherwise, return `false`.

**Example 1:**

![](../java/images/lc_2116_check_if_a_parentheses_string_can_be_valid_img1.png)
    
    
    **Input:** s = "))()))", locked = "010100"
    **Output:** true
    **Explanation:** locked[1] == '1' and locked[3] == '1', so we cannot change s[1] or s[3].
    We change s[0] and s[4] to '(' while leaving s[2] and s[5] unchanged to make s valid.

**Example 2:**
    
    
    **Input:** s = "()()", locked = "0000"
    **Output:** true
    **Explanation:** We do not need to make any changes because s is already valid.
    

**Example 3:**
    
    
    **Input:** s = ")", locked = "0"
    **Output:** false
    **Explanation:** locked permits us to change s[0]. 
    Changing s[0] to either '(' or ')' will not make s valid.
    

**Example 4:**
    
    
    **Input:** s = "(((())(((())", locked = "111111010111"
    **Output:** true
    **Explanation:** locked permits us to change s[6] and s[8]. 
    We change s[6] and s[8] to ')' to make s valid.
    

**Constraints:**

  * `n == s.length == locked.length`
  * `1 <= n <= 10^5`
  * `s[i]` is either `'('` or `')'`.
  * `locked[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2116_check_if_a_parentheses_string_can_be_valid/Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1_test.py) · [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2116_check_if_a_parentheses_string_can_be_valid/Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2_test.py) · [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2116_check_if_a_parentheses_string_can_be_valid/Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1.py`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1.py)

```python
class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1:
    def canBeValid(self, s, locked):
        length = len(s)

        # If length of string is odd, return false.
        if length % 2 == 1:
            return False

        open_brackets = []
        unlocked = []

        # Iterate through the string to handle '(' and ')'
        for i in range(length):
            if locked[i] == "0":
                unlocked.append(i)
            elif s[i] == "(":
                open_brackets.append(i)
            elif s[i] == ")":
                if open_brackets:
                    open_brackets.pop()
                elif unlocked:
                    unlocked.pop()
                else:
                    return False

        # Match remaining open brackets and the unlocked characters
        while open_brackets and unlocked and open_brackets[-1] < unlocked[-1]:
            open_brackets.pop()
            unlocked.pop()

        if open_brackets:
            return False

        return True
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2.py`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2.py)

```python
class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2:
    def canBeValid(self, s: str, locked: str) -> bool:
        length = len(s)
        # If length of string is odd, return false.
        if length % 2 == 1:
            return False
        open_brackets = 0
        unlocked_count = 0
        # Iterate through the string to handle '(' and ')'.
        for i in range(length):
            if locked[i] == "0":
                unlocked_count += 1
            elif s[i] == "(":
                open_brackets += 1
            elif s[i] == ")":
                if open_brackets > 0:
                    open_brackets -= 1
                elif unlocked_count > 0:
                    unlocked_count -= 1
                else:
                    return False

        # Match remaining open brackets with unlocked characters.
        balance_count = 0
        for i in range(length - 1, -1, -1):
            if locked[i] == "0":
                balance_count -= 1
                unlocked_count -= 1
            elif s[i] == "(":
                balance_count += 1
                open_brackets -= 1
            elif s[i] == ")":
                balance_count -= 1
            if balance_count > 0:
                return False

        if open_brackets > 0:
            return False

        return True
```

### 🐍 Python 3: ✅🔥Simple Balance -> 2 Methods Detailed Solution  — [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3.py`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

The problem involves determining if a string of parentheses (`s`) can be rearranged into a valid format using unlocked positions. A valid string must satisfy:
- Every `)` has a matching `(` before it.
- The total count of `(` and `)` is balanced.

Key observation:
Unlocked positions (`locked[i] == '0'`) can act as either `(` or `)`, which provides flexibility. This flexibility can be managed using stacks to track indices of open parentheses and unlocked positions.
**13 Jan Solution [Leetcode](https://leetcode.com/problems/minimum-length-of-string-after-operations/solutions/6271294/simple-even-odd-count-detailed-explanation/)**

---

**🚀 Approach 1**

**Step 1: Handle Odd-Length Strings**

- A valid parentheses string must have an even length. If `s.length()` is odd, immediately return `false`.

**Step 2: Traverse String and Use Stacks**

- Use two stacks:
  - `openIndices` to store indices of locked `(`.
  - `unlockedIndices` to store indices of unlocked positions (`locked[i] == '0'`).
- For every character:
  - If it’s unlocked, push its index to `unlockedIndices`.
  - If it’s `(`, push its index to `openIndices`.
  - If it’s `)`, try to match it:
    - First, use any available `(` from `openIndices`.
    - If `openIndices` is empty, use an unlocked position from `unlockedIndices`.
    - If both are empty, return `false` (unmatched `)`).

**Step 3: Match Remaining Open Parentheses with Unlocked Positions**

- After the traversal, there might still be unmatched `(` in `openIndices`.
- Use available indices from `unlockedIndices` to match them.
- Ensure the indices of unlocked positions come **after** the open parentheses they match.

**Step 4: Final Check**

- If `openIndices` is empty after matching, return `true`; otherwise, return `false`.

---
**⏱️ Complexity**

- **Time Complexity**:
  $$O(n)$$ — Single traversal of the string and stack operations are $O(1)$.

- **Space Complexity**:
  $$O(n)$$ — Stacks store indices of unmatched parentheses or unlocked positions.

**Approach 2**

1. **Check from left to right**:
   - Traverse the string, treating every `(` and unlocked position (`0`) as potential open brackets.
   - If the number of close brackets `)` exceeds the available open brackets, the string cannot be valid.

2. **Check from right to left**:
   - Traverse the string in reverse, treating every `)` and unlocked position (`0`) as potential close brackets.
   - If the number of open brackets `(` exceeds the available close brackets, the string cannot be valid.

3. If both passes succeed, it means the flexible positions can accommodate the required parentheses to balance the string.

**Complexity**

- **Time complexity**:
  $$O(n)$$ - Each pass (left-to-right and right-to-left) processes the string in linear time.

- **Space complexity**:
  $$O(1)$$ - No additional space is used other than a few integer counters.
**[Telegram](https://t.me/leetmath)**

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/solutions/6267067/)_

```python
class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3:
    def canBeValid(self, s: str, locked: str) -> bool:
        stringLength = len(s)

        if stringLength % 2 == 1:
            return False

        openIndices = []
        unlockedIndices = []

        for i in range(stringLength):
            if locked[i] == '0':
                unlockedIndices.append(i)
            elif s[i] == '(':
                openIndices.append(i)
            elif s[i] == ')':
                if openIndices:
                    openIndices.pop()
                elif unlockedIndices:
                    unlockedIndices.pop()
                else:
                    return False

        while openIndices and unlockedIndices and openIndices[-1] < unlockedIndices[-1]:
            openIndices.pop()
            unlockedIndices.pop()

        if not openIndices and unlockedIndices:
            return len(unlockedIndices) % 2 == 0

        return not openIndices
```
