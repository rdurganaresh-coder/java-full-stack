[← Back to Strings](../../README.md)

# 🧩 #830 — Positions of Large Groups (Python)

## 📖 Problem Statement

In a string `s` of lowercase letters, these letters form consecutive groups of the same character.

For example, a string like `s = "abbxxxxzyy"` has the groups `"a"`, `"bb"`, `"xxxx"`, `"z"`, and `"yy"`.

A group is identified by an interval `[start, end]`, where `start` and `end` denote the start and end indices (inclusive) of the group. In the above example, `"xxxx"` has the interval `[3,6]`.

A group is considered **large** if it has 3 or more characters.

Return  _the intervals of every**large** group sorted in **increasing order by start index**_.

**Example 1:**
    
    
    **Input:** s = "abbxxxxzzy"
    **Output:** [[3,6]]
    **Explanation:** "xxxx" is the only large group with start index 3 and end index 6.
    

**Example 2:**
    
    
    **Input:** s = "abc"
    **Output:** []
    **Explanation:** We have groups "a", "b", and "c", none of which are large groups.
    

**Example 3:**
    
    
    **Input:** s = "abcdddeeeeaabbbcd"
    **Output:** [[3,5],[6,9],[12,14]]
    **Explanation:** The large groups are "ddd", "eeee", and "bbb".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` contains lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0830_PositionsOfLargeGroups_Approach1_test.py`](../../../../../../test/python/strings/lc_0830_positions_of_large_groups/Solution0830_PositionsOfLargeGroups_Approach1_test.py) · [`Solution0830_PositionsOfLargeGroups_Approach2_test.py`](../../../../../../test/python/strings/lc_0830_positions_of_large_groups/Solution0830_PositionsOfLargeGroups_Approach2_test.py) · [`Solution0830_PositionsOfLargeGroups_Approach3_test.py`](../../../../../../test/python/strings/lc_0830_positions_of_large_groups/Solution0830_PositionsOfLargeGroups_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0830_PositionsOfLargeGroups_Approach1.py`](./Solution0830_PositionsOfLargeGroups_Approach1.py)

```python
class Solution0830_PositionsOfLargeGroups_Approach1(object):
    def largeGroupPositions(self, S):
        ans = []
        i = 0 # The start of each group
        for j in xrange(len(S)):
            if j == len(S) - 1 or S[j] != S[j+1]:
                # Here, [i, j] represents a group.
                if j-i+1 >= 3:
                    ans.append([i, j])
                i = j+1
        return ans
```

### 🐍 Python 2: STACK | EASY | 100% | PYTHON3 | JS | C | C++ — [`Solution0830_PositionsOfLargeGroups_Approach2.py`](./Solution0830_PositionsOfLargeGroups_Approach2.py)

#### 📝 Explanation

**Intuition**

Use __stack__ to track the same chracters.
Use stack's length to find correct left index.
For example, `left_index` = `right_index - stack.length`

**Approach**

1. Stack tracks the same characters in a row. Whenever a different character is met the stack is flushed.
2. If a new character is met, check the if `stack.length >= 3` if so, add indexes to the answer array.
3. The right index is `i` the the left index is `i-stack.length`

**Special case**

When the `s` ends with `aa` or `aaa` you must add a special character to `s` so the condition `if s[i] != stack[-1]` would be True.

**Complexity**

- Time complexity: `O(n)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(n)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/positions-of-large-groups/solutions/7539812/)_

```python
class Solution0830_PositionsOfLargeGroups_Approach2:
    def largeGroupPositions(self, s: str) -> List[List[int]]:
        ans = []
        stack = [s[0]]
        s += "$"

        for i in range(1, len(s)):
            if s[i] != stack[-1] :
                if len(stack) >= 3:
                    ans.append([i-len(stack), i-1])

                stack = []

            stack.append(s[i])

        return ans
```

### 🐍 Python 3: !! 100% Solution | Classy and Simple !! — [`Solution0830_PositionsOfLargeGroups_Approach3.py`](./Solution0830_PositionsOfLargeGroups_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to find groups of the same character that are 3 or more in a row.
So we can scan the string from left to right, keep track of the current character and its count, and record the start and end indices whenever we find a “large group.”

**Approach**

Step 1: Set up helpers
	•	res = [] → the list to store your big groups.
	•	word = '' → keeps track of the current letter you’re counting.
	•	num = 0 → remembers the start index of the current group.
	•	count = 1 → how many times the current letter repeats.

⸻

Step 2: Walk through the string

Go letter by letter (for i in range(len(s))):
	1.	New letter? (s[i] != word)
	•	That means the old group ended.
	•	If the old group was big (count > 2) → save it: [num, i-1]
	•	Start a new group:
	•	word = s[i] → the new letter
	•	num = i → new start index
	•	count = 1 → reset count
	2.	Same letter? (s[i] == word)
	•	Just increase count += 1

⸻

Step 3: Handle the last group

After the loop, the last group might also be big.
	•	Check if count > 2 → save [num, len(s)-1]

_Explanation source: [original post](https://leetcode.com/problems/positions-of-large-groups/solutions/7211865/)_

```python
class Solution0830_PositionsOfLargeGroups_Approach3:
    def largeGroupPositions(self, s: str) -> List[List[int]]:
        res = []
        word = ''
        leng = len(s)
        num = 0
        count = 1

        for i in range(leng):
            if s[i] != word:
                if count > 2:
                    res.append([num, i-1])
                word = s[i]
                num = i
                count = 1
            else:
                count += 1

        if count != 1 and count > 2:
            res.append([num, leng-1])

        return res
```
