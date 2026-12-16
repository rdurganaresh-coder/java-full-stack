[← Back to Stacks & Queues](../../README.md)

# 🧩 #394 — Decode String (Python)

## 📖 Problem Statement

Given an encoded string, return its decoded string.

The encoding rule is: `k[encoded_string]`, where the `encoded_string` inside the square brackets is being repeated exactly `k` times. Note that `k` is guaranteed to be a positive integer.

You may assume that the input string is always valid; there are no extra white spaces, square brackets are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and that digits are only for those repeat numbers, `k`. For example, there will not be input like `3a` or `2[4]`.

The test cases are generated so that the length of the output will never exceed `10^5`.

**Example 1:**
    
    
    **Input:** s = "3[a]2[bc]"
    **Output:** "aaabcbc"
    

**Example 2:**
    
    
    **Input:** s = "3[a2[c]]"
    **Output:** "accaccacc"
    

**Example 3:**
    
    
    **Input:** s = "2[abc]3[cd]ef"
    **Output:** "abcabccdcdcdef"
    

**Constraints:**

  * `1 <= s.length <= 30`
  * `s` consists of lowercase English letters, digits, and square brackets `'[]'`.
  * `s` is guaranteed to be **a valid** input.
  * All the integers in `s` are in the range `[1, 300]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0394_DecodeString_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0394_decode_string/Solution0394_DecodeString_Approach1_test.py) · [`Solution0394_DecodeString_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0394_decode_string/Solution0394_DecodeString_Approach2_test.py) · [`Solution0394_DecodeString_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0394_decode_string/Solution0394_DecodeString_Approach3_test.py)

### 🐍 Python 1: Recursive Decode DFS | Complete Guide | Multiple Languages | Beat 100% ✔️ — [`Solution0394_DecodeString_Approach1.py`](./Solution0394_DecodeString_Approach1.py)

#### 📝 Explanation

<!-- # 🎯 Decode String Problem - The Ultimate Guide

Hey there! Let's break down this awesome string decoding problem step by step. It's like unwrapping nested gift boxes! 🎁 -->

**What's This Problem About?**

We’re given a string encoded with the following rules:
- A number `k` followed by `[...]` means repeat the substring inside the brackets `k` times.
- Input is always valid and may contain nested patterns.

We need to decode strings that look like `3[a]2[bc]` into `aaabcbc`. Think of it as:
- Numbers tell us "how many times to repeat"
- Square brackets contain "what to repeat"
- We can have nested brackets (boxes inside boxes!)

**Strategy**

We're going to use **recursion** - it's perfect for nested structures. Here's the approach:

**Visual Flow Chart**

**Examples Cases**

**Example 1: `"3[a]2[bc]"`**

**Example 2: `"3[a2[c]]"` (The Nested One!)**

**Test Cases Walkthrough**

Let's test our logic with different scenarios:

**Test Case 1: Simple**

**Test Case 2: Multiple segments**

**Test Case 3: Mixed with regular chars**

**Test Case 4: Deep nesting**

**Key Insights**

1. **Recursion is Perfect**: Each `[...]` is like a subproblem
2. **Index by Reference**: We pass `i` by reference so all recursive calls share the same position
3. **State Management**: Each recursive level has its own `result` and `num`
4. **Natural Parsing**: We process characters one by one, making decisions based on what we see

<!-- ## 🔧 The Code (With Human-Like Comments!)

 -->

**Why this solution?**

- **Time Complexity**: $$O(n)$$ where n is the final decoded length
- **Space Complexity**: $$O(n)$$ for recursion stack and result string
- **Elegant**: Handles nesting naturally with recursion
- **Clean**: Each level only worries about its own scope

<!-- The beauty is in how recursion naturally handles the nested structure - each `[...]` becomes its own little world that gets resolved and passed back up! 🚀 -->

_Explanation source: [original post](https://leetcode.com/problems/decode-string/solutions/7175313/)_

```python
class Solution0394_DecodeString_Approach1:
    def decodeString(self, s: str) -> str:
        self.i = 0
        return self.decode(s)
    def decode(self, s: str) -> str:
        res, num = "", 0
        while self.i < len(s):
            c = s[self.i]
            if c.isdigit():
                num = num * 10 + int(c)
                self.i += 1
            elif c == '[':
                self.i += 1
                inner = self.decode(s)
                res += inner * num
                num = 0
            elif c == ']':
                self.i += 1
                return res
            else:
                res += c
                self.i += 1
        return res
```

### 🐍 Python 2: 🛑 STOP using Recursion! | 🎬 Animated 2-Stack Explanation | Easy to Understand | C++/ Java/ Py/ JS — [`Solution0394_DecodeString_Approach2.py`](./Solution0394_DecodeString_Approach2.py)

#### 📝 Explanation

**Intuition**

When we see brackets nested inside brackets (like `3[a2[c]]`), we have to pause what we are currently decoding, solve the inner bracket, and then resume. This "pause and resume" behavior is the exact definition of a **Stack**!

By keeping track of our multipliers in one stack and our partial string pieces in another, we can perfectly unravel the string from the inside out, just like opening a set of Russian nesting dolls.

**Approach**

1. **Initialize the Trackers:** We use two stacks: `intStack` (to remember how many times to repeat) and `strStack` (to hold characters and open brackets). We also keep a `currNum` tracker.
2. **Read the String Character by Character:**
    * **If it's a Number:** Numbers can be multiple digits (like `12`), so we build `currNum` digit by digit using `currNum = (currNum * 10) + digit`.
    * **If it's an Open Bracket `[`:** This signals that we are going a level deeper. We save our current state by pushing `currNum` into the `intStack` and `[` into the `strStack`. We then reset `currNum = 0` for the next level.
    * **If it's a Letter:** We just push it straight into our `strStack`.
    * **If it's a Close Bracket `]`:** It's time to unpack the current level! We keep popping from `strStack` until we hit the matching `[`. This gives us the string we need to multiply. We pop the multiplier from `intStack`, repeat our string that many times, and push the combined result *back* onto the `strStack`.
3. **Assemble the Answer:** Once the loop ends, the `strStack` holds our final expanded pieces. We pop everything and stick it together!

**Example - Animation**

**Example - 1**

**Input**: s = "3[a]2[bc]"
**Output**: "aaabcbc"

**Example - 2**

**Input**: s = "3[a2[c]]"
**Output**: "accaccacc"

**Complexity**

- Time complexity:
$$O(\text{Length of Output})$$
We touch each character in the initial string exactly once, but generating the repeated strings takes time proportional to the final output size.

- Space complexity:
$$O(\text{Length of Output})$$
In the worst case (e.g., `3[a]`), our `strStack` and temporary string builders hold data that scales with the final decoded string.

**Common Pitfalls & FAQs**

This problem is notorious for a few very specific edge cases that trip up almost everyone on their first attempt. Here is a breakdown of the most common mistakes and how to avoid them.

**1. The "Prepend" Concept (Avoiding `reverse()`)**

Because a stack is **LIFO** (Last-In, First-Out), popping characters out of it will naturally reverse their original order.

Imagine pushing `a`, then `b`, then `c`. When you pop them, they come out as `c`, `b`, `a`.
* **The Append Trap:** If you do `temp += popped_char`, your string becomes `"cba"`. You then have to run a `reverse()` function to fix it back to `"abc"`.
* **The Prepend Fix:** Instead of appending to the end, you add the popped character to the *front* of your temporary string: `temp = popped_char + temp`.
    * *Pop 1:* `temp = "c" + ""` ➔ `"c"`
    * *Pop 2:* `temp = "b" + "c"` ➔ `"bc"`
    * *Pop 3:* `temp = "a" + "bc"` ➔ `"abc"`

By prepending, the string perfectly rebuilds itself in the correct order organically—no `reverse()` needed!

---

**2. The Multi-Digit Trap (ASCII & Double Digits)**

It is incredibly tempting to see a number in the string and just do `intStack.push(x)`. This causes two massive bugs:
1.  **The ASCII Bug:** `x` is a `char`. If `x` is `'3'`, pushing it to an integer stack pushes its ASCII value (`51`), meaning your code will try to repeat the string 51 times! You must convert it using `(x - '0')`.
2.  **The Double-Digit Bug:** Test cases like `12[a]` will break your code if you process digit-by-digit. Your stack will get a `1` and then a `2`, instead of a `12`.

**The Solution:** Build the number dynamically.

**Hey, If you liked the explanation, an upvote would be highly appreciated :)**

_Explanation source: [original post](https://leetcode.com/problems/decode-string/solutions/8384845/)_

```python
class Solution0394_DecodeString_Approach2:
    def decodeString(self, s: str) -> str:
        if not s: return s

        currNum = 0
        intStack = []
        strStack = []

        for x in s:
            if x.isdigit():
                currNum = (currNum * 10) + int(x)
            else:
                if x == '[':
                    intStack.append(currNum)
                    currNum = 0
                    strStack.append(x)
                elif x == ']':
                    temp = ""
                    while strStack and strStack[-1] != "[":
                        temp = strStack.pop() + temp
                    strStack.pop() # Remove "["

                    num = intStack.pop()
                    # Multiply and push back
                    strStack.append(temp * num)
                else:
                    strStack.append(x)

        ans = ""
        while strStack:
            ans = strStack.pop() + ans

        return ans
```

### 🐍 Python 3: NeetCode Python — [`Solution0394_DecodeString_Approach3.py`](./Solution0394_DecodeString_Approach3.py)

```python
class Solution0394_DecodeString_Approach3:
    def decodeString(self, s: str) -> str:
        stack = []

        for char in s:
            if char is not "]":
                stack.append(char)
            else:
                sub_str = ""
                while stack[-1] is not "[":
                    sub_str = stack.pop() + sub_str
                stack.pop()

                multiplier = ""
                while stack and stack[-1].isdigit():
                    multiplier = stack.pop() + multiplier

                stack.append(int(multiplier) * sub_str)

        return "".join(stack)
```
