[← Back to Strings](../../README.md)

# 🧩 #709 — To Lower Case (Python)

## 📖 Problem Statement

Given a string `s`, return _the string after replacing every uppercase letter with the same lowercase letter_.

**Example 1:**
    
    
    **Input:** s = "Hello"
    **Output:** "hello"
    

**Example 2:**
    
    
    **Input:** s = "here"
    **Output:** "here"
    

**Example 3:**
    
    
    **Input:** s = "LOVELY"
    **Output:** "lovely"
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of printable ASCII characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0709_ToLowerCase_test.py`](../../../../../../test/python/strings/lc_0709_to_lower_case/Solution0709_ToLowerCase_test.py)

### 🐍 Python 1: 🚀Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript — [`Solution0709_ToLowerCase.py`](./Solution0709_ToLowerCase.py)

#### 📝 Explanation

**🧠 Intuition**

We are given a string `s`, and our task is to convert **all uppercase letters to lowercase**.

Example:

---

**⚙️ Approach 1: Built-in Method (Easy Way)**

Most languages provide a built-in function:

This directly converts all uppercase letters to lowercase.

✔ Simple
✔ Clean
✔ Recommended in real-world coding

---

**⚙️ Approach 2: Manual ASCII Conversion (Your Approach)**

**Idea**

Each character has an ASCII value.

Difference:

So:

---

**Algorithm**

1️⃣ Traverse each character of the string

2️⃣ Check if it is uppercase:

3️⃣ Convert it:

4️⃣ Otherwise keep it unchanged

---

**Step-by-Step Example**

Process:

Result:

---

**⏱️ Complexity Analysis**

**Time Complexity**

We traverse the string once.

---

**Space Complexity**

We create a new string.

---

**💻 Code**

---

**✅ Key Idea**

Uppercase letters lie between:

Lowercase letters lie between:

So we convert using:

This allows us to manually convert characters without using built-in functions.

_Explanation source: [original post](https://leetcode.com/problems/to-lower-case/solutions/7658697/)_

```python
class Solution0709_ToLowerCase:
    def toLowerCase(self, s: str) -> str:

        result = ""

        for ch in s:

            if 65 <= ord(ch) <= 90:
                result += chr(ord(ch) + 32)
            else:
                result += ch

        return result
```
