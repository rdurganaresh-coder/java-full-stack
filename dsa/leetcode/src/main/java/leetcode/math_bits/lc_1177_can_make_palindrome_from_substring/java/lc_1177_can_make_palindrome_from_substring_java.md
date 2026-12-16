<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1177 — Can Make Palindrome from Substring

### *Bit Manipulation & Math · Array, Hash Table, String, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1177** | 🟡 Medium | Array, Hash Table, String, Bit Manipulation, Prefix Sum | [`Solution1177_CanMakePalindromeFromSubstring_Approach1.java`](./Solution1177_CanMakePalindromeFromSubstring_Approach1.java) · [`Solution1177_CanMakePalindromeFromSubstring_Approach2.java`](./Solution1177_CanMakePalindromeFromSubstring_Approach2.java) | [Open Problem](https://leetcode.com/problems/can-make-palindrome-from-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and array `queries` where `queries[i] = [left_i, right_i, k_i]`. We may rearrange the substring `s[left_i...right_i]` for each query and then choose up to `k_i` of them to replace with any lowercase English letter.

If the substring is possible to be a palindrome string after the operations above, the result of the query is `true`. Otherwise, the result is `false`.

Return a boolean array `answer` where `answer[i]` is the result of the `i^th` query `queries[i]`.

Note that each letter is counted individually for replacement, so if, for example `s[left_i...right_i] = "aaa"`, and `k_i = 2`, we can only replace two of the letters. Also, note that no query modifies the initial string `s`.

**Example :**
    
    
    **Input:** s = "abcda", queries = [[3,3,0],[1,2,0],[0,3,1],[0,3,2],[0,4,1]]
    **Output:** [true,false,false,true,true]
    **Explanation:**
    queries[0]: substring = "d", is palidrome.
    queries[1]: substring = "bc", is not palidrome.
    queries[2]: substring = "abcd", is not palidrome after replacing only 1 character.
    queries[3]: substring = "abcd", could be changed to "abba" which is palidrome. Also this can be changed to "baab" first rearrange it "bacd" then replace "cd" with "ab".
    queries[4]: substring = "abcda", could be changed to "abcba" which is palidrome.
    

**Example 2:**
    
    
    **Input:** s = "lyb", queries = [[0,1,0],[2,2,1]]
    **Output:** [false,true]
    

**Constraints:**

  * `1 <= s.length, queries.length <= 10^5`
  * `0 <= left_i <= right_i < s.length`
  * `0 <= k_i <= s.length`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 🤔 Still confused? See it INSTANTLY clear! | 98%/100% Beats | Java, Py, C++ (100% Beats) — [`Solution1177_CanMakePalindromeFromSubstring_Approach1.java`](./Solution1177_CanMakePalindromeFromSubstring_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

> 🎯 Java Solutions Only - My main language for Solving Leetcode Problems

**Approach**

**<span style="color:green">PART 1</span>**

**THE ESSENCE OF THE PROBLEM**

We have a string and multiple queries. For each query, we need to check if we can rearrange a substring and replace up to `k` characters to make it a palindrome.

**Key Insight:** After rearrangement, a string can be a palindrome if it has at most one character with odd frequency.

---

**EXAMPLES OF WORK**

**Example 1**

**Analysis:**
- Characters: a=1, b=1, c=1, d=1 → 4 odd frequencies
- Need replacements: 4 ÷ 2 = 2
- k=2 is enough → **Answer:** true

**Example 2**

**Analysis:**
- Characters: a=1, b=1, c=1, d=1 → 4 odd frequencies
- Need replacements: 4 ÷ 2 = 2
- k=1 is NOT enough → **Answer:** false

---

**WHY SIMPLE APPROACHES DON'T WORK**

**❌ Attempt 1: Count frequencies for each query**

Would be too slow for 10^5 queries and 10^4 string length.

**❌ Attempt 2: Precompute all substrings**

10^4 length string would have ~50 million substrings - too much memory.

**❌ Attempt 3: Use HashMap for each query**

While O(26) is acceptable, bit manipulation is faster and more elegant.

---

**KEY OBSERVATION**

<span style="color:#2E86AB; font-weight:bold">🎯 We only care about the PARITY (odd/even) of character frequencies, not the exact counts.</span>

**Palindromic condition:** After rearrangement, at most ONE character can have odd frequency.

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why does this work?</span>

- If all frequencies are even → perfect palindrome like "abba"
- If one frequency is odd → palindrome with center like "abcba"
- If more than one odd frequency → cannot form palindrome

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ How many replacements do we need?</span>

Each replacement can fix TWO odd frequencies:
- Change one odd-frequency character to match another
- So needed replacements = odd_count ÷ 2

---

**BIT MANIPULATION MAGIC**

We use **bitmask** to track parity of 26 letters:
- Each bit represents one letter (a=bit0, b=bit1, ..., z=bit25)
- Bit = 0 → even frequency, Bit = 1 → odd frequency
- XOR operation flips the bit (tracks parity changes)

**Real-world analogy:** Think of 26 light switches representing letters. Each character toggles its switch. At the end, count how many switches are ON - these are your odd frequencies.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:red">STEP 1</span>**

Get string length and create prefix array. `prefix[i]` will store the parity mask up to position i.

---

**<span style="color:red">STEP 2</span>**

**Build prefix parity masks**

For each character:
- `s.charAt(i) - 'a'` converts letter to 0-25 index
- `1 << index` creates a bitmask with only that bit set
- `prefix[i + 1] = prefix[i] ^ bit` toggles that bit in the mask

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why XOR?</span>

XOR is perfect for tracking parity:
- 0 XOR 1 = 1 (first occurrence - odd)
- 1 XOR 1 = 0 (second occurrence - even)
- 0 XOR 0 = 0 (no change)
- It's reversible and commutative

---

**<span style="color:red">STEP 3</span>**

Create result list to store answers for each query.

---

**<span style="color:red">STEP 4</span>**

**Process each query**

- Extract query parameters: left index, right index, allowed replacements
- `mask = prefix[right + 1] ^ prefix[left]` gets parity mask for substring
- `Integer.bitCount(mask)` counts how many bits are set (odd frequencies)

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why prefix[right+1] ^ prefix[left]?</span>

This is the key trick! XOR cancels out the prefix part.

> ❓ Why do we need to cancel the prefix part?

Because we want the XOR **only for the substring [left, right]**, not the entire string from the beginning!

**The problem:**
- `prefix[right+1]` contains XOR from position 0 to right
- `prefix[left]` contains XOR from position 0 to left-1
- But we only want XOR from position left to right

**The solution: XOR cancellation:**

When we do `prefix[right+1] ^ prefix[left]`, the `[0----left-1]` part appears in BOTH operands, so it cancels out, leaving only `[left---right]`.

**Real-world analogy:**
Think of having two bank statements:
- Statement 1: All transactions from Jan 1 to Dec 31
- Statement 2: All transactions from Jan 1 to June 30

If you subtract them, you get transactions from July 1 to Dec 31 only!

> In the banking analogy, "cancellation" is a subtraction.

**Without cancellation**, we'd get wrong results:
- If we just used `prefix[right+1]`, we'd include unwanted characters from the beginning
- The cancellation via XOR gives us **exactly the substring we need**

That's why we do `prefix[right+1] ^ prefix[left]` - to isolate the specific substring's parity information!

---

**<span style="color:red">STEP 5</span>**

**Check palindromic condition**

- `oddCount <= 1`: Naturally palindromic (0 or 1 odd frequencies)
- `ki >= oddCount / 2`: Have enough replacements to fix odd frequencies
- Otherwise: Cannot make palindrome

---

**WORKING EXAMPLE ON "abcda"**

**String:** "abcda" (positions: 0=a,1=b,2=c,3=d,4=a)**

**Building prefix masks**

- i=0: prefix[1] = 0 ^ (1<<0) = 1 (bit0=a ON)
- i=1: prefix[2] = 1 ^ (1<<1) = 1^2 = 3 (bits0=a,1=b ON)
- i=2: prefix[3] = 3 ^ (1<<2) = 3^4 = 7 (bits0=a,1=b,2=c ON)
- i=3: prefix[4] = 7 ^ (1<<3) = 7^8 = 15 (bits0=a,1=b,2=c,3=d ON)
- i=4: prefix[5] = 15 ^ (1<<0) = 15^1 = 14 (bits1=b,2=c,3=d ON)

**Query [0,3,1]: substring "abcd"**

- mask = prefix[4] ^ prefix[0] = 15 ^ 0 = 15
- oddCount = bitCount(15) = 4 (bits: 1111)
- Need: 4÷2=2 replacements, have: k=1 → **false**

**Query [0,3,2]: substring "abcd"**

- mask = 15, oddCount = 4
- Need: 2 replacements, have: k=2 → **true**

**Query [0,4,1]: substring "abcda"**

- mask = prefix[5] ^ prefix[0] = 14 ^ 0 = 14
- oddCount = bitCount(14) = 3 (bits: 1110 - b,c,d odd)
- Need: 3÷2=1.5→2 replacements? Wait, integer division! 3/2=1
- Have: k=1 → **true**

---

**WHY INTEGER DIVISION WORKS**

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why oddCount/2 with integer division?</span>

Java integer division truncates:
- 3/2 = 1, 4/2 = 2, 5/2 = 2
- This works because we can fix TWO odd frequencies with ONE replacement
- The extra odd frequency (if any) becomes the center character

**Example:** 3 odd frequencies → need 1 replacement to fix 2 of them, the remaining one becomes center.

---

**EDGE CASES HANDLING**

**Case 1: Single character**

**Case 2: All characters same**

**Case 3: k=0**

**Case 4: Empty substring**

---

**WHAT NOT TO DO**

<span style="color:red; font-weight:bold">❌ DON'T use HashMap for frequency counting in each query</span> - too slow

<span style="color:red; font-weight:bold">❌ DON'T recalculate frequencies from scratch for each query</span> - O(n) per query is unacceptable

<span style="color:red; font-weight:bold">❌ DON'T use 2D prefix arrays</span> - O(26n) memory is overkill when bitmask uses O(n)

<span style="color:green; font-weight:bold">✅ DO use bit manipulation for parity tracking</span> - fastest approach

<span style="color:green; font-weight:bold">✅ DO use prefix XOR masks</span> - O(1) range queries

<span style="color:green; font-weight:bold">✅ DO use Integer.bitCount()</span> - hardware optimized

---

---
**💡 *Want to go deeper?**

**In my LinkedIn, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [LinkedIn](https://linkedin.com/in/dima853) | 🔗 [Telegram](https://t.me/dima853_code)**

_Explanation source: [original post](https://leetcode.com/problems/can-make-palindrome-from-substring/solutions/7281427/)_

```java
import java.util.*;

public class Solution1177_CanMakePalindromeFromSubstring_Approach1 {
    Map<Character, Integer> freq = new HashMap<>(); // Still O(26) but slower
}
```

### 💡 Approach 2: Java Solution :) — [`Solution1177_CanMakePalindromeFromSubstring_Approach2.java`](./Solution1177_CanMakePalindromeFromSubstring_Approach2.java)

```java
import java.util.*;

public class Solution1177_CanMakePalindromeFromSubstring_Approach2 {
    public List<Boolean> canMakePaliQueries(String s, int[][] queries) {
        List<Boolean> list = new ArrayList<>();
        int[][] arr = new int[s.length()+1][26];
        for(int i=0;i<s.length();i++){
            arr[i+1] = arr[i].clone();
            ++arr[i+1][s.charAt(i)-'a'];
        }
        for(int[] q:queries){
            int sum = 0;
            for(int i=0;i<26;i++){
                sum += (arr[q[1]+1][i]-arr[q[0]][i])%2;
            }
            list.add(sum/2<=q[2]);
        }
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1177_CanMakePalindromeFromSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1177_can_make_palindrome_from_substring/java/Solution1177_CanMakePalindromeFromSubstring_Approach1Test.java)
- [`Solution1177_CanMakePalindromeFromSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1177_can_make_palindrome_from_substring/java/Solution1177_CanMakePalindromeFromSubstring_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
