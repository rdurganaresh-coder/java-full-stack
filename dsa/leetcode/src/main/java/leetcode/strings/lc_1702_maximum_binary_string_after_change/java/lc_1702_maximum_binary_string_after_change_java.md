<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1702 — Maximum Binary String After Change

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1702** | 🟡 Medium | String, Greedy | [`Solution1702_MaximumBinaryStringAfterChange_Approach1.java`](./Solution1702_MaximumBinaryStringAfterChange_Approach1.java) · [`Solution1702_MaximumBinaryStringAfterChange_Approach2.java`](./Solution1702_MaximumBinaryStringAfterChange_Approach2.java) · [`Solution1702_MaximumBinaryStringAfterChange_Approach3.java`](./Solution1702_MaximumBinaryStringAfterChange_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-binary-string-after-change/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a binary string `binary` consisting of only `0`'s or `1`'s. You can apply each of the following operations any number of times:

  * Operation 1: If the number contains the substring `"00"`, you can replace it with `"10"`. 
    * For example, `"_00_ 010" -> "_10_ 010`"
  * Operation 2: If the number contains the substring `"10"`, you can replace it with `"01"`. 
    * For example, `"000 _10_ " -> "000 _01_ "`



_Return the**maximum binary string** you can obtain after any number of operations. Binary string `x` is greater than binary string `y` if `x`'s decimal representation is greater than `y`'s decimal representation._

**Example 1:**
    
    
    **Input:** binary = "000110"
    **Output:** "111011"
    **Explanation:** A valid transformation sequence can be:
    "0001 _10_ " -> "0001 _01_ " 
    "_00_ 0101" -> "_10_ 0101" 
    "1 _00_ 101" -> "1 _10_ 101" 
    "110 _10_ 1" -> "110 _01_ 1" 
    "11 _00_ 11" -> "11 _10_ 11"
    

**Example 2:**
    
    
    **Input:** binary = "01"
    **Output:** "01"
    **Explanation:** "01" cannot be transformed any further.
    

**Constraints:**

  * `1 <= binary.length <= 10^5`
  * `binary` consist of `'0'` and `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Most Optimal Observation Based Approach! — [`Solution1702_MaximumBinaryStringAfterChange_Approach1.java`](./Solution1702_MaximumBinaryStringAfterChange_Approach1.java)

#### 📝 Explanation

**Intuition**

The operations allow us to transform substrings `"00"` into `"10"` and `"10"` into `"01"`.
These operations effectively let us move zeros toward the right side of the string and merge multiple zeros into a single movable zero.

A key observation is that if there are multiple zeros in the string, we can convert the string into one that contains all `'1'` characters except for a single `'0'`.
The position of this final zero depends on:

* The index of the **first zero** in the original string
* The **total number of zeros**

The final zero will end up at:

All other positions become `'1'`.

If there are no zeros, the string is already maximum.

---

**Approach**

We iterate through the string once to determine two things:

1. The index of the first occurrence of `'0'`
2. The total number of zeros in the string

If there are no zeros, we simply return the original string.

Otherwise, we compute the final position where the single zero will appear using:

Then we construct the result string of length `n`:

* Place `'0'` at `final_zero_index`
* Fill all other positions with `'1'`

This works because the allowed operations guarantee that all zeros can be consolidated into one position while maximizing the lexicographical value.

---

**Complexity**

* Time complexity: $$O(n)$$
  We traverse the string once to count zeros and once to build the result.

* Space complexity: $$O(n)$$
  We use a StringBuilder to construct the final string.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-string-after-change/solutions/7593215/)_

```java
import java.util.*;

public class Solution1702_MaximumBinaryStringAfterChange_Approach1 {
    public String maximumBinaryString(String binary) {
        // Pattern Observation Based Sawaal
        int n = binary.length();
        int first_zero_idx = -1;
        int total_zeroes = 0;
        for(int i=0; i<n; i++){
            if(binary.charAt(i)=='0'){
                if(first_zero_idx==-1) first_zero_idx = i;
                total_zeroes++;
            }
        }

        StringBuilder sb = new StringBuilder(); // build final ans
        int final_zero_idx = first_zero_idx + total_zeroes-1; // 0 only at this idx
        for(int i=0; i<n; i++){
            if(i==final_zero_idx) sb.append('0');
            else sb.append('1');
        }
        return sb.toString(); // ans
    }
}
```

### 💡 Approach 2: Maximum Binary String After Change — [`Solution1702_MaximumBinaryStringAfterChange_Approach2.java`](./Solution1702_MaximumBinaryStringAfterChange_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-string-after-change/solutions/8625377/)_

```java
import java.util.*;

public class Solution1702_MaximumBinaryStringAfterChange_Approach2 {
  public String maximumBinaryString(String binary) {
    int m = binary.length();
    String ans = new String("1".repeat(m));
    char[] arr = ans.toCharArray();
    int noOfZero = 0, FirstOccurOfZero = -1, flag = 0;
    for (int i = 0; i < m; i++) {
      if (flag == 0 && binary.charAt(i) == '0') {
        flag = 1;
        FirstOccurOfZero = i;
      }
      if (binary.charAt(i) == '0')
        noOfZero++;
    }
    if (flag == 0)
      return binary;
    arr[FirstOccurOfZero + noOfZero - 1] = '0';
    return new String(arr);
  }
}
```

### 💡 Approach 3: JAVA — [`Solution1702_MaximumBinaryStringAfterChange_Approach3.java`](./Solution1702_MaximumBinaryStringAfterChange_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-string-after-change/solutions/8481501/)_

```java
import java.util.*;

public class Solution1702_MaximumBinaryStringAfterChange_Approach3 {
    public String maximumBinaryString(String s) {
          int cz =0,cone=0;
        for(char ch :s.toCharArray()){
            if (ch == '0') {
                cz++;
            }
        }
        if(cz<=1){
            return s;
        }
        if(s.startsWith("1")){
            for(char ch :s.toCharArray()){
                if (ch == '1') {
                    cone++;
                }
                if(ch=='0'){
                    break;
                }
            }
        }
        int l = cone+cz -1;
        StringBuilder builder = new StringBuilder();
        for(int i =0;i<s.length();i++){
            if(i==l){
                builder.append("0");
            }
            else {
                builder.append("1");
            }
        }
       // System.out.println(builder);
        return builder.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1702_MaximumBinaryStringAfterChange_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1702_maximum_binary_string_after_change/java/Solution1702_MaximumBinaryStringAfterChange_Approach1Test.java)
- [`Solution1702_MaximumBinaryStringAfterChange_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1702_maximum_binary_string_after_change/java/Solution1702_MaximumBinaryStringAfterChange_Approach2Test.java)
- [`Solution1702_MaximumBinaryStringAfterChange_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1702_maximum_binary_string_after_change/java/Solution1702_MaximumBinaryStringAfterChange_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
