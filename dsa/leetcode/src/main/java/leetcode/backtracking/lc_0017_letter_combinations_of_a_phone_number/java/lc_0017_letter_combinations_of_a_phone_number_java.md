<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #17 — Letter Combinations of a Phone Number

### *Backtracking · Hash Table, String, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#17** | 🟡 Medium | Hash Table, String, Backtracking | [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach1.java`](./Solution0017_LetterCombinationsOfAPhoneNumber_Approach1.java) · [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach2.java`](./Solution0017_LetterCombinationsOfAPhoneNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string containing digits from `2-9` inclusive, return all possible letter combinations that the number could represent. Return the answer in **any order**.

A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.

![](./images/lc_0017_letter_combinations_of_a_phone_number_img1.png)

**Example 1:**
    
    
    **Input:** digits = "23"
    **Output:** ["ad","ae","af","bd","be","bf","cd","ce","cf"]
    

**Example 2:**
    
    
    **Input:** digits = "2"
    **Output:** ["a","b","c"]
    

**Constraints:**

  * `1 <= digits.length <= 4`
  * `digits[i]` is a digit in the range `['2', '9']`.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Simple Solution — [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach1.java`](./Solution0017_LetterCombinationsOfAPhoneNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

Using backtracking to create all possible combinations

---

**Solution Video**

**Please subscribe to my channel from here.**

---

**Approach**

This is based on Python solution. Other might be differnt a bit.

1. Initialize an empty list `res` to store the generated combinations.

2. Check if the `digits` string is empty. If it is, return an empty list since there are no digits to process.

3. Create a dictionary `digit_to_letters` that maps each digit from '2' to '9' to the corresponding letters on a phone keypad.

4. Define a recursive function `backtrack(idx, comb)` that takes two parameters:
   - `idx`: The current index of the digit being processed in the `digits` string.
   - `comb`: The current combination being formed by appending letters.

5. Inside the `backtrack` function:
   - Check if `idx` is equal to the length of the `digits` string. If it is, it means a valid combination has been formed, so append the current `comb` to the `res` list.
   - If not, iterate through each letter corresponding to the digit at `digits[idx]` using the `digit_to_letters` dictionary.
   - For each letter, recursively call `backtrack` with `idx + 1` to process the next digit and `comb + letter` to add the current letter to the combination.

6. Initialize the `res` list.

7. Start the initial call to `backtrack` with `idx` set to 0 and an empty string as `comb`. This will start the process of generating combinations.

8. After the recursive calls have been made, return the `res` list containing all the generated combinations.

The algorithm works by iteratively exploring all possible combinations of letters that can be formed from the given input digits. It uses a recursive approach to generate combinations, building them one letter at a time. The base case for the recursion is when all digits have been processed, at which point a combination is complete and added to the `res` list. The backtracking nature of the algorithm ensures that all possible combinations are explored.

**Complexity**

- Time complexity: O(3^n) or O(4^n)
n is length of input string. Each digit has 3 or 4 letters. For example, if you get "23"(n) as input string, we will create 9 combinations which is O(3^2) = 9

- Space complexity: O(n)
n is length of input string. This is for recursive call stack.

---

⭐️ Related question #15 - 3Sum

video

_Explanation source: [original post](https://leetcode.com/problems/letter-combinations-of-a-phone-number/solutions/6743872/)_

```java
import java.util.*;

public class Solution0017_LetterCombinationsOfAPhoneNumber_Approach1 {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        
        if (digits == null || digits.length() == 0) {
            return res;
        }
        
        Map<Character, String> digitToLetters = new HashMap<>();
        digitToLetters.put('2', "abc");
        digitToLetters.put('3', "def");
        digitToLetters.put('4', "ghi");
        digitToLetters.put('5', "jkl");
        digitToLetters.put('6', "mno");
        digitToLetters.put('7', "pqrs");
        digitToLetters.put('8', "tuv");
        digitToLetters.put('9', "wxyz");
        
        backtrack(digits, 0, new StringBuilder(), res, digitToLetters);
        
        return res;        
    }

    private void backtrack(String digits, int idx, StringBuilder comb, List<String> res, Map<Character, String> digitToLetters) {
        if (idx == digits.length()) {
            res.add(comb.toString());
            return;
        }
        
        String letters = digitToLetters.get(digits.charAt(idx));
        for (char letter : letters.toCharArray()) {
            comb.append(letter);
            backtrack(digits, idx + 1, comb, res, digitToLetters);
            comb.deleteCharAt(comb.length() - 1);
        }
    }    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach2.java`](./Solution0017_LetterCombinationsOfAPhoneNumber_Approach2.java)

```java
import java.util.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Solution0017_LetterCombinationsOfAPhoneNumber_Approach2 {

    private Map<Character, String> digitToChar = Map.of(
        '2',
        "abc",
        '3',
        "def",
        '4',
        "ghi",
        '5',
        "jkl",
        '6',
        "mno",
        '7',
        "pqrs",
        '8',
        "tuv",
        '9',
        "wxyz"
    );

    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) {
            return new ArrayList();
        }

        List<String> ans = new ArrayList();
        String cur = "";
        backtrack(digits, ans, cur, 0);
        return ans;
    }

    public void backtrack(
        String digits,
        List<String> ans,
        String cur,
        int index
    ) {
        if (cur.length() == digits.length()) {
            ans.add(cur);
            return;
        } else if (index >= digits.length()) {
            return;
        } else {
            String digit = digitToChar.get(digits.charAt(index));
            for (char c : digit.toCharArray()) {
                backtrack(digits, ans, cur + c, index + 1);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0017_letter_combinations_of_a_phone_number/java/Solution0017_LetterCombinationsOfAPhoneNumber_Approach1Test.java)
- [`Solution0017_LetterCombinationsOfAPhoneNumber_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0017_letter_combinations_of_a_phone_number/java/Solution0017_LetterCombinationsOfAPhoneNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
