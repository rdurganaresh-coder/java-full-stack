<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1935 — Maximum Number of Words You Can Type

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1935** | 🟢 Easy | Hash Table, String | [`Solution1935_MaximumNumberOfWordsYouCanType_Approach1.java`](./Solution1935_MaximumNumberOfWordsYouCanType_Approach1.java) · [`Solution1935_MaximumNumberOfWordsYouCanType_Approach2.java`](./Solution1935_MaximumNumberOfWordsYouCanType_Approach2.java) · [`Solution1935_MaximumNumberOfWordsYouCanType_Approach3.java`](./Solution1935_MaximumNumberOfWordsYouCanType_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-words-you-can-type/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a malfunctioning keyboard where some letter keys do not work. All other keys on the keyboard work properly.

Given a string `text` of words separated by a single space (no leading or trailing spaces) and a string `brokenLetters` of all **distinct** letter keys that are broken, return _the**number of words** in_ `text` _you can fully type using this keyboard_.

**Example 1:**
    
    
    **Input:** text = "hello world", brokenLetters = "ad"
    **Output:** 1
    **Explanation:** We cannot type "world" because the 'd' key is broken.
    

**Example 2:**
    
    
    **Input:** text = "leet code", brokenLetters = "lt"
    **Output:** 1
    **Explanation:** We cannot type "leet" because the 'l' and 't' keys are broken.
    

**Example 3:**
    
    
    **Input:** text = "leet code", brokenLetters = "e"
    **Output:** 0
    **Explanation:** We cannot type either word because the 'e' key is broken.
    

**Constraints:**

  * `1 <= text.length <= 10^4`
  * `0 <= brokenLetters.length <= 26`
  * `text` consists of words separated by a single space without any leading or trailing spaces.
  * Each word only consists of lowercase English letters.
  * `brokenLetters` consists of **distinct** lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1935_MaximumNumberOfWordsYouCanType_Approach1.java`](./Solution1935_MaximumNumberOfWordsYouCanType_Approach1.java)

```java
import java.util.*;

public class Solution1935_MaximumNumberOfWordsYouCanType_Approach1 {

    public int canBeTypedWords(String text, String brokenLetters) {
        Set<Character> broken = new HashSet<>(); // set of broken letter keys
        for (char ch : brokenLetters.toCharArray()) {
            broken.add(ch);
        }
        int res = 0; // the number of words that can be fully inputted
        boolean flag = true; // is the current character in the word completely inputtable
        for (char ch : text.toCharArray()) {
            if (ch == ' ') {
                // the current character is a space, check the status of the previous word, update the count and initialize the flag
                if (flag) {
                    ++res;
                }
                flag = true;
            } else if (broken.contains(ch)) {
                // the current character cannot be entered, the word it is in cannot be fully entered, update flag
                flag = false;
            }
        }
        // judge the status of the last word and update the count
        if (flag) {
            ++res;
        }
        return res;
    }
}
```

### 💡 Approach 2: Maximum Number of Words You Can Type | O(1) Space | HashSet |  Beats 100% — [`Solution1935_MaximumNumberOfWordsYouCanType_Approach2.java`](./Solution1935_MaximumNumberOfWordsYouCanType_Approach2.java)

#### 📝 Explanation

**Approach 1: Hash Set | Linear Space**

- We store all broken keys in a HashSet for $O(1)$ lookup.
- Split text into words using spaces.
- For each word, check if any character is in the broken set.
- Count words that contain broken keys and subtract from total words.
---

**Set Intersection**

---

**Complexity Analysis**

* Time Complexity: $O(n)$
* Space Complexity: $O(n)$

---

**Approach 2: Boolean array & 32-bit Bitmask | O(1) Space**

> This is not the fastest approach here due to small contraints, but this is very useful technique for medium - hard questions.

**Intuition**

* We can use a $32$-bit integer mask to efficiently represent broken letters:

  * $a$ → bit $0$, $b$ → bit $1$, … $z$ → bit $25$.
  * Each broken letter sets its corresponding bit to $1$.

<details><summary><strong>[SHOW  EXPLANATION]</strong></summary>

$~$
**Example:**

$\text{brokenLetters} = ``afhejkr"$
$\text{hash32} = 134897$

Letters: `'a','f','h','e','j','k','r'`
Each letter corresponds to a bit position: `bit = (char - 97)`

1. `'a'` → 0 → `1 << 0` = `0b00000000000000000000000000000001`
2. `'f'` → 5 → `1 << 5` = `0b00000000000000000000000000100000`

   * bitwise OR with previous: `0b00000000000000000000000000100001`
3. `'h'` → 7 → `1 << 7` = `0b00000000000000000000000010000000`

   * bitwise OR: `0b00000000000000000000000010100001`
4. `'e'` → 4 → `1 << 4` = `0b00000000000000000000000000010000`

   * bitwise OR: `0b00000000000000000000000010110001`
5. `'j'` → 9 → `1 << 9` = `0b00000000000000000000001000000000`

   * bitwise OR: `0b00000000000000000000001010110001`
6. `'k'` → 10 → `1 << 10` = `0b00000000000000000000010000000000`

   * bitwise OR: `0b00000000000000000000011010110001`
7. `'r'` → 17 → `1 << 17` = `0b00000000000000100000000000000000`

   * bitwise OR: `0b00000000000000100000011010110001`

THUS:

`hash32 = 0b00000000000000100000011010110001`
`hash32 = 134897`

</details>

---
* For each word, check if any character’s bit is set in the mask.
* If no character in a word is broken, increment the count of typeable words.

This approach allows $O(1)$ lookup per character and avoids repeated string searches.

---

**Algorithm**

1. Initialize $mask = 0$.
2. For each character $c$ in $brokenLetters$, set its bit:

   $mask |= 1 \ll (c - 97)$

> (This similar to inserting a $character~c$ into a Set.)

3. Split $text$ into words.
4. Initialize $count = 0$.
5. For each word:

   * Initialize $broken = false$.
   * For each character $c$ in the word:

     * If $(mask \text{~AND~} (1 \ll (c - 97))) \ne 0$, set $broken = true$ and $break$.
     > (This is similar to: checking if $character~c$ exist in a Set).
   * If $broken$ is false, increment $count$.
6. Return $count$.

---

Additionally you can just use fixed **boolean array** with length: $26$, the core logic is very similar, but it should run FASTER.

> althought it use EXTRA MEMORY, it is technically still O(1).

**Complexity Analysis**

* Time Complexity: $O(n)$
* Space Complexity: $O(1)$
---

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-words-you-can-type/solutions/7190553/)_

```java
import java.util.*;

public class Solution1935_MaximumNumberOfWordsYouCanType_Approach2 {
    public int canBeTypedWords(String text, String broken) {
        Set<Character> brokenKeys = new HashSet<>();
        int count = 0;

        for (char c : broken.toCharArray()) {
            brokenKeys.add(c);
        }

        String[] words = text.split(" ");

        for (String word : words) {
            for (char c : word.toCharArray()) {
                if (brokenKeys.contains(c)) {
                    count++;
                    break;
                }
            }
        }

        return words.length - count;
    }
}
```

### 💡 Approach 3: Simple & Clean ✨ | Easy to Understand 📖 | Beginner-Friendly 👶 | 2 Loops (Python) 🐍 — [`Solution1935_MaximumNumberOfWordsYouCanType_Approach3.java`](./Solution1935_MaximumNumberOfWordsYouCanType_Approach3.java)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many words can be typed when certain keys on the keyboard are broken. A word can be typed only if it doesn't contain any of the broken letters. We need to split the text into words and check each word against the set of broken letters.

**Approach**

We'll use a word-by-word validation approach with Python's for-else construct:
1. **Text splitting**: Break the input text into individual words using `split()`
2. **Word iteration**: Check each word for the presence of broken letters
3. **Broken letter detection**: For each word, scan through all broken letters
4. **Early termination**: If any broken letter is found in the word, break out of the inner loop
5. **For-else pattern**: The `else` clause executes only if the loop completes without breaking (no broken letters found)
6. **Valid word counting**: Increment counter when a word contains no broken letters

This approach efficiently uses Python's for-else construct to handle the "no broken letters found" case elegantly.

**Complexity**

- Time complexity: $$O(n \times m \times k)$$
  Where n is the number of words, m is the average word length, and k is the number of broken letters.

- Space complexity: $$O(w)$$
  Where w is the total number of words, for storing the split word list.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-words-you-can-type/solutions/7190807/)_

```java
import java.util.*;

public class Solution1935_MaximumNumberOfWordsYouCanType_Approach3 {
    public int canBeTypedWords(String text, String brokenLetters) {
        String[] words = text.split(" ");
        int count = 0;
        for (String word : words) {
            boolean canType = true;
            for (char c : brokenLetters.toCharArray()) {
                if (word.indexOf(c) != -1) {
                    canType = false;
                    break;
                }
            }
            if (canType) count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1935_MaximumNumberOfWordsYouCanType_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1935_maximum_number_of_words_you_can_type/java/Solution1935_MaximumNumberOfWordsYouCanType_Approach1Test.java)
- [`Solution1935_MaximumNumberOfWordsYouCanType_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1935_maximum_number_of_words_you_can_type/java/Solution1935_MaximumNumberOfWordsYouCanType_Approach2Test.java)
- [`Solution1935_MaximumNumberOfWordsYouCanType_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1935_maximum_number_of_words_you_can_type/java/Solution1935_MaximumNumberOfWordsYouCanType_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
