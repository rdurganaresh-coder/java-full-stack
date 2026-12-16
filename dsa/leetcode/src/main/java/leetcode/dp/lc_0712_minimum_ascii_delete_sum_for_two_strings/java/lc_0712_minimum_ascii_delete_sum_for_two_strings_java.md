<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #712 — Minimum ASCII Delete Sum for Two Strings

### *Dynamic Programming · String, Dynamic Programming, Longest Common Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#712** | 🟡 Medium | String, Dynamic Programming, Longest Common Subsequence | [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1.java`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1.java) · [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2.java`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2.java) · [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3.java`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s1` and `s2`, return _the lowest**ASCII** sum of deleted characters to make two strings equal_.

**Example 1:**
    
    
    **Input:** s1 = "sea", s2 = "eat"
    **Output:** 231
    **Explanation:** Deleting "s" from "sea" adds the ASCII value of "s" (115) to the sum.
    Deleting "t" from "eat" adds 116 to the sum.
    At the end, both strings are equal, and 115 + 116 = 231 is the minimum sum possible to achieve this.
    

**Example 2:**
    
    
    **Input:** s1 = "delete", s2 = "leet"
    **Output:** 403
    **Explanation:** Deleting "dee" from "delete" to turn the string into "let",
    adds 100[d] + 101[e] + 101[e] to the sum.
    Deleting "e" from "leet" adds 101[e] to the sum.
    At the end, both strings are equal to "let", and the answer is 100+101+101+101 = 403.
    If instead we turned both strings into "lee" or "eet", we would get answers of 433 or 417, which are higher.
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 1000`
  * `s1` and `s2` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple LCS Finding  — [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1.java`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to make two strings exactly the same by deleting characters.
Each deletion has a **cost equal to the ASCII value** of the deleted character, and our goal is to **minimize the total cost**.

A crucial shift in thinking makes this problem much easier:

Instead of focusing on which characters to delete, focus on which characters we **keep**.

If we choose a subsequence that appears in **both** strings:
- All characters not in that subsequence must be deleted
- The larger the ASCII sum of the kept subsequence, the smaller the total deletion cost

So the real objective becomes:

Find a common subsequence of s1 and s2 whose total ASCII value is as large as possible.

Once we know this value:
- Let total_ascii be the sum of ASCII values of all characters in s1 and s2
- Let keep be the ASCII sum of the best common subsequence

Then:

answer = total_ascii - 2 * keep

The factor 2 exists because the kept characters appear in both strings, so we avoid deleting them twice.

This turns the problem into a **weighted Longest Common Subsequence (LCS)** problem:
- Normal LCS maximizes length
- This problem maximizes ASCII value

---

**Approach**

We solve the problem using **Dynamic Programming**.

---

**DP State Definition**

Let dp[i][j] represent:

The maximum ASCII sum of a common subsequence between:
- the first i characters of s1
- the first j characters of s2

In simpler terms:
dp[i][j] answers
“What is the maximum ASCII value we can keep using prefixes s1 up to i and s2 up to j?”
This picture shows the populated matrix for "xabccde", "ace" test case.

---

**Transitions**

We iterate through both strings character by character.

**Case 1: Characters Match**

If s1[i - 1] equals s2[j - 1]:

We keep this character and increase the ASCII sum:

dp[i][j] = dp[i - 1][j - 1] + ASCII value of s1[i - 1]

Keeping matching characters is always optimal because they help both strings become equal.

---

**Case 2: Characters Do Not Match**

If s1[i - 1] does not equal s2[j - 1]:

We must skip one character:
- Skip from s1 → dp[i - 1][j]
- Skip from s2 → dp[i][j - 1]

We choose the option that preserves the higher ASCII sum:

dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])

---

**Base Cases**

If either string is empty:

dp[0][j] = 0
dp[i][0] = 0

No common subsequence can exist when one string has length zero.

---

**Final Answer Computation**

After filling the DP table:
- dp[n][m] stores the maximum ASCII sum of a common subsequence
- Compute the total ASCII value of both strings
- Subtract twice the kept value

minimum delete sum = total_ascii - 2 * dp[n][m]

---

**Complexity**

- Time Complexity
O(n * m)
Each DP state is computed once.

- Space Complexity
O(n * m)
The DP table stores results for all prefix combinations.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/solutions/7482069/)_

```java
import java.util.*;

public class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1 {
    public int minimumDeleteSum(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (s1.charAt(i) == s2.charAt(j))
                    dp[i + 1][j + 1] = dp[i][j] + s1.charAt(i);
                else
                    dp[i + 1][j + 1] = Math.max(dp[i][j + 1], dp[i + 1][j]);
            }
        }

        int total = 0;
        for (char c : s1.toCharArray()) total += c;
        for (char c : s2.toCharArray()) total += c;

        return total - 2 * dp[n][m];
    }
}
```

### 💡 Approach 2: 【Video】Dynamic Programming — [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2.java`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2.java)

#### 📝 Explanation

**Intuition**

Using dynamic programming to keep minimum ascll numbers.
This Python solution beats 89% and JavaScript beats 100%

---

**Solution Video**

**Please upvote for this article.**

**Subscribe to my channel from here. I have 236 videos as of July 31st**

---

**Approach**

This is based on Python solution. Other might be different a bit.

1. Initialize two variables `m` and `n` to store the lengths of `s1` and `s2`, respectively.
2. Create a list `dp` of size `(n + 1)` and initialize all elements to 0. This list will be used to store the minimum ASCII delete sums for various substrings of `s1` and `s2`.
3. Calculate the cumulative sum of ASCII values for the prefix of `s2` and store it in the `dp` list. Starting from `j = 1` to `n`, update `dp[j]` as `dp[j] = dp[j - 1] + ord(s2[j - 1])`. This step ensures that `dp[j]` will contain the cumulative sum of the ASCII values of characters in `s2` up to index `j`.
4. Iterate through each character in `s1` using a loop with index `i` from `1` to `m`.
5. Inside the loop for each `i`, store the previous value of `dp[0]` in a variable `prev`.
6. Update `dp[0]` with the cumulative sum of ASCII values of characters in `s1` up to index `i`. This step accounts for the case where `s1` is shorter than `s2`.
7. Now, iterate through each character in `s2` using a loop with index `j` from `1` to `n`.
8. Inside the inner loop for each `j`, store the current value of `dp[j]` in a variable `temp`.
9. Compare the `i`-th character of `s1` with the `j`-th character of `s2`.
10. If the characters match (`s1[i - 1] == s2[j - 1]`), update `dp[j]` with the value of `prev`. This means no deletion is required, and we copy the value from the diagonal cell `dp[i-1][j-1]`.
11. If the characters don't match, update `dp[j]` with the minimum of the following two options:
    a. Delete `s1[i-1]` and find the minimum delete sum for the remaining substrings `s1[0:i-2]` and `s2[0:j-1]`.
    b. Delete `s2[j-1]` and find the minimum delete sum for the remaining substrings `s1[0:i-1]` and `s2[0:j-2]`.
12. After updating `dp[j]`, set `prev` back to `temp` to prepare for the next iteration of the inner loop.
13. Once both the loops are finished, the final result is stored in `dp[n]`, which represents the minimum ASCII delete sum for the entire strings `s1` and `s2`.
14. Return the value of `dp[n]` as the result of the function.

**Complexity**

- Time complexity: O(m * n)
m is the length of string s1 and n is the length of string s2. The two nested loops (for i in range(1, m + 1): and for j in range(1, n + 1):) iterate through the dp array, updating each element. Since each loop runs m and n times, respectively, the overall time complexity is O(m * n).

- Space complexity: O(n)
The dp array is a one-dimensional array with a length of n + 1. Apart from the dp array, there are no additional data structures being used, so the space complexity is O(n).

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/solutions/6280421/)_

```java
import java.util.*;

public class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2 {
    public int minimumDeleteSum(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[] dp = new int[n + 1];

        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] + s2.charAt(j - 1);
        }

        for (int i = 1; i <= m; i++) {
            int prev = dp[0];
            dp[0] += s1.charAt(i - 1);

            for (int j = 1; j <= n; j++) {
                int temp = dp[j];

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = prev;
                } else {
                    dp[j] = Math.min(dp[j] + s1.charAt(i - 1), dp[j - 1] + s2.charAt(j - 1));
                }

                prev = temp;
            }
        }

        return dp[n];        
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3.java`](./Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have two strings and need to make them equal by deleting characters. Each character has an ASCII value, and every deletion adds that value to our total cost. The goal is to find the **minimum possible sum** of deleted ASCII values.

**Key Insight:** Instead of focusing on what to delete, think about what to **keep**. The characters we keep form a common subsequence in both strings. The better this common subsequence is (in terms of total ASCII value), the less we need to delete.

Think of it like this: you're trying to salvage as much "value" as possible from both strings. The characters you can keep in both strings without changing their order are your treasures — everything else must go.

> We need to make strings equal. Instead of calculating deletions directly, we find the **most valuable common subsequence** (highest ASCII sum). Then the answer is: (total ASCII of both strings) - 2 × (value of best common subsequence).

---

We're not looking for the longest common subsequence, but the **heaviest** one. Two characters that match might be worth keeping, but only if their ASCII values are high enough to justify not deleting them.

It's dynamic programming, but with a twist. Instead of counting length, we sum ASCII values.
> We build a table where each cell represents: "What's the maximum ASCII sum I can get from common subsequences of the first i characters of s1 and first j characters of s2?"

For matching characters, we add their value. For mismatches, we take the best option from skipping one character in either string.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Total ASCII: "sea" = 115(s) + 101(e) + 97(a) = 313
- "eat" = 101(e) + 97(a) + 116(t) = 314
- Best common subsequence: "ea" (ASCII: 101 + 97 = 198)
- Calculation: 313 + 314 = 627, subtract 2 × 198 = 396
- Result: 627 - 396 = **231**
- **Explanation:** Keep "ea" in both, delete "s" (115) from first, "t" (116) from second

**💠 **Example 2**

**Analysis:**
- Best common subsequence: "let" (ASCII: 108 + 101 + 116 = 325)
- Keep "let" in both
- From "delete": delete "d" (100), two "e"s (101+101)
- From "leet": delete one "e" (101)
- Total: 100 + 101 + 101 + 101 = **403**

**💠 **Example 3**

**Analysis:**
- No common characters at all
- Best common subsequence: "" (empty, value 0)
- Must delete everything from both strings
- Total: sum of all ASCII values (97+98+99 + 100+101+102) = **597**

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: CALCULATING TOTAL ASCII SUM</span>**

**What's happening here:**
- `n1` and `n2` store the lengths of both strings → we'll need these for our DP table
- First loop: go through every character in `s1`, add its ASCII value to `total_sum`
- Second loop: do the same for `s2`
- `s1.charAt(i)` gives a `char`, which in Java can be added to an `int` → automatically converts to ASCII value

**Example for "sea" and "eat":**
- "s" = 115, "e" = 101, "a" = 97 → 115+101+97 = 313
- "e" = 101, "a" = 97, "t" = 116 → 101+97+116 = 314
- Total: 313 + 314 = **627**

**Why we do this:** We need the total ASCII value of both strings because our formula will be:
`answer = total_sum - 2 × (value_of_best_common_subsequence)`

---

**<span style="color:#1E90FF">STEP 2: SETTING UP THE DP TABLE</span>**

**What's happening here:**
- Create a 2D array `dp` with dimensions `(n1+1)` by `(n2+1)`
- The `+1` is crucial → it allows for empty prefixes (0 characters from either string)
- `dp[i][j]` will store: "Maximum ASCII sum of common subsequence between first i characters of s1 and first j characters of s2"

**Understanding the dimensions:**
- `dp[0][j]` means: first 0 characters of s1 (empty string) and first j characters of s2
- `dp[i][0]` means: first i characters of s1 and first 0 characters of s2 (empty string)
- `dp[0][0]` = 0 (two empty strings have empty common subsequence with value 0)

**Memory note:** For strings up to 1000 characters, this table has about 1 million cells (1001×1001), each storing an integer → about 4 MB of memory, which is fine.

---

**<span style="color:#1E90FF">STEP 3: FILLING THE DP TABLE</span>**

**The core logic:**
- We loop through all combinations of prefixes: `i` from 1 to n1, `j` from 1 to n2
- `i-1` and `j-1` are used because strings are 0-indexed, but our `dp` table is 1-indexed for prefixes

**Case 1: Characters match**

- If current characters are equal, we can include them in our common subsequence
- `dp[i-1][j-1]` is the best value from previous characters (before these matching ones)
- Add the ASCII value of this matching character
- Example: for "s**e**a" and "**e**at" at i=2,j=1: characters are both 'e' (ASCII 101), so we take previous best (0) + 101

**Case 2: Characters don't match**

- If characters don't match, we have two options:
  1. Skip current character of s1: `dp[i-1][j]` (best value without s1's current char)
  2. Skip current character of s2: `dp[i][j-1]` (best value without s2's current char)
- Take the maximum of these two options
- Example: for "**s**ea" and "**e**at" at i=1,j=1: 's' ≠ 'e', so we take max(dp[0][1]=0, dp[1][0]=0) = 0

**Visualizing the table for "sea" and "eat":**

- At dp[3][3] (both full strings): value is 198 = "ea" (101+97)

---

**<span style="color:#1E90FF">STEP 4: CALCULATING THE FINAL ANSWER</span>**

**The final calculation:**
- `dp[n1][n2]` contains the maximum ASCII sum of common subsequence for entire strings
- We subtract **twice** this value from total_sum because:
  - The common subsequence appears in both strings
  - If we keep it, we don't delete it from either string
  - So we save 2 × (its value) from the total deletion cost

**Example for "sea" and "eat":**
- `total_sum` = 627
- `dp[3][3]` = 198
- Calculation: 627 - 2×198 = 627 - 396 = **231**

**Why this formula works:**
Think of it as:
`total ASCII of all chars` - `ASCII of kept chars in s1` - `ASCII of kept chars in s2`
Since kept chars are the same in both:
= `total_sum` - `2 × (ASCII of common subsequence)`

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/solutions/7482930/)_

```java
import java.util.*;

public class Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3 {
    public int minimumDeleteSum(String s1, String s2) {
        int total_sum = 0, n1 = s1.length(), n2 = s2.length();
        for (int i = 0; i < n1; i++) total_sum += s1.charAt(i);
        for (int i = 0; i < n2; i++) total_sum += s2.charAt(i);
        
        int[][] dp = new int[n1 + 1][n2 + 1];
        for (int i = 1; i <= n1; i++) {
            for (int j = 1; j <= n2; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    int ascii_value = (int)s1.charAt(i - 1);
                    dp[i][j] = dp[i - 1][j - 1] + ascii_value;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return total_sum - 2 * dp[n1][n2];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0712_minimum_ascii_delete_sum_for_two_strings/java/Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach1Test.java)
- [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0712_minimum_ascii_delete_sum_for_two_strings/java/Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach2Test.java)
- [`Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0712_minimum_ascii_delete_sum_for_two_strings/java/Solution0712_MinimumAsciiDeleteSumForTwoStrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
