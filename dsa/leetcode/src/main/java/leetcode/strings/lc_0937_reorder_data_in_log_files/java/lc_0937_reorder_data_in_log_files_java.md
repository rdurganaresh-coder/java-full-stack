<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #937 — Reorder Data in Log Files

### *Strings · Array, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#937** | 🟡 Medium | Array, String, Sorting | [`Solution0937_ReorderDataInLogFiles.java`](./Solution0937_ReorderDataInLogFiles.java) | [Open Problem](https://leetcode.com/problems/reorder-data-in-log-files/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `logs`. Each log is a space-delimited string of words, where the first word is the **identifier**.

There are two types of logs:

  * **Letter-logs** : All words (except the identifier) consist of lowercase English letters.
  * **Digit-logs** : All words (except the identifier) consist of digits.



Reorder these logs so that:

  1. The **letter-logs** come before all **digit-logs**.
  2. The **letter-logs** are sorted lexicographically by their contents. If their contents are the same, then sort them **lexicographically** by their identifiers.
  3. The **digit-logs** maintain their relative ordering.



Return the **final** order of the logs.

**Example 1:**
    
    
    **Input:** logs = ["dig1 8 1 5 1","let1 art can","dig2 3 6","let2 own kit dig","let3 art zero"]
    **Output:** ["let1 art can","let3 art zero","let2 own kit dig","dig1 8 1 5 1","dig2 3 6"]
    **Explanation:**
    The letter-log contents are all different, so their ordering is "art can", "art zero", "own kit dig".
    The digit-logs have a relative order of "dig1 8 1 5 1", "dig2 3 6".
    

**Example 2:**
    
    
    **Input:** logs = ["a1 9 2 3 1","g1 act car","zo4 4 7","ab1 off key dog","a8 act zoo"]
    **Output:** ["g1 act car","a8 act zoo","ab1 off key dog","a1 9 2 3 1","zo4 4 7"]
    

**Constraints:**

  * `1 <= logs.length <= 100`
  * `3 <= logs[i].length <= 100`
  * All the tokens of `logs[i]` are separated by a **single** space.
  * `logs[i]` is guaranteed to have an identifier and at least one word after the identifier.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0937_ReorderDataInLogFiles.java`](./Solution0937_ReorderDataInLogFiles.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

class Solution {

    public String[] reorderLogFiles(String[] logs) {
        List<String> digitList = new ArrayList<>();
        List<String> letterList = new ArrayList<>();
        String[] res = new String[logs.length];

        for(String s : logs) {
            if(Character.isAlphabetic(s.charAt(s.length()-1))) letterList.add(s);
            else digitList.add(s);
        }
        letterList.sort((s1,s2) -> {
            int a = s1.indexOf(" ");
            int b = s2.indexOf(" ");
            String temp1 = s1.substring(0, a);
            String temp2 = s2.substring(0, b);

            String toSort1 = s1.substring(a+1);
            String toSort2 = s2.substring(b+1);
            return toSort1.equals(toSort2) ? temp1.compareTo(temp2) : toSort1.compareTo(toSort2);});

        int i = 0;
        for(String s : letterList) res[i++] = s;
        for(String s : digitList) res[i++] = s;

        return res;
    }
\t
}

_Explanation source: [original post](https://leetcode.com/problems/reorder-data-in-log-files/solutions/759191/)_

```java
import java.util.*;

public class Solution0937_ReorderDataInLogFiles {
    public String[] reorderLogFiles(String[] logs) {

        Comparator<String> myComp = new Comparator<String>() {
            @Override
            public int compare(String log1, String log2) {
                // split each log into two parts: <identifier, content>
                String[] split1 = log1.split(" ", 2);
                String[] split2 = log2.split(" ", 2);

                boolean isDigit1 = Character.isDigit(split1[1].charAt(0));
                boolean isDigit2 = Character.isDigit(split2[1].charAt(0));

                // case 1). both logs are letter-logs
                if (!isDigit1 && !isDigit2) {
                    // first compare the content
                    int cmp = split1[1].compareTo(split2[1]);
                    if (cmp != 0)
                        return cmp;
                    // logs of same content, compare the identifiers
                    return split1[0].compareTo(split2[0]);
                }

                // case 2). one of logs is digit-log
                if (!isDigit1 && isDigit2)
                    // the letter-log comes before digit-logs
                    return -1;
                else if (isDigit1 && !isDigit2)
                    return 1;
                else
                    // case 3). both logs are digit-log
                    return 0;
            }
        };

        Arrays.sort(logs, myComp);
        return logs;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0937_ReorderDataInLogFilesTest.java`](../../../../../../test/java/leetcode/strings/lc_0937_reorder_data_in_log_files/java/Solution0937_ReorderDataInLogFilesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
