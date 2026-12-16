<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2375 — Construct Smallest Number From DI String

### *Backtracking · String, Backtracking, Stack, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2375** | 🟡 Medium | String, Backtracking, Stack, Greedy | [`Solution2375_ConstructSmallestNumberFromDiString_Approach1.java`](./Solution2375_ConstructSmallestNumberFromDiString_Approach1.java) · [`Solution2375_ConstructSmallestNumberFromDiString_Approach2.java`](./Solution2375_ConstructSmallestNumberFromDiString_Approach2.java) · [`Solution2375_ConstructSmallestNumberFromDiString_Approach3.java`](./Solution2375_ConstructSmallestNumberFromDiString_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-smallest-number-from-di-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `pattern` of length `n` consisting of the characters `'I'` meaning **increasing** and `'D'` meaning **decreasing**.

A **0-indexed** string `num` of length `n + 1` is created using the following conditions:

  * `num` consists of the digits `'1'` to `'9'`, where each digit is used **at most** once.
  * If `pattern[i] == 'I'`, then `num[i] < num[i + 1]`.
  * If `pattern[i] == 'D'`, then `num[i] > num[i + 1]`.



Return _the lexicographically**smallest** possible string _`num` _that meets the conditions._

**Example 1:**
    
    
    **Input:** pattern = "IIIDIDDD"
    **Output:** "123549876"
    **Explanation:** At indices 0, 1, 2, and 4 we must have that num[i] < num[i+1].
    At indices 3, 5, 6, and 7 we must have that num[i] > num[i+1].
    Some possible values of num are "245639871", "135749862", and "123849765".
    It can be proven that "123549876" is the smallest possible num that meets the conditions.
    Note that "123414321" is not possible because the digit '1' is used more than once.

**Example 2:**
    
    
    **Input:** pattern = "DDD"
    **Output:** "4321"
    **Explanation:**
    Some possible values of num are "9876", "7321", and "8742".
    It can be proven that "4321" is the smallest possible num that meets the conditions.
    

**Constraints:**

  * `1 <= pattern.length <= 8`
  * `pattern` consists of only the letters `'I'` and `'D'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2375_ConstructSmallestNumberFromDiString_Approach1.java`](./Solution2375_ConstructSmallestNumberFromDiString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

If we meet `I`,`II`,`III`...
we can greedily pick the smallest numebr.

If we meet `D`,
we can pick second smallest and then pick the smallest,
like 21.

If we meet `D`,
we can pick the third smallest, then the second smallest, then the smallest,
like 321.
<br>

**Explanation**

1 2 3 4 5 6 7 8 9
D D I D D I D D

Match the input string and the sequence 1,2,3,4,5,6,7,8,9.
Reverse all numbers between "I".

For example:
first \'I\' at 3, then reverse `1,2,3`, we have `3,2,1`
second \'I\' at 6, then reverse `4,5,6`, we have `6,5,4`
Reverse the last group `7,8,9`, we have `9,8,7`

Final result for D D I D D I D D,
is `3,2,1,6,5,4,9,8,7`

We can have multiple approach to implement this process.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

<br>

**More DI string problems**

[942. DI String Match](https://leetcode.com/problems/di-string-match/discuss/194904/C%2B%2BJavaPython-Straight-Forward)
[903. Valid Permutations for DI Sequence](https://leetcode.com/problems/valid-permutations-for-di-sequence/discuss/168278/C%2B%2BJavaPython-DP-Solution-O(N2))

_Explanation source: [original post](https://leetcode.com/problems/construct-smallest-number-from-di-string/solutions/2422380/)_

```java
import java.util.*;

public class Solution2375_ConstructSmallestNumberFromDiString_Approach1 {

    // Check if the current sequence matches the pattern of 'I' and 'D'
    private boolean check(String sequence, String pattern) {
        for (int index = 0; index < pattern.length(); index++) {
            if (pattern.charAt(index) == 'I') {
                // Ensure the sequence is in increasing order at 'I' positions
                if (sequence.charAt(index) > sequence.charAt(index + 1)) {
                    return false;
                }
            } else {
                // Ensure the sequence is in decreasing order at 'D' positions
                if (sequence.charAt(index) < sequence.charAt(index + 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public String smallestNumber(String pattern) {
        int patternLength = pattern.length();
        char[] numberSequence = new char[patternLength + 1];

        // Create a sequence of numbers from '1' to 'n+1'
        for (int position = 0; position <= patternLength; position++) {
            numberSequence[position] = (char) ('1' + position);
        }

        // Generate permutations and check for the correct pattern
        while (!check(new String(numberSequence), pattern)) {
            if (!findNextPermutation(numberSequence)) {
                break;
            }
        }

        return new String(numberSequence);
    }

    // Custom implementation of the next permutation function
    private boolean findNextPermutation(char[] numberSequence) {
        int lastIncreasingIndex = numberSequence.length - 2;

        // Find the rightmost character smaller than its next character
        while (
            lastIncreasingIndex >= 0 &&
            numberSequence[lastIncreasingIndex] >=
            numberSequence[lastIncreasingIndex + 1]
        ) {
            lastIncreasingIndex--;
        }
        if (lastIncreasingIndex == -1) return false;

        // Find the rightmost character greater than numberSequence[lastIncreasingIndex]
        // and swap
        int swapIndex = numberSequence.length - 1;
        while (
            numberSequence[swapIndex] <= numberSequence[lastIncreasingIndex]
        ) {
            swapIndex--;
        }
        swapCharacters(numberSequence, lastIncreasingIndex, swapIndex);

        // Reverse the suffix to get the next lexicographically smallest permutation
        reverseSuffix(
            numberSequence,
            lastIncreasingIndex + 1,
            numberSequence.length - 1
        );
        return true;
    }

    private void swapCharacters(char[] array, int firstIdx, int secondIdx) {
        char temp = array[firstIdx];
        array[firstIdx] = array[secondIdx];
        array[secondIdx] = temp;
    }

    private void reverseSuffix(char[] array, int startIdx, int endIdx) {
        while (startIdx < endIdx) {
            swapCharacters(array, startIdx, endIdx);
            startIdx++;
            endIdx--;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2375_ConstructSmallestNumberFromDiString_Approach2.java`](./Solution2375_ConstructSmallestNumberFromDiString_Approach2.java)

```java
import java.util.*;

public class Solution2375_ConstructSmallestNumberFromDiString_Approach2 {

    public String smallestNumber(String pattern) {
        return String.valueOf(findSmallestNumber(pattern, 0, 0, 0));
    }

    // Recursively find the smallest number that satisfies the pattern
    private int findSmallestNumber(
        String pattern,
        int currentPosition,
        int usedDigitsMask,
        int currentNum
    ) {
        // Base case: return the current number when the whole pattern is processed
        if (currentPosition > pattern.length()) return currentNum;

        int result = Integer.MAX_VALUE;
        int lastDigit = currentNum % 10;
        boolean shouldIncrement =
            currentPosition == 0 || pattern.charAt(currentPosition - 1) == 'I';

        // Try all possible digits (1 to 9) that are not yet used and follow the pattern
        for (int currentDigit = 1; currentDigit <= 9; ++currentDigit) {
            if (
                (usedDigitsMask & (1 << currentDigit)) == 0 &&
                currentDigit > lastDigit == shouldIncrement
            ) result = Math.min(
                result,
                findSmallestNumber(
                    pattern,
                    currentPosition + 1,
                    usedDigitsMask | (1 << currentDigit),
                    currentNum * 10 + currentDigit
                )
            );
        }

        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2375_ConstructSmallestNumberFromDiString_Approach3.java`](./Solution2375_ConstructSmallestNumberFromDiString_Approach3.java)

```java
import java.util.*;

public class Solution2375_ConstructSmallestNumberFromDiString_Approach3 {

    public String smallestNumber(String pattern) {
        StringBuilder result = new StringBuilder();

        // Start building the sequence by calling the helper function
        buildSequence(0, 0, pattern.toCharArray(), result);
        // Reverse the final result
        return result.reverse().toString();
    }

    // Recursively build the sequence
    int buildSequence(
        int currentIndex,
        int currentCount,
        char[] patternArray,
        StringBuilder result
    ) {
        if (currentIndex != patternArray.length) {
            if (patternArray[currentIndex] == 'I') buildSequence(
                // If 'I', increment the count and move to the next index
                currentIndex + 1,
                currentIndex + 1,
                patternArray,
                result
            );
            else currentCount = buildSequence(
                // If 'D', keep the count and move to the next index
                currentIndex + 1,
                currentCount,
                patternArray,
                result
            );
        }

        result.append(currentCount + 1);
        // Return the next count for the sequence
        return currentCount + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2375_ConstructSmallestNumberFromDiString_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2375_construct_smallest_number_from_di_string/java/Solution2375_ConstructSmallestNumberFromDiString_Approach1Test.java)
- [`Solution2375_ConstructSmallestNumberFromDiString_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2375_construct_smallest_number_from_di_string/java/Solution2375_ConstructSmallestNumberFromDiString_Approach2Test.java)
- [`Solution2375_ConstructSmallestNumberFromDiString_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2375_construct_smallest_number_from_di_string/java/Solution2375_ConstructSmallestNumberFromDiString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
