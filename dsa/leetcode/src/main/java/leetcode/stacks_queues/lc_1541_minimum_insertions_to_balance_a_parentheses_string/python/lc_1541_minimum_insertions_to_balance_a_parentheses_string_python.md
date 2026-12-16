[← Back to Stacks & Queues](../../README.md)

# 🧩 #1541 — Minimum Insertions to Balance a Parentheses String (Python)

## 📖 Problem Statement

You are given a parentheses string `s` containing only the characters `'('` and `')'`. A parentheses string is **balanced** if it can be formed using the following rules:

  * The empty string is balanced.
  * If `A` is balanced, then `'('` \+ `A` \+ `'))'` is balanced.
  * If `A` and `B` are balanced, then their concatenation is balanced.



In other words, every left parenthesis `'('` must have a corresponding pair of two consecutive right parentheses `'))'` that comes after it, and every right parenthesis must belong to exactly one such matching pair.

For example, `"())"`, `"())(())))"` and `"(())())))"` are balanced, while `")()"`, `"()))"` and `"(()))"` are not balanced.

You can insert the characters `'('` and `')'` at any position of the string to balance it if needed.

Return the **minimum** number of insertions needed to make `s` balanced.

**Example 1:**

**Input:** s = "(()))"

**Output:** 1

**Explanation:**

The second `'('` is matched with two consecutive `')'`, but the first `'('` has only one matching `')'`. We need to insert one more `')'` at the end to make the string `"(())))"`, which is balanced.

**Example 2:**

**Input:** s = "())"

**Output:** 0

**Explanation:**

The string is already balanced because its `'('` is followed by two consecutive `')'`, and both right parentheses belong to that matching pair.

**Example 3:**

**Input:** s = "))())("

**Output:** 3

**Explanation:**

Insert `'('` at the beginning to match the first `'))'`, and insert `'))'` at the end to match the last `'('`. Three insertions are needed in total.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of `'('` and `')'` only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1541_minimum_insertions_to_balance_a_parentheses_string/Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1_test.py) · [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1541_minimum_insertions_to_balance_a_parentheses_string/Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2_test.py) · [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1541_minimum_insertions_to_balance_a_parentheses_string/Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1.py`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1.py)

```python
class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1:
    def minInsertions(self, s: str) -> int:
        length = len(s)
        insertions = left_count = index = 0

        while index < length:
            if s[index] == "(":
                left_count += 1
                index += 1
            else:
                if left_count > 0:
                    left_count -= 1
                else:
                    insertions += 1
                if index < length - 1 and s[index + 1] == ")":
                    index += 2
                else:
                    insertions += 1
                    index += 1

        insertions += left_count * 2
        return insertions
```

### 🐍 Python 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2.py`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2.py)

#### 📝 Explanation

---

**Approach**

1. Use two counters: `ans` for insertions and `x` for unmatched `'('`.
2. Traverse the string:
   - If the current character is `'('`, increment `x`.
   - If it is `')'`, check the next character:
     - If the next character is also `')'`, skip it and treat them as a pair.
     - Otherwise, increment `ans` to insert the missing `')'`.
   - If `x == 0`, insert a missing `'('` and increment `ans`. Otherwise, decrement `x`.
3. After the loop, each unmatched `'('` needs two `')'`, so add `2 * x` to `ans`.
4. Return `ans`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/solutions/8563518/)_

```python
class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2:
    def minInsertions(self, s: str) -> int:
        ans = x = 0
        i, n = 0, len(s)
        while i < n:
            if s[i] == '(':
                x += 1
            else:
                if i < n - 1 and s[i + 1] == ')':
                    i += 1
                else:
                    ans += 1
                if x == 0:
                    ans += 1
                else:
                    x -= 1
            i += 1
        ans += x << 1
        return ans
```

### 🐍 Python 3: [Using Stack🔥] | Beginner Friendly Explanation🚀 | Java, Python3, C++, JavaScript — [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3.py`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to make a given string of parentheses **balanced** by inserting the minimum number of characters.
- A valid **balanced** sequence consists of pairs `"()"` or `"()))"`.
- We use a **stack** to track open parentheses `'('` and count the required insertions.

Key Observations:
1. Each `'('` requires exactly **two** `')'` to balance it.
2. If a `')'` is found:
   - If another `')'` follows, it's already a valid `"))"` pair.
   - If **not**, we need **one extra `')'`** to form a valid pair.
3. If an **unmatched `'('`** remains, it requires **two `')'`** to balance.

**Approach**

1. **Iterate through the string**:
   - If `'('` is found, **push it to stack**.
   - If `')'` is found:
     - If it has another `')'` after it → **Pair is valid** (move `i++`).
     - If it **does not** → **One more `')'` is needed** (increment `count`).
2. If stack has unmatched `'('`, each needs **two `')'`** to balance.

**Complexity**

- **Time Complexity:** $$O(n)$$ (single pass through `s`).
- **Space Complexity:** $$O(n)$$ (stack usage in worst case).

_Explanation source: [original post](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/solutions/6573854/)_

```python
class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3:
    def minInsertions(self, s: str) -> int:
        stack = []
        count = 0
        i = 0

        while i < len(s):
            if s[i] == '(':
                stack.append('(')
            else:
                if not stack:
                    if i != len(s) - 1 and s[i + 1] == ')':
                        count += 1
                        i += 1  # Skip next ')'
                    else:
                        count += 2
                else:
                    if i != len(s) - 1 and s[i + 1] == ')':
                        stack.pop()
                        i += 1
                    else:
                        count += 1
                        stack.pop()
            i += 1

        return count + len(stack) * 2  # Each unmatched '(' needs two ')'
```
