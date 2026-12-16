[← Back to Stacks & Queues](../../README.md)

# 🧩 #1111 — Maximum Nesting Depth of Two Valid Parentheses Strings (Python)

## 📖 Problem Statement

A string is a _valid parentheses string_ (denoted VPS) if and only if it consists of `"("` and `")"` characters only, and:

  * It is the empty string, or
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are VPS's, or
  * It can be written as `(A)`, where `A` is a VPS.



We can similarly define the _nesting depth_ `depth(S)` of any VPS `S` as follows:

  * `depth("") = 0`
  * `depth(A + B) = max(depth(A), depth(B))`, where `A` and `B` are VPS's
  * `depth("(" + A + ")") = 1 + depth(A)`, where `A` is a VPS.



For example, `""`, `"()()"`, and `"()(()())"` are VPS's (with nesting depths 0, 1, and 2), and `")("` and `"(()"` are not VPS's.

Given a VPS seq, split it into two disjoint subsequences `A` and `B`, such that `A` and `B` are VPS's (and `A.length + B.length = seq.length`). The subsequences may not necessarily be contiguous.

For example, for the sequence `123456789`, one possible split is:

  * `A = {1, 3, 5, 7, 9}`,

  * `B = {2, 4, 6, 8}`.




This corresponds to the output `[0, 1, 0, 1, 0, 1, 0, 1, 0]` where 0 indicates membership in `A` and 1 indicates membership in `B`.

Now choose **any** such `A` and `B` such that `max(depth(A), depth(B))` is the minimum possible value.

Return an `answer` array (of length `seq.length`) that encodes such a choice of `A` and `B`: `answer[i] = 0` if `seq[i]` is part of `A`, else `answer[i] = 1`. Note that even though multiple answers may exist, you may return any of them.

**Example 1:**
    
    
    **Input:** seq = "(()())"
    **Output:** [0,1,1,1,1,0]
    

**Example 2:**
    
    
    **Input:** seq = "()(())()"
    **Output:** [0,0,0,1,1,0,1,1]
    

**Constraints:**

  * `1 <= seq.size <= 10000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings/Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1_test.py) · [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings/Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2_test.py) · [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings/Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1.py`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1.py)

```python
class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1:
    def maxDepthAfterSplit(self, seq: str) -> List[int]:
        ans = []
        d = 0
        for c in seq:
            if c == "(":
                d += 1
                ans.append(d % 2)
            if c == ")":
                ans.append(d % 2)
                d -= 1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2.py`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2.py)

```python
class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2:
    def maxDepthAfterSplit(self, seq: str) -> List[int]:
        ans = list()
        for i, ch in enumerate(seq):
            if ch == "(":
                ans.append(i % 2)
            else:
                ans.append(1 - i % 2)
            # The above code can also be abbreviated to
            # ans.append((i & 1) ^ (ch == '('))
            # C++ and JavaScript code provide direct shorthand methods.
        return ans
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3.py`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3.py)

#### 📝 Explanation

---

**Approach**

1. Start with `depth = 0`.
2. Traverse the string from left to right.
3. For `'('`:
   - Increase `depth`.
   - Assign `depth % 2` as its group.
4. For `')'`:
   - Assign `depth % 2` first.
   - Then decrease `depth`.
5. This makes matching parentheses go to the same group.
6. Since consecutive nesting levels get different groups, the maximum depth of either group is minimized.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/solutions/8547745/)_

```python
class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3:
    def maxDepthAfterSplit(self, seq: str) -> list[int]:
        ans = [0] * len(seq)
        depth = 0
        for i, ch in enumerate(seq):
            if ch == '(':
                depth += 1
                ans[i] = depth % 2
            else:
                ans[i] = depth % 2
                depth -= 1
        return ans
```
