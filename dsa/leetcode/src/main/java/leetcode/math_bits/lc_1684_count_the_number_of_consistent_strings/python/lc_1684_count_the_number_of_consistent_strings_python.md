[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1684 — Count the Number of Consistent Strings (Python)

## 📖 Problem Statement

You are given a string `allowed` consisting of **distinct** characters and an array of strings `words`. A string is **consistent** if all characters in the string appear in the string `allowed`.

Return _the number of**consistent** strings in the array _`words`.

**Example 1:**
    
    
    **Input:** allowed = "ab", words = ["ad","bd","aaab","baa","badab"]
    **Output:** 2
    **Explanation:** Strings "aaab" and "baa" are consistent since they only contain characters 'a' and 'b'.
    

**Example 2:**
    
    
    **Input:** allowed = "abc", words = ["a","b","c","ab","ac","bc","abc"]
    **Output:** 7
    **Explanation:** All strings are consistent.
    

**Example 3:**
    
    
    **Input:** allowed = "cad", words = ["cc","acd","b","ba","bac","bad","ac","d"]
    **Output:** 4
    **Explanation:** Strings "cc", "acd", "ac", and "d" are consistent.
    

**Constraints:**

  * `1 <= words.length <= 10^4`
  * `1 <= allowed.length <=^ 26`
  * `1 <= words[i].length <= 10`
  * The characters in `allowed` are **distinct**.
  * `words[i]` and `allowed` contain only lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1684_CountTheNumberOfConsistentStrings_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1684_count_the_number_of_consistent_strings/Solution1684_CountTheNumberOfConsistentStrings_Approach1_test.py) · [`Solution1684_CountTheNumberOfConsistentStrings_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1684_count_the_number_of_consistent_strings/Solution1684_CountTheNumberOfConsistentStrings_Approach2_test.py) · [`Solution1684_CountTheNumberOfConsistentStrings_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1684_count_the_number_of_consistent_strings/Solution1684_CountTheNumberOfConsistentStrings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1684_CountTheNumberOfConsistentStrings_Approach1.py`](./Solution1684_CountTheNumberOfConsistentStrings_Approach1.py)

```python
class Solution1684_CountTheNumberOfConsistentStrings_Approach1:
    def countConsistentStrings(self, allowed: str, words: List[str]) -> int:
        consistent_count = 0

        # Iterate through each word in the words list
        for word in words:
            is_word_consistent = True

            # Check each character in the current word
            for char in word:
                is_char_allowed = False

                # Check if the current character is in the allowed string
                for allowed_char in allowed:
                    if allowed_char == char:
                        is_char_allowed = True
                        break  # Character found, no need to continue searching

                # If the character is not allowed, mark the word as inconsistent
                if not is_char_allowed:
                    is_word_consistent = False
                    break  # No need to check remaining characters

            # If the word is consistent, increment the count
            if is_word_consistent:
                consistent_count += 1

        return consistent_count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1684_CountTheNumberOfConsistentStrings_Approach2.py`](./Solution1684_CountTheNumberOfConsistentStrings_Approach2.py)

```python
class Solution1684_CountTheNumberOfConsistentStrings_Approach2:
    def countConsistentStrings(self, allowed: str, words: List[str]) -> int:
        # Create a boolean list to mark which characters are allowed
        is_allowed = [False] * 26

        # Mark all characters in 'allowed' as True in the is_allowed list
        for char in allowed:
            is_allowed[ord(char) - ord("a")] = True

        consistent_count = 0

        # Iterate through each word in the words list
        for word in words:
            is_consistent = True

            # Check each character of the current word
            for char in word:
                # If any character is not allowed, mark as inconsistent and break
                if not is_allowed[ord(char) - ord("a")]:
                    is_consistent = False
                    break

            # If the word is consistent, increment the count
            if is_consistent:
                consistent_count += 1

        return consistent_count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1684_CountTheNumberOfConsistentStrings_Approach3.py`](./Solution1684_CountTheNumberOfConsistentStrings_Approach3.py)

```python
class Solution1684_CountTheNumberOfConsistentStrings_Approach3:
    def countConsistentStrings(self, allowed: str, words: List[str]) -> int:
        # Create a set to store the allowed characters
        allowed_chars = set(allowed)

        consistent_count = 0

        # Iterate through each word in the 'words' list
        for word in words:
            # Check if all characters in the word are in allowed_chars
            if all(char in allowed_chars for char in word):
                consistent_count += 1

        # Return the total count of consistent strings
        return consistent_count
```
