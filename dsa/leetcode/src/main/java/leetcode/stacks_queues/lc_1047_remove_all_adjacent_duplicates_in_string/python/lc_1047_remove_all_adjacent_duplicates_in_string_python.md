[← Back to Stacks & Queues](../../README.md)

# 🧩 #1047 — Remove All Adjacent Duplicates In String (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters. A **duplicate removal** consists of choosing two **adjacent** and **equal** letters and removing them.

We repeatedly make **duplicate removals** on `s` until we no longer can.

Return _the final string after all such duplicate removals have been made_. It can be proven that the answer is **unique**.

**Example 1:**
    
    
    **Input:** s = "abbaca"
    **Output:** "ca"
    **Explanation:** 
    For example, in "abbaca" we could remove "bb" since the letters are adjacent and equal, and this is the only possible move.  The result of this move is that the string is "aaca", of which only "aa" is possible, so the final string is "ca".
    

**Example 2:**
    
    
    **Input:** s = "azxxzy"
    **Output:** "ay"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1047_RemoveAllAdjacentDuplicatesInString_test.py`](../../../../../../test/python/stacks_queues/lc_1047_remove_all_adjacent_duplicates_in_string/Solution1047_RemoveAllAdjacentDuplicatesInString_test.py)

### 🐍 Python 1: Remove Adjacent Duplicates in O(n) Time Using This One Stack Trick! — [`Solution1047_RemoveAllAdjacentDuplicatesInString.py`](./Solution1047_RemoveAllAdjacentDuplicatesInString.py)

#### 📝 Explanation

**🧼 Problem: Remove All Adjacent Duplicates In String (LeetCode 1047)**

**🧱 Step 1: Initialize a Stack**

We use a stack to simulate the process of removing adjacent duplicates.
This helps us efficiently track and remove characters that appear consecutively.

**🔁 Step 2: Traverse the String**

For each character in the input string:
- If the stack is not empty and the top of the stack is equal to the current character:
    - We pop the top — removing the adjacent duplicate.
- Else:
    - We push the current character onto the stack.

Since each character is **pushed at most once and popped at most once**,
this process runs in **O(n) time**, where *n* is the length of the string.

**🧵 Step 3: Reconstruct the Result**

At the end, the stack contains all the characters **with duplicates removed**.
We join the stack into a final string and return it.

**📦 Space Complexity**

We use a stack that can store up to all characters in the worst case (no duplicates),
so the **space complexity is O(n)**.

---

_Explanation source: [original post](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/solutions/6839427/)_

```python
class Solution1047_RemoveAllAdjacentDuplicatesInString:
    def removeDuplicates(self, s: str) -> str:
        stack = []
        for char in s:
            if stack and stack[-1]==char:
                stack.pop()
            else:
                stack.append(char)
        return "".join(stack)
```
