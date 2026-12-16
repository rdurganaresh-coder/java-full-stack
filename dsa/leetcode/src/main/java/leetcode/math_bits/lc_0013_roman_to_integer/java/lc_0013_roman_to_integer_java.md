<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #13 — Roman to Integer

### *Bit Manipulation & Math · Hash Table, Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#13** | 🟢 Easy | Hash Table, Math, String | [`Solution0013_RomanToInteger_Approach1.java`](./Solution0013_RomanToInteger_Approach1.java) · [`Solution0013_RomanToInteger_Approach2.java`](./Solution0013_RomanToInteger_Approach2.java) · [`Solution0013_RomanToInteger_Approach3.java`](./Solution0013_RomanToInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/roman-to-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Roman numerals are represented by seven different symbols: `I`, `V`, `X`, `L`, `C`, `D` and `M`.
    
    
    **Symbol**       **Value**
    I             1
    V             5
    X             10
    L             50
    C             100
    D             500
    M             1000

For example, `2` is written as `II` in Roman numeral, just two ones added together. `12` is written as `XII`, which is simply `X + II`. The number `27` is written as `XXVII`, which is `XX + V + II`.

Roman numerals are usually written largest to smallest from left to right. However, the numeral for four is not `IIII`. Instead, the number four is written as `IV`. Because the one is before the five we subtract it making four. The same principle applies to the number nine, which is written as `IX`. There are six instances where subtraction is used:

  * `I` can be placed before `V` (5) and `X` (10) to make 4 and 9. 
  * `X` can be placed before `L` (50) and `C` (100) to make 40 and 90. 
  * `C` can be placed before `D` (500) and `M` (1000) to make 400 and 900.



Given a roman numeral, convert it to an integer.

**Example 1:**
    
    
    **Input:** s = "III"
    **Output:** 3
    **Explanation:** III = 3.
    

**Example 2:**
    
    
    **Input:** s = "LVIII"
    **Output:** 58
    **Explanation:** L = 50, V= 5, III = 3.
    

**Example 3:**
    
    
    **Input:** s = "MCMXCIV"
    **Output:** 1994
    **Explanation:** M = 1000, CM = 900, XC = 90 and IV = 4.
    

**Constraints:**

  * `1 <= s.length <= 15`
  * `s` contains only the characters `('I', 'V', 'X', 'L', 'C', 'D', 'M')`.
  * It is **guaranteed** that `s` is a valid roman numeral in the range `[1, 3999]`.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Looping two characters at a time. — [`Solution0013_RomanToInteger_Approach1.java`](./Solution0013_RomanToInteger_Approach1.java)

#### 📝 Explanation

**Intuition**

Looping two characters at a time.

**Solution Video Link**

**[⭐️ 13. Roman to Integer video is available from here](https://youtu.be/yUYp0LlVXH4)**

**You can understand my solution with visualization and I have +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

The description includes the example of `27`. **If the values are written from left to right in descending order, simply adding each number one by one will give the result.**

But numbers like `4` and `9` are represented as a single number **using two Roman numerals**.

---

⭐️ Points

Basically, you just need to convert either one or two characters into a number to get the answer.

---

**How do we determine if it’s one or two characters?**

Since a single number can use up to two Roman characters, **we loop through the string two characters at a time, shifting by one each time**.

Let’s take a look at this example.

In the first loop, we use `X` and `I`. In this case, the second character `I` is less than `X`. `I` is `1` and `X` is `10`. That means we can simply add `X` to result variable, **because `10 → 1` is a descending order**. It's the same as `27` or `58` above.

Next, we use `I` and `V`. In this case, the second character `V` is greater than `I`, because `V` is `5` and `I` is `1`.

The description says "there are six instances where subtraction is used."

Look at all the first characters and the second characters. The first characters are less than the second characters.

The current first character is `I` and the second character is `V`, so we are using two Roman characters to form a single number.

In this case, we subtract `I`(= `1`) from result variable, because in the next loop, we will add `V`(= `5`), so the total of `I` and `V` will be `4` in the end.

The next two number is `V` and nothing(= out of bounds), so we stop iteration.

The last point is that as I told you, we should add `V` before return the answer, because one of values was out of bounds, that's why we couldn't add the last Roman chartacter which is `V`.

Before we start looping, we have `HashMap` to combine Roman and Integer, so that we can convert Roman to Integer easily.

In the solution code,

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

- Time complexity: $$O(n)$$
`n` is the length of the input string.

- Space complexity: $$O(1)$$
The dictionary `roman` always has a fixed size of seven key-value pairs, regardless of the input size, so it uses constant space.

**⭐️ Subscribe URL**

**⭐️ Related question**

**12 - Integer To Roman**

**[⭐️ 12. Integer to Roman video is available from here](https://youtu.be/SFDETXM6-6Y)**

_Explanation source: [original post](https://leetcode.com/problems/roman-to-integer/solutions/5848685/)_

```java
import java.util.*;

public class Solution0013_RomanToInteger_Approach1 {
    public int romanToInt(String s) {
        int res = 0;
        Map<Character, Integer> roman = new HashMap<>();
        roman.put('I', 1);
        roman.put('V', 5);
        roman.put('X', 10);
        roman.put('L', 50);
        roman.put('C', 100);
        roman.put('D', 500);
        roman.put('M', 1000);

        for (int i = 0; i < s.length() - 1; i++) {
            if (roman.get(s.charAt(i)) < roman.get(s.charAt(i + 1))) {
                res -= roman.get(s.charAt(i));
            } else {
                res += roman.get(s.charAt(i));
            }
        }

        return res + roman.get(s.charAt(s.length() - 1));        
    }
}
```

### 💡 Approach 2: 🏛️ "Decode Roman Numerals in ONE Pass! 💥🔥 Beat 100% With This Elegant Trick! 🚀🧠 #LeetCode13" — [`Solution0013_RomanToInteger_Approach2.java`](./Solution0013_RomanToInteger_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Roman numerals encode numbers by adding or subtracting specific symbols:
I=1, V=5, X=10, L=50, C=100, D=500, M=1000.

If a smaller numeral appears before a larger one, it means subtract (e.g., IV = 4).
Otherwise, simply add them all up.

✅ So the idea is:
Loop through the string, and when you see a smaller value before a bigger one → subtract it. Otherwise → add it.
**Approach**

<!-- Describe your approach to solving the problem. -->
Use a map of Roman characters to their integer values.

Initialize result = 0.

Loop through the string:

If current value < next value → subtract current.

Else → add current.

At the end, result contains the integer value.
**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/roman-to-integer/solutions/6985405/)_

```java
import java.util.*;

public class Solution0013_RomanToInteger_Approach2 {
    public int romanToInt(String s) {
        Map<Character, Integer> map = Map.of(
            'I', 1, 'V', 5, 'X', 10,
            'L', 50, 'C', 100, 'D', 500, 'M', 1000
        );

        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            int curr = map.get(s.charAt(i));
            int next = (i + 1 < s.length()) ? map.get(s.charAt(i + 1)) : 0;

            if (curr < next) {
                result -= curr;
            } else {
                result += curr;
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: 💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌 — [`Solution0013_RomanToInteger_Approach3.java`](./Solution0013_RomanToInteger_Approach3.java)

#### 📝 Explanation

**Intuition**

Roman numerals use specific rules:
- If a smaller numeral comes before a larger one, it is subtracted (e.g., `IV = 4`).
- Otherwise, the values are added (e.g., `VI = 6`).
We can traverse the string, compare each numeral with the next, and decide whether to add or subtract.

**Approach**

1. Create a helper function to map Roman numerals (`I`, `V`, `X`, etc.) to their integer values.
2. Initialize a variable `result` to store the final integer value.
3. Loop through the string:
   - If the current numeral is smaller than the next numeral, subtract its value from `result`.
   - Otherwise, add its value to `result`.
4. Return the final `result`.

**Complexity**

- **Time Complexity**: `O(n)`
  The string is traversed once, where `n` is its length.
- **Space Complexity**: `O(1)`
  Only a few variables are used; no additional data structures.

_Explanation source: [original post](https://leetcode.com/problems/roman-to-integer/solutions/6333315/)_

```java
import java.util.*;

public class Solution0013_RomanToInteger_Approach3 {
    public int romanToInt(String s) {
        int ans = 0, num = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            switch (s.charAt(i)) {
                case 'I':
                    num = 1;
                    break;
                case 'V':
                    num = 5;
                    break;
                case 'X':
                    num = 10;
                    break;
                case 'L':
                    num = 50;
                    break;
                case 'C':
                    num = 100;
                    break;
                case 'D':
                    num = 500;
                    break;
                case 'M':
                    num = 1000;
                    break;
            }
            if (4 * num < ans)
                ans -= num;
            else
                ans += num;
        }
        return ans;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0013_RomanToInteger_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0013_roman_to_integer/java/Solution0013_RomanToInteger_Approach1Test.java)
- [`Solution0013_RomanToInteger_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0013_roman_to_integer/java/Solution0013_RomanToInteger_Approach2Test.java)
- [`Solution0013_RomanToInteger_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0013_roman_to_integer/java/Solution0013_RomanToInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
