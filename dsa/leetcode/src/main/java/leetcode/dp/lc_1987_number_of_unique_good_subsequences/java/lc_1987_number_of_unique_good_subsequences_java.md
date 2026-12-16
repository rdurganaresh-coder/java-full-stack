<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1987 — Number of Unique Good Subsequences

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1987** | 🔴 Hard | String, Dynamic Programming | [`Solution1987_NumberOfUniqueGoodSubsequences_Approach1.java`](./Solution1987_NumberOfUniqueGoodSubsequences_Approach1.java) · [`Solution1987_NumberOfUniqueGoodSubsequences_Approach2.java`](./Solution1987_NumberOfUniqueGoodSubsequences_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-unique-good-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `binary`. A **subsequence** of `binary` is considered **good** if it is **not empty** and has **no leading zeros** (with the exception of `"0"`).

Find the number of **unique good subsequences** of `binary`.

  * For example, if `binary = "001"`, then all the **good** subsequences are `["0", "0", "1"]`, so the **unique** good subsequences are `"0"` and `"1"`. Note that subsequences `"00"`, `"01"`, and `"001"` are not good because they have leading zeros.



Return _the number of**unique good subsequences** of _`binary`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **subsequence** is a sequence that can be derived from another sequence by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** binary = "001"
    **Output:** 2
    **Explanation:** The good subsequences of binary are ["0", "0", "1"].
    The unique good subsequences are "0" and "1".
    

**Example 2:**
    
    
    **Input:** binary = "11"
    **Output:** 2
    **Explanation:** The good subsequences of binary are ["1", "1", "11"].
    The unique good subsequences are "1" and "11".

**Example 3:**
    
    
    **Input:** binary = "101"
    **Output:** 5
    **Explanation:** The good subsequences of binary are ["1", "0", "1", "10", "11", "101"]. 
    The unique good subsequences are "0", "1", "10", "11", and "101".
    

**Constraints:**

  * `1 <= binary.length <= 10^5`
  * `binary` consists of only `'0'`s and `'1'`s.

---

## ☕ Java Solutions

### 💡 Approach 1: Split sequences ending with 0 and 1 (Algorithm explained) — [`Solution1987_NumberOfUniqueGoodSubsequences_Approach1.java`](./Solution1987_NumberOfUniqueGoodSubsequences_Approach1.java)

#### 📝 Explanation

**Intuition**

Since its binary string, sub-sequence can only end with '1' or '0'. This can be used to build up our algorithm.  Instead of actual squences, we will use the infered counts for them.

**Important observation:**
Each append of '1' or '0' to some sequence will create a new unique sequence.

So we will count our sequences for given ith position by taking help from sequences for (i-1)th position.

Lets keep track of two counts, first the count of sequences which ends with 1 (endWith1). And second the count of sequences which ends with 0 (endWith0).

Iterating from left to right in binary string:
1. If we encounter '0' than we can append this 0 to all existing endWith0 and endWith1 sequences. Leading to new endWith0 => endWith0 + endWith1 (As appending 0 in end of different sequences gives different unique strings). We also check if atleast one "0" is encountered, since standalone "0" is valid sequence.
2. If we encounter '1' than we can append this 1 to all existing endWith0 and endWith1 sequences. Leading to new endWith1 => endWith0 + endWith1 + 1 (why this extra 1, read below).

Technically we will always have only one "1" unique sequence and only one "0" unique sequence. But our above calculation logic is bit different for both. Why is that?
Lets see it by example:

**Case 1**:
Lets say string was "111", not adding "1" to strings ending with 1 set, instead will increment total count by one in end.

First '1':
-----> endsWith1: [1]
Second '1':
-----> endsWith1: [11]
Third '1':
-----> endsWith1: [111]

See we have a loss here by the time we reach 3rd '1'. Total count in set is 1 and incrementing by one for sequence "1" equals to 2.

But it should be like below:

First '1':
-----> endsWith1: [1]
Second '1':
-----> endsWith1: [11, 1]
Third '1':
-----> endsWith1: [111, 11, 1]

Total count => 3 (correct answer)

**Note** that "1" is ALWAYS carried forward in the set, not duplicated.

**Case 2**:
Binary string is "100", not adding "0" to strings ending with 0 set, instead will increment total count by one in end.

Pos 0: '1'
-----> endsWith1: [1], endsWith0: []
Pos 1: '0'
-----> endsWith1: [1], endsWith0: [10]
Pos 2: '0'
-----> endsWith1: [1], endsWith0: [100, 10]

Note that "10" in endsWith0 in last iteration came from appending zero to endsWith1 entry of "1")

Total count in set is endsWith1 + endsWith0 counts => 3 and incrementing it by one more for sequence "0" equals to 4. Which is correct answer (1, 100, 10, 0).

Now assume we had followed the approach of 0 appending same as 1 appending from above.

Pos 0: '1'
-----> endsWith1: [1], endsWith0: []
Pos 1: '0'
-----> endsWith1: [1], endsWith0: [10, 0]
Pos 2: '0'
-----> endsWith1: [1], endsWith0: [100, 10, 00, 0]

Total count => endsWith1 + endsWith0 => 5 (WRONG)

See in last iteration we got invalid entry of "00". So we cant follow same approach for both the cases and reason why we separate out one "0" sequence compared to one "1" sequence. Hence why we split 1 ending and 0 ending sequences. Otherwise we could have directly doubled in each iteration (sed lyf!).

I hope above examples fills missing pieces from other solutions.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/number-of-unique-good-subsequences/solutions/6190391/)_

```java
import java.util.*;

public class Solution1987_NumberOfUniqueGoodSubsequences_Approach1 {
    public int numberOfUniqueGoodSubsequences(String binary) {
        int mod = (int) 1e9 + 7;
        int endsWithZero = 0;
        int endsWithOne = 0;
        int seenZero = 0;

        for(int i = 0; i < binary.length(); i++) {
            if(binary.charAt(i) == '0') {
                endsWithZero = (endsWithZero + endsWithOne) % mod;
                seenZero = 1;
            } else {
                endsWithOne = (endsWithZero + endsWithOne + 1) % mod;
            }
        }

        return (endsWithZero + endsWithOne + seenZero) % mod;
    }
}
```

### 💡 Approach 2: INTUTIVE SOLUTION !!!! — [`Solution1987_NumberOfUniqueGoodSubsequences_Approach2.java`](./Solution1987_NumberOfUniqueGoodSubsequences_Approach2.java)

```java
import java.util.*;

public class Solution1987_NumberOfUniqueGoodSubsequences_Approach2 {
    public int numberOfUniqueGoodSubsequences(String input) {
        int constant = (int) 1e9 + 7;
        int zeroEnd = 0;
        int oneEnd = 0;
        int flagZero = 0;

        for (int idx = 0; idx < input.length(); idx++) {
            if (input.charAt(idx) == '0') {
                zeroEnd = (zeroEnd + oneEnd) % constant;
                flagZero = 1;
            } else {
                oneEnd = (zeroEnd + oneEnd + 1) % constant;
            }
        }

        return (zeroEnd + oneEnd + flagZero) % constant;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1987_NumberOfUniqueGoodSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1987_number_of_unique_good_subsequences/java/Solution1987_NumberOfUniqueGoodSubsequences_Approach1Test.java)
- [`Solution1987_NumberOfUniqueGoodSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1987_number_of_unique_good_subsequences/java/Solution1987_NumberOfUniqueGoodSubsequences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
