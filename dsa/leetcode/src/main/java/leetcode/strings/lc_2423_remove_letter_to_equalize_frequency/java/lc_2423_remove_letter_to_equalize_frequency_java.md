<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2423 — Remove Letter To Equalize Frequency

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2423** | 🟢 Easy | Hash Table, String, Counting | [`Solution2423_RemoveLetterToEqualizeFrequency.java`](./Solution2423_RemoveLetterToEqualizeFrequency.java) | [Open Problem](https://leetcode.com/problems/remove-letter-to-equalize-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `word`, consisting of lowercase English letters. You need to select **one** index and **remove** the letter at that index from `word` so that the **frequency** of every letter present in `word` is equal.

Return __`true` _if it is possible to remove one letter so that the frequency of all letters in_`word` _are equal, and_`false` _otherwise_.

**Note:**

  * The **frequency** of a letter `x` is the number of times it occurs in the string.
  * You **must** remove exactly one letter and cannot choose to do nothing.



**Example 1:**
    
    
    **Input:** word = "abcc"
    **Output:** true
    **Explanation:** Select index 3 and delete it: word becomes "abc" and each character has a frequency of 1.
    

**Example 2:**
    
    
    **Input:** word = "aazz"
    **Output:** false
    **Explanation:** We must delete a character, so either the frequency of "a" is 1 and the frequency of "z" is 2, or vice versa. It is impossible to make all present letters have equal frequency.
    

**Constraints:**

  * `2 <= word.length <= 100`
  * `word` consists of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple & readable solution in Java!! ✅✅ with Dry run 😍 — [`Solution2423_RemoveLetterToEqualizeFrequency.java`](./Solution2423_RemoveLetterToEqualizeFrequency.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
The approach leverages the following key ideas:

1. **Frequency Map**: First, we count the frequency of each character in the string using a HashMap. This gives us the frequency distribution of the characters in the string.

2. **Simulating the Removal of Each Character**: We then simulate the removal of each character in the string, one by one. For each character removal:
   - Decrease its frequency in the frequency map.
   - Check if the remaining frequencies in the map are all equal.
   - Restore the frequency again.

3. **Check Frequency Equality**: If after the removal of any character, the remaining frequencies are equal, we return `true`. Otherwise, after checking all characters, we return `false`.

**Dry Run**

**Example**: `word = "aabbcc"`
**Initalize** : `map = {:}`

**Iterate over the string(word)**
**Step 1**: Build the frequency map:
- The frequency map for `"aabbcc"` will be: `{'a': 2, 'b': 2, 'c': 2}`

**Step 2**: Simulate removing each character:

1. **Remove one 'a':**
   - Decrease the frequency of 'a': `{'a': 1, 'b': 2, 'c': 2}`
   - Remaining frequencies are `[1, 2, 2]`. These are not equal, so move to the next character.

2. **Remove one 'b':**
   - Restore 'a': `{'a': 2, 'b': 2, 'c': 2}`
   - Decrease the frequency of 'b': `{'a': 2, 'b': 1, 'c': 2}`
   - Remaining frequencies are `[2, 1, 2]`. These are not equal, so move to the next character.

3. **Remove one 'c':**
   - Restore 'b': `{'a': 2, 'b': 2, 'c': 2}`
   - Decrease the frequency of 'c': `{'a': 2, 'b': 2, 'c': 1}`
   - Remaining frequencies are `[2, 2, 1]`. These are not equal, so continue.

4. **Remove the other 'a':**
   - Restore 'c': `{'a': 2, 'b': 2, 'c': 2}`
   - Decrease the frequency of 'a': `{'a': 1, 'b': 2, 'c': 2}`
   - The frequency distribution `[1, 2, 2]` again doesn't match, so we proceed.

5. **Remove the other 'b':**
   - Restore 'a': `{'a': 2, 'b': 2, 'c': 2}`
   - Decrease the frequency of 'b': `{'a': 2, 'b': 1, 'c': 2}`
   - The frequency distribution `[2, 1, 2]` doesn't match.

6. **Remove the other 'c':**
   - Restore 'b': `{'a': 2, 'b': 2, 'c': 2}`
   - Decrease the frequency of 'c': `{'a': 2, 'b': 2, 'c': 1}`
   - The frequency distribution `[2, 2, 1]` still doesn't match.

**Result**:
- Since no single removal makes the frequencies equal, the final result is `false`.

**Key Observations**

- The algorithm checks all possible single-character removals.
- If at any point all remaining characters have the same frequency after one removal, it returns `true`.
- If no such removal exists that leads to equal frequencies, it returns `false`.

**Complexity**

- Time complexity: O(`n`), where n is length of the word.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(`1`) At most 26 characters will be stored where `26` is a constant and count from a - z.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/remove-letter-to-equalize-frequency/solutions/5702124/)_

```java
import java.util.*;

public class Solution2423_RemoveLetterToEqualizeFrequency {
    public boolean equalFrequency(String word) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : word.toCharArray())
        {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : word.toCharArray())
        {
            map.put(ch, map.get(ch) - 1);
            if(map.get(ch) == 0)
            {
                map.remove(ch);
            }

            ArrayList<Integer> list = new ArrayList<>(map.values());
            if(isAllEqual(list))
            {
                return true;
            }

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        return false;
    }

    private boolean isAllEqual(ArrayList<Integer> list)
    {
        for(int i = 1; i < list.size(); i++)
        {
            if(list.get(i - 1) != 0 && list.get(i) != 0)
            {
                if(list.get(i - 1) != list.get(i))
                {
                    return false;
                }
            }
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2423_RemoveLetterToEqualizeFrequencyTest.java`](../../../../../../test/java/leetcode/strings/lc_2423_remove_letter_to_equalize_frequency/java/Solution2423_RemoveLetterToEqualizeFrequencyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
