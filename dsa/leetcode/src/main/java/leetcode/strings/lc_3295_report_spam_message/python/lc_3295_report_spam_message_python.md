[← Back to Strings](../../README.md)

# 🧩 #3295 — Report Spam Message (Python)

## 📖 Problem Statement

You are given an array of strings `message` and an array of strings `bannedWords`.

An array of words is considered **spam** if there are **at least** two words in it that **exactly** match any word in `bannedWords`.

Return `true` if the array `message` is spam, and `false` otherwise.

**Example 1:**

**Input:** message = ["hello","world","leetcode"], bannedWords = ["world","hello"]

**Output:** true

**Explanation:**

The words `"hello"` and `"world"` from the `message` array both appear in the `bannedWords` array.

**Example 2:**

**Input:** message = ["hello","programming","fun"], bannedWords = ["world","programming","leetcode"]

**Output:** false

**Explanation:**

Only one word from the `message` array (`"programming"`) appears in the `bannedWords` array.

**Constraints:**

  * `1 <= message.length, bannedWords.length <= 10^5`
  * `1 <= message[i].length, bannedWords[i].length <= 15`
  * `message[i]` and `bannedWords[i]` consist only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3295_ReportSpamMessage_test.py`](../../../../../../test/python/strings/lc_3295_report_spam_message/Solution3295_ReportSpamMessage_test.py)

### 🐍 Python 1: 🚫 Leetcode-Style Prompt: Report Spam Messages — [`Solution3295_ReportSpamMessage.py`](./Solution3295_ReportSpamMessage.py)

#### 📝 Explanation

**Intuition**

We are given a list of messages and a list of banned words. A message is considered spam if any banned word appears 2 or more times in total.

Instead of checking every message repeatedly, we can:

Count the frequency of all words in the message.

Then sum up the frequencies of the banned words.

If total count of banned words ≥ 2 → it's spam.

**Approach**

Use a hash map (unordered_map / dict) to count the frequency of each word in message.

For each word in bannedWords:

Add its frequency from the message (if any) to a counter.

Avoid counting the same banned word more than once (use a seen map or set).

Return true if the counter is greater than or equal to 2, otherwise false.

**Complexity**

+ Time complexity:
O(n+m)
Where n = message.length and m = bannedWords.length.

+ Space complexity:
O(n+m)
For storing the message frequency map and the seen set/map.

_Explanation source: [original post](https://leetcode.com/problems/report-spam-message/solutions/7051533/)_

```python
class Solution3295_ReportSpamMessage:
    def reportSpam(self, message: list[str], bannedWords: list[str]) -> bool:
        from collections import Counter

        freq = Counter(message)
        seen = set()
        c = 0

        for word in bannedWords:
            if word in freq and word not in seen:
                c += freq[word]
                seen.add(word)
            if c >= 2:
                return True

        return False
```
