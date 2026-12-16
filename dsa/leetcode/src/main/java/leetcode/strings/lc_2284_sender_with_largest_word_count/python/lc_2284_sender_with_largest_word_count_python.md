[← Back to Strings](../../README.md)

# 🧩 #2284 — Sender With Largest Word Count (Python)

## 📖 Problem Statement

You have a chat log of `n` messages. You are given two string arrays `messages` and `senders` where `messages[i]` is a **message** sent by `senders[i]`.

A **message** is list of **words** that are separated by a single space with no leading or trailing spaces. The **word count** of a sender is the total number of **words** sent by the sender. Note that a sender may send more than one message.

Return _the sender with the**largest** word count_. If there is more than one sender with the largest word count, return _the one with the**lexicographically largest** name_.

**Note:**

  * Uppercase letters come before lowercase letters in lexicographical order.
  * `"Alice"` and `"alice"` are distinct.



**Example 1:**
    
    
    **Input:** messages = ["Hello userTwooo","Hi userThree","Wonderful day Alice","Nice day userThree"], senders = ["Alice","userTwo","userThree","Alice"]
    **Output:** "Alice"
    **Explanation:** Alice sends a total of 2 + 3 = 5 words.
    userTwo sends a total of 2 words.
    userThree sends a total of 3 words.
    Since Alice has the largest word count, we return "Alice".
    

**Example 2:**
    
    
    **Input:** messages = ["How is leetcode for everyone","Leetcode is useful for practice"], senders = ["Bob","Charlie"]
    **Output:** "Charlie"
    **Explanation:** Bob sends a total of 5 words.
    Charlie sends a total of 5 words.
    Since there is a tie for the largest word count, we return the sender with the lexicographically larger name, Charlie.

**Constraints:**

  * `n == messages.length == senders.length`
  * `1 <= n <= 10^4`
  * `1 <= messages[i].length <= 100`
  * `1 <= senders[i].length <= 10`
  * `messages[i]` consists of uppercase and lowercase English letters and `' '`.
  * All the words in `messages[i]` are separated by **a single space**.
  * `messages[i]` does not have leading or trailing spaces.
  * `senders[i]` consists of uppercase and lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2284_SenderWithLargestWordCount_test.py`](../../../../../../test/python/strings/lc_2284_sender_with_largest_word_count/Solution2284_SenderWithLargestWordCount_test.py)

### 🐍 Python 1: 🗣️🧮 "Who Speaks the Most Words?" — Counting Words by Sender 🧮🗣️ || C++ || JAVA || PYTHON — [`Solution2284_SenderWithLargestWordCount.py`](./Solution2284_SenderWithLargestWordCount.py)

#### 📝 Explanation

**Intuition**

We are given:

A list of messages (strings).

A corresponding list of senders.

We want to find which sender has sent the most words in total.
If there's a tie, we should return the sender with the lexicographically larger name.

**Approach**

Count words in each message using a helper function:

A word is delimited by spaces, so word count = number of spaces + 1.

Use a hashmap to map each sender to their total word count.

After all messages are processed, find the sender with the highest total count.

If there's a tie, choose the one with larger lexicographical order.

**Complexity**

+ Time Complexity:
O(n⋅m)
Where n = number of messages, and m = average message length.

+ Space Complexity:
O(s)
Where s = number of unique senders.

_Explanation source: [original post](https://leetcode.com/problems/sender-with-largest-word-count/solutions/7030574/)_

```python
class Solution2284_SenderWithLargestWordCount:
    def count_words(self, s: str) -> int:
        return s.count(' ') + 1

    def largestWordCount(self, messages: List[str], senders: List[str]) -> str:
        from collections import defaultdict

        word_count = defaultdict(int)

        # Step 1: Count total words sent by each sender
        for msg, sender in zip(messages, senders):
            word_count[sender] += self.count_words(msg)

        # Step 2: Find sender with max word count (tie-break lexicographically)
        max_count = 0
        result = ""
        for sender, count in word_count.items():
            if count > max_count:
                max_count = count
                result = sender
            elif count == max_count:
                result = max(result, sender)  # Lexicographically larger

        return result
```
