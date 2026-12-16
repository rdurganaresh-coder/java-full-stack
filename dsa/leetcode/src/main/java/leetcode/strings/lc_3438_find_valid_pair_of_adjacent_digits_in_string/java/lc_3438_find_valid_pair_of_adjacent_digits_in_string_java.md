<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3438 — Find Valid Pair of Adjacent Digits in String

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3438** | 🟢 Easy | Hash Table, String, Counting | [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1.java`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1.java) · [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2.java`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2.java) · [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3.java`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting only of digits. A **valid pair** is defined as two **adjacent** digits in `s` such that:

  * The first digit is **not equal** to the second.
  * Each digit in the pair appears in `s` **exactly** as many times as its numeric value.



Return the first **valid pair** found in the string `s` when traversing from left to right. If no valid pair exists, return an empty string.

**Example 1:**

**Input:** s = "2523533"

**Output:** "23"

**Explanation:**

Digit `'2'` appears 2 times and digit `'3'` appears 3 times. Each digit in the pair `"23"` appears in `s` exactly as many times as its numeric value. Hence, the output is `"23"`.

**Example 2:**

**Input:** s = "221"

**Output:** "21"

**Explanation:**

Digit `'2'` appears 2 times and digit `'1'` appears 1 time. Hence, the output is `"21"`.

**Example 3:**

**Input:** s = "22"

**Output:** ""

**Explanation:**

There are no valid adjacent pairs.

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` only consists of digits from `'1'` to `'9'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Python3 || 7 lines, freq counting || T/S: 99% / 93% — [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1.java`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1.java)

#### 📝 Explanation

[https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/submissions/1527726730/](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/submissions/1527726730/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/solutions/6358360/)_

```java
import java.util.*;

public class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1 {
    public String findValidPair(String s) {

        Map<Character, Integer> ctr = new HashMap<>();
        for (char c : s.toCharArray()) {
            ctr.put(c, ctr.getOrDefault(c, 0) + 1);}

        Set<Character> valid = new HashSet<>();
        for (Map.Entry<Character, Integer> entry : ctr.entrySet()) {
            char digit = entry.getKey();
            int count = entry.getValue();
            if (count == digit - '0') {
                valid.add(digit); }}

        for (int i = 0; i < s.length() - 1; i++) {
            char digit1 = s.charAt(i);
            char digit2 = s.charAt(i + 1);
            if (digit1 == digit2) continue; 
            if (valid.contains(digit1) && valid.contains(digit2)) {
                return "" + digit1 + digit2;}}
        
        return ""; } }
```

### 💡 Approach 2: [Python3/C++/Java/Go] Counter - Simple Solution — [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2.java`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
**Code Description**

The code aims to find a pair of adjacent characters within a given string `s` that satisfies the following conditions:
1. The two characters in the pair must be different.
2. The number of times each character appears in the entire string `s` must be equal to its numerical value. For example, if the character is '3', it should appear exactly three times in the string.

**Execution Analysis**

**1. Initialization**:
   - The code starts by importing the `collections` module, which is used for its `Counter` class.
   - It then defines a class `Solution` containing the `findValidPair` method.

**2. Counting Character Frequencies**:
   - Inside `findValidPair`, `collections.Counter(s)` creates a dictionary `cnt` where each key is a character from the input string `s`, and its value is the number of times that character appears in `s`.

**3. Iterating Through the String**:
   - The code then iterates through the string `s` using a `for` loop and `enumerate` to get both the index `i` and character `c` of each element.
   - `if i == 0: continue` skips the first character since there's no preceding character to form a pair with.

**4. Checking for Valid Pair**:
   - The core logic is in the `if` statement:
     - `s[i] != s[i - 1]`: Checks if the current character is different from the previous one.
     - `cnt[s[i]] == int(s[i])`: Checks if the count of the current character equals its integer value.
     - `cnt[s[i - 1]] == int(s[i - 1])`: Checks if the count of the previous character equals its integer value.
   - If all these conditions are true, it means a valid pair is found.

**5. Returning the Result**:
   - `return s[i - 1: i + 1]`: If a valid pair is found, the function returns the two-character substring that forms the pair.
   - `return ""`: If no valid pair is found after iterating through the entire string, the function returns an empty string.

**Example**

Let's consider the string `s = "122333"`:
- `cnt` will be `{'1': 1, '2': 2, '3': 3}`.
- The loop will iterate as follows:
  - `i=1, c='2'`: `s[1] != s[0]` (2 != 1), `cnt['2'] == int('2')` (2 == 2), `cnt['1'] == int('1')` (1 == 1). All conditions are true, so "12" is returned.

**In essence, this code efficiently identifies a pair of adjacent characters in a string where each character's frequency matches its numerical value, and the characters are different. It utilizes the `Counter` class to simplify the counting process and returns the valid pair as soon as it's found.**

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(10)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/solutions/6357816/)_

```java
import java.util.*;

public class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2 {
    public String findValidPair(String s) {
        Map<Character, Integer> cnt = new HashMap<>();
        for (char c : s.toCharArray()) {
            cnt.put(c, cnt.getOrDefault(c, 0) + 1);
        }

        for (int i = 1; i < s.length(); ++i) {
            if (s.charAt(i) != s.charAt(i - 1) &&
                    cnt.get(s.charAt(i)) == (s.charAt(i) - '0') &&
                    cnt.get(s.charAt(i - 1)) == (s.charAt(i - 1) - '0')) {
                return s.substring(i - 1, i + 1);
            }
        }
        return "";
    }
}
```

### 💡 Approach 3: ✅ Easy to Understand Java Solution - Detailed Explanation !!!! 🧠 — [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3.java`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to find the first adjacent pair of digits in the string such that:
- The two digits are different.
- Each digit appears in the entire string exactly as many times as its numeric value.

So first, we should count how many times each digit occurs in the string.
Then, we traverse the string checking every adjacent pair to see if it meets the rules.

**Approach**

1. Build a frequency map:
- Loop through the string and count how many times each digit appears.
2. Check adjacent pairs:
- For each index, look at the pair (s[i], s[i+1]).
- Confirm:

  - They are not equal.
  - The count of each digit equals its numeric value (digit - '0' converts char to integer).
3. Return the first valid pair found (as a string).
4. If no pair is valid, return an empty string.

**Complexity**

- Time complexity: O(n)
We traverse the string twice: once to count digits, once to check pairs.

- Space Complexity: O(1)
The map stores at most 9 keys ('1' to '9'), which is constant space.

_Explanation source: [original post](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/solutions/7448356/)_

```java
import java.util.*;

public class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3 {
    public String findValidPair(String s) {
        Map<Character, Integer> map = new HashMap<>();

        // Count frequency of each digit
        for(char c : s.toCharArray()) 
        {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Check adjacent pairs from left to right
        for(int i = 0; i < s.length() - 1; i++) 
        {
            char a = s.charAt(i);
            char b = s.charAt(i + 1);

            // Ensure digits are different and both meet frequency requirements
            if(a != b && map.get(a) == a - '0' && map.get(b) == b - '0') 
            {
                return "" + a + b;  // form the string pair
            }
        }

        return ""; // no valid pair found
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3438_find_valid_pair_of_adjacent_digits_in_string/java/Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1Test.java)
- [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3438_find_valid_pair_of_adjacent_digits_in_string/java/Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2Test.java)
- [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3438_find_valid_pair_of_adjacent_digits_in_string/java/Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
