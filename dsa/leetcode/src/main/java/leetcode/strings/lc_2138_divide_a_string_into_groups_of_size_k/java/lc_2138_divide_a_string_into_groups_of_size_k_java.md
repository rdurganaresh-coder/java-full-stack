<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2138 — Divide a String Into Groups of Size k

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2138** | 🟢 Easy | String, Simulation | [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1.java`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1.java) · [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2.java`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2.java) · [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3.java`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string `s` can be partitioned into groups of size `k` using the following procedure:

  * The first group consists of the first `k` characters of the string, the second group consists of the next `k` characters of the string, and so on. Each element can be a part of **exactly one** group.
  * For the last group, if the string **does not** have `k` characters remaining, a character `fill` is used to complete the group.



Note that the partition is done so that after removing the `fill` character from the last group (if it exists) and concatenating all the groups in order, the resultant string should be `s`.

Given the string `s`, the size of each group `k` and the character `fill`, return _a string array denoting the**composition of every group** _`s` _has been divided into, using the above procedure_.

**Example 1:**
    
    
    **Input:** s = "abcdefghi", k = 3, fill = "x"
    **Output:** ["abc","def","ghi"]
    **Explanation:**
    The first 3 characters "abc" form the first group.
    The next 3 characters "def" form the second group.
    The last 3 characters "ghi" form the third group.
    Since all groups can be completely filled by characters from the string, we do not need to use fill.
    Thus, the groups formed are "abc", "def", and "ghi".
    

**Example 2:**
    
    
    **Input:** s = "abcdefghij", k = 3, fill = "x"
    **Output:** ["abc","def","ghi","jxx"]
    **Explanation:**
    Similar to the previous example, we are forming the first three groups "abc", "def", and "ghi".
    For the last group, we can only use the character 'j' from the string. To complete this group, we add 'x' twice.
    Thus, the 4 groups formed are "abc", "def", "ghi", and "jxx".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters only.
  * `1 <= k <= 100`
  * `fill` is a lowercase English letter.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1.java`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1.java)

```java
import java.util.*;

public class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1 {

    public String[] divideString(String s, int k, char fill) {
        List<String> res = new ArrayList<>(); // grouped string
        int n = s.length();
        int curr = 0; // starting index of each group
        // split string
        while (curr < n) {
            int end = Math.min(curr + k, n);
            res.add(s.substring(curr, end));
            curr += k;
        }
        // try to fill in the last group
        String last = res.get(res.size() - 1);
        if (last.length() < k) {
            last += String.valueOf(fill).repeat(k - last.length());
            res.set(res.size() - 1, last);
        }
        return res.toArray(new String[0]);
    }
}
```

### 💡 Approach 2: 3 Different Ways to Do this Question || Learn About Substring Function || Easy Clean Code, 100% Beat — [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2.java`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2.java)

#### 📝 Explanation

**Video Explanation**

**Lecture Notes**

<details>
<summary>(click to view)</summary>

</details>

**Thinking Analogy**

This Question is Quite simple, but if you are reading this then you might have a little trouble getting through it.

<details>
<summary>Question Briefing, what they wanted ? (click to view)</summary>

>
So we have given a string let say `s = "abcdefghi"` , and a variable `k`
we simply need to form continous string of size `k=3` from `string s`
i.e. `s1="abc"` `s2="def"` `s3="ghi"`

now we can't return them separately so lets store them in vector and return them,
i.e. `vector<string>` or `array of strings`

e.g. `arr[] = {s1, s2, s3}` now return `arr`

</details>

>

<h2>Edge Case</h2>

Let say we have a string `s="abcdefghi"` and `k = 4`
Now you tried same analogy as above we discussed,
i.e. `s1="abcd"` `s2="efgh"` `s3="i _ _ _"`

Now s3 contains only `i`, it felt lonely so we have given a value `fill` = `friend for lonelies`

Let say `fill` = `'x'` then we will be like give them to `s3` untill all vacancy for friends isn't over
i.e. `s3 = 'ixxx'`

now NO one is lonely 😆, store them into `arr[] = {s1, s2, s3}` and return them

To Solve it we can follow two methods,

<details>
<summary>Method - 01 : <b>Post-fill</b> ( click to read )</summary>

We will try to satisfy lonely string in the end, quite easy right

We can just traverse the string and form the strings of length k and when we get any vacany in the last string we will fill it with friend
</details>

>

> Time complexity: `O( N )` Space complexity: `O( N )`

<details>
<summary>Method - 02 : <b>Pre-fill</b>  ( click to read )</summary>

For this one we will pre-add the string `s` with `fill`,
e.g. `s="abcdefghi"` and `k = 4`

Now its simple math,
let `n = s.size()`

**if** `n%k == 0` means we can divide current string perfectly
**else** we can't divide string perfectly we will be going to have `vacancy`

Now, if we have some vacancy we will fullfill it by adding `fill` into string before processing the string

after this break the string into k parts without any worry

</details>

>

> Time complexity: `O( N )` Space complexity: `O( N )`

**Substring Concept in C++, Java, and Python**

I though this question is more about learning the concept of substring function, so that we can use the function in other question efficiently, So I written how substring function works

<details>
<summary>Click to View</summary>

**1. C++**

<details>
<summary>Click to Read</summary>

**Example**

**Theory**

- **Definition**: A *substring* is a contiguous sequence of characters within a string.
- **Function**: `string.substr(pos, len)`
  - `pos`: starting index (0-based).
  - `len`: number of characters to include. If omitted, goes to end.
- **Time Complexity**: O(len) to create the new string.

> Think of your main string as a long train of characters. `substr(2,4)` is like taking cars from position 2 and grabbing 4 cars in a row.

</details>

**2. Java**

<details>
<summary>Click to Read</summary>

**Example**

**Theory**

- **Definition**: A *substring* is a contiguous sequence of characters within a string.
- **Method**: `String.substring(beginIndex, endIndex)`
  - `beginIndex`: starting index (inclusive).
  - `endIndex`: ending index (exclusive).
- **Time Complexity**: O(endIndex - beginIndex) to create the new string.

> Imagine highlighting text in a document from character 2 to 6. You start at position 2 and stop just before 6, copying everything in between.

</details>

**3. Python**

<details>
<summary>Click to Read</summary>

**Example**

**Theory**

- **Definition**: A *substring* is a contiguous sequence of characters within a string.
- **Syntax**: `s[start:stop]`
  - `start`: starting index (inclusive).
  - `stop`: ending index (exclusive).
  - Both can be omitted (`s[:n]` or `s[m:]`).
- **Time Complexity**: O(stop - start) to create the new string.

> Think of your string like a list of letters. `s[2:6]` means you count from the third letter up to the sixth, grabbing each one along the way.

</details>

</details>

>

> Time complexity: `O( N )` Space complexity: `O( N )`

_Explanation source: [original post](https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/solutions/6871004/)_

```java
import java.util.*;

public class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2 {
    public String[] divideString(String s, int k, char fill) {
        List<String> ans = new ArrayList<>();
        StringBuilder cur = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            cur.append(s.charAt(i));

            if (cur.length() == k) {
                ans.add(cur.toString());
                cur.setLength(0); // reset the builder efficiently
            }
        }

        // Handle last group if it's not full
        if (cur.length() > 0) {
            while (cur.length() < k) {
                cur.append(fill);
            }
            ans.add(cur.toString());
        }

        // Convert the list to a String array
        return ans.toArray(new String[0]);
    }
}
```

### 💡 Approach 3: CPP / JAVA / PYTHON / GO ||🫅Simulation ||😊100% beats ||👍easy to understand — [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3.java`](./Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3.java)

#### 📝 Explanation

**🫅FOR CPP🫅**

---

**Intuition**

The problem is to divide the given string `s` into chunks of size `k`. If the last chunk is smaller than `k`, we fill it with the specified character `fill`. This is a straightforward implementation problem.

---
**Approach**

1. Traverse the string in steps of size `k`.
2. For each step, extract a substring of length up to `k`.
3. If the substring is smaller than `k`, append the `fill` character until the length reaches `k`.
4. Add each chunk to the result list.

---
**Complexity**

- **Time complexity**: $$O(n)$$ — where $$n$$ is the length of the input string `s`.
- **Space complexity**: $$O(n)$$ — to store the output vector/list of strings.

---
**Code (C++)**

---
**🫅FOR JAVA🫅**

---

**Intuition**

We need to divide a given string `s` into equal parts of length `k`. If the final part is shorter than `k`, we pad it with a given fill character. This can be handled with a simple loop and substring logic.

---
**Approach**

1. Traverse the string in chunks of size `k`.
2. For each chunk:
   - Use a loop to construct the substring.
   - If the remaining characters are less than `k`, add the `fill` character until the chunk has size `k`.
3. Add each valid group to a list and return the list.

---
**Complexity**

- **Time complexity**: $$O(n)$$ where $$n$$ is the length of the input string.
- **Space complexity**: $$O(n)$$ for storing the output list.

---
**Code (Java)**

---
**🫅FOR PYTHON🫅**

---
**Intuition**

We are asked to divide a string into chunks of size `k`. If the string length is not a multiple of `k`, we need to pad the last chunk with a given character. This is a straightforward loop-based problem using slicing and string multiplication.

---
**Approach**

1. Iterate over the string in steps of `k`.
2. Extract each substring using slicing: `s[i:i+k]`.
3. If the substring has fewer than `k` characters, append the required number of `fill` characters to it.
4. Append each chunk to the result list and return it at the end.

---
**Complexity**

- **Time complexity**: $$O(n)$$ where $$n$$ is the length of the input string.
- **Space complexity**: $$O(n)$$ — for storing the result list.

---
**Code (Python)**

---
**🫅FOR GO🫅**

---
**Intuition**

We need to divide a string `s` into groups of size `k`. If the final group is smaller than `k`, we must pad it using the given fill character. The easiest way to achieve this is by iterating through the string in steps of `k` and constructing each group individually.

**Approach**

1. **Initialize** an empty slice `result` to store the chunks.
2. **Iterate** through the string using a loop from `0` to `len(s)` in steps of `k`.
3. In each iteration:
   - If the remaining characters are at least `k`, directly take the substring `s[i:i+k]`.
   - If there are fewer than `k` characters left:
     - Take the remaining substring `s[i:]`.
     - Create a byte slice of length `k - len(chunk)` and fill it with the given `fill` character.
     - Concatenate the two and add to the result.
4. **Return** the result slice containing all the groups.

**Complexity**

- **Time complexity**: $$O(n)$$ — we process each character in the input string exactly once.
- **Space complexity**: $$O(n)$$ — we store the resulting groups in a new slice.

**Code (Go)**

_Explanation source: [original post](https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/solutions/6870184/)_

```java
import java.util.*;

public class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3 {
    public String[] divideString(String s, int k, char fill) {
        List<String> result = new ArrayList<>();
        int n = s.length();

        for (int i = 0; i < n; i += k) {
            StringBuilder chunk = new StringBuilder();
            for (int j = i; j < i + k; j++) {
                if (j < n)
                    chunk.append(s.charAt(j));
                else
                    chunk.append(fill);
            }
            result.add(chunk.toString());
        }

        return result.toArray(new String[0]); 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2138_divide_a_string_into_groups_of_size_k/java/Solution2138_DivideAStringIntoGroupsOfSizeK_Approach1Test.java)
- [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2138_divide_a_string_into_groups_of_size_k/java/Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2Test.java)
- [`Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2138_divide_a_string_into_groups_of_size_k/java/Solution2138_DivideAStringIntoGroupsOfSizeK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
