<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #647 — Palindromic Substrings

### *Dynamic Programming · Two Pointers, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#647** | 🟡 Medium | Two Pointers, String, Dynamic Programming | [`Solution0647_PalindromicSubstrings_Approach1.java`](./Solution0647_PalindromicSubstrings_Approach1.java) · [`Solution0647_PalindromicSubstrings_Approach2.java`](./Solution0647_PalindromicSubstrings_Approach2.java) · [`Solution0647_PalindromicSubstrings_Approach3.java`](./Solution0647_PalindromicSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/palindromic-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the number of**palindromic substrings** in it_.

A string is a **palindrome** when it reads the same backward as forward.

A **substring** is a contiguous sequence of characters within the string.

**Example 1:**
    
    
    **Input:** s = "abc"
    **Output:** 3
    **Explanation:** Three palindromic strings: "a", "b", "c".
    

**Example 2:**
    
    
    **Input:** s = "aaa"
    **Output:** 6
    **Explanation:** Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✔️Beat 100% Users✔️ | 4 Method | TC -O(N) || With Explanation — [`Solution0647_PalindromicSubstrings_Approach1.java`](./Solution0647_PalindromicSubstrings_Approach1.java)

#### 📝 Explanation

`Note- Method 4 is more optimize approach (TC-O(n) and SC-O(n))`

**Objective**: Count the number of palindromic substrings in a given string using dynamic programming.

**Method 1- Brute force**
**Explanation**

1. **Function isPalindrome(s, i, j)**:
   - Checks if substring s[i:j+1] is a palindrome.
   - Uses two indices, i and j, comparing characters from both ends towards the middle.
   - Returns true if it's a palindrome, false otherwise.
2. **Function countSubstrings(s)**:
   - Initializes a variable `count` to track the number of palindromic substrings.
   - Nested loops iterate through all possible substrings using indices i and j.
   - Calls the `isPalindrome` function on each substring (i, j) and increments `count` if it's a palindrome.
3. **Key Points**:
   - The code checks all possible substrings using nested loops.
   - Utilizes the `isPalindrome` function to determine if a substring is a palindrome.
   - Increments the `count` variable whenever a palindromic substring is found.

**Time Complexity-O(N^3)**
**Space Complexity-O(1)**

**Method 2- DP**
1. **Main Function - countSubstrings(s)**:
   - Takes a string `s` and returns the count of palindromic substrings.
   - Initializes `n` as the length of the input string `s`.
2. **Dynamic Programming Array (dp)**:
   - Creates a 2D array (`dp`) of size n x n, initialized to false.
   - `dp[i][j]` stores whether the substring from index i to j is a palindrome.
3. **Count Variable**:
   - Initializes `count` to track the number of palindromic substrings found.
4. **Nested For Loops**:
   - Iterate through all possible substrings using indices i and j.
   - Conditions inside the loop:
     - Checks if `i == j` (substring with one character), always a palindrome.
     - Checks if `s[i] == s[j]` and either the substring has two characters or the inner substring (`dp[i+1][j-1]`) is a palindrome.
       - If true, updates `dp[i][j]` to true, indicating a palindrome.
       - Increments the `count` variable.

**Time COmplexity-O(N^2)**
**Space Complexity-O(N^2)**

**Method 3- DP -Break into Even and Odd**

1. **Handling Empty String**:
   - Checks if the string length is 0, returns 0 if true.

2. **Loop through Characters**:
   - For each character in the string, treat it as a potential center for palindromes.

3. **Helper Function - "help"**:
   - Takes two parameters (i, i) for odd-length palindromes and (i, i+1) for even-length palindromes.
   - Uses two pointers (left and right) starting from the center and moving outwards.
   - Increments count for each valid palindrome found.

4. **Odd-Length Palindromes**:
   - Calls "help" with parameters (i, i) for odd-length palindromes.

5. **Even-Length Palindromes**:
   - Calls "help" with parameters (i, i+1) for even-length palindromes.

**Time Complexity-O(N^2)**
**Space Complexity-O(1)**

**Method 4- Manacher's algorithm**

1. **String Transformation**:
   - Creates a new string `t` by inserting "#" between each character in the original string `s` to consider both even and odd length palindromes.
2. **Dynamic Programming Array (dp)**:
   - Initializes an array `dp` with the size equal to the length of `t`.
   - `dp[i]` represents the longest palindrome centered at index `i`.
3. **Variables Tracking Longest Palindrome**:
   - `center` and `right` variables represent the center and right boundaries of the current longest palindrome.
4. **Iteration Through String**:
   - Iterates through each index in `t` to expand palindromes centered at that index.
5. **Mirror Variable for Efficiency**:
   - Uses a `mirror` variable to find the corresponding position on the left side.
   - If `i < right`, uses the mirror value directly; otherwise, sets `dp[i] = 0` initially.
6. **Expanding Potential Palindromes**:
   - Attempts to expand potential palindromes centered at index `i` by checking characters on either side.
   - Increments `dp[i]` accordingly if characters match.

**Time Complexity-O(n)**
**Space COmplexity-O(n)**

_Explanation source: [original post](https://leetcode.com/problems/palindromic-substrings/solutions/4703812/)_

```java
import java.util.*;

public class Solution0647_PalindromicSubstrings_Approach1 {
public:
    int count1=0;
 bool isPalindrome(string s, int i, int j) {
    while (i <= j) {
        if (s[i] != s[j]) {
            return false;
            count1++;
        }
        i++;
        j--;
    }
    return true;
}
int countSubstrings(string s) {
    int count = 0;
    for (int i = 0; i < s.length(); i++) {
        for (int j = i; j < s.length(); j++) {
            if (isPalindrome(s, i, j)) {
                count++;
                if(count1==2){
                    break;
                    count1=0;
                }
            }
        }
    }
    return count;
}
};
```

### 💡 Approach 2: [Beats 96.85%🔥] | Easiest Explanation here🚀 | Java, C++, Python, JavaScript — [`Solution0647_PalindromicSubstrings_Approach2.java`](./Solution0647_PalindromicSubstrings_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the total number of palindromic substrings within a given string. A naive approach would be to check every possible substring, which takes  time.

The **Expand Around Center** technique is much more efficient. The core idea is that every palindrome has a center. By picking every possible center in the string and expanding outwards as long as the characters match, we can find all palindromes.

* **Odd-length palindromes** have a single character as the center (e.g., "aba", center is 'b').
* **Even-length palindromes** have the gap between two characters as the center (e.g., "abba", center is between 'b' and 'b').

---

**🚀 Approach**

1. **Iterate through Centers:** Loop through each index `i` from `0` to `n-1`.
2. **Odd Length Expansion:** Call the `expand` helper with `left = i` and `right = i`. This checks for palindromes like "a", "aba", "abcba".
3. **Even Length Expansion:** Call the `expand` helper with `left = i` and `right = i + 1`. This checks for palindromes like "aa", "abba", "abccba".
4. **Helper Function (`expand`):**
* While the `left` and `right` pointers are within bounds and the characters at these pointers match:
* Increment the `count` (we found a valid palindrome).
* Move `left` one step left and `right` one step right to check the next outer layer.

5. **Accumulate:** Sum all counts returned from the expansion calls.

**⚙️ Dry Run Illustration**

**Input:** `s = "aaa"`

* **i=0:** * Expand(0,0): "a" (match), Count=1.
* Expand(0,1): "aa" (match), Count=2.

* **i=1:**
* Expand(1,1): "a" (match), "aaa" (match), Count=4.
* Expand(1,2): "aa" (match), Count=5.

* **i=2:**
* Expand(2,2): "a" (match), Count=6.
* Expand(2,3): No match.
**Result:** `6`

---

**📈 Complexity**

* **Time complexity:**  — We have  possible centers, and for each, we expand at most  times.
* **Space complexity:**  — We only use a few integer variables for counting and pointers.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/palindromic-substrings/solutions/7565570/)_

```java
import java.util.*;

public class Solution0647_PalindromicSubstrings_Approach2 {
    public int countSubstrings(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            // Case 1: Odd length palindromes (center is at a character)
            count += expand(s, i, i);
            // Case 2: Even length palindromes (center is between two characters)
            count += expand(s, i, i + 1);
        }
        return count;
    }

    private int expand(String s, int left, int right) {
        int count = 0;
        // Expand outwards as long as characters match and pointers are in bounds
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}
```

### 💡 Approach 3: 【Video】There are two types of palindromes. — [`Solution0647_PalindromicSubstrings_Approach3.java`](./Solution0647_PalindromicSubstrings_Approach3.java)

#### 📝 Explanation

**Intuition**

There are two types of palindromes.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Let's use example 2.

This problem requires returning all the palindromic substrings. The condition for identifying a palindrome is simple: **the characters on the left and right must be the same. That's why we use two pointers.**

Let's say `left` and `right`.

For example, we are now middle of `a`.

When we choose one character, that is defenitely one of palindromes. Let's expand the palindrome.

Now

Then let's exapnd it again.

We are out of bounds. Let's stop. This is a basic idea to find palindromes. We will try the basic idea from all indices one by one.

Let's start from index `1`.

Let's start from index `2`.

Then finish starting from every position.

Now we found `4` palindromes.

But output is `6`. Why this happened?

---

⭐️ Points

**That's because there are two types: even-length palindromes and odd-length palindromes.** We only checked odd-length palindromes.

---

**How do you find even-length palindromes?**

**My idea is that left pointer starts from current index and right pointer starts from current index + 1.**

Next,

We found

All palindromes we found are

---

---

**Complexity**

Based on Python. Other languages might be different.

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1**

- `res` will store the **total count of palindromic substrings** found in the string.

---

**Step 2**

**🧠 Inner Helper Function: `count_palindrome`**

This function **expands around the center** to count palindromes.

**Parameters**

- `s`: the original string.
- `left`, `right`: indices from which to start checking for palindromes.

**How it works**

- It checks if `s[left] == s[right]` — if they match, it's a palindrome (or a part of one).
- It expands outward by decreasing `left` and increasing `right`.
- It keeps counting until it can no longer expand (either characters don't match or goes out of bounds).

✅ **This is the core logic** to detect all palindromes centered at given indices.

---

**Step 3**

- Loops through every character in the string `s`.
- At each character `i`, we check for **two types of palindromes**:

---

**Step 4**

🔹 **Odd-length palindromes (like "aba")**

- Centered at index `i`.
- We use the same index for both `left` and `right`.

Example: For `"racecar"`, `i = 3` → `s[3] == 'e'`, this checks for "e", then expands to "cec", then "racecar".

---

**Step 5**

🔹 **Even-length palindromes (like "aa")**

- Centered between index `i` and `i + 1`.
- Useful for detecting palindromes like `"abba"`, `"aa"`.

---

**Step 6**

- After looping through all possible centers, returns the total number of palindromic substrings.

---

Thank you for reading my post.

⭐️ Similar Question

_Explanation source: [original post](https://leetcode.com/problems/palindromic-substrings/solutions/6799088/)_

```java
import java.util.*;

public class Solution0647_PalindromicSubstrings_Approach3 {
    public int countSubstrings(String s) {
        int res = 0;

        for (int i = 0; i < s.length(); i++) {
            res += count_palindrome(s, i, i);
            res += count_palindrome(s, i, i + 1);
        }

        return res;        
    }

    private int count_palindrome(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0647_PalindromicSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0647_palindromic_substrings/java/Solution0647_PalindromicSubstrings_Approach1Test.java)
- [`Solution0647_PalindromicSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0647_palindromic_substrings/java/Solution0647_PalindromicSubstrings_Approach2Test.java)
- [`Solution0647_PalindromicSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0647_palindromic_substrings/java/Solution0647_PalindromicSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
