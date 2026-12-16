<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #806 — Number of Lines To Write String

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#806** | 🟢 Easy | Array, String | [`Solution0806_NumberOfLinesToWriteString_Approach1.java`](./Solution0806_NumberOfLinesToWriteString_Approach1.java) · [`Solution0806_NumberOfLinesToWriteString_Approach2.java`](./Solution0806_NumberOfLinesToWriteString_Approach2.java) · [`Solution0806_NumberOfLinesToWriteString_Approach3.java`](./Solution0806_NumberOfLinesToWriteString_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-lines-to-write-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of lowercase English letters and an array `widths` denoting **how many pixels wide** each lowercase English letter is. Specifically, `widths[0]` is the width of `'a'`, `widths[1]` is the width of `'b'`, and so on.

You are trying to write `s` across several lines, where **each line is no longer than**`100`**pixels**. Starting at the beginning of `s`, write as many letters on the first line such that the total width does not exceed `100` pixels. Then, from where you stopped in `s`, continue writing as many letters as you can on the second line. Continue this process until you have written all of `s`.

Return _an array_`result` _of length 2 where:_

  * `result[0]`_is the total number of lines._
  * `result[1]`_is the width of the last line in pixels._



**Example 1:**
    
    
    **Input:** widths = [10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10], s = "abcdefghijklmnopqrstuvwxyz"
    **Output:** [3,60]
    **Explanation:** You can write s as follows:
    abcdefghij  // 100 pixels wide
    klmnopqrst  // 100 pixels wide
    uvwxyz      // 60 pixels wide
    There are a total of 3 lines, and the last line is 60 pixels wide.

**Example 2:**
    
    
    **Input:** widths = [4,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10], s = "bbbcccdddaaa"
    **Output:** [2,4]
    **Explanation:** You can write s as follows:
    bbbcccdddaa  // 98 pixels wide
    a            // 4 pixels wide
    There are a total of 2 lines, and the last line is 4 pixels wide.

**Constraints:**

  * `widths.length == 26`
  * `2 <= widths[i] <= 10`
  * `1 <= s.length <= 1000`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0806_NumberOfLinesToWriteString_Approach1.java`](./Solution0806_NumberOfLinesToWriteString_Approach1.java)

```java
import java.util.*;

public class Solution0806_NumberOfLinesToWriteString_Approach1 {
    public int[] numberOfLines(int[] widths, String S) {
        int lines = 1, width = 0;
        for (char c: S.toCharArray()) {
            int w = widths[c - 'a'];
            width += w;
            if (width > 100) {
                lines++;
                width = w;
            }
        }

        return new int[]{lines, width};
    }
}
```

### 💡 Approach 2: ✅Easy [C++ & Java & Python] solution✅ || Beginners friendly😇 — [`Solution0806_NumberOfLinesToWriteString_Approach2.java`](./Solution0806_NumberOfLinesToWriteString_Approach2.java)

#### 📝 Explanation

**If you like the solution then 🔼 Upvote it 🔼**

_Explanation source: [original post](https://leetcode.com/problems/number-of-lines-to-write-string/solutions/4098905/)_

```java
import java.util.*;

public class Solution0806_NumberOfLinesToWriteString_Approach2 {
    public int[] numberOfLines(int[] widths, String s) {
        if(s.length()==0)
        return new int[]{0,0};
        int[] ans=new int[]{1,0};
        int sum=0;
        for(int i=0;i<s.length();i++)
        {
            int temp=widths[s.charAt(i)-'a'];
            if(temp+sum<=100)
            {
                sum+=temp;
            }
            else 
            {
                ans[0]++;
                sum=temp;
            }
        }
        ans[1]=sum;
        return ans;
    }
}
```

### 💡 Approach 3: With INDIAN tadka|| [CPP/JAVA/PY]  --code — [`Solution0806_NumberOfLinesToWriteString_Approach3.java`](./Solution0806_NumberOfLinesToWriteString_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine you are writing a paragraph on a page with a fixed width limit of 100 units per line. Each lowercase letter has a specific width (given in the array widths). When writing a string, you need to count how many lines are used and how much space the last line occupies.

Think of it like filling a notebook page: if the current line overflows beyond 100, you move to the next line and continue.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize:

- lines = 1 → since we always need at least one line.

- sum = 0 → to track the current line's width usage.

2. Traverse each character in the string:

- Get the width of the current character from widths[s[i]-'a'].

3. If adding this width exceeds 100, then:

- Increment lines.

- Reset sum to 0.

- Add the width to sum.

4. Finally, return {lines, sum} as the answer.

**Complexity**

- Time complexity: $$O(n)$$ → We iterate over each character of the string once.
<!-- Add your time complexity here, e.g.-->

- Space complexity:$$O(1)$$ → Only a few integer variables are used, no extra data structures.
<!-- Add your space complexity here, e.g.  -->

**INDIAN tAdka :)**

Soch lo ki tum ek copy mein likh rahe ho aur har line ki maximum capacity 100 units hai. Har ek letter ka size fix hai (widths array diya hua hai). Ab tumhe pura string likhna hai, aur dekhna hai kitni lines lagengi aur last wali line mein kitna space use hua hai.

Ab jab bhi tum ek letter likhne jaate ho aur usse add karne pe current line 100 se upar chali jaati hai, tab tum ek nayi line start karte ho. Jaise school mein hota tha — agar ek line puri bhar gayi toh neeche agli line pe chale jaate the. 😅✍️

End mein answer yeh hoga:

Kitni lines lagi total likhne mein.

Last wali line mein kitna space use hua.

Bilkul simple notebook analogy hai, bus har letter ka apna width diya hai aur tumhe bas addition karte rehna hai line by line.

_Explanation source: [original post](https://leetcode.com/problems/number-of-lines-to-write-string/solutions/7210337/)_

```java
import java.util.*;

public class Solution0806_NumberOfLinesToWriteString_Approach3 {
    public int[] numberOfLines(int[] widths, String s) {
        int lines = 1, sum = 0;
        for(char c : s.toCharArray()) {
            int w = widths[c - 'a'];
            if(sum + w > 100) {
                lines++;
                sum = 0;
            }
            sum += w;
        }
        return new int[]{lines, sum};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0806_NumberOfLinesToWriteString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0806_number_of_lines_to_write_string/java/Solution0806_NumberOfLinesToWriteString_Approach1Test.java)
- [`Solution0806_NumberOfLinesToWriteString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0806_number_of_lines_to_write_string/java/Solution0806_NumberOfLinesToWriteString_Approach2Test.java)
- [`Solution0806_NumberOfLinesToWriteString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0806_number_of_lines_to_write_string/java/Solution0806_NumberOfLinesToWriteString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
