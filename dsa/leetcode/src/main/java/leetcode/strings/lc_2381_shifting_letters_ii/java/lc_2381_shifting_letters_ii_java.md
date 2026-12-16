<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2381 — Shifting Letters II

### *Strings · Array, String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2381** | 🟡 Medium | Array, String, Prefix Sum | [`Solution2381_ShiftingLettersIi_Approach1.java`](./Solution2381_ShiftingLettersIi_Approach1.java) · [`Solution2381_ShiftingLettersIi_Approach2.java`](./Solution2381_ShiftingLettersIi_Approach2.java) · [`Solution2381_ShiftingLettersIi_Approach3.java`](./Solution2381_ShiftingLettersIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/shifting-letters-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of lowercase English letters and a 2D integer array `shifts` where `shifts[i] = [start_i, end_i, direction_i]`. For every `i`, **shift** the characters in `s` from the index `start_i` to the index `end_i` (**inclusive**) forward if `direction_i = 1`, or shift the characters backward if `direction_i = 0`.

Shifting a character **forward** means replacing it with the **next** letter in the alphabet (wrapping around so that `'z'` becomes `'a'`). Similarly, shifting a character **backward** means replacing it with the **previous** letter in the alphabet (wrapping around so that `'a'` becomes `'z'`).

Return _the final string after all such shifts to_`s` _are applied_.

**Example 1:**
    
    
    **Input:** s = "abc", shifts = [[0,1,0],[1,2,1],[0,2,1]]
    **Output:** "ace"
    **Explanation:** Firstly, shift the characters from index 0 to index 1 backward. Now s = "zac".
    Secondly, shift the characters from index 1 to index 2 forward. Now s = "zbd".
    Finally, shift the characters from index 0 to index 2 forward. Now s = "ace".

**Example 2:**
    
    
    **Input:** s = "dztz", shifts = [[0,0,0],[1,1,1]]
    **Output:** "catz"
    **Explanation:** Firstly, shift the characters from index 0 to index 0 backward. Now s = "cztz".
    Finally, shift the characters from index 1 to index 1 forward. Now s = "catz".
    

**Constraints:**

  * `1 <= s.length, shifts.length <= 5 * 10^4`
  * `shifts[i].length == 3`
  * `0 <= start_i <= end_i < s.length`
  * `0 <= direction_i <= 1`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2381_ShiftingLettersIi_Approach1.java`](./Solution2381_ShiftingLettersIi_Approach1.java)

```java
import java.util.*;

public class Solution2381_ShiftingLettersIi_Approach1 {

    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diffArray = new int[n]; // Initialize a difference array with all elements set to 0.

        // Process each shift operation
        for (int[] shift : shifts) {
            if (shift[2] == 1) { // If direction is forward (1)
                diffArray[shift[0]]++; // Increment at the start index
                if (shift[1] + 1 < n) {
                    diffArray[shift[1] + 1]--; // Decrement at the end+1 index
                }
            } else { // If direction is backward (0)
                diffArray[shift[0]]--; // Decrement at the start index
                if (shift[1] + 1 < n) {
                    diffArray[shift[1] + 1]++; // Increment at the end+1 index
                }
            }
        }

        StringBuilder result = new StringBuilder(s);
        int numberOfShifts = 0;

        // Apply the shifts to the string
        for (int i = 0; i < n; i++) {
            numberOfShifts = (numberOfShifts + diffArray[i]) % 26; // Update cumulative shifts, keeping within the alphabet range
            if (numberOfShifts < 0) numberOfShifts += 26; // Ensure non-negative shifts

            // Calculate the new character by shifting `s[i]`
            char shiftedChar = (char) ('a' +
                ((s.charAt(i) - 'a' + numberOfShifts) % 26));
            result.setCharAt(i, shiftedChar);
        }

        return result.toString();
    }
}
```

### 💡 Approach 2: Optimised Prefix Sum Detailed Expiation Beats 100% — [`Solution2381_ShiftingLettersIi_Approach2.java`](./Solution2381_ShiftingLettersIi_Approach2.java)

#### 📝 Explanation

**🧠 Problem Understanding and Intuition**

The problem asks us to perform shifts on a string, where each shift operation modifies the letters in a specified range. The challenge is to compute the final result after applying all shifts efficiently.

**🔑 Key Insight**

Instead of applying shifts directly for each operation, we can use a **difference array** technique, which will allow us to perform all operations in an optimal time complexity.

---

**6 jan solution https://surl.li/gmdfks**

**🛠️ Approach**

**🔄 Difference Array**

We use an auxiliary array (difference array) to efficiently manage range update operations. Instead of updating all elements within a range directly, we mark the starting and ending points of the range and use a prefix sum to process the updates later.

**Steps for Range Update**

**1. Marking the Start (L) of the Range**

- If the direction of the shift is **right** (increment), we mark the start of the range by:
  `Diff[L] += 1`
- If the direction is **left** (decrement), we mark it as:
  `Diff[L] -= 1`

**2. Marking the End (R) of the Range**

- If the direction is **right** (increment), mark the end by:
  `Diff[R+1] -= 1`
- If the direction is **left** (decrement), mark the end as:
  `Diff[R+1] += 1`

**3. Processing the Queries**

- After marking the ranges, we compute the **prefix sum** of the `Diff[]` array to get the final updated values.

**Formula for Marking the Range**

- If the direction is **right**:
  `Diff[L] += 1` and `Diff[R+1] -= 1`
- If the direction is **left**:
  `Diff[L] -= 1` and `Diff[R+1] += 1`

**📈 Apply Shift**

- After marking the differences in the auxiliary array, we compute the **cumulative sum** using prefix Sum to determine how much each index of the string should be shifted.

**🔠 Shifting Characters**

- Once we have the cumulative shifts, we apply the shifts to the string characters and return the modified string.
- `Formula =  s[i] = 'a' + (s[i] - 'a' + netShift) % 26; netShift = number of total shift at index i`

---

**📝 Example Walkthrough**

**🔍 Given**

- **String:** `"abc"`
- **Shifts:** `[[0, 1, 1], [1, 2, 0]]`

---

**🔄 Step-by-Step Breakdown**

|| **Initial String:** `"abc"` ||
| --- | --- |
| **Shifts:** `[[0, 1, 1], [1, 2, 0]]` |

**🛠️ Apply Shifts Using Difference Array**

- Create a Difference Array `shift[]` initialized with zeros:

| index | 0 | 1 | 2 | 3 |
| ---   | --- | --- | --- | --- |
| shift | 0 | 0 | 0 | 0 |

**🔼 First Shift [0, 1, 1]** (Shift from index 0 to 1 in +1 direction):

| index | 0 | 1 | 2 | 3 |
| ---   | --- | --- | --- | --- |
| shift | +1 | 0 | -1 | 0 |

**🔽 Second Shift [1, 2, 0]** (Shift from index 1 to 2 in 0 direction):

| index | 0 | 1 | 2 | 3 |
| ---   | --- | --- | --- | --- |
| shift | +1 | -1 | -1 | +1 |

**🔢 Compute Cumulative Shifts**

Now, compute the cumulative sum of the `shift[]` array:

| index            | 0 | 1 | 2 |  3 |
| ---              | --- | --- | --- | --- |
| cumulative shift | 1 | 0 | -1 | +1 |

---

**📝 Apply Shifts to String**

- `'a'` at index 0 is shifted by 1, resulting in `'b'`.
- `'b'` at index 1 is shifted by 0, resulting in `'b'`.
- `'c'` at index 2 is shifted by -1, resulting in `'b'`.

Thus, the final result after applying all the shifts is:

|| **Resulting String:** `"bbb"` ||

---

**🧮 Complexity Analysis**

**⏱️ Time Complexity**

The time complexity is `O(n + m)`, where:
- `n` is the length of the string.
- `m` is the number of shift operations.

This is because:
- We only make two passes through the string—one for processing the shifts and one for applying the final shifts.

**💾 Space Complexity**

The space complexity is `O(n)` due to the auxiliary array used for the shifts.

---

**💻 Final Solution Code**

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters-ii/solutions/6231675/)_

```java
import java.util.*;

public class Solution2381_ShiftingLettersIi_Approach2 {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] shift = new int[n + 1];

        for (int[] shiftOp : shifts) {
            int start = shiftOp[0], end = shiftOp[1], direction = shiftOp[2];
            shift[start] += (direction == 1 ? 1 : -1);
            if (end + 1 < n) shift[end + 1] -= (direction == 1 ? 1 : -1);
        }

        int currentShift = 0;
        for (int i = 0; i < n; ++i) {
            currentShift += shift[i];
            shift[i] = currentShift;
        }

        StringBuilder result = new StringBuilder(s);
        for (int i = 0; i < n; ++i) {
            int netShift = (shift[i] % 26 + 26) % 26;
            result.setCharAt(i, (char) ('a' + (s.charAt(i) - 'a' + netShift) % 26));
        }

        return result.toString();
    }
}
```

### 💡 Approach 3: ✅ Java | Line Sweep | Prefix Sum | Easy | Intuitive — [`Solution2381_ShiftingLettersIi_Approach3.java`](./Solution2381_ShiftingLettersIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The brute force approach will be to iterate over all the queries/shifts array and for every query we will iterate over the string from the start index to the end index and can do +1 for forward shift or -1 for backward shift of the character. This will take time complexity as O(nxq) which will give TLE as per the constraints given.
Now, how can we optimise? We can optimise it if we can get to know how much we need to shift for each character at once for all the queries. So let's think of a query where we need to add 1 from the start index (say 0) to the end index (say 2) so we can maintain an array saying that from the L index to R index we will add 1 as we have forward shifts. Then let's say there is a query where we need to subtract 1 from the start index (say 1) to the end index (say 2) as we have backward shift. If we update the array then overall value for index 1 and index 2 will be 0 as we went one step up and one step down.
To get that overall shift value we can use prefix sum here. Now let's say to increment the value from start index to end index by 1 we can use a trick by adding 1 to the start index and subtracting 1 from the end+1 index and store them in an array. This will ensure that at last when we will do prefix sum while iterating, the current index shift value will get incremented by +1 and when we will be going towards end+1 index it will again be decremented by 1. This ensured that we got the value incremented from start to end index on the go. Basically we will use this technique for every shifts. After getting all the value stored in array we can apply prefix sum and then we use it to calculate offset (you can say how  much more/less we need to increment/decrement the character or you can say overall shift value) for each character. The offset is then added to that character. There is chances of getting negative offset so we can always add 26 to get the correct offset value.

**Complexity**

- Time complexity: $$O(n+q)$$, n for no. of characters in string and q for no. of queries/shifts.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$, because converted the string to it's array form and also used another array to store all the final shifts for each character.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters-ii/solutions/6231805/)_

```java
import java.util.*;

public class Solution2381_ShiftingLettersIi_Approach3 {
    public String shiftingLetters(String s, int[][] shifts) {
        char[] stringToChar = s.toCharArray();
        int[] finalShift = new int[stringToChar.length+1];
        for(int i=0;i<shifts.length;i++){
            finalShift[shifts[i][0]] = shifts[i][2]==1?finalShift[shifts[i][0]]+1:finalShift[shifts[i][0]]-1;
            finalShift[shifts[i][1]+1] = shifts[i][2]==1?finalShift[shifts[i][1]+1]-1:finalShift[shifts[i][1]+1]+1;
        }
        int prefixSum=0;
        for(int i=0;i<stringToChar.length;i++){
            prefixSum+=finalShift[i];
            int offset = ((stringToChar[i]-'a')+prefixSum)%26;
            if(offset<0) stringToChar[i] = (char) (26+offset+'a');
            else stringToChar[i] = (char) (offset+'a');
        }
        return new String(stringToChar);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2381_ShiftingLettersIi_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2381_shifting_letters_ii/java/Solution2381_ShiftingLettersIi_Approach1Test.java)
- [`Solution2381_ShiftingLettersIi_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2381_shifting_letters_ii/java/Solution2381_ShiftingLettersIi_Approach2Test.java)
- [`Solution2381_ShiftingLettersIi_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2381_shifting_letters_ii/java/Solution2381_ShiftingLettersIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
