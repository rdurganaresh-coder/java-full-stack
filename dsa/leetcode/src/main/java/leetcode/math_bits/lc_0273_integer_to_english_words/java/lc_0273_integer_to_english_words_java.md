<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #273 — Integer to English Words

### *Bit Manipulation & Math · Math, String, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#273** | 🔴 Hard | Math, String, Recursion | [`Solution0273_IntegerToEnglishWords_Approach1.java`](./Solution0273_IntegerToEnglishWords_Approach1.java) · [`Solution0273_IntegerToEnglishWords_Approach2.java`](./Solution0273_IntegerToEnglishWords_Approach2.java) · [`Solution0273_IntegerToEnglishWords_Approach3.java`](./Solution0273_IntegerToEnglishWords_Approach3.java) | [Open Problem](https://leetcode.com/problems/integer-to-english-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Convert a non-negative integer `num` to its English words representation.

**Example 1:**
    
    
    **Input:** num = 123
    **Output:** "One Hundred Twenty Three"
    

**Example 2:**
    
    
    **Input:** num = 12345
    **Output:** "Twelve Thousand Three Hundred Forty Five"
    

**Example 3:**
    
    
    **Input:** num = 1234567
    **Output:** "One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven"
    

**Constraints:**

  * `0 <= num <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0273_IntegerToEnglishWords_Approach1.java`](./Solution0273_IntegerToEnglishWords_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public class Solution {
        private final String[] belowTen = new String[] {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
        private final String[] belowTwenty = new String[] {"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        private final String[] belowHundred = new String[] {"", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

        public String numberToWords(int num) {
            if (num == 0) return "Zero";
            return helper(num);
        }

        private String helper(int num) {
            String result = new String();
            if (num < 10) result = belowTen[num];
            else if (num < 20) result = belowTwenty[num -10];
            else if (num < 100) result = belowHundred[num/10] + " " + helper(num % 10);
            else if (num < 1000) result = helper(num/100) + " Hundred " +  helper(num % 100);
            else if (num < 1000000) result = helper(num/1000) + " Thousand " +  helper(num % 1000);
            else if (num < 1000000000) result = helper(num/1000000) + " Million " +  helper(num % 1000000);
            else result = helper(num/1000000000) + " Billion " + helper(num % 1000000000);
            return result.trim();
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/integer-to-english-words/solutions/70627/)_

```java
import java.util.*;

public class Solution0273_IntegerToEnglishWords_Approach1 {
    // Arrays to store words for numbers less than 10, 20, and 100
    private static final String[] belowTen = { "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine" };
    private static final String[] belowTwenty = { "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen" };
    private static final String[] belowHundred = { "", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety" };

    // Main function to convert a number to English words
    public String numberToWords(int num) {
        // Handle the special case where the number is zero
        if (num == 0) {
            return "Zero";
        }
        // Call the helper function to start the conversion
        return convertToWords(num);
    }

    // Recursive function to convert numbers to words
    // Handles numbers based on their ranges: <10, <20, <100, <1000, <1000000, <1000000000, and >=1000000000
    private String convertToWords(int num) {
        if (num < 10) {
            return belowTen[num];
        }
        if (num < 20) {
            return belowTwenty[num - 10];
        }
        if (num < 100) {
            return belowHundred[num / 10] + (num % 10 != 0 ? " " + convertToWords(num % 10) : "");
        }
        if (num < 1000) {
            return convertToWords(num / 100) + " Hundred" + (num % 100 != 0 ? " " + convertToWords(num % 100) : "");
        }
        if (num < 1000000) {
            return convertToWords(num / 1000) + " Thousand" + (num % 1000 != 0 ? " " + convertToWords(num % 1000) : "");
        }
        if (num < 1000000000) {
            return convertToWords(num / 1000000) + " Million" + (num % 1000000 != 0 ? " " + convertToWords(num % 1000000) : "");
        }
        return convertToWords(num / 1000000000) + " Billion" + (num % 1000000000 != 0 ? " " + convertToWords(num % 1000000000) : "");
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0273_IntegerToEnglishWords_Approach2.java`](./Solution0273_IntegerToEnglishWords_Approach2.java)

```java
import java.util.*;

public class Solution0273_IntegerToEnglishWords_Approach2 {
    public String numberToWords(int num) {
        // Handle the special case where the number is zero
        if (num == 0) return "Zero";

        // Arrays to store words for single digits, tens, and thousands
        String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
        String[] thousands = {"", "Thousand", "Million", "Billion"};

        // StringBuilder to accumulate the result
        StringBuilder result = new StringBuilder();
        int groupIndex = 0;

        // Process the number in chunks of 1000
        while (num > 0) {
            // Process the last three digits
            if (num % 1000 != 0) {
                StringBuilder groupResult = new StringBuilder();
                int part = num % 1000;

                // Handle hundreds
                if (part >= 100) {
                    groupResult.append(ones[part / 100]).append(" Hundred ");
                    part %= 100;
                }

                // Handle tens and units
                if (part >= 20) {
                    groupResult.append(tens[part / 10]).append(" ");
                    part %= 10;
                }

                // Handle units
                if (part > 0) {
                    groupResult.append(ones[part]).append(" ");
                }

                // Append the scale (thousand, million, billion) for the current group
                groupResult.append(thousands[groupIndex]).append(" ");
                // Insert the group result at the beginning of the final result
                result.insert(0, groupResult);
            }
            // Move to the next chunk of 1000
            num /= 1000;
            groupIndex++;
        }

        return result.toString().trim();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0273_IntegerToEnglishWords_Approach3.java`](./Solution0273_IntegerToEnglishWords_Approach3.java)

```java
import java.util.*;

class NumberWord {
    int value;
    String word;

    NumberWord(int value, String word) {
        this.value = value;
        this.word = word;
    }
}

public class Solution0273_IntegerToEnglishWords_Approach3 {
    // List to store words for numbers
    private static final List<NumberWord> numberToWordsList = Arrays.asList(
        new NumberWord(1000000000, "Billion"), new NumberWord(1000000, "Million"),
        new NumberWord(1000, "Thousand"), new NumberWord(100, "Hundred"),
        new NumberWord(90, "Ninety"), new NumberWord(80, "Eighty"),
        new NumberWord(70, "Seventy"), new NumberWord(60, "Sixty"),
        new NumberWord(50, "Fifty"), new NumberWord(40, "Forty"),
        new NumberWord(30, "Thirty"), new NumberWord(20, "Twenty"),
        new NumberWord(19, "Nineteen"), new NumberWord(18, "Eighteen"),
        new NumberWord(17, "Seventeen"), new NumberWord(16, "Sixteen"),
        new NumberWord(15, "Fifteen"), new NumberWord(14, "Fourteen"),
        new NumberWord(13, "Thirteen"), new NumberWord(12, "Twelve"),
        new NumberWord(11, "Eleven"), new NumberWord(10, "Ten"),
        new NumberWord(9, "Nine"), new NumberWord(8, "Eight"),
        new NumberWord(7, "Seven"), new NumberWord(6, "Six"),
        new NumberWord(5, "Five"), new NumberWord(4, "Four"),
        new NumberWord(3, "Three"), new NumberWord(2, "Two"),
        new NumberWord(1, "One")
    );

    public String numberToWords(int num) {
        if (num == 0) {
            return "Zero";
        }

        for (NumberWord nw : numberToWordsList) {
            // Check if the number is greater than or equal to the current unit
            if (num >= nw.value) {
                // Convert the quotient to words if the current unit is 100 or greater
                String prefix = (num >= 100) ? numberToWords(num / nw.value) + " " : "";

                // Get the word for the current unit
                String unit = nw.word;

                // Convert the remainder to words if it's not zero
                String suffix = (num % nw.value == 0) ? "" : " " + numberToWords(num % nw.value);

                return prefix + unit + suffix;
            }
        }

        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0273_IntegerToEnglishWords_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0273_integer_to_english_words/java/Solution0273_IntegerToEnglishWords_Approach1Test.java)
- [`Solution0273_IntegerToEnglishWords_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0273_integer_to_english_words/java/Solution0273_IntegerToEnglishWords_Approach2Test.java)
- [`Solution0273_IntegerToEnglishWords_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0273_integer_to_english_words/java/Solution0273_IntegerToEnglishWords_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
