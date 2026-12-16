<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2468 — Split Message Based on Limit

### *Strings · String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2468** | 🔴 Hard | String, Enumeration | [`Solution2468_SplitMessageBasedOnLimit.java`](./Solution2468_SplitMessageBasedOnLimit.java) | [Open Problem](https://leetcode.com/problems/split-message-based-on-limit/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string, `message`, and a positive integer, `limit`.

You must **split** `message` into one or more **parts** based on `limit`. Each resulting part should have the suffix `"<a/b>"`, where `"b"` is to be **replaced** with the total number of parts and `"a"` is to be **replaced** with the index of the part, starting from `1` and going up to `b`. Additionally, the length of each resulting part (including its suffix) should be **equal** to `limit`, except for the last part whose length can be **at most** `limit`.

The resulting parts should be formed such that when their suffixes are removed and they are all concatenated **in order** , they should be equal to `message`. Also, the result should contain as few parts as possible.

Return _the parts_`message` _would be split into as an array of strings_. If it is impossible to split `message` as required, return _an empty array_.

**Example 1:**
    
    
    **Input:** message = "this is really a very awesome message", limit = 9
    **Output:** ["thi<1/14>","s i<2/14>","s r<3/14>","eal<4/14>","ly <5/14>","a v<6/14>","ery<7/14>"," aw<8/14>","eso<9/14>","me<10/14>"," m<11/14>","es<12/14>","sa<13/14>","ge<14/14>"]
    **Explanation:**
    The first 9 parts take 3 characters each from the beginning of message.
    The next 5 parts take 2 characters each to finish splitting message. 
    In this example, each part, including the last, has length 9. 
    It can be shown it is not possible to split message into less than 14 parts.
    

**Example 2:**
    
    
    **Input:** message = "short message", limit = 15
    **Output:** ["short mess<1/2>","age<2/2>"]
    **Explanation:**
    Under the given constraints, the string can be split into two parts: 
    - The first part comprises of the first 10 characters, and has a length 15.
    - The next part comprises of the last 3 characters, and has a length 8.
    

**Constraints:**

  * `1 <= message.length <= 10^4`
  * `message` consists only of lowercase English letters and `' '`.
  * `1 <= limit <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅  Most Descriptive Solution So Far — [`Solution2468_SplitMessageBasedOnLimit.java`](./Solution2468_SplitMessageBasedOnLimit.java)

#### 📝 Explanation

**✅ It surprises me how posts with absolutely no explanation receive so many upvotes!!**

**Intuition**

The key insight is that we need to find the minimum number of segments that can accommodate the entire message while respecting the character limit. This is challenging because:

1. The format string length changes based on the segment numbers
2. We don't know in advance how many segments we'll need
3. Some configurations might be impossible

**Approach**

We use binary search to efficiently find the minimum number of segments:

1. For each potential segment count, we check if it's valid
2. If valid, we try with fewer segments to minimize the answer
3. If invalid, we try with more segments
4. After finding the minimum valid segment count, we construct the result

The validity check calculates how many characters we can fit in each segment after accounting for the format string length. We need to ensure all message characters can be included.

**Examples Walkthrough**

**Example 1**

Let's trace through the solution:

1. Binary search starts with left=1, right=39 (message length)
2. The algorithm tries different potential segment counts, eventually finding 14 as the minimum valid number of segments

Examining the 14-segment solution:
- Format string for first segment: `<1/14>` (5 characters)
- Available space for message in each segment: 9 - 5 = 4 characters for first segment
- Format string for 10th segment: `<10/14>` (6 characters)
- Available space: 9 - 6 = 3 characters for 10th segment

When constructing the result:
- For segments 1-9, format string `<i/14>` takes 5 characters, leaving 4 for the message
- For segments 10-14, format string takes 6 characters, leaving 3 for the message
- Total characters we can fit: (9 × 4) + (5 × 3) = 36 + 15 = 51 characters
- The message is 39 characters, so this works!

With 13 segments, we could fit at most: (9 × 4) + (4 × 3) = 36 + 12 = 48 characters, which is not enough.

**Example 2**

In this case:
1. Binary search finds 2 as the minimum valid segment count
2. Format string for first segment: `<1/2>` (5 characters)
3. Format string for second segment: `<2/2>` (5 characters)
4. Available space in first segment: 15 - 5 = 10 characters
5. Available space in second segment: 15 - 5 = 10 characters
6. Total capacity: 20 characters
7. Message length: 13 characters
8. So we can fit the message in 2 segments: "short mess<1/2>" and "age<2/2>"

**Solution**

**Complexity Analysis**

**Time Complexity**

- **O(n log n)**, where n is the length of the message:
  - The binary search takes O(log n) iterations
  - Each validity check takes O(n) in the worst case
  - Constructing the result takes O(n) time

**Space Complexity**

- **O(n)**, required for storing the result array
  - In the worst case, we need to store the entire message split across multiple segments

**✅ It surprises me how posts with absolutely no explanation receive so many upvotes!!**

_Explanation source: [original post](https://leetcode.com/problems/split-message-based-on-limit/solutions/5609806/)_

```java
import java.util.*;

public class Solution2468_SplitMessageBasedOnLimit {
    // returns the number of characters in an integer
    int charLen(int value) {
        int len = 0;
        while(value!=0) {
            len++;
            value /=10;
        }
        return len;
    }
    // segments = k
    int checkValidity(String message, int limit, int segments) {
        int charLenSoFar = 0;
        int msgLen = message.length();
        for(int i=1; i<=segments; i++) {
            // if total character length we have collected so far
            // increases the message length, then we have taken too many segments
            // We need to look on the left, return -1
            if(charLenSoFar >= msgLen) {
                return -1;
            }
            int formatLen = 3 + charLen(i) + charLen(segments); // "<" + i + "/" + segments + ">"
            int remLen = limit - formatLen;
            // if the remaining length of a chunk is less than or eq 0,
            // then we won't be able to add any character to it
            if(remLen <= 0) {
                return -1;
            }
            // we can take remLen (remaining length) characters from the message string
            charLenSoFar += remLen;
        }

        // if characters we were able to collect so far is less than the message length,
        // we need to increase our segments, so, look on the right side, return 1
        if(charLenSoFar < msgLen) {
            return 1;
        }

        // we were able to confine all the characters of message
        // using this segments. So, this is a happy case and possible answer.
        return 0;
    }

    public String[] splitMessage(String message, int limit) {
        int left = 1;
        int right = message.length();
        int segments = Integer.MAX_VALUE;

        while(left <= right) {
            int mid = left + (right-left)/2;

            int segmentValidity = checkValidity(message, limit, mid);
            if(segmentValidity == 0) {
                segments = Math.min(segments, mid);
                right = mid - 1;
                left = 1;
            }
            // we need to look on the left side
            else if(segmentValidity == -1) {
                right = mid - 1;
            }
            // we need to look on the right side
            else {
                left = mid + 1;
            }
        }
        // if we never found any happy case, there's no answer
        if(segments == Integer.MAX_VALUE) {
            return new String[0];
        }
        else {
            // construct the string with minimum segments we were able to determine
            return getFormattedStrings(message, limit, segments);
        }
    }

    // segments = k
    String[] getFormattedStrings(String message, int limit, int segments) {
        String[] res = new String[segments];
        int msgLen = message.length();
        int charLenSoFar = 0;

        for(int i=1; i<=segments; i++) {
            String format = "<" + i + "/" + segments + ">";
            int remaining = limit - format.length();

            int startIdx = charLenSoFar;
            int endIdx = charLenSoFar + remaining;
            // we don't want it to go out of bound..
            endIdx = Math.min(msgLen, endIdx);

            res[i-1] = message.substring(startIdx, endIdx) + format;

            // update charLenSoFar (characters so far seen) value 
            // as we were able to acquire remaining size of characters
            charLenSoFar += remaining;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2468_SplitMessageBasedOnLimitTest.java`](../../../../../../test/java/leetcode/strings/lc_2468_split_message_based_on_limit/java/Solution2468_SplitMessageBasedOnLimitTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
