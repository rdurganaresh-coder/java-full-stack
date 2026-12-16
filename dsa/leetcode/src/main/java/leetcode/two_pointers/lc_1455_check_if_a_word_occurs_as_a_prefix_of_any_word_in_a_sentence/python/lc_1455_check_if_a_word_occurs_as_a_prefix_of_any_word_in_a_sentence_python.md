[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1455 — Check If a Word Occurs As a Prefix of Any Word in a Sentence (Python)

## 📖 Problem Statement

Given a `sentence` that consists of some words separated by a **single space** , and a `searchWord`, check if `searchWord` is a prefix of any word in `sentence`.

Return _the index of the word in_`sentence` _(**1-indexed**) where _`searchWord` _is a prefix of this word_. If `searchWord` is a prefix of more than one word, return the index of the first word **(minimum index)**. If there is no such word return `-1`.

A **prefix** of a string `s` is any leading contiguous substring of `s`.

**Example 1:**
    
    
    **Input:** sentence = "i love eating burger", searchWord = "burg"
    **Output:** 4
    **Explanation:** "burg" is prefix of "burger" which is the 4th word in the sentence.
    

**Example 2:**
    
    
    **Input:** sentence = "this problem is an easy problem", searchWord = "pro"
    **Output:** 2
    **Explanation:** "pro" is prefix of "problem" which is the 2nd and the 6th word in the sentence, but we return 2 as it's the minimal index.
    

**Example 3:**
    
    
    **Input:** sentence = "i am tired", searchWord = "you"
    **Output:** -1
    **Explanation:** "you" is not a prefix of any word in the sentence.
    

**Constraints:**

  * `1 <= sentence.length <= 100`
  * `1 <= searchWord.length <= 10`
  * `sentence` consists of lowercase English letters and spaces.
  * `searchWord` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence/Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1_test.py) · [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence/Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2_test.py) · [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence/Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1.py`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1.py)

```python
class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1:
    def isPrefixOfWord(self, sentence: str, searchWord: str) -> int:
        # List to store the words from the sentence
        words_list = []
        # String to build the current word
        current_word = ""

        # Iterate through each character in the sentence
        for character in sentence:
            if character != " ":
                # Append the character to the current word
                current_word += character
            else:
                # If we encounter a space, add the current word to the list
                if current_word:
                    words_list.append(current_word)
                    current_word = ""  # Reset the string

        # Add the last word if the sentence doesn't end with a space
        if current_word:
            words_list.append(current_word)

        # Iterate through the list of words to find the prefix match
        for word_index, word in enumerate(words_list):
            if len(word) >= len(searchWord):
                is_match = True
                for char_index in range(len(searchWord)):
                    if word[char_index] != searchWord[char_index]:
                        is_match = False
                        break
                if is_match:
                    return word_index + 1  # Return 1-based index

        return -1  # Return -1 if no match is found
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2.py`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2.py)

```python
class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2:
    def isPrefixOfWord(self, sentence: str, searchWord: str) -> int:
        # Initialize the word position counter
        current_word_position = 1
        # Initialize the current index in the sentence
        current_index = 0
        # Get the length of the sentence
        sentence_length = len(sentence)

        # Loop through the sentence
        while current_index < sentence_length:
            # Skip leading spaces
            while (
                current_index < sentence_length
                and sentence[current_index] == " "
            ):
                current_index += 1
                current_word_position += 1

            # Check if the current word starts with searchWord
            matchCount = 0
            while (
                current_index < sentence_length
                and matchCount < len(searchWord)
                and sentence[current_index] == searchWord[matchCount]
            ):
                current_index += 1
                matchCount += 1

            # If the entire searchWord matches, return the current word position
            if matchCount == len(searchWord):
                return current_word_position

            # Move to the end of the current word
            while (
                current_index < sentence_length
                and sentence[current_index] != " "
            ):
                current_index += 1

        # If no match is found, return -1
        return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3.py`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3.py)

```python
class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3:
    def isPrefixOfWord(self, sentence: str, searchWord: str) -> int:
        # Split the sentence into words
        words = sentence.split()
        # Iterate over the words with their positions (starting from 1)
        for i, word in enumerate(words, 1):
            # Check if the current word starts with the searchWord
            if word[: len(searchWord)] == searchWord:
                # If a match is found, return the current word position
                return i
        # If no match is found, return -1
        return -1
```
