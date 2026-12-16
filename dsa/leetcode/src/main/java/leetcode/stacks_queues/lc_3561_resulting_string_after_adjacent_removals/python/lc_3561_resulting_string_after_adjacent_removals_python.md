[← Back to Stacks & Queues](../../README.md)

# 🧩 #3561 — Resulting String After Adjacent Removals (Python)

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters.

You **must** repeatedly perform the following operation while the string `s` has **at least** two **consecutive** characters:

  * Remove the **leftmost** pair of **adjacent** characters in the string that are **consecutive** in the alphabet, in either order (e.g., `'a'` and `'b'`, or `'b'` and `'a'`).
  * Shift the remaining characters to the left to fill the gap.



Return the resulting string after no more operations can be performed.

**Note:** Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

**Example 1:**

**Input:** s = "abc"

**Output:** "c"

**Explanation:**

  * Remove `"ab"` from the string, leaving `"c"` as the remaining string.
  * No further operations are possible. Thus, the resulting string after all possible removals is `"c"`.



**Example 2:**

**Input:** s = "adcb"

**Output:** ""

**Explanation:**

  * Remove `"dc"` from the string, leaving `"ab"` as the remaining string.
  * Remove `"ab"` from the string, leaving `""` as the remaining string.
  * No further operations are possible. Thus, the resulting string after all possible removals is `""`.



**Example 3:**

**Input:** s = "zadb"

**Output:** "db"

**Explanation:**

  * Remove `"za"` from the string, leaving `"db"` as the remaining string.
  * No further operations are possible. Thus, the resulting string after all possible removals is `"db"`.



**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3561_resulting_string_after_adjacent_removals/Solution3561_ResultingStringAfterAdjacentRemovals_Approach1_test.py) · [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3561_resulting_string_after_adjacent_removals/Solution3561_ResultingStringAfterAdjacentRemovals_Approach2_test.py) · [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3561_resulting_string_after_adjacent_removals/Solution3561_ResultingStringAfterAdjacentRemovals_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach1.py`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach1.py)

```python
class Solution3561_ResultingStringAfterAdjacentRemovals_Approach1:
    def resultingString(self, s: str) -> str:
        st = []
        for c in s:
            if st and abs(ord(st[-1]) - ord(c)) in (1, 25):
                st.pop()
            else:
                st.append(c)
        return "".join(st)
```

### 🐍 Python 2: ✅ Don't Start Over, Step Back | No Arithmetic — [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach2.py`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach2.py)

#### 📝 Explanation

Scan from the left, find the first pair, remove it, and scan again from the start. That is correct, but every removal costs a new scan.

**What does one removal change?**

The pair was the leftmost one, so the letters before it contain no pair. After the removal exactly one new couple of letters becomes adjacent: the letter before the pair and the letter after it.

So there is no reason to go back to the start. Step back one letter and continue.

**The left part changes only at its end.**
Everything to the left of the place we read is a line of survivors with no pair in it. The next letter can do only two things to this line: join its end, or remove its last letter together with itself.

Add at the end, remove from the end: that line is a stack.

**Approach**

The stack holds the survivors. For every letter: if the top of the stack is its neighbour, the two make the leftmost pair, so both go and we pop. Otherwise we push the letter.

**Neighbours without arithmetic.**
The table  holds the two neighbours of every letter on the circle. The indices  and  wrap around the alphabet, so "a" gets "z" and "z" gets "a" with no special case.

**No check for an empty stack.**
The stack starts with an empty string. It is nobody's neighbour, so it is never popped, the top always exists, and it adds nothing to the answer.

**Complexity**

**Time** $$O(n)$$ every letter is pushed once and popped at most once.
**Space** $$O(n)$$

-----------
**Bytes Instead of Letters**

The same stack, with the letters as numbers.

_Explanation source: [original post](https://leetcode.com/problems/resulting-string-after-adjacent-removals/solutions/8634603/)_

```python
# the two neighbours of every letter
near = {ch: {ascii_lowercase[i - 1], ascii_lowercase[i - 25]} for i, ch in enumerate(ascii_lowercase)}


class Solution3561_ResultingStringAfterAdjacentRemovals_Approach2:
    def resultingString(self, s: str) -> str:
        stack = ['']
        for ch in s:
            if stack[-1] in near[ch]:
                stack.pop()
            else:
                stack.append(ch)
        return ''.join(stack)
```

### 🐍 Python 3: ✅Simple Stack Simulation| Explanation | Java | C++ | Python |✨ — [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach3.py`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

We are given a string `s` and need to repeatedly remove adjacent **consecutive** characters in the alphabet (e.g., `a` and `b`, `c` and `d`, etc.), in either order.

Importantly, the alphabet is **circular**, so `'a'` and `'z'` are also considered consecutive.

The challenge is to **efficiently simulate** the removal process and update the string after each valid removal.

A natural idea is to simulate this using a **stack-like behavior**:
- As we scan the string, we try to pair each new character with the one most recently added (like the top of a stack).
- If the current and previous characters form a valid adjacent alphabetical pair (either forward or backward, including `'a'` and `'z'`), we remove the previous character (pop from stack).
- Otherwise, we push the current character.

---

**Approach**

<!-- Describe your approach to solving the problem. -->

We simulate the behavior of a stack using a `StringBuilder`. This allows us to:
- **Append** characters efficiently.
- **Remove the last character** efficiently (mimicking popping from a stack).

At each step, we decide whether to remove the last character based on the current one.

---

**Step 1: Initialize a `StringBuilder` to simulate the stack.**

---

**Step 2: Iterate through each character in the input string.**

---

**Step 3: If the stack is not empty, check if the current character forms a consecutive alphabetical pair with the last character.**

---

**Step 4: If the characters are adjacent alphabetically (including 'a' and 'z'), remove the top character.**

- Two characters are considered adjacent if their absolute difference is `1` (e.g., `'a'` and `'b'`) or `25` (e.g., `'a'` and `'z'`).

---

**Step 5: If not adjacent, or stack is empty, push the current character onto the stack.**

---

**Step 6: Return the final string after all operations.**

---

**Time and Space Complexity**

- **Time Complexity**: `O(n)` — Each character is processed at most once (pushed or popped from the stack).
- **Space Complexity**: `O(n)` — In the worst case, the stack holds all characters.
**Upvote to help others tooo...**

_Explanation source: [original post](https://leetcode.com/problems/resulting-string-after-adjacent-removals/solutions/6778459/)_

```python
class Solution3561_ResultingStringAfterAdjacentRemovals_Approach3:
    def resultingString(self, s: str) -> str:
        sb = []

        for ch in s:
            if sb:
                top = sb[-1]
                diff = abs(ord(top) - ord(ch))

                if diff == 1 or diff == 25:
                    sb.pop()
                    continue
            sb.append(ch)

        return ''.join(sb)
```
