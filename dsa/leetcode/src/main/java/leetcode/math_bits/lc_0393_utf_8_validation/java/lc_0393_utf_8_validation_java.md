<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #393 — UTF-8 Validation

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#393** | 🟡 Medium | Array, Bit Manipulation | [`Solution0393_Utf8Validation_Approach1.java`](./Solution0393_Utf8Validation_Approach1.java) · [`Solution0393_Utf8Validation_Approach2.java`](./Solution0393_Utf8Validation_Approach2.java) | [Open Problem](https://leetcode.com/problems/utf-8-validation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `data` representing the data, return whether it is a valid **UTF-8** encoding (i.e. it translates to a sequence of valid UTF-8 encoded characters).

A character in **UTF8** can be from **1 to 4 bytes** long, subjected to the following rules:

  1. For a **1-byte** character, the first bit is a `0`, followed by its Unicode code.
  2. For an **n-bytes** character, the first `n` bits are all one's, the `n + 1` bit is `0`, followed by `n - 1` bytes with the most significant `2` bits being `10`.



This is how the UTF-8 encoding would work:
    
    
         Number of Bytes   |        UTF-8 Octet Sequence
                           |              (binary)
       --------------------+-----------------------------------------
                1          |   0xxxxxxx
                2          |   110xxxxx 10xxxxxx
                3          |   1110xxxx 10xxxxxx 10xxxxxx
                4          |   11110xxx 10xxxxxx 10xxxxxx 10xxxxxx
    

`x` denotes a bit in the binary form of a byte that may be either `0` or `1`.

**Note:** The input is an array of integers. Only the **least significant 8 bits** of each integer is used to store the data. This means each integer represents only 1 byte of data.

**Example 1:**
    
    
    **Input:** data = [197,130,1]
    **Output:** true
    **Explanation:** data represents the octet sequence: 11000101 10000010 00000001.
    It is a valid utf-8 encoding for a 2-bytes character followed by a 1-byte character.
    

**Example 2:**
    
    
    **Input:** data = [235,140,4]
    **Output:** false
    **Explanation:** data represented the octet sequence: 11101011 10001100 00000100.
    The first 3 bits are all one's and the 4th bit is 0 means it is a 3-bytes character.
    The next byte is a continuation byte which starts with 10 and that's correct.
    But the second continuation byte does not start with 10, so it is invalid.
    

**Constraints:**

  * `1 <= data.length <= 2 * 10^4`
  * `0 <= data[i] <= 255`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0393_Utf8Validation_Approach1.java`](./Solution0393_Utf8Validation_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The bit manipulation method involves shifting the bits to get only the bit value of importance:
- 1 byte = 0xxxxxxx
- 2 bytes = 110xxxxx 10xxxxxx
- 3 bytes = 1110xxxx 10xxxxxx 10xxxxxx
- 4 bytes = 11110xxx 10xxxxxx 10xxxxxx 10xxxxxx

We can then use a counter to keep track, if we are in the case for 2, 3 or 4 bytes.

If you are unfamiliar with bit manipulation, here is a solution that check for the value of the integers:
- 0xxxxxxx
\t- `<= 127`
- 10xxxxxx
\t- `>= 128 && <= 191`
- 110xxxxx
\t- `>= 192 && <= 223`
- 1110xxxx
\t- `>= 224 && <= 239`
- 11110xxx
\t- `>= 240 && <= 247`

Thank you for reading~

_Explanation source: [original post](https://leetcode.com/problems/utf-8-validation/solutions/2569031/)_

```java
import java.util.*;

public class Solution0393_Utf8Validation_Approach1 {
  public boolean validUtf8(int[] data) {

    // Number of bytes in the current UTF-8 character
    int numberOfBytesToProcess = 0;

    // For each integer in the data array.
    for (int i = 0; i < data.length; i++) {

      // Get the binary representation. We only need the least significant 8 bits
      // for any given number.
      String binRep = Integer.toBinaryString(data[i]);
      binRep =
          binRep.length() >= 8
              ? binRep.substring(binRep.length() - 8)
              : "00000000".substring(binRep.length() % 8) + binRep;

      // If this is the case then we are to start processing a new UTF-8 character.
      if (numberOfBytesToProcess == 0) {

        // Get the number of 1s in the beginning of the string.
        for (int j = 0; j < binRep.length(); j++) {
          if (binRep.charAt(j) == '0') {
            break;
          }

          numberOfBytesToProcess += 1;
        }

        // 1 byte characters
        if (numberOfBytesToProcess == 0) {
          continue;
        }

        // Invalid scenarios according to the rules of the problem.
        if (numberOfBytesToProcess > 4 || numberOfBytesToProcess == 1) {
          return false;
        }

      } else {

        // Else, we are processing integers which represent bytes which are a part of
        // a UTF-8 character. So, they must adhere to the pattern `10xxxxxx`.
        if (!(binRep.charAt(0) == '1' && binRep.charAt(1) == '0')) {
          return false;
        }
      }

      // We reduce the number of bytes to process by 1 after each integer.
      numberOfBytesToProcess -= 1;
    }

    // This is for the case where we might not have the complete data for
    // a particular UTF-8 character.
    return numberOfBytesToProcess == 0;
  }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0393_Utf8Validation_Approach2.java`](./Solution0393_Utf8Validation_Approach2.java)

```java
import java.util.*;

public class Solution0393_Utf8Validation_Approach2 {
    public boolean validUtf8(int[] data) {

        // Number of bytes in the current UTF-8 character
        int numberOfBytesToProcess = 0;

        // Masks to check two most significant bits in a byte.
        int mask1 = 1 << 7;
        int mask2 = 1 << 6;

        // For each integer in the data array.
        for(int i = 0; i < data.length; i++) {
            // If this is the case then we are to start processing a new UTF-8 character.
            if (numberOfBytesToProcess == 0) {
                int mask = 1 << 7;
                 while ((mask & data[i]) != 0) {
                    numberOfBytesToProcess += 1;
                    mask = mask >> 1;
                 }

                // 1 byte characters
                if (numberOfBytesToProcess == 0) {
                    continue;
                }

                // Invalid scenarios according to the rules of the problem.
                if (numberOfBytesToProcess > 4 || numberOfBytesToProcess == 1) {
                    return false;
                }

            } else {

                // data[i] should have most significant bit set and
                // second most significant bit unset. So, we use the two masks
                // to make sure this is the case.
                if (!((data[i] & mask1) != 0 && (mask2 & data[i]) == 0)) {
                    return false;
                }
            }

            // We reduce the number of bytes to process by 1 after each integer.
            numberOfBytesToProcess -= 1;
        }

        // This is for the case where we might not have the complete data for
        // a particular UTF-8 character.
        return numberOfBytesToProcess == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0393_Utf8Validation_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0393_utf_8_validation/java/Solution0393_Utf8Validation_Approach1Test.java)
- [`Solution0393_Utf8Validation_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0393_utf_8_validation/java/Solution0393_Utf8Validation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
