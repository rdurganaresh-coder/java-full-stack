<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2785 — Sort Vowels in a String

### *Strings · String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2785** | 🟡 Medium | String, Sorting | [`Solution2785_SortVowelsInAString_Approach1.java`](./Solution2785_SortVowelsInAString_Approach1.java) · [`Solution2785_SortVowelsInAString_Approach2.java`](./Solution2785_SortVowelsInAString_Approach2.java) · [`Solution2785_SortVowelsInAString_Approach3.java`](./Solution2785_SortVowelsInAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/sort-vowels-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** string `s`, **permute** `s` to get a new string `t` such that:

  * All consonants remain in their original places. More formally, if there is an index `i` with `0 <= i < s.length` such that `s[i]` is a consonant, then `t[i] = s[i]`.
  * The vowels must be sorted in the **nondecreasing** order of their **ASCII** values. More formally, for pairs of indices `i`, `j` with `0 <= i < j < s.length` such that `s[i]` and `s[j]` are vowels, then `t[i]` must not have a higher ASCII value than `t[j]`.



Return _the resulting string_.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in lowercase or uppercase. Consonants comprise all letters that are not vowels.

**Example 1:**
    
    
    **Input:** s = "lEetcOde"
    **Output:** "lEOtcede"
    **Explanation:** 'E', 'O', and 'e' are the vowels in s; 'l', 't', 'c', and 'd' are all consonants. The vowels are sorted according to their ASCII values, and the consonants remain in the same places.
    

**Example 2:**
    
    
    **Input:** s = "lYmpH"
    **Output:** "lYmpH"
    **Explanation:** There are no vowels in s (all characters in s are consonants), so we return "lYmpH".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of letters of the English alphabet in **uppercase and lowercase**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2785_SortVowelsInAString_Approach1.java`](./Solution2785_SortVowelsInAString_Approach1.java)

```java
import java.util.*;

public class Solution2785_SortVowelsInAString_Approach1 {
    // Returns true if the character is a vowel.
    boolean isVowel(Character c) {
        return c == 'a' || c == 'e' || c == 'o'|| c == 'u'|| c == 'i' 
            || c == 'A' || c == 'E' || c == 'O'|| c == 'U'|| c == 'I';
    }
    
    public String sortVowels(String s) {
         ArrayList<Character> temp = new ArrayList<>();

        // Store the vowels in the temporary string.
        for (char c : s.toCharArray()) {
            if (isVowel(c)) {
                temp.add(c);
            }
        }
        
        // Sort the temporary string characters in ascending order.
        Collections.sort(temp);

        StringBuilder ans = new StringBuilder();
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            // If the character is a vowel, replace it with the character in the string temp.
            if (isVowel(s.charAt(i))) {
                ans.append(temp.get(j));
                j++;
            } else {
                ans.append(s.charAt(i));
            }
        }
        
        return ans.toString();
    }
};
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2785_SortVowelsInAString_Approach2.java`](./Solution2785_SortVowelsInAString_Approach2.java)

```java
import java.util.*;

public class Solution2785_SortVowelsInAString_Approach2 {
    // Returns true if the character is a vowel.
    boolean isVowel(Character c) {
        return c == 'a' || c == 'e' || c == 'o'|| c == 'u'|| c == 'i'
                || c == 'A' || c == 'E' || c == 'O'|| c == 'U'|| c == 'I';
    }

    public String sortVowels(String s) {
        int[] count = new int[1000];

        // Store the frequencies for each character.
        for (char c : s.toCharArray()) {
            if (isVowel(c)) {
                count[c - 'A']++;
            }
        }

        // Sorted string having all the vowels.
        String sortedVowel = "AEIOUaeiou";
        StringBuilder ans = new StringBuilder();
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!isVowel(s.charAt(i))) {
                ans.append(s.charAt(i));
            } else {
                // Skip to the character which is having remaining count.
                while (count[sortedVowel.charAt(j) - 'A'] == 0) {
                    j++;
                }

                ans.append(sortedVowel.charAt(j));
                count[sortedVowel.charAt(j) - 'A']--;
            }
        }
        return ans.toString();
    }
};
```

### 💡 Approach 3: Clean & Simple ✅ | Easy Explanation 💡 | Efficient ⚡ | Beginner-Friendly 👶 | Optimized ⚡ — [`Solution2785_SortVowelsInAString_Approach3.java`](./Solution2785_SortVowelsInAString_Approach3.java)

#### 📝 Explanation

**Intuition**

This problem asks us to sort all vowels in a string while keeping consonants in their original positions. The approach is to extract all vowels, sort them independently, then place the sorted vowels back into their original vowel positions. This preserves the overall structure while organizing vowels alphabetically.

**Approach**

We'll use a three-phase extraction-sort-replacement strategy:
1. **Vowel extraction**: Scan the string and collect all vowels (both uppercase and lowercase) in order
2. **Vowel sorting**: Sort the extracted vowels alphabetically (uppercase before lowercase due to ASCII)
3. **Replacement phase**: Iterate through the string again, replacing each vowel position with the next sorted vowel
4. **Position tracking**: Use a counter to track which sorted vowel to use next
5. **Edge case handling**: If no vowels exist, return the original string unchanged

This approach maintains the consonant structure while reorganizing only the vowel characters.

**Complexity**

- Time complexity: $$O(n \log v)$$
  Where n is string length and v is the number of vowels, dominated by the vowel sorting step.

- Space complexity: $$O(n)$$
  We create a list copy of the string and store extracted vowels separately.

**Code (My Approach)**

**Code (Optimised)**

_Explanation source: [original post](https://leetcode.com/problems/sort-vowels-in-a-string/solutions/7176762/)_

```java
import java.util.*;

public class Solution2785_SortVowelsInAString_Approach3 {
    public String sortVowels(String s) {
        List<Character> vowels = new ArrayList<>();
        for (char c : s.toCharArray()) {
            if ("AEIOUaeiou".indexOf(c) != -1) {
                vowels.add(c);
            }
        }

        Collections.sort(vowels);

        StringBuilder result = new StringBuilder();
        int vIndex = 0;
        for (char c : s.toCharArray()) {
            if ("AEIOUaeiou".indexOf(c) != -1) {
                result.append(vowels.get(vIndex++));
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2785_SortVowelsInAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2785_sort_vowels_in_a_string/java/Solution2785_SortVowelsInAString_Approach1Test.java)
- [`Solution2785_SortVowelsInAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2785_sort_vowels_in_a_string/java/Solution2785_SortVowelsInAString_Approach2Test.java)
- [`Solution2785_SortVowelsInAString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2785_sort_vowels_in_a_string/java/Solution2785_SortVowelsInAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
