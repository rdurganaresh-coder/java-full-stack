[← Back to Strings](../../README.md)

# 🧩 #3582 — Generate Tag for Video Caption (Python)

## 📖 Problem Statement

You are given a string `caption` representing the caption for a video.

The following actions must be performed **in order** to generate a **valid tag** for the video:

  1. **Combine all words** in the string into a single _camelCase string_ prefixed with `'#'`. A _camelCase string_ is one where the first letter of all words _except_ the first one is capitalized. All characters after the first character in **each** word must be lowercase.

  2. **Remove** all characters that are not an English letter, **except** the first `'#'`.

  3. **Truncate** the result to a maximum of 100 characters.




Return the **tag** after performing the actions on `caption`.

**Example 1:**

**Input:** caption = "Leetcode daily streak achieved"

**Output:** "#leetcodeDailyStreakAchieved"

**Explanation:**

The first letter for all words except `"leetcode"` should be capitalized.

**Example 2:**

**Input:** caption = "can I Go There"

**Output:** "#canIGoThere"

**Explanation:**

The first letter for all words except `"can"` should be capitalized.

**Example 3:**

**Input:** caption = "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"

**Output:** "#hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"

**Explanation:**

Since the first word has length 101, we need to truncate the last two letters from the word.

**Constraints:**

  * `1 <= caption.length <= 150`
  * `caption` consists only of English letters and `' '`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3582_GenerateTagForVideoCaption_Approach1_test.py`](../../../../../../test/python/strings/lc_3582_generate_tag_for_video_caption/Solution3582_GenerateTagForVideoCaption_Approach1_test.py) · [`Solution3582_GenerateTagForVideoCaption_Approach2_test.py`](../../../../../../test/python/strings/lc_3582_generate_tag_for_video_caption/Solution3582_GenerateTagForVideoCaption_Approach2_test.py) · [`Solution3582_GenerateTagForVideoCaption_Approach3_test.py`](../../../../../../test/python/strings/lc_3582_generate_tag_for_video_caption/Solution3582_GenerateTagForVideoCaption_Approach3_test.py)

### 🐍 Python 1: ✅ C++ | Beats 100% | Clean & Simple | CamelCase Tag Generator — [`Solution3582_GenerateTagForVideoCaption_Approach1.py`](./Solution3582_GenerateTagForVideoCaption_Approach1.py)

#### 📝 Explanation

**Intuition**

We’re asked to convert a given video caption into a valid hashtag string that follows camelCase formatting, preserves only alphabetic characters, is prefixed with #, and truncated to a length of at most 100 characters.

Goal:-

Correctly identify words.
Handle non-alphabetic characters.
Apply camelCase only to valid words.
Ensure prefix and length constraints.

**Approach**

1. Iterate through the string character by character.

2. Split the string into words using space as a delimiter.

3. Filter each word to remove non-alphabetic characters.

4. Convert the first word to all lowercase, and all subsequent words to camelCase (First letter capital, rest lowercase).

5. Concatenate all processed words, prefix with `#`.

6. Truncate the result if it exceeds 100 characters.
**Time and Space Complexity**

**Time Complexity**

$O(n)$ where `n` is the length of the input string — each character is processed once.

**Space Complexity**

$O(n)$ for storing the intermediate words and `result` string.

**DROP AN UPVOTE IF IT HELPED! :)**

_Explanation source: [original post](https://leetcode.com/problems/generate-tag-for-video-caption/solutions/6844740/)_

```python
class Solution3582_GenerateTagForVideoCaption_Approach1:
    def generateTag(self, s: str) -> str:
        result = "#"
        words = s.split()
        first_word = True

        for word in words:
            filtered = ''.join(c.lower() for c in word if c.isalpha())
            if not filtered:
                continue
            if first_word:
                result += filtered
                first_word = False
            else:
                result += filtered.capitalize()

        return result[:100]
```

### 🐍 Python 2: Beats 100% || Very Easy Solution || Beginner Friendly — [`Solution3582_GenerateTagForVideoCaption_Approach2.py`](./Solution3582_GenerateTagForVideoCaption_Approach2.py)

#### 📝 Explanation

**Intuition**

The goal is to convert a caption into a tag that starts with #, similar to hashtags or camelCase formatting. The first word starts with a lowercase letter, and every following word starts with an uppercase letter. The tag is cut off at 100 characters.

**Approach**

1. Trim the caption to remove leading/trailing spaces.
2. If the caption is empty, return "#".
3. Split the caption into words.
4. Convert the first word to all lowercase, but keep the first letter lowercase explicitly and add "#" in front.
5. Convert the rest of the words with the first letter uppercase and the rest lowercase.
6. Join everything together and trim to 100 characters.

**Complexity**

- Time complexity:
O(n*n) — where n is the total number of characters in the caption.

- Space complexity:
O(n) — storing intermediate words and the final result.

_Explanation source: [original post](https://leetcode.com/problems/generate-tag-for-video-caption/solutions/6845630/)_

```python
class Solution3582_GenerateTagForVideoCaption_Approach2:
    def generateTag(self, caption: str) -> str:
        if (caption.strip() == ""):
            return "#"

        res = ""
        arr = caption.split()

        first_word = arr[0].lower() # converting complete first word as lower

        # Modifying First Word
        res = "#" + first_word

        #Modifying rest words
        for i in range(1,len(arr)):
            res += arr[i][0].upper() + arr[i][1:].lower()
        return res[:100]
```

### 🐍 Python 3: Python3 || 3 lines,  title() and lower() || T/S: 99% / 97% — [`Solution3582_GenerateTagForVideoCaption_Approach3.py`](./Solution3582_GenerateTagForVideoCaption_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/generate-tag-for-video-caption/submissions/1664576074/](https://leetcode.com/problems/generate-tag-for-video-caption/submissions/1664576074/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/generate-tag-for-video-caption/solutions/6845005/)_

```python
class Solution3582_GenerateTagForVideoCaption_Approach3:
    def generateTag(self, caption: str) -> str:

        s = caption.title().split()
        if not s: return '#'

        return ''.join('#' + s[0].lower() + ''.join(s[1:]))[:100]
```
