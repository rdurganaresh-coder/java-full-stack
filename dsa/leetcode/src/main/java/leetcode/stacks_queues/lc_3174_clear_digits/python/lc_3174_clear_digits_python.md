[← Back to Stacks & Queues](../../README.md)

# 🧩 #3174 — Clear Digits (Python)

## 📖 Problem Statement

You are given a string `s`.

Your task is to remove **all** digits by doing this operation repeatedly:

  * Delete the _first_ digit and the **closest** **non-digit** character to its _left_.



Return the resulting string after removing all digits.

**Note** that the operation _cannot_ be performed on a digit that does not have any non-digit character to its left.

**Example 1:**

**Input:** s = "abc"

**Output:** "abc"

**Explanation:**

There is no digit in the string.

**Example 2:**

**Input:** s = "cb34"

**Output:** ""

**Explanation:**

First, we apply the operation on `s[2]`, and `s` becomes `"c4"`.

Then we apply the operation on `s[1]`, and `s` becomes `""`.

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of lowercase English letters and digits.
  * The input is generated such that it is possible to delete all digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3174_ClearDigits_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_3174_clear_digits/Solution3174_ClearDigits_Approach1_test.py) · [`Solution3174_ClearDigits_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_3174_clear_digits/Solution3174_ClearDigits_Approach2_test.py) · [`Solution3174_ClearDigits_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_3174_clear_digits/Solution3174_ClearDigits_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3174_ClearDigits_Approach1.py`](./Solution3174_ClearDigits_Approach1.py)

```python
class Solution3174_ClearDigits_Approach1:
    def clearDigits(self, s: str) -> str:
        s = list(s)
        char_index = 0

        # Until we reach the end of the string
        while char_index < len(s):
            if s[char_index].isdigit():
                # Remove the digit from the string
                del s[char_index]
                # Remove the character to the left of the digit
                del s[char_index - 1]
                # Adjust the index to account for the removed character
                char_index -= 1
            else:
                # Move to the next character if it's not a digit
                char_index += 1
        return "".join(s)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3174_ClearDigits_Approach2.py`](./Solution3174_ClearDigits_Approach2.py)

```python
class Solution3174_ClearDigits_Approach2:
    def clearDigits(self, s: str) -> str:
        # Use a list to store characters for efficient modification
        answer = []

        # Iterate over each character in the input string
        for char in s:
            # If the current character is a digit
            if char.isdigit():
                # Remove the last character
                answer.pop()
            else:
                # If the character is not a digit, add it to the answer list
                answer.append(char)

        # Join the list back into a string before returning
        return "".join(answer)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3174_ClearDigits_Approach3.py`](./Solution3174_ClearDigits_Approach3.py)

```python
class Solution3174_ClearDigits_Approach3:
    def clearDigits(self, s: str) -> str:
        # This variable keeps track of the actual length of the resulting string
        answer_length = 0
        s = list(s)

        # Iterate through each character in the input string
        for char_index in range(len(s)):

            # If the current character is a digit
            if s[char_index].isdigit():
                # Decrement answerLength to remove the last character from the result
                answer_length -= 1
            else:
                # Place the character in the "answer" portion of the string
                s[answer_length] = s[char_index]
                answer_length += 1

        # Resize the string to match the actual length of the answer
        s = s[:answer_length]

        return "".join(s)
```
