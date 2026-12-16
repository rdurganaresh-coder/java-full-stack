[← Back to Stacks & Queues](../../README.md)

# 🧩 #844 — Backspace String Compare (Python)

## 📖 Problem Statement

Given two strings `s` and `t`, return `true` _if they are equal when both are typed into empty text editors_. `'#'` means a backspace character.

Note that after backspacing an empty text, the text will continue empty.

**Example 1:**
    
    
    **Input:** s = "ab#c", t = "ad#c"
    **Output:** true
    **Explanation:** Both s and t become "ac".
    

**Example 2:**
    
    
    **Input:** s = "ab##", t = "c#d#"
    **Output:** true
    **Explanation:** Both s and t become "".
    

**Example 3:**
    
    
    **Input:** s = "a#c", t = "b"
    **Output:** false
    **Explanation:** s becomes "c" while t becomes "b".
    

**Constraints:**

  * `1 <= s.length, t.length <= 200`
  * `s` and `t` only contain lowercase letters and `'#'` characters.



**Follow up:** Can you solve it in `O(n)` time and `O(1)` space?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0844_BackspaceStringCompare_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0844_backspace_string_compare/Solution0844_BackspaceStringCompare_Approach1_test.py) · [`Solution0844_BackspaceStringCompare_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0844_backspace_string_compare/Solution0844_BackspaceStringCompare_Approach2_test.py) · [`Solution0844_BackspaceStringCompare_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0844_backspace_string_compare/Solution0844_BackspaceStringCompare_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0844_BackspaceStringCompare_Approach1.py`](./Solution0844_BackspaceStringCompare_Approach1.py)

```python
class Solution0844_BackspaceStringCompare_Approach1(object):
    def backspaceCompare(self, S, T):
        def build(S):
            ans = []
            for c in S:
                if c != '#':
                    ans.append(c)
                elif ans:
                    ans.pop()
            return "".join(ans)
        return build(S) == build(T)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0844_BackspaceStringCompare_Approach2.py`](./Solution0844_BackspaceStringCompare_Approach2.py)

```python
class Solution0844_BackspaceStringCompare_Approach2(object):
    def backspaceCompare(self, S, T):
        def F(S):
            skip = 0
            for x in reversed(S):
                if x == '#':
                    skip += 1
                elif skip:
                    skip -= 1
                else:
                    yield x

        return all(x == y for x, y in itertools.izip_longest(F(S), F(T)))
```

### 🐍 Python 3: 【Video】Give me 10 minutes - How we think about a solution - Python, JavaScript, Java, C++ — [`Solution0844_BackspaceStringCompare_Approach3.py`](./Solution0844_BackspaceStringCompare_Approach3.py)

#### 📝 Explanation

**Intuition**

Using stack or pointers

---

**Solution Video**

※ I put my son on my lap and recorded a video, so I'm feeling a little rushed. lol Please leave a comment if you have any questions.

■ Timeline of the video
`0:04` Stack solution code
`0:23` Explain key point with O(1) space
`1:12` Consider 4 cases
`3:14` Coding
`7:20` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

Simply, we can solve this question with `stack` like this.

But we can improve space complexity to `O(1)`.

We use `pointers` for s and t but problem is

---

We don't know whether we should keep these characters or not.

---

To solve the problem, my idea is to iterate through both input strings from the end.

---

⭐️ Points

Iterate through the both strings from end. In that case, basically

If we meet alphabets, then we should keep them.
If we meet "#", then next character will be removed.

---

- Consider basic 4 cases

I think there are 4 basic cases we should consider.

---

⭐️ Points

1. The case where the same characters remain in the end
  Example case: `s = "ab#c"` `t = "ad#c"`
  Results: `true`
2. The case where we remove all characters at the same time
  Example case: `s = "ab##"` `t = "c#d#"`
  Results: `true`
3. The case where we remove all characters in one input string first, opposite of case 2
  Example case: `s = "ab#"` `t = "c#d#"`
  Results: `false`
4. The case where different characters remain in the end, opposite of case 1
  Example case: `s = "a#c"` `t = "b"`
  Results: `false`
---

**Algorithm Overview**

- The code is designed to determine whether two strings are equal after applying backspace operations. It compares the two strings character by character after processing the backspace operations.

**Detailed Explanation**

1. Define a function `get_next_valid_char_index` that takes two arguments: `s` (a string) and `end` (an integer representing the index to start from).
   - Initialize `backspace_count` to 0.
   - Start a while loop that runs while `end` is greater than or equal to 0.
   - Within the loop:
     - Check if the character at index `end` in string `s` is a '#' (backspace).
     - If it is a '#', increment `backspace_count`.
     - If `backspace_count` is greater than 0, decrement it to simulate the removal of a character.
     - If neither of the above conditions is met, break out of the loop. This indicates that you've found the next valid character's index.
     - Decrement `end` by 1 in each iteration.

2. Initialize two pointers, `ps` and `pt`, to the last index of strings `s` and `t`, respectively.

3. Enter a while loop that continues as long as `ps` is greater than or equal to 0 or `pt` is greater than or equal to 0. This loop handles the comparison of the processed strings.

4. In each iteration of the loop:
   - Update `ps` using the `get_next_valid_char_index` function for string `s`.
   - Update `pt` using the `get_next_valid_char_index` function for string `t`.

5. After both `ps` and `pt` are updated:
   - If `ps` is less than 0 and `pt` is less than 0, it means both processed strings are empty. In this case, print "aaaaaa" as a debug message (you can remove it) and return `True` as the strings are equivalent after applying backspace operations.

6. If either `ps` or `pt` is less than 0 but not both, it means one of the strings is empty while the other is not. In this case, return `False` as the strings are not equivalent.

7. If neither of the above conditions is met, check if the characters at indices `ps` in string `s` and `pt` in string `t` are not equal. If they are not equal, return `False`.

8. Decrement `ps` and `pt` by 1 to move on to the next character in both strings.

9. Repeat the loop until both strings are fully processed.

10. If none of the conditions for returning `False` are met throughout the loop, it means the strings are equivalent after applying backspace operations, and the function returns `True`.

**Complexity**

- Time complexity: $$O(max(len(s), len(t))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/backspace-string-compare/solutions/4184137/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

■ Timeline of the video
`0:04` 2 Keys to solve this question
`0:18` Explain the first key point
`0:45` Explain the first key point
`1:27` Explain the second key point
`5:44` Coding
`9:39` Time Complexity and Space Complexity

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/parallel-courses-iii/solutions/4180474/video-give-me-10-minutes-how-we-think-about-a-solution/

video

■ Timeline of the video
`0:04` Key point to solve this question
`0:23` Explain the first key point
`1:12` Explain the second key point
`1:39` Demonstrate real algorithms
`6:36` Coding
`10:33` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/backspace-string-compare/solutions/6280021/)_

```python
class Solution0844_BackspaceStringCompare_Approach3:
    def backspaceCompare(self, s: str, t: str) -> bool:

        def remove_characters(s):
            stack = []
            for char in s:
                if char == '#' and stack:
                    stack.pop()
                elif char != '#':
                    stack.append(char)
            return stack

        return remove_characters(s) == remove_characters(t)
```
