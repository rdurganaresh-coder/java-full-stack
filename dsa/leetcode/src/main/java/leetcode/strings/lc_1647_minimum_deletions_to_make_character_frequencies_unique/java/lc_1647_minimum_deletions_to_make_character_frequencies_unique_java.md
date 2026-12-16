<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1647 — Minimum Deletions to Make Character Frequencies Unique

### *Strings · Hash Table, String, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1647** | 🟡 Medium | Hash Table, String, Greedy, Sorting | [`Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique.java`](./Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique.java) | [Open Problem](https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string `s` is called **good** if there are no two different characters in `s` that have the same **frequency**.

Given a string `s`, return _the**minimum** number of characters you need to delete to make _`s` _**good**._

The **frequency** of a character in a string is the number of times it appears in the string. For example, in the string `"aab"`, the **frequency** of `'a'` is `2`, while the **frequency** of `'b'` is `1`.

**Example 1:**
    
    
    **Input:** s = "aab"
    **Output:** 0
    **Explanation:** s is already good.
    

**Example 2:**
    
    
    **Input:** s = "aaabbbcc"
    **Output:** 2
    **Explanation:** You can delete two 'b's resulting in the good string "aaabcc".
    Another way it to delete one 'b' and one 'c' resulting in the good string "aaabbc".

**Example 3:**
    
    
    **Input:** s = "ceabaacb"
    **Output:** 2
    **Explanation:** You can delete both 'c's resulting in the good string "eabaab".
    Note that we only care about characters that are still in the string at the end (i.e. frequency of 0 is ignored).
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique.java`](./Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Understanding**

The given problem **asks you to find the minimum number of characters you need to delete from a string s to make it "good."** A string is **considered "good" if there are no two different characters in it that have the same frequency.**
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The intuition behind this approach is that by **sorting the frequencies in non-decreasing order**, you can start from the highest frequency characters **and gradually decrease their frequencies by deleting characters until they become unique.** This ensures that you delete the minimum number of characters necessary to satisfy the condition of having no two different characters with the same frequency.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Initialize a vector freq of size 26** (for the lowercase English letters) to store the frequency of each character in the input string s. Initialize all elements of freq to 0.

2. **Iterate through the characters of the string s and update the frequency of each character in the freq vector**.

3. **Sort the freq vector** in ascending order. This will arrange the frequencies in non-decreasing order.

4. Initialize a **variable del to keep track of the minimum deletions** required and set it to 0.

5. Iterate through the sorted freq vector in reverse order, starting **from index 24 (since there are 26 lowercase English letters).**

6. Inside the loop, check **if the current frequency freq[i] is greater than or equal to the next frequency freq[i+1]**. If it is, then you need to delete some characters to make them unique.

7. Calculate the number of characters to delete to make freq[i] less than freq[i+1]. **This is done by subtracting freq[i+1] - 1 from freq[i] and setting freq[i] to this new value**. Update the del variable by adding this difference.

8. Continue this process until you have iterated through all frequencies, or until you encounter a frequency of 0, indicating that there are no more characters of that frequency.

9. **Finally, return the value of del**, which represents the minimum number of deletions required to make the string "good."
**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(k), where k=26
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

---

**Code(Greedy Approach)**

**Code using Heap Method**

---
**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/solutions/4033214/)_

```java
import java.util.*;

public class Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique {
    public int minDeletions(String s) {
        // This Map stores the frequency of characters in String s.
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c: s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        // This set stores the frequency of Characters that we encounter 
        HashSet<Integer> set = new HashSet<>();
        int res = 0;
        for (char c: map.keySet()){
            while (map.get(c) > 0 && set.contains(map.get(c))){
                map.put(c, map.get(c)-1);
                res++;
            }
            set.add(map.get(c));
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUniqueTest.java`](../../../../../../test/java/leetcode/strings/lc_1647_minimum_deletions_to_make_character_frequencies_unique/java/Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUniqueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
