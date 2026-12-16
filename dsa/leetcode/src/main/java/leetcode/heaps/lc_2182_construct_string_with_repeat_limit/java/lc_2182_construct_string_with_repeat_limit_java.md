<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2182 — Construct String With Repeat Limit

### *Heaps & Priority Queues · Hash Table, String, Greedy, Heap (Priority Queue), Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2182** | 🟡 Medium | Hash Table, String, Greedy, Heap (Priority Queue), Counting | [`Solution2182_ConstructStringWithRepeatLimit_Approach1.java`](./Solution2182_ConstructStringWithRepeatLimit_Approach1.java) · [`Solution2182_ConstructStringWithRepeatLimit_Approach2.java`](./Solution2182_ConstructStringWithRepeatLimit_Approach2.java) | [Open Problem](https://leetcode.com/problems/construct-string-with-repeat-limit/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `repeatLimit`. Construct a new string `repeatLimitedString` using the characters of `s` such that no letter appears **more than** `repeatLimit` times **in a row**. You do **not** have to use all characters from `s`.

Return _the**lexicographically largest** _`repeatLimitedString` _possible_.

A string `a` is **lexicographically larger** than a string `b` if in the first position where `a` and `b` differ, string `a` has a letter that appears later in the alphabet than the corresponding letter in `b`. If the first `min(a.length, b.length)` characters do not differ, then the longer string is the lexicographically larger one.

**Example 1:**
    
    
    **Input:** s = "cczazcc", repeatLimit = 3
    **Output:** "zzcccac"
    **Explanation:** We use all of the characters from s to construct the repeatLimitedString "zzcccac".
    The letter 'a' appears at most 1 time in a row.
    The letter 'c' appears at most 3 times in a row.
    The letter 'z' appears at most 2 times in a row.
    Hence, no letter appears more than repeatLimit times in a row and the string is a valid repeatLimitedString.
    The string is the lexicographically largest repeatLimitedString possible so we return "zzcccac".
    Note that the string "zzcccca" is lexicographically larger but the letter 'c' appears more than 3 times in a row, so it is not a valid repeatLimitedString.
    

**Example 2:**
    
    
    **Input:** s = "aababab", repeatLimit = 2
    **Output:** "bbabaa"
    **Explanation:** We use only some of the characters from s to construct the repeatLimitedString "bbabaa". 
    The letter 'a' appears at most 2 times in a row.
    The letter 'b' appears at most 2 times in a row.
    Hence, no letter appears more than repeatLimit times in a row and the string is a valid repeatLimitedString.
    The string is the lexicographically largest repeatLimitedString possible so we return "bbabaa".
    Note that the string "bbabaaa" is lexicographically larger but the letter 'a' appears more than 2 times in a row, so it is not a valid repeatLimitedString.
    

**Constraints:**

  * `1 <= repeatLimit <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2182_ConstructStringWithRepeatLimit_Approach1.java`](./Solution2182_ConstructStringWithRepeatLimit_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

At first on looking into this problem it looked little complex,

But after thinking for some time, I am able to unwire it little easily..

Here is the approach I took.

In-order to get a lexicographically larger number we know that it should have all larger alphabets in the starting of string like zzzzzzyyyyyyxxxxx.

But here they have given repeat count limit, so first things first we can sort the given string of characters using PriorityQueue.

`1. Sort the given string in lexicographically large order using Max heap

Then to maintain the repeat count and the lesser lexicographically small character once and then come back to larger charecter, I took the help of stack.

 2. If the count of repeated character is more than the given repeat limit then add to stack
 3. Then add the small character once and check whether the stack is empty
 4. If its empty then you can continue in the same pattern
 5. If stack is not empty then add the characters to its repeat count and again go for lesser character and repeat this process till the Priority Queue is empty.

Now its time to look into the code :)

```
   public String repeatLimitedString(String s, int repeatLimit) {
        PriorityQueue<Character> pq = new PriorityQueue<Character>((a,b)->b-a);
        for(char ch:s.toCharArray()){
        \tpq.add(ch);
        }
        StringBuffer res = new StringBuffer();
        ArrayList<Character> list = new ArrayList<Character>();
        Stack<Character> stk = new Stack<Character>();
        int count = 0;
        char previouschar = pq.peek();
        while(!pq.isEmpty()){
        \tchar curr = pq.poll();
        \tif(curr==previouschar){
        \t\tif(count<repeatLimit){
        \t\t\tres.append(curr);
        \t\t}
        \t\telse{
        \t\t\tstk.add(curr);
        \t\t}
        \t\tcount++;
        \t}
        \telse{
        \t\tif(stk.isEmpty()){
        \t\t\tcount=0;
        \t\t\tres.append(curr);
        \t\t\tpreviouschar = curr;
        \t\t\tcount++;
        \t\t}
        \t\telse{
        \t\t\tres.append(curr);
        \t\t\tcount=0;
        \t\t\twhile(!stk.isEmpty() && count<repeatLimit){
        \t\t\t\tres.append(stk.pop());
        \t\t\t\tcount++;
        \t\t\t}
        \t\t}
        \t}
        }
        return res.toString();
    }

_Explanation source: [original post](https://leetcode.com/problems/construct-string-with-repeat-limit/solutions/1784797/)_

```java
import java.util.*;

public class Solution2182_ConstructStringWithRepeatLimit_Approach1 {

    public String repeatLimitedString(String s, int repeatLimit) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder result = new StringBuilder();
        int currentCharIndex = 25; // Start from the largest character
        while (currentCharIndex >= 0) {
            if (freq[currentCharIndex] == 0) {
                currentCharIndex--;
                continue;
            }

            int use = Math.min(freq[currentCharIndex], repeatLimit);
            for (int k = 0; k < use; k++) {
                result.append((char) ('a' + currentCharIndex));
            }
            freq[currentCharIndex] -= use;

            if (freq[currentCharIndex] > 0) { // Need to add a smaller character
                int smallerCharIndex = currentCharIndex - 1;
                while (smallerCharIndex >= 0 && freq[smallerCharIndex] == 0) {
                    smallerCharIndex--;
                }
                if (smallerCharIndex < 0) {
                    break;
                }
                result.append((char) ('a' + smallerCharIndex));
                freq[smallerCharIndex]--;
            }
        }

        return result.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2182_ConstructStringWithRepeatLimit_Approach2.java`](./Solution2182_ConstructStringWithRepeatLimit_Approach2.java)

```java
import java.util.*;

public class Solution2182_ConstructStringWithRepeatLimit_Approach2 {

    public String repeatLimitedString(String s, int repeatLimit) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : s.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) ->
            Character.compare(b, a)
        );

        for (char ch : freq.keySet()) {
            maxHeap.offer(ch);
        }

        StringBuilder result = new StringBuilder();

        while (!maxHeap.isEmpty()) {
            char ch = maxHeap.poll();
            int count = freq.get(ch);

            int use = Math.min(count, repeatLimit);
            for (int i = 0; i < use; i++) {
                result.append(ch);
            }

            freq.put(ch, count - use);

            if (freq.get(ch) > 0 && !maxHeap.isEmpty()) {
                char nextCh = maxHeap.poll();
                result.append(nextCh);
                freq.put(nextCh, freq.get(nextCh) - 1);
                if (freq.get(nextCh) > 0) {
                    maxHeap.offer(nextCh);
                }
                maxHeap.offer(ch);
            }
        }

        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2182_ConstructStringWithRepeatLimit_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2182_construct_string_with_repeat_limit/java/Solution2182_ConstructStringWithRepeatLimit_Approach1Test.java)
- [`Solution2182_ConstructStringWithRepeatLimit_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2182_construct_string_with_repeat_limit/java/Solution2182_ConstructStringWithRepeatLimit_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
