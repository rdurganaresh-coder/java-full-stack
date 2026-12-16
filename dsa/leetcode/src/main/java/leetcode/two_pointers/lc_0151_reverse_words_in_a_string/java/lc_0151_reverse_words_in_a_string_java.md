<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #151 — Reverse Words in a String

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#151** | 🟡 Medium | Two Pointers, String | [`Solution0151_ReverseWordsInAString.java`](./Solution0151_ReverseWordsInAString.java) | [Open Problem](https://leetcode.com/problems/reverse-words-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an input string `s`, reverse the order of the **words**.

A **word** is defined as a sequence of non-space characters. The **words** in `s` will be separated by at least one space.

Return _a string of the words in reverse order concatenated by a single space._

**Note** that `s` may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.

**Example 1:**
    
    
    **Input:** s = "the sky is blue"
    **Output:** "blue is sky the"
    

**Example 2:**
    
    
    **Input:** s = "  hello world  "
    **Output:** "world hello"
    **Explanation:** Your reversed string should not contain leading or trailing spaces.
    

**Example 3:**
    
    
    **Input:** s = "a good   example"
    **Output:** "example good a"
    **Explanation:** You need to reduce multiple spaces between two words to a single space in the reversed string.
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` contains English letters (upper-case and lower-case), digits, and spaces `' '`.
  * There is **at least one** word in `s`.



**Follow-up:** If the string data type is mutable in your language, can you solve it **in-place** with `O(1)` extra space?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】2 solutions + Bonus - reversed iteration and two pointers — [`Solution0151_ReverseWordsInAString.java`](./Solution0151_ReverseWordsInAString.java)

#### 📝 Explanation

**Intuition**

reversed interation and two pointers

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

There are a lot of ways to solve this question. Let me share 2 ways + Bonus.

**Solution1**

The last word will be the first word when we return a string. seems like if we iterate through from the end, we can reverse the string easily.

In python, strings are immutable. It means that once a string is created, its content cannot be changed. Specifically, you cannot directly modify a specific character within the string or insert new characters into it.

To modify the string, we use split function to create array of each word.

As I told you, let's iterate through from the end.

Before we move next, we should add space between words.

I'll speed up.

When we reach index `0`, we don't have to add space. At last, we connect each word with no space.

---

**Complexity**

This is based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Splitting the String into Words**:

   - `s.split()` splits the input string `s` into a list of words. The `split()` method, without any arguments, automatically splits the string by whitespace and removes extra spaces.
   - For example, if `s = "  Hello  world  "`, the result of `s.split()` would be `['Hello', 'world']`.
   - This line stores the resulting list of words in the variable `words`.

2. **Creating an Empty List for the Result**:

   - Initializes an empty list called `res`. This will be used to store the reversed words.
   - As we iterate through the `words` list in reverse, each word will be appended to this list.

3. **Iterating Over the List in Reverse Order**:

   - `for i in range(len(words) - 1, -1, -1)` sets up a loop that starts from the end of the `words` list and goes backward until it reaches the beginning.
   - `len(words) - 1` is the index of the last word in the `words` list, and `-1` is used as the stop condition (exclusive).
   - `-1` as the step value means the loop decreases the index by 1 in each iteration.
   - This loop will reverse the order of the words.

4. **Appending Each Word to the Result List**:

   - `res.append(words[i])` adds the current word `words[i]` to the `res` list.
   - Since we are iterating from the end to the beginning, each word is added in reverse order.
   - For example, if `words = ['Hello', 'world']`, the first word appended will be `world` and the next will be `Hello`.

5. **Adding Spaces Between Words**:

   - `if i != 0` checks if the current word is **not** the last word in the reversed list (i.e., `i` is not 0).
   - If the condition is `True`, it appends a single space `" "` to `res`.
   - This ensures that there is a space between words but no trailing space at the end.

6. **Returning the Final String**:

   - `return "".join(res)` converts the `res` list back into a single string by joining all elements together.
   - The `"".join(res)` method takes each element of the `res` list and combines them into a string, placing no additional separator between the elements.
   - This step is crucial to converting the list of words and spaces into the final reversed string.
   - If `res = ['world', ' ', 'Hello']`, the result would be the string `"world Hello"`.

---

**Solution 2**

We use split function again.

In solution 2, we use two pointers. Let's say `left` and `right`. Every time we swap a left word and a right word, so that we can create array with a reversed string.

We just swap the two words. Move next.

Swap the two word. Move next.

Now left pointer is greater than right pointer. We stop iteration.

Be careful! We don't add space this time. **That's why we need to connect all words with spaces.**

Easy😄!
Let's see solution codes!

---

**Complexity**

This is based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Splitting the String into Words**:

   - The `split()` method is called on the input string `s`. This method splits the string into a list of words based on whitespace (spaces, tabs, newlines).
   - **Example**: For the input `"hello world"`, `words` will become `["hello", "world"]`.

2. **Initializing Pointers**:

   - Two pointers, `left` and `right`, are initialized. `left` is set to `0` (the start of the list), and `right` is set to the index of the last word in the `words` list (`len(words) - 1`).
   - **Example**: If `words` has two elements, `left` will be `0` and `right` will be `1`.

3. **Reversing the Words**:

   - This `while` loop continues as long as `left` is less than `right`. Inside the loop:
     - The words at the `left` and `right` indices are swapped.
     - `left` is incremented by `1` to move towards the center of the list, and `right` is decremented by `1` for the same reason.
   - **Example**: If `words` is `["hello", "world"]`, after the first iteration, it becomes `["world", "hello"]`.

4. **Joining the Words into a String**:

   - After the loop completes, the `join()` method is called on a space string (`" "`) to concatenate the words back into a single string with spaces between them.
   - **Example**: For `words` equal to `["world", "hello"]`, the final output will be `"world hello"`.

---

**Bonus**

If you use Python or JavaScript, you can solve like this.

**Complexity**

This is based on Python. Other might be different.

- Time complexity: $$O(2n+k)$$ → $$O(n)$$

`n` is the length of the string.
`k` is the number of words in the list.

Overall, the time complexity is $$O(2n+k)$$. Since `k` is at most `n`, so the time complexity simplifies to $$O(n)$$

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**⭐️ Subscribe URL**

**⭐️ Related question**

**7 - Reverse Integer**

_Explanation source: [original post](https://leetcode.com/problems/reverse-words-in-a-string/solutions/6743954/)_

```java
import java.util.*;

public class Solution0151_ReverseWordsInAString {
    public String reverseWords(String s) {
        String[] words = s.split("\\s+");
        StringBuilder res = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            res.append(words[i]);
            if (i != 0) {
                res.append(" ");
            }
        }

        return res.toString().trim();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0151_ReverseWordsInAStringTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0151_reverse_words_in_a_string/java/Solution0151_ReverseWordsInAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
