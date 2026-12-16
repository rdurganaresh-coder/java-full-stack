<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #854 — K-Similar Strings

### *Strings · Hash Table, String, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#854** | 🔴 Hard | Hash Table, String, Breadth-First Search | [`Solution0854_KSimilarStrings.java`](./Solution0854_KSimilarStrings.java) | [Open Problem](https://leetcode.com/problems/k-similar-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Strings `s1` and `s2` are `k`**-similar** (for some non-negative integer `k`) if we can swap the positions of two letters in `s1` exactly `k` times so that the resulting string equals `s2`.

Given two anagrams `s1` and `s2`, return the smallest `k` for which `s1` and `s2` are `k`**-similar**.

**Example 1:**
    
    
    **Input:** s1 = "ab", s2 = "ba"
    **Output:** 1
    **Explanation:** The two string are 1-similar because we can use one swap to change s1 to s2: "ab" --> "ba".
    

**Example 2:**
    
    
    **Input:** s1 = "abc", s2 = "bca"
    **Output:** 2
    **Explanation:** The two strings are 2-similar because we can use two swaps to change s1 to s2: "abc" --> "bac" --> "bca".
    

**Constraints:**

  * `1 <= s1.length <= 20`
  * `s2.length == s1.length`
  * `s1` and `s2` contain only lowercase letters from the set `{'a', 'b', 'c', 'd', 'e', 'f'}`.
  * `s2` is an anagram of `s1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Very Easy To Understand the Solution ^^ — [`Solution0854_KSimilarStrings.java`](./Solution0854_KSimilarStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

/*
The Basic intution behind th approach is related to **sliding puzzel question- leetcode 773**
What we will do is check all **possible swaps and compare them**. But will it be optimal?
So we will **greedly swap** the characters. **Our motive will be to place atleast one character at it\'s right place in one swap.**
Okayy...so what if there are multiple characters which will be great fit for that particular index?
So, we will swap with every character which is a great fit unless it\'s already at it\'s correct position.

**Step 1** - Add the initial stage of string

**Step 2** - Perform operations in bfs manner

**Step 3** - Each time the level changes indicates we have swapped on charcter and the queue hold all the possibilties of
         initial string after level no of swaps performed greedily.

**Step 4** - Check if the remove string is equal to the target or not?

**Step 5** - Find the first mis match ( tho we can take any mismatch char but first mis match will be easy to code). lets say
         we found first mis match at ith position. now we will swap ith index with all the correct char at ith position
         which are apperaing in between i + 1 to string length. But we will ignore that char which is already at correct
         position.

*/

Markdown is appreciated.

_Explanation source: [original post](https://leetcode.com/problems/k-similar-strings/solutions/1351170/)_

```java
import java.util.*;

public class Solution0854_KSimilarStrings {
    public int kSimilarity(String s1, String s2) 
    {
        Queue<String> queue = new LinkedList<>();
        Set<String> set = new HashSet<>();

        queue.add(s1);
        set.add(s1);

        int count = 0;

        while(!queue.isEmpty())
        {
            int size = queue.size();
            while(size-- > 0)
            {
                String curr = queue.poll();
                if(curr.equals(s2))
                {
                    return count;
                }
                int i = 0;
                while(curr.charAt(i) == s2.charAt(i))
                {
                    i++;
                }
                for(int j = i+1; j<curr.length(); j++)
                {
                    if(curr.charAt(j) == s2.charAt(i) && curr.charAt(j) != s2.charAt(j))
                    {
                        String str = helper(curr , i , j);
                        if(!set.contains(str))
                        {
                            set.add(str);
                            queue.add(str);
                        }
                    }
                }
            }
            count++;
        }
        return count;
    }
    public String helper(String str , int i , int j)
    {
        char arr[] = str.toCharArray();
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        return new String(arr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0854_KSimilarStringsTest.java`](../../../../../../test/java/leetcode/strings/lc_0854_k_similar_strings/java/Solution0854_KSimilarStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
