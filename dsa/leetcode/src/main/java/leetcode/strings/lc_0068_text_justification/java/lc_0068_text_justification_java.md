<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #68 — Text Justification

### *Strings · Array, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#68** | 🔴 Hard | Array, String, Simulation | [`Solution0068_TextJustification_Approach1.java`](./Solution0068_TextJustification_Approach1.java) · [`Solution0068_TextJustification_Approach2.java`](./Solution0068_TextJustification_Approach2.java) | [Open Problem](https://leetcode.com/problems/text-justification/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words` and a width `maxWidth`, format the text such that each line has exactly `maxWidth` characters and is fully (left and right) justified.

You should pack your words in a greedy approach; that is, pack as many words as you can in each line. Pad extra spaces `' '` when necessary so that each line has exactly `maxWidth` characters.

Extra spaces between words should be distributed as evenly as possible. If the number of spaces on a line does not divide evenly between words, the empty slots on the left will be assigned more spaces than the slots on the right.

For the last line of text, it should be left-justified, and no extra space is inserted between words.

**Note:**

  * A word is defined as a character sequence consisting of non-space characters only.
  * Each word's length is guaranteed to be greater than `0` and not exceed `maxWidth`.
  * The input array `words` contains at least one word.



**Example 1:**
    
    
    **Input:** words = ["This", "is", "an", "example", "of", "text", "justification."], maxWidth = 16
    **Output:**
    [
       "This    is    an",
       "example  of text",
       "justification.  "
    ]

**Example 2:**
    
    
    **Input:** words = ["What","must","be","acknowledgment","shall","be"], maxWidth = 16
    **Output:**
    [
      "What   must   be",
      "acknowledgment  ",
      "shall be        "
    ]
    **Explanation:** Note that the last line is "shall be    " instead of "shall     be", because the last line must be left-justified instead of fully-justified.
    Note that the second line is also left-justified because it contains only one word.

**Example 3:**
    
    
    **Input:** words = ["Science","is","what","we","understand","well","enough","to","explain","to","a","computer.","Art","is","everything","else","we","do"], maxWidth = 20
    **Output:**
    [
      "Science  is  what we",
      "understand      well",
      "enough to explain to",
      "a  computer.  Art is",
      "everything  else  we",
      "do                  "
    ]

**Constraints:**

  * `1 <= words.length <= 300`
  * `1 <= words[i].length <= 20`
  * `words[i]` consists of only English letters and symbols.
  * `1 <= maxWidth <= 100`
  * `words[i].length <= maxWidth`

---

## ☕ Java Solutions

### 💡 Approach 1: Optimal Solution|| easy Approach || explanation with Example||c++||java||python — [`Solution0068_TextJustification_Approach1.java`](./Solution0068_TextJustification_Approach1.java)

#### 📝 Explanation

**Approach**

- Use a greedy approach to collect as many words as possible for each line.
- For lines with more than one word and not the last line, evenly distribute spaces.
- For lines with one word or the last line, left-justify and pad with spaces to the right.

---

**Example Explanation**

**Input:**

**Step-by-step**

1. **First Line:**
   - Try fitting: "This is an" → Total length = 4 + 2 + 2 = 8 characters
   - Spaces needed = 16 - 8 = 8
   - Gaps = 2 → Each gap gets 4 spaces
   - Result: **"This    is    an"**

2. **Second Line:**
   - Try fitting: "example of text" → Length = 7 + 2 + 4 = 13
   - Spaces = 3, Gaps = 2 → 1 space + 1 extra to the left gap
   - Result: **"example  of text"**

3. **Third Line:**
   - Only "justification." left
   - Left-justified with spaces at end
   - Result: **"justification.  "**

**Output:**

---

**Time & Space Complexity**

- **Time Complexity:** \(O(N)\), where N is the number of words.
- **Space Complexity:** \(O(N)\), for storing the result lines.
---

**🙌 Found this helpful?**

**Give it an upvote!**

_Explanation source: [original post](https://leetcode.com/problems/text-justification/solutions/6819429/)_

```java
import java.util.*;

public class Solution0068_TextJustification_Approach1 {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < words.length) {
            int j = i, len = 0;
            while (j < words.length && len + words[j].length() + (j - i) <= maxWidth) {
                len += words[j].length();
                j++;
            }
            int gaps = j - i - 1;
            int spaces = maxWidth - len;
            StringBuilder line = new StringBuilder();

            if (j == words.length || gaps == 0) {
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k != j - 1) line.append(" ");
                }
                while (line.length() < maxWidth) line.append(" ");
            } else {
                int spaceEach = spaces / gaps, extra = spaces % gaps;
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k != j - 1) {
                        int toAdd = spaceEach + (extra-- > 0 ? 1 : 0);
                        line.append(" ".repeat(toAdd));
                    }
                }
            }
            result.add(line.toString());
            i = j;
        }
        return result;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0068_TextJustification_Approach2.java`](./Solution0068_TextJustification_Approach2.java)

```java
import java.util.*;

public class Solution0068_TextJustification_Approach2 {
    public List<String> fullJustify(String[] words, int maxWidth) {
        int count = 0;
        List<String> currLine = new ArrayList<>();
        List<String> ans = new ArrayList<>();
        for (String w : words) {
            if (count == 0) {
                count += w.length();
                currLine.add(w);
            } else if (count + 1 + w.length() > maxWidth) {
                ans.add(getLine(currLine, count, maxWidth));
                currLine = new ArrayList<>(List.of(w));
                count = w.length();
            } else {
                count += 1 + w.length();
                currLine.add(w);
            }
        }
        ans.add(getLastLine(currLine, maxWidth));
        return ans;
    }

    private String getLine(List<String> words, int count, int maxWidth) {
        if (words.size() == 0) return "";
        if (words.size() == 1) return words.get(0) + " ".repeat(maxWidth - words.get(0).length());
        int extraSpaces = (maxWidth - count) / (words.size() - 1);
        int remSpaces = (maxWidth - count) % (words.size() - 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.size() - 1; i++) {
            sb.append(words.get(i)).append(" ");
            sb.append(" ".repeat(extraSpaces));
            if (remSpaces-- > 0)
                sb.append(" ");
        }
        sb.append(words.getLast());
        return sb.toString();
    }

    private String getLastLine(List<String> words, int maxWidth) {
        String wordsStr = String.join(" ", words);
        return wordsStr.toString() + " ".repeat(maxWidth - wordsStr.length());
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0068_TextJustification_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0068_text_justification/java/Solution0068_TextJustification_Approach1Test.java)
- [`Solution0068_TextJustification_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0068_text_justification/java/Solution0068_TextJustification_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
