[← Back to Strings](../../README.md)

# 🧩 #1678 — Goal Parser Interpretation (Python)

## 📖 Problem Statement

You own a **Goal Parser** that can interpret a string `command`. The `command` consists of an alphabet of `"G"`, `"()"` and/or `"(al)"` in some order. The Goal Parser will interpret `"G"` as the string `"G"`, `"()"` as the string `"o"`, and `"(al)"` as the string `"al"`. The interpreted strings are then concatenated in the original order.

Given the string `command`, return _the**Goal Parser** 's interpretation of _`command`.

**Example 1:**
    
    
    **Input:** command = "G()(al)"
    **Output:** "Goal"
    **Explanation:** The Goal Parser interprets the command as follows:
    G -> G
    () -> o
    (al) -> al
    The final concatenated result is "Goal".
    

**Example 2:**
    
    
    **Input:** command = "G()()()()(al)"
    **Output:** "Gooooal"
    

**Example 3:**
    
    
    **Input:** command = "(al)G(al)()()G"
    **Output:** "alGalooG"
    

**Constraints:**

  * `1 <= command.length <= 100`
  * `command` consists of `"G"`, `"()"`, and/or `"(al)"` in some order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1678_GoalParserInterpretation_test.py`](../../../../../../test/python/strings/lc_1678_goal_parser_interpretation/Solution1678_GoalParserInterpretation_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 97% | Easy to Understand 💡 | Efficient ⚡ — [`Solution1678_GoalParserInterpretation.py`](./Solution1678_GoalParserInterpretation.py)

#### 📝 Explanation

**Intuition**

This problem asks us to parse a command string and interpret specific patterns: "G" stays as "G", "()" becomes "o", and "(al)" becomes "al". We need to scan through the string, recognize these patterns, and build the interpreted result. The key is identifying when we encounter parentheses and determining what they contain.

**Approach**

We'll use a character-by-character scanning strategy:
1. **Sequential processing**: Iterate through each character in the command
2. **Pattern detection**: Identify special patterns () and (al) based on current and next characters
3. **Empty parentheses**: When we see "()" convert it to "o"
4. **Skip mechanism**: Track parentheses to avoid adding them to output
5. **Regular characters**: Add 'G', 'a', and 'l' directly when not part of parentheses
6. **Result building**: Accumulate interpreted characters into final string

This approach handles pattern recognition while managing state to skip unwanted parentheses characters.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the command string, as we process each character once.

- Space complexity: $$O(n)$$
  We build a result string that's at most the same length as the input.

**Code (My Initial Approach)**

_Explanation source: [original post](https://leetcode.com/problems/goal-parser-interpretation/solutions/7250202/)_

```python
class Solution1678_GoalParserInterpretation:
    def interpret(self, command: str) -> str:
        s = ""
        b = ""
        for i in range(len(command)):
            if command[i] == "(" and command[i+1] == ")":
                s += "o"
            elif command[i] == "(" :
                b += "("
            elif command[i] == ")":
                b += ")"
            else:
                s += command[i]
        return s
```
