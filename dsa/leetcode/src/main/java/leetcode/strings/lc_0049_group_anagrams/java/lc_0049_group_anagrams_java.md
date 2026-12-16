<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #49 — Group Anagrams

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#49** | 🟡 Medium | Array, Hash Table, String, Sorting | [`Solution0049_GroupAnagrams_Approach1.java`](./Solution0049_GroupAnagrams_Approach1.java) · [`Solution0049_GroupAnagrams_Approach2.java`](./Solution0049_GroupAnagrams_Approach2.java) | [Open Problem](https://leetcode.com/problems/group-anagrams/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `strs`, group the anagrams together. You can return the answer in **any order**.

**Example 1:**

**Input:** strs = ["eat","tea","tan","ate","nat","bat"]

**Output:** [["bat"],["nat","tan"],["ate","eat","tea"]]

**Explanation:**

  * There is no string in strs that can be rearranged to form `"bat"`.
  * The strings `"nat"` and `"tan"` are anagrams as they can be rearranged to form each other.
  * The strings `"ate"`, `"eat"`, and `"tea"` are anagrams as they can be rearranged to form each other.



**Example 2:**

**Input:** strs = [""]

**Output:** [[""]]

**Example 3:**

**Input:** strs = ["a"]

**Output:** [["a"]]

**Constraints:**

  * `1 <= strs.length <= 10^4`
  * `0 <= strs[i].length <= 100`
  * `strs[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Create keys for group of strings - 2 solutions — [`Solution0049_GroupAnagrams_Approach1.java`](./Solution0049_GroupAnagrams_Approach1.java)

#### 📝 Explanation

**Intuition**

Create keys for group of strings

**Solution Video**

**[⭐️ Group Anagram video is available from here](https://youtu.be/oeOnL2MDrZc)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

I'll show you two ways to solve this quesiton.

**Solution 1**

Simply, if we can sort each character of each string, we can group them.

We can create 3 groups with `"aet"`, `"ant"` and `"abt"`.

Easy!😄
Let's see solution codes!

---

**Related Question**

**[⭐️ Valid Anagram video is available from here](https://youtu.be/UR9geRGBvhk)**

---

**Complexity**

- Time complexity: $$O(m * n log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(mn)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. **Initialize a Dictionary to Store Grouped Anagrams**

- **Explanation**:
  - A `defaultdict` is created with `list` as the default factory. This means that if a key does not exist in the dictionary, it automatically creates an empty list for that key.
  - This dictionary (`ans`) will be used to store lists of anagrams grouped by a common key.

**2. **Iterate Over Each String in the Input List**

- **Explanation**:
  - A loop is initiated to iterate over each string (`s`) in the input list `strs`.
  - The goal of this loop is to group each string with its anagrams.

**3. **Sort Each String to Create a Key**

- **Explanation**:
  - The string `s` is sorted alphabetically using the `sorted()` function. Sorting rearranges the characters of the string in a defined order (lexicographical order).
  - The sorted characters are then joined back together to form a new string (`key`).
  - This sorted string (`key`) acts as a unique identifier for anagrams. For example, both `"eat"` and `"tea"` will produce the key `"aet"`.

**4. **Group the String Under Its Anagram Key**

- **Explanation**:
  - The string `s` is appended to the list in the dictionary `ans` corresponding to its key (`key`).
  - If the key does not already exist in the dictionary, `defaultdict` automatically creates it with an empty list, so no need to check if the key exists.
  - This groups all anagrams together in the same list.

**5. **Return the Grouped Anagrams**

- **Explanation**:
  - The method returns the values of the dictionary `ans`.
  - Since the dictionary's values are lists of grouped anagrams, this effectively returns a list of lists, where each inner list contains strings that are anagrams of each other.

---

**Solution 2**

Actually basic idea of solution 2 is the same as solution 1, but difference between solution 1 and solution 2 is that we don't have to sort each character.

First of all, we create array with `26` length. `26` is number of alphablets.

After that, we use ASCII values.

---

⭐️ Points

- Why do we use ASCII values?

We use them to decide index numbers. To do that, we subtract ASCII value of "a" from ASCII value of all characters, that's beacause ASCII value of "a" is the smallest from "a" to "z".

ASCII value of "a" is `97`
ASCII value of "b" is `98`
ASCII value of "c" is `99`
ASCII value of "d" is `100`
.
.
.
ASCII value of "x" is `120`
ASCII value of "y" is `121`
ASCII value of "z" is `122`

Now we have array with `26` length. If we want to access "z" in the array which is the last index(= `25`), we subtract `97` from `122`.

Add `+1` to index `25`

If we want to access "d" which is index `3`.

Add `+1` to index `3`

Let's see one example with `"eat"` and `"tea"`

Compare two final arrays.

They are the same. That means they are the same group.

Easy!😄
Let's see solution codes.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(m * n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(mn)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. **Initialize a Dictionary to Store Grouped Anagrams**

- **Explanation**:
  - A `defaultdict` of lists is created. This dictionary will be used to store lists of strings that are anagrams of each other.
  - The keys in this dictionary will be tuples representing the frequency of each character in a string.

**2. **Iterate Over Each String in the Input List**

- **Explanation**:
  - The loop starts to iterate over each string (`s`) in the input list `strs`.
  - The goal is to group each string with its corresponding anagrams.

**3. **Initialize a Character Count Array**

- **Explanation**:
  - A list `count` of size 26 is initialized with zeros. This list will keep track of the frequency of each letter in the current string `s`.
  - Each index of the list corresponds to a letter in the alphabet (`'a'` to `'z'`).

**4. **Count the Frequency of Each Character in the String**

- **Explanation**:
  - Another loop iterates over each character `c` in the string `s`.
  - `ord(c) - ord("a")` calculates the index in the `count` list that corresponds to the character `c` by finding the difference between the ASCII values of `c` and `'a'`.
  - The value at this index is incremented by 1, effectively counting the occurrence of each character in the string.

**5. **Convert the Character Count Array to a Tuple and Use It as a Key**

- **Explanation**:
  - The `count` list is converted into a tuple because tuples are hashable and can be used as keys in a dictionary.
  - The string `s` is then appended to the list associated with this tuple key in the `ans` dictionary.
  - This step groups all strings that have the same character frequency under the same key, which means they are anagrams of each other.

**6. **Return the Grouped Anagrams**

- **Explanation**:
  - The method returns the values of the `ans` dictionary, which are lists of grouped anagrams.
  - This effectively returns a list of lists, where each inner list contains strings that are anagrams of each other.

**Summary**

- The algorithm counts the frequency of each character in each string and uses this frequency count (in the form of a tuple) as a key to group anagrams together.
- Anagrams will have identical character frequency distributions and thus be grouped under the same key in the dictionary. The final result is a collection of these grouped anagrams.

---

---

**⭐️ Other Anagram Problem**

**[⭐️ Minimum Number of Steps to Make Two Strings Anagram video is available from here](https://youtu.be/9kQ3B7-EEx0)**

_Explanation source: [original post](https://leetcode.com/problems/group-anagrams/solutions/6113105/)_

```java
import java.util.*;

public class Solution0049_GroupAnagrams_Approach1 {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ans = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if (!ans.containsKey(key)) {
                ans.put(key, new ArrayList<>());
            }
            ans.get(key).add(s);
        }

        return new ArrayList<>(ans.values());        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0049_GroupAnagrams_Approach2.java`](./Solution0049_GroupAnagrams_Approach2.java)

```java
import java.util.*;

public class Solution0049_GroupAnagrams_Approach2 {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];

            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 26; i++) {
                sb.append('#');
                sb.append(count[i]);
            }
            String key = sb.toString();
            
            if (!res.containsKey(key)) {
                res.put(key, new ArrayList<>());
            }
            res.get(key).add(s);
        }

        return new ArrayList<>(res.values());
    }
}
-------------------------------------------------------------------------
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        
        for (String word : strs) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedWord = new String(chars);
            
            if (!map.containsKey(sortedWord)) {
                map.put(sortedWord, new ArrayList<>());
            }
            
            map.get(sortedWord).add(word);
        }
        
        return new ArrayList<>(map.values());
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0049_GroupAnagrams_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0049_group_anagrams/java/Solution0049_GroupAnagrams_Approach1Test.java)
- [`Solution0049_GroupAnagrams_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0049_group_anagrams/java/Solution0049_GroupAnagrams_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
