[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2109 — Adding Spaces to a String (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `s` and a **0-indexed** integer array `spaces` that describes the indices in the original string where spaces will be added. Each space should be inserted **before** the character at the given index.

  * For example, given `s = "EnjoyYourCoffee"` and `spaces = [5, 9]`, we place spaces before `'Y'` and `'C'`, which are at indices `5` and `9` respectively. Thus, we obtain `"Enjoy **_Y_** our _**C**_ offee"`.



Return****_the modified string**after** the spaces have been added._

**Example 1:**
    
    
    **Input:** s = "LeetcodeHelpsMeLearn", spaces = [8,13,15]
    **Output:** "Leetcode Helps Me Learn"
    **Explanation:** 
    The indices 8, 13, and 15 correspond to the underlined characters in "Leetcode _**H**_ elps _**M**_ e _**L**_ earn".
    We then place spaces before those characters.
    

**Example 2:**
    
    
    **Input:** s = "icodeinpython", spaces = [1,5,7,9]
    **Output:** "i code in py thon"
    **Explanation:**
    The indices 1, 5, 7, and 9 correspond to the underlined characters in "i _**c**_ ode _**i**_ n _**p**_ y _**t**_ hon".
    We then place spaces before those characters.
    

**Example 3:**
    
    
    **Input:** s = "spacing", spaces = [0,1,2,3,4,5,6]
    **Output:** " s p a c i n g"
    **Explanation:**
    We are also able to place spaces before the first character of the string.
    

**Constraints:**

  * `1 <= s.length <= 3 * 10^5`
  * `s` consists only of lowercase and uppercase English letters.
  * `1 <= spaces.length <= 3 * 10^5`
  * `0 <= spaces[i] <= s.length - 1`
  * All the values of `spaces` are **strictly increasing**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2109_AddingSpacesToAString_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_2109_adding_spaces_to_a_string/Solution2109_AddingSpacesToAString_Approach1_test.py) · [`Solution2109_AddingSpacesToAString_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_2109_adding_spaces_to_a_string/Solution2109_AddingSpacesToAString_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2109_AddingSpacesToAString_Approach1.py`](./Solution2109_AddingSpacesToAString_Approach1.py)

```python
class Solution2109_AddingSpacesToAString_Approach1:
    def addSpaces(self, s: str, spaces: List[int]) -> str:
        # List to store characters (more efficient than string concatenation)
        result = []
        space_index = 0

        for string_index in range(len(s)):
            if (
                space_index < len(spaces)
                and string_index == spaces[space_index]
            ):
                # Insert space at the correct position
                result.append(" ")
                space_index += 1

            # Append the current character
            result.append(s[string_index])

        # Join all characters into final string
        return "".join(result)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2109_AddingSpacesToAString_Approach2.py`](./Solution2109_AddingSpacesToAString_Approach2.py)

```python
class Solution2109_AddingSpacesToAString_Approach2:
    def addSpaces(self, s: str, spaces: List[int]) -> str:
        result = []
        # Pre-allocate approximate space for efficiency
        result = [None] * (len(s) + len(spaces))

        space_index = 0
        string_index = 0

        for char_index in range(len(s)):
            if space_index < len(spaces) and char_index == spaces[space_index]:
                # Insert space at the correct position
                result[string_index] = " "
                string_index += 1
                space_index += 1

            # Append the current character
            result[string_index] = s[char_index]
            string_index += 1

        # Join the list into a string and return only the used portion
        return "".join(result[:string_index])
```
