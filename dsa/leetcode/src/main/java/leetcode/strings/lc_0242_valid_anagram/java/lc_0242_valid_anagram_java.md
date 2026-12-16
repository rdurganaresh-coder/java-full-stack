<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #242 — Valid Anagram

### *Strings · Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#242** | 🟢 Easy | Hash Table, String, Sorting | [`Solution0242_ValidAnagram_Approach1.java`](./Solution0242_ValidAnagram_Approach1.java) · [`Solution0242_ValidAnagram_Approach2.java`](./Solution0242_ValidAnagram_Approach2.java) · [`Solution0242_ValidAnagram_Approach3.java`](./Solution0242_ValidAnagram_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-anagram/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

**Example 1:**

**Input:** s = "anagram", t = "nagaram"

**Output:** true

**Example 2:**

**Input:** s = "rat", t = "car"

**Output:** false

**Constraints:**

  * `1 <= s.length, t.length <= 5 * 10^4`
  * `s` and `t` consist of lowercase English letters.



**Follow up:** What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】4 Solutions — [`Solution0242_ValidAnagram_Approach1.java`](./Solution0242_ValidAnagram_Approach1.java)

#### 📝 Explanation

**Intuition**

Count all characters in each string

---

**Solution Video**

**[⭐️ 242. Valid Anagram video is available from here](https://youtu.be/UR9geRGBvhk)**

■ Timeline of the video

`0:03` Explain Solution 1
`2:52` Coding of Solution 1
`4:38` Time Complexity and Space Complexity of Solution 1
`5:04` Step by step algorithm of my solution code of Solution 1
`5:11` Explain Solution 2
`8:20` Coding of Solution 2
`10:10` Time Complexity and Space Complexity of Solution 2
`10:21` Step by step algorithm of my solution code of Solution 2
`10:38` Coding of Solution 3
`12:18` Time Complexity and Space Complexity of Solution 3
`13:15` Coding of Solution 4
`13:37` Time Complexity and Space Complexity of Solution 4
`13:52` Step by step algorithm of my solution code of Solution 3

Thank you for your support!

---

**Approach**

**How we think about a solution**

My first solution is

But it is algorithm platform, so let's delve a bit deeper into the algorithm for anagrams.

---

**Solution 1**

First of all, simply the length of two strings is different, we can't create anagram.

If not that case, there is possiblity that we can create anagram.

Next step is simply to count frequency of each character.

We use `HashMap` because we can compare frequency of character easily with `key character`.

Next, we iterate through all characters in t string. If we find current character in `HashMap`, reduce `1` from the same characters.

---

⭐️ Points

**In other words, if we don't find the same character or frequecy of character in `HashMap` is ready `0`, there is not current character in s string.**

In that case, we should return `False`, because they are not anagram.

---

Let's see one by one.

Finish. We successfully iterate through all characters in t string. That means two input strings are anagram.

Easy!😄
Let's see a real algorithm!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$ O(26)$$ → $$O(1)$$
If two input strings are consisted of lowercase alpahbet characters.

**Step by step algorithm**

1. **Check Lengths:**
   - If the lengths of strings `s` and `t` are not equal, return `False`.

2. **Count Characters in `s`:**
   - Create a dictionary `counter` to store the count of each character in string `s`.
   - Loop through each character `char` in string `s`.
   - Use `counter.get(char, 0)` to retrieve the current count of `char` in the dictionary. If `char` is not in the dictionary, default to 0.
   - Increment the count of `char` in the dictionary by 1.

3. **Check Characters in `t`:**
   - Loop through each character `char` in string `t`.
   - Check if `char` is not in the `counter` dictionary or if its count is already 0. If either condition is met, return `False`.
   - Decrement the count of `char` in the dictionary by 1.

4. **Final Result:**
   - If the loops complete without returning `False`, it means all characters in `s` and `t` match in count, and the function returns `True`.

This algorithm uses a HashMap (`counter`) to keep track of character counts in `s`. It then checks if the characters in `t` match the counts in the HashMap, effectively determining whether the two strings are anagrams.

---

**Solution 2**

My second solution involves using ASCII values.

So, seems like we can use the subtraction for index number from `0` to `25` (= `26` characters).

Approach is very simple. First of all create array with length of `26`, then iterate through s string. Every time we caulcuate subtraction with ASCII values.

- Why "a"?

That's because "a" is the smallest ASCII value and the ASCII values of all lowercase letters are sequential. If we subtract ASCII value of "a" from ASCII value of current character, you should be able to retrieve the order of those alphabets.

In the end,

Next step is actually the same idea of solution 1. We iterate throught t string then

---

⭐️ Points

If target index is arealdy `0`, we should return False. If not that case, subtract 1 from the target index.

---

Let's see one by one. Let me skip calculate of ASCII value. lol

Easy!😄
Let's see a real algorithm!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$ O(26)$$ → $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**step by step algorithm**

1. **Check Lengths:** Compare the lengths of strings `s` and `t`. If they are not equal, return `False` because anagrams must have the same length.

2. **Initialize Count Array:** Create an array `count` of size 26 (assuming the input strings are composed of lowercase English letters). Initialize all elements of `count` to 0.

3. **Count Occurrences in `s`:** Iterate through each character `char` in string `s`. Increment the count of the corresponding letter in the `count` array.

   - `ord(char)` returns the ASCII value of the character.
   - `ord(char) - ord('a')` maps 'a' to 0, 'b' to 1, and so on.

4. **Check Occurrences in `t`:** Iterate through each character `char` in string `t`. If the count of the corresponding letter in the `count` array is already 0, return `False` because it means `t` has more occurrences of that letter than `s`.

   - Decrement the count of the corresponding letter in `count` because it has been matched with a letter in `t`.

5. **Check Remaining Counts:** After both loops, check if all counts in the `count` array are zero. If so, return `True` because every letter in `s` has been matched with a letter in `t`.

This algorithm efficiently determines whether two strings are anagrams by comparing the counts of each letter.

---

Be careful

There is follow up question. It says "What if the inputs contain Unicode characters? How would you adapt your solution to such a case?"

In that case, use HashMap instead of fixed size of array, because we will have more than 26 charcters. HashMap can adapt to any range of characters.

---

---

**Solution 3**

I think you arealdy enough knowledge to solve this question. We can also do like this.

We know that after checking length of the two strings at first step, they have the same length, so we can count each character in both strings at the same time, I mean single loop.

At last, we just compare two HashMap.

If you are JavaScript guy, it would be wiser not to use this algorithm because

We need extra effort. If you have good idea, please leave your comment below.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$ O(26) + O(26)$$ → $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

I wrote JavaScript version.

**Step by step algorithm**

1. **Check Lengths:**
   - Compare the lengths of strings `s` and `t`. If they are not equal, return `False` because an anagram must have the same number of characters.

2. **Count Character Occurrences:**
   - Initialize empty dictionaries `s_count` and `t_count` to store the count of each character in strings `s` and `t`, respectively.
   - Loop through each character in the strings:
     - If the character is already in the dictionary, increment its count by 1.
     - If the character is not in the dictionary, set its count to 1.

3. **Compare Counts:**
   - Check if the count dictionaries for both strings (`s_count` and `t_count`) are equal. If they are, it means both strings have the same character counts, and thus, they are anagrams.

In summary, this algorithm compares the character counts in two strings and returns `True` if they are anagrams (have the same character counts), and `False` otherwise.

---

Thank you for reading my post.

---

**Next Question**

**[⭐️ 191. Number of 1 Bits video is available from here](https://youtu.be/3Vv1jvWc6eg)**

_Explanation source: [original post](https://leetcode.com/problems/valid-anagram/solutions/6101148/)_

```java
import java.util.*;

public class Solution0242_ValidAnagram_Approach1 {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> counter = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            counter.put(ch, counter.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (!counter.containsKey(ch) || counter.get(ch) == 0) {
                return false;
            }
            counter.put(ch, counter.get(ch) - 1);
        }

        return true;        
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | 3-Liner 📝| Easy to Understand 💡  — [`Solution0242_ValidAnagram_Approach2.java`](./Solution0242_ValidAnagram_Approach2.java)

#### 📝 Explanation

---
**Approach 1 - Beats 100%**

---

**Intuition**

This problem asks us to determine if two strings are anagrams (contain the same characters with the same frequencies). We can use a frequency counter approach where we increment counts for characters in the first string and decrement for the second. If they're anagrams, all counts should balance to zero.

**Approach**

We'll use a simultaneous increment-decrement counting strategy:
1. **Length check**: Quick early rejection if strings have different lengths
2. **Frequency array**: Use array of size 26 for lowercase English letters (a-z)
3. **Character mapping**: Convert characters to indices using ASCII offset (char - 'a')
4. **Simultaneous processing**: For each position i, increment for s[i] and decrement for t[i]
5. **Balance verification**: Check if all counts are zero (perfect cancellation means anagram)

This approach efficiently combines both strings' processing in a single pass.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the string length, for the single pass through both strings and checking 26 array elements.

- Space complexity: $$O(1)$$
  We use a fixed-size array of 26 elements regardless of input size.

**Approach 2 - 3 Lines Only**

---

_Explanation source: [original post](https://leetcode.com/problems/valid-anagram/solutions/7498444/)_

```java
import java.util.*;

public class Solution0242_ValidAnagram_Approach2 {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        int[] arr = new int[26];

        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
            arr[t.charAt(i) - 'a']--;
        }

        for (int check : arr) {
            if (check != 0)
                return false;
        }

        return true;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0242_ValidAnagram_Approach3.java`](./Solution0242_ValidAnagram_Approach3.java)

```java
import java.util.*;

public class Solution0242_ValidAnagram_Approach3 {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] store = new int[26];

        for (int i = 0; i < s.length(); i++) {
            store[s.charAt(i) - 'a']++;
            store[t.charAt(i) - 'a']--;
        }

        for (int n : store) if (n != 0) return false;

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0242_ValidAnagram_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0242_valid_anagram/java/Solution0242_ValidAnagram_Approach1Test.java)
- [`Solution0242_ValidAnagram_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0242_valid_anagram/java/Solution0242_ValidAnagram_Approach2Test.java)
- [`Solution0242_ValidAnagram_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0242_valid_anagram/java/Solution0242_ValidAnagram_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
