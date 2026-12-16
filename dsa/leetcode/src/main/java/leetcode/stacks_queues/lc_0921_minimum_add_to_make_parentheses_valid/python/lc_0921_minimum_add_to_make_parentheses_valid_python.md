[← Back to Stacks & Queues](../../README.md)

# 🧩 #921 — Minimum Add to Make Parentheses Valid (Python)

## 📖 Problem Statement

A parentheses string is valid if and only if:

  * It is the empty string,
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are valid strings, or
  * It can be written as `(A)`, where `A` is a valid string.



You are given a parentheses string `s`. In one move, you can insert a parenthesis at any position of the string.

  * For example, if `s = "()))"`, you can insert an opening parenthesis to be `"(**(**)))"` or a closing parenthesis to be `"())**)**)"`.



Return _the minimum number of moves required to make_`s` _valid_.

**Example 1:**
    
    
    **Input:** s = "())"
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** s = "((("
    **Output:** 3
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'('` or `')'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0921_MinimumAddToMakeParenthesesValid_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0921_minimum_add_to_make_parentheses_valid/Solution0921_MinimumAddToMakeParenthesesValid_Approach1_test.py) · [`Solution0921_MinimumAddToMakeParenthesesValid_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0921_minimum_add_to_make_parentheses_valid/Solution0921_MinimumAddToMakeParenthesesValid_Approach2_test.py) · [`Solution0921_MinimumAddToMakeParenthesesValid_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0921_minimum_add_to_make_parentheses_valid/Solution0921_MinimumAddToMakeParenthesesValid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0921_MinimumAddToMakeParenthesesValid_Approach1.py`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach1.py)

```python
class Solution0921_MinimumAddToMakeParenthesesValid_Approach1:
    def minAddToMakeValid(self, s: str) -> int:
        open_brackets = 0
        min_adds_required = 0

        for c in s:
            if c == "(":
                open_brackets += 1
            else:
                if open_brackets > 0:
                    open_brackets -= 1
                else:
                    min_adds_required += 1

        # Add the remaining open brackets as closing brackets would be required.
        return min_adds_required + open_brackets
```

### 🐍 Python 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0921_MinimumAddToMakeParenthesesValid_Approach2.py`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach2.py)

#### 📝 Explanation

---

**Approach**

1. Keep two counters:
   - `open` → unmatched `(`.
   - `add` → insertions needed so far.

2. Go through the string once:
   - If the character is `(`, increase `open`.
   - If it is `)`:
     - If `open > 0`, match it with an existing `(` and decrease `open`.
     - Otherwise, no `(` is available, so add one insertion to `add`.

3. After the loop:
   - Any remaining `open` values are unmatched `(`.
   - Each one needs a `)`, so return `add + open`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/solutions/8558121/)_

```python
class Solution0921_MinimumAddToMakeParenthesesValid_Approach2:
    def minAddToMakeValid(self, s: str) -> int:
        open = 0
        add = 0
        for c in s:
            if c == '(':
                open += 1
            else:
                if open > 0:
                    open -= 1
                else:
                    add += 1
        return add + open
```

### 🐍 Python 3: ✅ Every Bracket Needs a Partner | Branchless | 1 Line | Beats 100% — [`Solution0921_MinimumAddToMakeParenthesesValid_Approach3.py`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach3.py)

#### 📝 Explanation

**Approach 1: Straightforward**

**Intuition**

Scan left to right and pair each  with an earlier unmatched . Only two kinds of brackets stay unpaired:
- a  with no  before it to close, which needs an inserted ;
- a  that is still open at the end, which needs an inserted .

The answer is the sum of the two.

**Approach**

Keep two counters:
- :  waiting to be closed;
- :  we had to insert for a unmatched .

For each character:
1. : one more is waiting, so .
2.  and something is waiting: close it, so .
3.  and nothing is waiting: we must insert a , so .

At the end, each still-open  needs a , so return .

Example :  opens,  closes it, the next  has nothing to close (), and the last  stays open (). The answer is .

**Complexity**

- Time complexity: $O(n)$.
- Space complexity: $O(1)$.

**Approach 2: Walk the Stairs | Branchless**

Picture the running balance ( for ,  for ) as a path:

- its **lowest point** dips below  by the number of unmatched , which is ;
- from that lowest point to the end, it climbs by the number of  that never close, which is .

Total: $(-\text{lowest}) + (\text{end} - \text{lowest}) = \text{end} - 2 \cdot \text{lowest}$.

**1 Line**

We can wrap the same formula with

Same formula; stores the walk, so $O(n)$ space.

Thanks to [@StefanPochmann](https://leetcode.com/u/StefanPochmann/) for the `" (".find` trick!

_Explanation source: [original post](https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/solutions/8558398/)_

```python
class Solution0921_MinimumAddToMakeParenthesesValid_Approach3:
    def minAddToMakeValid(self, s: str) -> int:
        opened = added = 0
        for ch in s:
            if ch == "(":
                opened += 1
            elif opened:  # close a pending "("
                opened -= 1
            else:  # ")" with nothing to close -> add a "("
                added += 1
        return added + opened  # still-open "(" need a ")" each
```
