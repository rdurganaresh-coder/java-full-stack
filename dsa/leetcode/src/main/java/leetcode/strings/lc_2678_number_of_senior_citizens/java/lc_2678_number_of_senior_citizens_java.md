<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2678 — Number of Senior Citizens

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2678** | 🟢 Easy | Array, String | [`Solution2678_NumberOfSeniorCitizens_Approach1.java`](./Solution2678_NumberOfSeniorCitizens_Approach1.java) · [`Solution2678_NumberOfSeniorCitizens_Approach2.java`](./Solution2678_NumberOfSeniorCitizens_Approach2.java) · [`Solution2678_NumberOfSeniorCitizens_Approach3.java`](./Solution2678_NumberOfSeniorCitizens_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-senior-citizens/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of strings `details`. Each element of `details` provides information about a given passenger compressed into a string of length `15`. The system is such that:

  * The first ten characters consist of the phone number of passengers.
  * The next character denotes the gender of the person.
  * The following two characters are used to indicate the age of the person.
  * The last two characters determine the seat allotted to that person.



Return _the number of passengers who are**strictly****more than 60 years old**._

**Example 1:**
    
    
    **Input:** details = ["7868190130M7522","5303914400F9211","9273338290F4010"]
    **Output:** 2
    **Explanation:** The passengers at indices 0, 1, and 2 have ages 75, 92, and 40. Thus, there are 2 people who are over 60 years old.
    

**Example 2:**
    
    
    **Input:** details = ["1313579440F2036","2921522980M5644"]
    **Output:** 0
    **Explanation:** None of the passengers are older than 60.
    

**Constraints:**

  * `1 <= details.length <= 100`
  * `details[i].length == 15`
  * `details[i] consists of digits from '0' to '9'.`
  * `details[i][10] is either 'M' or 'F' or 'O'.`
  * The phone numbers and seat numbers of the passengers are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2678_NumberOfSeniorCitizens_Approach1.java`](./Solution2678_NumberOfSeniorCitizens_Approach1.java)

```java
import java.util.*;

public class Solution2678_NumberOfSeniorCitizens_Approach1 {

    public int countSeniors(String[] details) {
        int seniorCount = 0;

        // Iterate through each passenger's details
        for (String passengerInfo : details) {
            // Extract the age from the passengerInfo string
            // Age is located at index 11 and 12 (2 characters)
            int age = Integer.parseInt(passengerInfo.substring(11, 13));

            // Check if the passenger is a senior (strictly over 60 years old)
            if (age > 60) {
                seniorCount++;
            }
        }

        return seniorCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2678_NumberOfSeniorCitizens_Approach2.java`](./Solution2678_NumberOfSeniorCitizens_Approach2.java)

```java
import java.util.*;

public class Solution2678_NumberOfSeniorCitizens_Approach2 {

    public int countSeniors(String[] details) {
        int seniorCount = 0;

        // Iterate through each passenger's details
        for (String passengerInfo : details) {
            // Extract the digits of age
            int ageTens = passengerInfo.charAt(11) - '0';
            int ageOnes = passengerInfo.charAt(12) - '0';

            // Calculate the full age
            int age = ageTens * 10 + ageOnes;

            // Check if the passenger is a senior (strictly over 60 years old)
            if (age > 60) {
                seniorCount++;
            }
        }

        return seniorCount;
    }
}
```

### 💡 Approach 3: ✅✅[C++/Java/Python/JS] BEATS 💯⚡⌛| EASY SOLUTION 🗝️ with EXPLANATION🍨 — [`Solution2678_NumberOfSeniorCitizens_Approach3.java`](./Solution2678_NumberOfSeniorCitizens_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks to count the number of seniors in a list of details. A senior is defined as someone whose age is greater than 60. Each string in the input contains the person's details, and the age is embedded in the string at a specific position (from index 11 to 12). The goal is to extract the age, check if it’s greater than 60, and count how many such seniors are present.

**Approach**

1. Loop through each person's details in the list.
2. Extract the age from the 11th and 12th characters of the string. These two characters represent the tens and ones place of the age.
3. Convert these characters into an integer to get the age.
4. If the age is greater than 60, increment the senior count.
5. Continue this for all the strings in the list.
6. Return the total count of seniors.

**Complexity**

- **Time Complexity**: `O(n)`, where `n` is the number of people in the list. We loop through each string once, performing constant-time operations for each string.
- **Space Complexity**: `O(1)`, as we only need a few extra variables to store intermediate results (the senior count and age).

_Explanation source: [original post](https://leetcode.com/problems/number-of-senior-citizens/solutions/6280863/)_

```java
import java.util.*;

public class Solution2678_NumberOfSeniorCitizens_Approach3 {
    public int countSeniors(String[] det) {
        int ct=0;
        for(String s:det){
            int age=10*(s.charAt(11)-'0')+s.charAt(12)-'0';
            if(age>60)
            ct++;
        }
        return ct;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2678_NumberOfSeniorCitizens_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2678_number_of_senior_citizens/java/Solution2678_NumberOfSeniorCitizens_Approach1Test.java)
- [`Solution2678_NumberOfSeniorCitizens_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2678_number_of_senior_citizens/java/Solution2678_NumberOfSeniorCitizens_Approach2Test.java)
- [`Solution2678_NumberOfSeniorCitizens_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2678_number_of_senior_citizens/java/Solution2678_NumberOfSeniorCitizens_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
