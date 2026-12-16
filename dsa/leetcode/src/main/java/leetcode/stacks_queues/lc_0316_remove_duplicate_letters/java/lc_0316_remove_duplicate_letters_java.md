<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #316 — Remove Duplicate Letters

### *Stacks & Queues · String, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#316** | 🟡 Medium | String, Stack, Greedy, Monotonic Stack | [`Solution0316_RemoveDuplicateLetters_Approach1.java`](./Solution0316_RemoveDuplicateLetters_Approach1.java) · [`Solution0316_RemoveDuplicateLetters_Approach2.java`](./Solution0316_RemoveDuplicateLetters_Approach2.java) | [Open Problem](https://leetcode.com/problems/remove-duplicate-letters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, remove duplicate letters so that every letter appears once and only once. The relative order of the letters that were not removed must be preserved. You must make sure your result is **the smallest in lexicographical order** among all possible results.

**Example 1:**
    
    
    **Input:** s = "bcabc"
    **Output:** "abc"
    

**Example 2:**
    
    
    **Input:** s = "cbacdcbc"
    **Output:** "acdb"
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of lowercase English letters.



**Note:** This question is the same as 1081: <https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/>

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】How we think about a solution with Stack - Python, JavaScript, Java, C++ — [`Solution0316_RemoveDuplicateLetters_Approach1.java`](./Solution0316_RemoveDuplicateLetters_Approach1.java)

#### 📝 Explanation

Welcome to my article! This artcle starts with "How we think about a solution". In other words, that is my thought process to solve the question. This article explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope this aricle is helpful for someone.

**Intuition**

Use stack to keep order of charcters in string with the smallest in lexicographical order.

---

**Solution Video**

■ Timeline of the video
`0:00` Read the question of Remove Duplicate Letters
`0:16` How we think about a solution - What is the smallest in lexicographical order for this question?
`2:28` Demonstrate solution with an example.
`7:43` Coding
`10:00` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**How we think about a solution**

**What is the smallest in lexicographical order for this quesiton?**

To solve this question, we need to understand what smallest in lexicographical order is.

In this case, we have duplicte characters `b` and `c`, so we need to remove one of `b` and one of `c`.

We can create 4 strings and need to keep order of appearance of each character. And then, sort the 4 strings lexicographically(alphabetically).

`abc` is the smallest string, that's why we should return `abc`.

That is the smallest in lexicographical order we must understand for this question.

Now, let's focus on

 From the idea above, we can say two important things.

---
We want to put the smaller character in early position but we have to use big character(For example "z") if it is unique in the string.

The two important thing are as follows;
1. Previous characters are lexicographically greater than current character
2. The previous big characters show up again after position of current character

If both cases are true, we can remove the previous big charcters because we try to put smaller characters in early position and bigger characters in late position if possible. It leads to creating smaller string lexicographically and can remove duplicate characters.

---

In this case, what data structure do you use?

My answer is to use `stack`. We want to compare current character with the last previous character one by one. We can use `pop` and `append` with `O(1)`. Seems like `stack` make the problem easy and efficient.

Let's see one by one. First of all, `stack` is empty

The first character is `b` and `stack` is now empty, so just add `b` to `stack`

The next character is `c`, in this case, compare `c` with the last character in `stack` which is `b` with the main idea above.

`c` is greater than `b`, so it's false case. Just add `c` in `stack`

The next character is `a`. Here is an interesting point. Compare `a` with the last character in `stack` which is `c`

In that case, remove `c` from `stack`

We still have `b` in stack. Let's compare `a` vs `b`.

In that case, remove `b` from `stack`. Now `stack` is empty. we stop comparing and add `a` to `stack`

We will repeat the same process. I'll speed up. The next character is `b`.

The next character is `c`.

All we have to do is just to concatenate the characters remaining in the stack.

That is main point of how we think about a solution. Exepct the main idea, I use `Set` and `HashMap` to support the idea in the solution codes below. `Set` is used to prevent duplicate characters and `HashMap` is used to keep the last position of each character. I believe now you can understand them easily.

Let's see a real algorithm!

**Algorithm Overview**

1. Build a dictionary `last_occur` to store the last occurrence index of each character in the input string `s`.
2. Iterate through the input string `s` to build the `last_occur` dictionary and initialize an empty stack and a visited set.
3. Iterate through the characters in the input string `s` again. If a character is already visited, skip it. If not, process it based on certain conditions and update the stack and visited set accordingly.
4. Finally, concatenate the characters remaining in the stack to get the final result.

**Detailed Explanation**

1. Create a dictionary `last_occur` to store the last occurrence index of each character in the input string `s`.
2. Iterate through each character and its index in the input string `s`:
   1. Update the `last_occur` dictionary with the last occurrence index of the current character.
3. Initialize an empty stack to hold the characters in the desired order and a visited set to keep track of visited characters.
4. Iterate through each index `i` in the range of the length of the input string `s`:
   1. Check if the current character `s[i]` is already visited. If visited, skip to the next iteration.
   2. If the current character `s[i]` is not visited:
      1. While the stack is not empty, the top of the stack is greater than `s[i]`, and the last occurrence of the top of the stack is after the current index `i`, remove the top of the stack and mark it as not visited.
      2. Mark the current character `s[i]` as visited and push it onto the stack.
5. Concatenate the characters remaining in the stack to obtain the final result.
6. Return the concatenated string, which represents the characters in the desired order without duplicate letters.

---

**Complexity**

Let's analyze the time and space complexity of the given code.

**Time Complexity**

The time complexity can be broken down as follows:

1. **First Loop (iteration over string `s`):** This involves iterating over each character in string `s` to build the `last_occur` dictionary. This takes O(len(s)), where len(s) is the length of string `s`.

2. **Second Loop (iteration over string `s`):** In the worst case, this loop iterates over each character in string `s` and performs operations such as stack manipulations and dictionary lookups, which are O(1) operations.

Hence, the overall time complexity is O(len(s)), where len(s) is the length of string `s`.

**Space Complexity**

The space complexity is determined by the space used by the `last_occur` dictionary, the `stack`, and the `visited` set.

1. **Dictionary (`last_occur`):** The space used by the `last_occur` dictionary is O(26) at most, considering only lowercase English letters, which is a constant.

2. **Stack (`stack`):** In the worst case, the stack can contain all characters of string `s`. Therefore, the space used by the stack is O(len(s)), where len(s) is the length of string `s`.

3. **Set (`visited`):** In the worst case, the visited set can contain all characters of string `s`. Therefore, the space used by the set is O(len(s)), where len(s) is the length of string `s`.

Hence, the overall space complexity of the code is O(max(len(s), 26)), which simplifies to O(len(s)) since 26 is a constant.

But regarding O(len(s)), we have also O(26) at most because we are not allowed to have duplicate characters, so we can say O(1) instead of O(len(s)).

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicate-letters/solutions/6750657/)_

```java
import java.util.*;

public class Solution0316_RemoveDuplicateLetters_Approach1 {
    public String removeDuplicateLetters(String s) {
        Map<Character, Integer> lastOccurrence = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            lastOccurrence.put(s.charAt(i), i);
        }

        Stack<Character> stack = new Stack<>();
        Set<Character> visited = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            if (visited.contains(s.charAt(i))) {
                continue;
            }

            while (!stack.isEmpty() && s.charAt(i) < stack.peek() && i < lastOccurrence.getOrDefault(stack.peek(), -1)) {
                visited.remove(stack.pop());
            }

            visited.add(s.charAt(i));
            stack.push(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();
        for (char ch : stack) {
            result.append(ch);
        }
        return result.toString();        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0316_RemoveDuplicateLetters_Approach2.java`](./Solution0316_RemoveDuplicateLetters_Approach2.java)

```java
import java.util.*;

public class Solution0316_RemoveDuplicateLetters_Approach2 {
    public String removeDuplicateLetters(String s) {
        Set<Character> seen = new HashSet<>();
        HashMap<Character, Integer> last = new HashMap<>();
        for(char c : s.toCharArray()){
            if(!last.containsKey(c))
                last.put(c, s.lastIndexOf(c));
        }
        Stack<Character> stack = new Stack();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(seen.contains(c))
                continue;
            while(!stack.isEmpty() && stack.peek() > c && i < last.get(stack.peek()))
                seen.remove(stack.pop());
            stack.push(c);
            seen.add(c);        
        }
        StringBuilder sb = new StringBuilder();
        for(char c: stack)
            sb.append(c);
        return sb.toString();            
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0316_RemoveDuplicateLetters_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0316_remove_duplicate_letters/java/Solution0316_RemoveDuplicateLetters_Approach1Test.java)
- [`Solution0316_RemoveDuplicateLetters_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0316_remove_duplicate_letters/java/Solution0316_RemoveDuplicateLetters_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
