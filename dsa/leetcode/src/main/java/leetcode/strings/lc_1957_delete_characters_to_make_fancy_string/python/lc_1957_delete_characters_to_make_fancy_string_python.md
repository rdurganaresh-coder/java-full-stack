[← Back to Strings](../../README.md)

# 🧩 #1957 — Delete Characters to Make Fancy String (Python)

## 📖 Problem Statement

A **fancy string** is a string where no **three** **consecutive** characters are equal.

Given a string `s`, delete the **minimum** possible number of characters from `s` to make it **fancy**.

Return _the final string after the deletion_. It can be shown that the answer will always be **unique**.

**Example 1:**
    
    
    **Input:** s = "le _e_ etcode"
    **Output:** "leetcode"
    **Explanation:**
    Remove an 'e' from the first group of 'e's to create "leetcode".
    No three consecutive characters are equal, so return "leetcode".
    

**Example 2:**
    
    
    **Input:** s = "_a_ aab _aa_ aa"
    **Output:** "aabaa"
    **Explanation:**
    Remove an 'a' from the first group of 'a's to create "aabaaaa".
    Remove two 'a's from the second group of 'a's to create "aabaa".
    No three consecutive characters are equal, so return "aabaa".
    

**Example 3:**
    
    
    **Input:** s = "aab"
    **Output:** "aab"
    **Explanation:** No three consecutive characters are equal, so return "aab".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1957_DeleteCharactersToMakeFancyString_Approach1_test.py`](../../../../../../test/python/strings/lc_1957_delete_characters_to_make_fancy_string/Solution1957_DeleteCharactersToMakeFancyString_Approach1_test.py) · [`Solution1957_DeleteCharactersToMakeFancyString_Approach2_test.py`](../../../../../../test/python/strings/lc_1957_delete_characters_to_make_fancy_string/Solution1957_DeleteCharactersToMakeFancyString_Approach2_test.py) · [`Solution1957_DeleteCharactersToMakeFancyString_Approach3_test.py`](../../../../../../test/python/strings/lc_1957_delete_characters_to_make_fancy_string/Solution1957_DeleteCharactersToMakeFancyString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1957_DeleteCharactersToMakeFancyString_Approach1.py`](./Solution1957_DeleteCharactersToMakeFancyString_Approach1.py)

```python
class Solution1957_DeleteCharactersToMakeFancyString_Approach1:
    def makeFancyString(self, s: str) -> str:

        prev = s[0]
        frequency = 1
        ans = s[0]

        for i in range(1, len(s)):
            if s[i] == prev:
                # If the current character is equal to the previous character, increment the
                # frequency.
                frequency += 1
            else:
                # Otherwise, we can restart the frequency counter with 1, and store the current
                # character's value in prev.
                prev = s[i]
                frequency = 1

            # If the frequency counter has value less than 3, add the character to the
            # answer string.
            if frequency < 3:
                ans += s[i]

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1957_DeleteCharactersToMakeFancyString_Approach2.py`](./Solution1957_DeleteCharactersToMakeFancyString_Approach2.py)

```python
class Solution1957_DeleteCharactersToMakeFancyString_Approach2:
    def makeFancyString(self, s: str) -> str:
        # If size of string is less than 3, return it.
        if len(s) < 3:
            return s

        # Convert the string to a list for mutability.
        s_list = list(s)
        j = 2

        # Iterate through the string from index 2.
        for i in range(2, len(s)):
            # If the current character is not equal to the previously inserted
            # two characters, then we can add it to the result.
            if s_list[i] != s_list[j - 1] or s_list[i] != s_list[j - 2]:
                s_list[j] = s_list[i]
                j += 1

        # Resize the list to the number of valid characters and join it back into a string.
        return "".join(s_list[:j])
```

### 🐍 Python 3: 📉 Fancy String in O(N) Time — The Simplest Greedy Power Move — [`Solution1957_DeleteCharactersToMakeFancyString_Approach3.py`](./Solution1957_DeleteCharactersToMakeFancyString_Approach3.py)

#### 📝 Explanation

**🧩 Problem Breakdown – What Are We Solving?**

You're given a string s, and your task is to delete the fewest number of characters so that no character appears 3 times in a row.

**👉 In short: "No three consecutive letters should be the same."**

✅ Allowed: "aab", "abb", "cc"

❌ Not Allowed: "aaa", "bbbb", "eeeff"

Return the resulting fancy string, which is guaranteed to be unique after deletion.

**🧠 Core Insight – When to Delete?**

If you are iterating through each character, you only need to look back at the previous two characters in your result so far.

If both previous characters are the same as the current one → skip it (to avoid three in a row).

Otherwise → keep it.

You don’t need to go back further or check the whole string again — this local pattern check is enough!

**📊 Example Walkthrough**

**Example 1**

**Example 2**

**🔍 Why This Works?**

The key idea is that no fancy string can have 3+ repeated chars in a row. So:

2 same characters are fine → keep both.

When a third same character comes → we must skip it.

We greedily include only when safe, and this gives us the longest fancy string with minimal deletions.

**🧮 Complexity Analysis**

One pass through the string with appends — extremely efficient!

**✅ 3 Key Takeaways**

1. Look only at last 2 characters – this localized check is the magic trick.

2. Greedy skipping ensures minimum deletions and max length.

3. Runs in linear time and space, making it scalable for long strings.

If this kitten can stand up for my code, maybe you can too 🧡

_Explanation source: [original post](https://leetcode.com/problems/delete-characters-to-make-fancy-string/solutions/6984272/)_

```python
class Solution1957_DeleteCharactersToMakeFancyString_Approach3:
    def makeFancyString(self, s: str) -> str:
        result = []
        for c in s:
            if len(result) >= 2 and result[-1] == c and result[-2] == c:
                continue
            result.append(c)
        return ''.join(result)
```
