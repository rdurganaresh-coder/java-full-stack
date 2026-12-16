<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3 — Longest Substring Without Repeating Characters

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1.java`](./Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1.java) · [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2.java`](./Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2.java) · [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3.java`](./Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-substring-without-repeating-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, find the length of the **longest** **substring** without duplicate characters.

**Example 1:**
    
    
    **Input:** s = "abcabcbb"
    **Output:** 3
    **Explanation:** The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
    

**Example 2:**
    
    
    **Input:** s = "bbbbb"
    **Output:** 1
    **Explanation:** The answer is "b", with the length of 1.
    

**Example 3:**
    
    
    **Input:** s = "pwwkew"
    **Output:** 3
    **Explanation:** The answer is "wke", with the length of 3.
    Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
    

**Constraints:**

  * `0 <= s.length <= 10^5`
  * `s` consists of English letters, digits, symbols and spaces.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】3 ways to solve this question - sliding window, set, hashing and the last position — [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1.java`](./Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1.java)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 3. Longest Substring Without Repeating Characters video is avaiable from here](https://youtu.be/n4zCTMh03_M)**

**[](https://youtu.be/n4zCTMh03_M)**

**It provides a visual explanation of the three solutions and I have more +450 videos for technical interviews including System Design. Check it out!!**

Thank you for your support!

---

**Approach**

We have two conditions to solve this question. The longest string should be

---
- Substring
- Without repeating characters
---

You just need to check that there are no repeated characters within a consecutive string of characters. To achieve this, you need to keep track of the characters currently forming the string. For this purpose, I considered three algorithms: one combining a sliding window and a set, and the second using a sliding window and a hash-based algorithm. The thrid is that the last position where each character was seen.

I'll explain them one by one.

**Solution 1 - Sliding Window & Set**

First of all, we create

`left` is pointer of sliding window.
`max_length` is a value we should return.
`char_set` is to keep current characters forming the longest string with the two conditions above.

We will iterate through all characters one by one and create `right pointer` of sliding window with for loop.

Let's begin!

We found `a`. Every time we check `char_set` if we have the same character or not. In this case, we don't have `a` in `char_set`, so add `a` to `char_set`.

After that, we check `max length`.

**Why +1?**

That's because current length of string is `1` which is only `a`, so if we don't add `1`, we will calculate `0(right) - 0(left) = 0` which is wrong answer.

This happens because the difference `R - L` represents the number of positions between the two indices, not the number of elements including both ends. To correctly count all characters from `L` to `R`, including both endpoints, we need to add `+1`. This ensures the length includes both the starting and ending characters.

Let's go back to the main point.

Next, only right pointer move next. I'll speed up.

Next, only right pointer move next.

Next, only right pointer move next.

In this case, we have duplicate number `a`, so we can't continue to expand the string. That's why it's time to move `left` to the next. And we have important point.

---

⭐️ Points

When we move `left` to `index 1`, `a` at `index 0` will be out of bounds, so we should remove `a` from `char_set`, so that we can keep unique characters forming the current string.

In this case, we use `while` loop, I'll explain why later.

---

Next, only right pointer move next.

Next, only right pointer move next.

Next, only right pointer move next.

Wait! Why do we have to remove `a` instead of `b`? That's because `b` is now duplicate character between `left` and `right`, so we have to remove chracters until we find `b` with `left` pointer.

---

⭐️ Points
Let's look at the string deeply.

If we keep `a` in the string, we have to also keep the first `b` because `a` is outside of the first `b` in the string. If we want to remove the first `b`, we must remove `a` before we remove the first `b`. **This is substring.**

In the end,

Let's look at the process.

I hope now you understand why we use while loop when remove charcters. **There is an case where we remove multiple characters.**

---

I stop rest of explanation because we will repeat the same process.

As you can see, we keep `char_set` the same as the string between left and right when we add a current character to `char_set`. That's why we can check if current character is duplicate or not.

Easy😆!
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$

Constraints say "s consists of English letters, digits, symbols and spaces". I think we have fixed max size of characters consisting of the input string.

**Step by step algorithm**

1. **Initialization:**

- `left`: Marks the start of the current substring.
- `max_length`: Tracks the length of the longest substring without repeating characters. Initialized to 0.
- `char_set`: Keeps track of unique characters encountered so far, initialized as an empty set.

2. **Iterating over the string characters:**

- `right`: Represents the end of the current substring. It moves from 0 to the end of the string.

3. **Checking for repeating characters:**

- This loop executes when the character at the 'right' index is already in the `char_set`, meaning we have encountered a repeating character.
- It removes characters from the `char_set` and adjusts the 'left' pointer until the current character at 'right' is no longer in the `char_set`. This effectively removes the characters from the substring that are causing the repetition.

4. **Updating `char_set` and `max_length`:**

- Adds the current character to `char_set` since it's unique now.
- Updates `max_length` by taking the maximum between the current `max_length` and the length of the current substring (`right - left + 1`).

5. **Returning `max_length`:**

- After iterating through the entire string, the function returns the maximum length of the substring without repeating characters.

---

---

**Solution 2 - Sliding Window and Hashing**

In solution 2, we use almost the same idea as solution 1 with Slinding Window and Hashing. In Python, we use `HashMap`.

In `HashMap`, we keep each character as a key and frequency of the characters as a value.

Every time we find a character, add `1 frequency` to `HashMap`. Since this question requires us to find the longest substring without repeating characters, so if we have more than `2 frequency` of the current character, we add `-1` to `HashMap` until we have `1 frequency` of the current character and move left pointer to the next at the same time.

After that, this is the same as solution 1. Just compare `max length`

Easy😄！
Let's see solution codes and step by step algorithm!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$

Constraints say "s consists of English letters, digits, symbols and spaces". I think we have fixed max size of characters consisting of the input string.

**Step by step algorithm**

1. **Initialization:**

- `max_length`: Represents the length of the longest substring without repeating characters found so far. Initialized to 0.
- `left`: Marks the start index of the current substring.
- `count`: A dictionary used to store the count of characters encountered in the current substring.

2. **Iterating Over the String:**

- `right`: Represents the end index of the current substring. It is updated using `enumerate(s)`, which returns both the index and the character at that index in the string.
- `c`: Represents the character at the current index.

3. **Updating the Character Count:**

- This line updates the count of the current character `c` in the `count` dictionary.
- If `c` is not present in the dictionary, it initializes its count to 1. Otherwise, it increments its count by 1.

4. **Adjusting the Left Pointer:**

- This while loop adjusts the `left` pointer as long as there are repeating characters in the current substring.
- It decreases the count of the character at index `left` and increments `left` by 1 until there are no repeating characters.

5. **Updating the Maximum Length:**

- This line updates the maximum length (`max_length`) of the substring without repeating characters.
- It calculates the length of the current substring (`right - left + 1`) and compares it with the current maximum length (`max_length`). If the current substring is longer, it updates `max_length`.

6. **Returning the Result:**

- After iterating through the entire string, the function returns the maximum length of the substring without repeating characters.

In summary, this algorithm efficiently finds the length of the longest substring without repeating characters using two pointers (`left` and `right`) and a dictionary (`count`) to keep track of character counts. It iterates through the string once, making it a linear time complexity algorithm.

**Solution 3 - the last position where each character was seen**

In the solution 3, we also iterate through all characters one by one. That is `right` pointer.

We update `left` pointer with `HashMap`. In `HashMap`, we keep each character as a key and the last position where each character was seen　as a value.

Do you remember this example in solution 1?

Let's call HashMap `last_seen`.

In this case, `last_seen` should have this

Now we find the second `b` at index `3`. As I explain in solution 1, we have to remove characters until we have unique characters between `left` and `right`.

`left` pointer is at index `0` and the last position where `b` was seen is index `1`, so that's why we should update `left` pointer with `1`.

One more important thing is that if we update `left` with `1`, we have `bcb` as a string which is including duplicate characters.

That's why we should update `left` pointer with `the last position + 1`.

Then compare max length

Easy😄!
Let's see solution codes and step by step algorithm!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$

Constraints say "s consists of English letters, digits, symbols and spaces". I think we have fixed max size of characters consisting of the input string.

**Step by step algorithm**

1. **Initialization:**

- `max_length`: Keeps track of the length of the longest substring without repeating characters.
- `left`: Marks the start index of the current substring.
- `last_seen`: A dictionary to store the last seen index of each character in the string.

2. **Iterating Over the String:**

- `right`: Represents the current index of the character `c` being processed.
- `c`: Represents the current character being processed.

3. **Checking for Repeating Characters:**

- If the character `c` is present in `last_seen` and its last seen index is greater than or equal to `left` (the start index of the current substring), it means that `c` is repeating within the current substring.
- In such a case, we update `left` to the index next to the last occurrence of `c`.

4. **Updating `max_length`:**

- Update `max_length` with the maximum value between its current value and the length of the current substring (`right - left + 1`).
- `right - left + 1` represents the length of the current substring without repeating characters.

5. **Updating `last_seen`:**

- Update the `last_seen` dictionary with the index `right` where the character `c` was last seen.

6. **Returning the Result:**

- After iterating through the entire string, return the maximum length of the substring without repeating characters.

---

---

**Next Question**

**[⭐️ 4. Median of Two Sorted Arrays video is avaiable from here](https://youtu.be/xMBwzNvXmms)**

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-without-repeating-characters/solutions/5111376/)_

```java
import java.util.*;

public class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1 {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxLength = 0;
        HashSet<Character> charSet = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            while (charSet.contains(s.charAt(right))) {
                charSet.remove(s.charAt(left));
                left++;
            }

            charSet.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;       
    }
}
```

### 💡 Approach 2: ✅ 3 Methods | Beats 100% 🔥 | Beginner Friendly Explanation 🧠 | Easy to Understand — [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2.java`](./Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks for the longest "stretch" of a string that contains no repeating characters. A simple way to think about this is to imagine you're reading the string from left to right. You want to identify the longest possible sequence of characters you can read before you encounter a letter you've already seen within that specific sequence.

For example, in `pwwkew`, `pw` is valid. But when you see the second `w`, the sequence `pww` becomes invalid. You have to start a new sequence. `wke` is valid and has a length of 3. Our goal is to find the maximum possible length among all such valid sequences (substrings).

The core challenge is to efficiently track which characters are in our current substring and to update our maximum length as we go.

**Approach 1:  Brute Force (Substrings Starting From Every Index)**

<!-- Describe your approach to solving the problem. -->
This is the most direct and intuitive approach. We simply generate every single possible substring, check if it contains duplicates, and keep track of the length of the longest valid one we find.

1. Pick a Starting Point: We use an outer loop (with index `i`) to select a starting character for our potential substrings.

2. Expand the Substring: From that starting point `i`, we use an inner loop (with index `j`) to expand the substring one character at a time.

3. Check for Duplicates: For each substring starting at `i`, we use a boolean array `vis` (for "visited") to track the characters we've seen within this specific substring.

- If we encounter a character `s[j]` that is already marked as true in vis, it means we've found a duplicate. We can't extend this substring any further, so we `break` the inner loop.

- If the character is new, we mark it as `true` in vis and update our maximum result res with the current substring's length (`j - i + 1`).

4. Reset and Repeat: The outer loop then moves to the next starting character `i+1`, and we repeat the process with a fresh, empty `vis` array.

**Approach 2:  Sliding Window**

<!-- Describe your approach to solving the problem. -->
The brute-force method is slow because it repeatedly re-scans parts of the string. The sliding window technique is much more efficient. We maintain a "window" (a substring) that we try to expand as much as possible.

1. Initialize: We start with two pointers, `left` and `right`, both at the beginning of the string (0). These pointers define our current window. A `vis` array tracks characters inside the current window.

2. Expand the Window: We move the `right` pointer forward, one character at a time, to expand the window.

3. Handle Duplicates: As we expand, we check `s[right]`:

- If `vis[s[right]]` is `false`, the character is unique within our window. We mark it as `true` and update our `res` with the new window size (`right - left + 1`).

- If `vis[s[right]]` is `true`, we have a duplicate! To fix this, we must shrink the window from the `left`. We enter a `while` loop that moves the left pointer forward, marking characters as `false` in `vis` as they are removed from the window. We stop shrinking as soon as the character that caused the duplicate is no longer in the window.

4. Continue: After handling the duplicate, we continue moving the `right` pointer to expand the window again.

This way, each character is visited at most twice (once by `right` and once by `left`), making it very fast.

**Approach 3: Optimized Sliding Window (Using Last Index)**

<!-- Describe your approach to solving the problem. -->
This is a clever optimization of the sliding window. Instead of slowly shrinking the window one element at a time, we can jump the `left` pointer directly to the correct position.

1. Track Last Seen Index: We use an integer array `lastIndex` to store the most recent index at which we've seen each character. We initialize all indices to `-1`.

2. Iterate and Update: We iterate through the string with a pointer `end` (acting as our window's right edge). A variable `start` acts as our window's left edge.

3. Jump the Start Pointer: For each character `s[end]`, we look up its last seen index in `lastIndex`.

- `start = max(start, lastIndex[s[end]] + 1);`

- This is the key step. It moves our window's `start` to the position right after the previous occurrence of `s[end]`. The `max` function is crucial because it ensures we don't move start backward if we find a duplicate that is already outside our current window (i.e., its last index is less than our current `start`).

4. Calculate Length and Update Index: After potentially adjusting `start`, the substring from `start` to `end` is guaranteed to be unique.

- We update our result `res` with the new window's length (`end - start + 1`).

- We then update `lastIndex[s[end]] = end` to record the latest position of this character.

This approach is the most efficient because it processes each character in a single pass without any nested or repeated shrinking loops.

**Complexity**

| Approach | Time Complexity | Space Complexity |
| :--- | :---: | :---: |
| 1. Brute Force | $O(N^2)$ | $O(M)$ |
| 2. Sliding Window | $O(N)$ | $O(M)$ |
| 3. Optimized Sliding Window | $O(N)$ | $O(M)$ |

**Where:**
- N is the length of the input string.

- M is the size of the character set (e.g., 128 for ASCII). Since M is a fixed number, the space complexity for all approaches can be considered $$O(1)$$.

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-without-repeating-characters/solutions/7277398/)_

```java
import java.util.*;

import java.util.HashSet;
import java.util.Set;

public class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2 {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int res = 0;
        for (int i = 0; i < n; i++) {
            Set<Character> charSet = new HashSet<>();
            for (int j = i; j < n; j++) {
                if (charSet.contains(s.charAt(j))) {
                    break;
                } else {
                    charSet.add(s.charAt(j));
                    res = Math.max(res, j - i + 1);
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3.java`](./Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3.java)

```java
import java.util.*;

public class Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3 {

    public int lengthOfLongestSubstring(String s) {
            List<Character> substringL = new ArrayList<>();
            int largestlength = 0;
            for(int right = 0; right < s.length(); right++) {
                if(substringL.contains(s.charAt(right))) { 
                    // get the index of the char
                    int index = substringL.indexOf(s.charAt(right));
                    substringL.remove(index);
                    if(index > 0)
                        substringL.subList(0, index).clear();
                }
                substringL.add(s.charAt(right));
                largestlength = Math.max(largestlength, substringL.size());
            }
            return largestlength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0003_longest_substring_without_repeating_characters/java/Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach1Test.java)
- [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0003_longest_substring_without_repeating_characters/java/Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach2Test.java)
- [`Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0003_longest_substring_without_repeating_characters/java/Solution0003_LongestSubstringWithoutRepeatingCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
