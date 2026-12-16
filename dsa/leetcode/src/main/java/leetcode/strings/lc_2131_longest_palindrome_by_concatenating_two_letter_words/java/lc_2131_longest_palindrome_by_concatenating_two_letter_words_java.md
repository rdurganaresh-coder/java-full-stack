<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2131 — Longest Palindrome by Concatenating Two Letter Words

### *Strings · Array, Hash Table, String, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2131** | 🟡 Medium | Array, Hash Table, String, Greedy, Counting | [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1.java`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1.java) · [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2.java`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2.java) · [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3.java`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words`. Each element of `words` consists of **two** lowercase English letters.

Create the **longest possible palindrome** by selecting some elements from `words` and concatenating them in **any order**. Each element can be selected **at most once**.

Return _the**length** of the longest palindrome that you can create_. If it is impossible to create any palindrome, return `0`.

A **palindrome** is a string that reads the same forward and backward.

**Example 1:**
    
    
    **Input:** words = ["lc","cl","gg"]
    **Output:** 6
    **Explanation:** One longest palindrome is "lc" + "gg" + "cl" = "lcggcl", of length 6.
    Note that "clgglc" is another longest palindrome that can be created.
    

**Example 2:**
    
    
    **Input:** words = ["ab","ty","yt","lc","cl","ab"]
    **Output:** 8
    **Explanation:** One longest palindrome is "ty" + "lc" + "cl" + "yt" = "tylcclyt", of length 8.
    Note that "lcyttycl" is another longest palindrome that can be created.
    

**Example 3:**
    
    
    **Input:** words = ["cc","ll","xx"]
    **Output:** 2
    **Explanation:** One longest palindrome is "cc", of length 2.
    Note that "ll" is another longest palindrome that can be created, and so is "xx".
    

**Constraints:**

  * `1 <= words.length <= 10^5`
  * `words[i].length == 2`
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Greedy O(n * L) → Word Matrix O(n) |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1.java`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1.java)

#### 📝 Explanation

**🤔 Understanding The Problem**

- We're given an array which consists of some words of **length 2 each**.
- We need to find the **longest palindrome** that we can form by **concatenating** these words in **any order**.
- **For example :** for `words = ["lc","cl","gg"]`, we can form :

- Which is a palindrome as the reverse of `lcggcl == lcggcl`
---
**💡 Using Greedy + Hashmap O(n*L)**

- Here is a simple **5 Step Approach** for solving this with the help of hashmaps & greedy :
**1️⃣ Step 1 → Build The Map**

- We firstly store all the strings from `words` into a hashmap so that we can access their frequencies easily.

---
**2️⃣ Step 2 → Reverse `words[i] or w`**

- The basic approach here is that for every `words[i]` we check whether the reverse of `words[i]` is present in the array (map) or not.
- As on inserting `words[i]` to the **start** and its **reverse** to the **end** of the string, a **palindrome is maintained**.
- **For example :** for `words = ["xyz", "abcd", "yzx"]`

- Here we can either **pre-pend** or **append** `"xyz"` it doesn't matter but we will still end up with a **palindrome**.
- So we now traverse over every `words[i]` and create its **reversed copy** in `s` while traversing.
- `s` is the reverse of `words[i]`.

---
**3️⃣ Step 3 → `words[i]` is a palindrome**

- Now we check whether `words[i]` or `w` is a **palindrome itself**.
- If the word is a palindrome itself it means that :
    - If it has a `frequency >= 2` it can be added on **left & right end**.
    - Else it can also be added in the **middle** if it has a **odd frequency**.
- **For example :** for `words = ["lc", "cl", "gg", "gg]`

- But if there were 3 `"gg"` present here instead of 2 then,

- So what we do here basically now is that for a large number of strings present which are a palindrome itself (`"aa"`, `"bb"`...), instead of going through all the palindrome occurences of this string in the array, we can simply compute all possible insertions using its **frequency** in the array.
- As palindrome strings with a **frequency >= 2** can be inserted on **left & right**.
- This means that **any palindrome string with an even frequency** can be inserted on **left & right**.
- That is, let's say a palindrome string has frequency 4, it can be inserted **2 times on left** and **2 times on right**.
- **For example :** `words = ["aa", "aa", "pq", "qp", "aa", "aa"]`
- So on adding one `"aa"` from **right** & one from **left** we get `"aapqqpaa"`
- On again adding similarly, we get the result as `"aaaapqqpaaaa"`. Which is the **longest palindrome** possible here.
- So we can simply count the number of insertion as `(freq / 2)`, that is, insertions one from the **left** and one from the **right** so basically **half** of it.
- If the string has an **odd frequency** though and its **palindrome**, then we can also **insert it in the middle**.
- **For example :** `words = ["aa", "aa", "aa", "pq", "qp", "aa", "aa"]`
- After all 4 `"aa"` strings were inserted we got the result as `"aaaapqqpaaaa"`.
- We can now instead the last `"aa"` in the **middle** and string will still remain a palindrome `"aaaapqaaqpaaaa"`.

---
**4️⃣ Step 4 → Best Middle String**

- If the string is a non-palindromic string but its reverse is present. (`"ab"`, `"ba"` case).
- Then simply **pre-pending** one of the strings and **appending** the other maintains a **palindromic nature** (as discussed in Step 2).
- So we count the length increment on picking the maximum non-palindromic string pairs `(w, its reverse)` possible.

---
**5️⃣ Step 5 → Total Count**

- We simply return `Total Count + (If inserting a palindromic string in the middle is possible ? 2 : 0)`

---
**💻 Implementation**

---
**🚀 Using Word Matrix O(n)**

- Here we basically store the 2 letter words in the form of a **matrix**.
**1️⃣ Step 1 → Computing Count While Traversing**

- We firstly insert strings with letters `x`,`y` in the array as  `words[x][y]`
- If we've met the **reverse** of this string, that is, `words[y][x]` so far, then we simply **increment** the `count` by 4 as the two strings can be **appended** and **pre-pended** as explained in **Approach 1**.
- We also **decrement** `middle`, which is basically used to count whether a **palindrome string** can be **inserted in** the **middle** or not.

---
**2️⃣ Step 2 → Palindrome in Middle**

- We now simply check look for a palindrome string that we can insert in the middle of the palindrome we're building.
- If there does exist a palindrome string then we **increase** the count by 2 else we print the **original count**.

---
**🔥 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/solutions/6778146/)_

```java
import java.util.*;

public class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1 {
    Map<String, Integer> mpp = new HashMap<>();
    for (String w : words)
        mpp.put(w, mpp.getOrDefault(w, 0) + 1);
}
```

### 💡 Approach 2: [Java/Python 3]  One pass w/ brief explanation and analysis. — [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2.java`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2.java)

#### 📝 Explanation

**Intuition:**
1. In order to build a palindrome from given input, we can start from the center to construct one;
2. There are `2` possibilites for the center of the palindrome:
a empty string;
a palindromic word, which implies `word[0] == word[1]`;
3. According to the problem, each word is allowed to use at most once; Also, we only need the length of the longest palindrome.

Therefore, we can use `HashMap/dict` to save non-paired words and try to pair the words during traversal; Once find a counter-part for current word, remove it from the `HashMap/dict`, increase the `pairs` counter and update the count of the symmitric words accordingly.

---

Count pairs and symmetric words

1. Use a `HashMap`, `nonPaired`, to count words not in pairs yet; use `pairs` to count the number of pairs of mirror words we found, use `sym` to count the symmetric words **not** in `pairs`;
2. Traverse input; For each word, first check if its mirror word already in `nonPaired`; if yes, found a pair, deduct its mirror count in `nonPaired`; otherwise, increase the count of the word in `nonPaired`;
3. Adjust the `sym` accordingly in 2.
4. If at least `1` symmetric word not in `pairs`, we can put it in the middle of the palindrome to construct, and put those counted in `pairs` on the two sides.
5. Each pairs has a size of `4`, and a symmetric word, if exists, has a size of `2`; therefore, `4 * pairs + (sym > 0 ? 2 : 0)` is the answer.

**Q & A:**
Q1: What does the following statement mean?

A1: It is same as the following:

----

**Analysis:**
There are at most `26 * 26` distinct words, therefore
Time: `O(n)`, space: `O(Alphabet ^ 2)`, where `n = words.length`, `Alphabet` = # of characters in the alphabet (26 for the problem).

----

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/solutions/1675693/)_

```java
import java.util.*;

public class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2 {
    public int longestPalindrome(String[] words) {
            Map<String, Integer> nonPaired = new HashMap<>();
            int pairs = 0, sym = 0;
            for (String w : words) {
                String reverse = new StringBuilder(w).reverse().toString();
                if (nonPaired.getOrDefault(reverse, 0) > 0) { // Find a counterpart for w among non-paired words.
                    ++pairs;                                  // Increase the counter by 1.  
                    nonPaired.merge(reverse, -1, Integer::sum); // Decrease reverse by 1 since it has been counted in pairs.
                    sym -= w.charAt(0) == w.charAt(1) ? 1 : 0; // Decrease sym by 1 since it has been counted in pairs. 
                }else {
                    nonPaired.merge(w, 1, Integer::sum); // Increase the occurrence of w. 
                    sym += w.charAt(0) == w.charAt(1) ? 1 : 0; // Increase sym by 1. 
                }
            }
            return 4 * pairs + (sym > 0 ? 2 : 0);        
        }
}
```

### 💡 Approach 3: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3.java`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3.java)

#### 📝 Explanation

---

**🧠 Intuition**

We are given a list of two-letter words. Our task is to form the **longest possible palindrome** by concatenating these words.

A palindrome reads the same forwards and backwards. So, if we can pair a word with its reverse (like "ab" with "ba"), it will contribute to the palindrome. Also, if a word is already a palindrome (like "aa"), we can use it in the center.

---

**⚙️ Approach**

1. **Frequency Map**: Count the frequency of each word using a hash map.
2. **Pair Matching**:

   * For words that are not palindromes (e.g., "ab"), look for their reverse ("ba") and form pairs.
   * For palindromic words (e.g., "aa"), use as many pairs as possible (even count), and keep track if an odd one can go in the center.
3. **Length Calculation**:

   * Each pair contributes `4` characters to the result.
   * If there's one palindromic word left (like one "aa"), it can be placed in the middle, adding `2` to the total length.

---

**⏱ Complexity**

* **Time complexity:** $O(n)$ — We iterate over all words once and process them in constant time.
* **Space complexity:** $O(n)$ — For storing word frequencies.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/solutions/6779249/)_

```java
import java.util.*;

public class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3 {
    public int longestPalindrome(String[] words) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        int ans = 0;
        boolean hasCenter = false;

        for (String word : new HashSet<>(freq.keySet())) {
            String rev = new StringBuilder(word).reverse().toString();
            if (word.equals(rev)) {
                int count = freq.get(word);
                ans += (count / 2) * 4;
                if (count % 2 == 1) hasCenter = true;
            } else if (freq.containsKey(rev)) {
                int pairs = Math.min(freq.get(word), freq.get(rev));
                ans += pairs * 4;
                freq.put(rev, 0);
            }
        }

        if (hasCenter) ans += 2;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2131_longest_palindrome_by_concatenating_two_letter_words/java/Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1Test.java)
- [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2131_longest_palindrome_by_concatenating_two_letter_words/java/Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2Test.java)
- [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2131_longest_palindrome_by_concatenating_two_letter_words/java/Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
