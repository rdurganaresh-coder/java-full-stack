<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1941 — Check if All Characters Have Equal Number of Occurrences

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1941** | 🟢 Easy | Hash Table, String, Counting | [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1.java`](./Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1.java) · [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2.java`](./Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2.java) · [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach3.java`](./Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return `true` _if_`s` _is a**good** string, or _`false` _otherwise_.

A string `s` is **good** if **all** the characters that appear in `s` have the **same** number of occurrences (i.e., the same frequency).

**Example 1:**
    
    
    **Input:** s = "abacbc"
    **Output:** true
    **Explanation:** The characters that appear in s are 'a', 'b', and 'c'. All characters occur 2 times in s.
    

**Example 2:**
    
    
    **Input:** s = "aaabb"
    **Output:** false
    **Explanation:** The characters that appear in s are 'a' and 'b'.
    'a' occurs 3 times while 'b' occurs 2 times, which is not the same number of times.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution | Check if All Characters Have Equal Occurrences — [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1.java`](./Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to check whether every character that appears in the string occurs the same number of times.

First, count the frequency of each character using an integer array of size 26.
Then, take the frequency of the first character as the required frequency.
Finally, compare the frequency of every other character with it.

If any frequency is different, return false. Otherwise, return true.

**Approach**

1. Create an integer array `a` of size 26 to store the frequency of each lowercase character.
2. Traverse the string and increment the corresponding frequency.
3. Take the frequency of the first character as the reference frequency.
4. Traverse the frequency array.
5. Ignore characters that do not occur.
6. If any occurring character has a different frequency, return `false`.
7. If all occurring characters have the same frequency, return `true`.

**Complexity**

- Time complexity:  $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/solutions/8525615/)_

```java
import java.util.*;

public class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1 {
    public boolean areOccurrencesEqual(String s) {
        int[] a = new int[26];

        for(char c : s.toCharArray()){
            a[c-'a']++;
        }

        int n = a[s.charAt(0)-'a'];

        for(int i=0;i<26;i++){
            if(a[i]>0 && a[i]!=n){
                return false;
            }
        }

        return true;
    }
}
```

### 💡 Approach 2: 1941. Check if All Characters Have Equal Number of Occurrences — [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2.java`](./Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/solutions/6231431/)_

```java
import java.util.*;

public class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2 {
       public boolean areOccurrencesEqual(String se) {
       String ss = se.replaceAll(String.valueOf(se.charAt(0)), "");
        for (int i = 0; i < se.length(); i++) {
            String s= se ;
            if (s.charAt(i)!= s.charAt(0)) {
                if (s.replaceAll(String.valueOf(s.charAt(i)), "").length() != ss.length()) return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: EASIEST SOLUTION HANDLING ALL EDGE CASES || 5 LINES OF CODE — [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach3.java`](./Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach3.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
Store each character of the string and its frequency in a hashmap.
Then in a hashset store all the values of the map.
If the occurences of all characters are equal, the set size will be equal to 1.

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-characters-have-equal-number-of-occurrences/solutions/6193282/)_

```java
import java.util.*;

public class Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach3 
{
    public boolean areOccurrencesEqual(String s) 
    {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch:s.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        HashSet<Integer> set = new HashSet<>(map.values());
        return (set.size() == 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1941_check_if_all_characters_have_equal_number_of_occurrences/java/Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach1Test.java)
- [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1941_check_if_all_characters_have_equal_number_of_occurrences/java/Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach2Test.java)
- [`Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1941_check_if_all_characters_have_equal_number_of_occurrences/java/Solution1941_CheckIfAllCharactersHaveEqualNumberOfOccurrences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
