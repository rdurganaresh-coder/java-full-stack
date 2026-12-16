<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #466 — Count The Repetitions

### *Dynamic Programming · Two Pointers, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#466** | 🔴 Hard | Two Pointers, String, Dynamic Programming | [`Solution0466_CountTheRepetitions_Approach1.java`](./Solution0466_CountTheRepetitions_Approach1.java) · [`Solution0466_CountTheRepetitions_Approach2.java`](./Solution0466_CountTheRepetitions_Approach2.java) | [Open Problem](https://leetcode.com/problems/count-the-repetitions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We define `str = [s, n]` as the string `str` which consists of the string `s` concatenated `n` times.

  * For example, `str == ["abc", 3] =="abcabcabc"`.



We define that string `s1` can be obtained from string `s2` if we can remove some characters from `s2` such that it becomes `s1`.

  * For example, `s1 = "abc"` can be obtained from `s2 = "ab** _dbe_** c"` based on our definition by removing the bolded underlined characters.



You are given two strings `s1` and `s2` and two integers `n1` and `n2`. You have the two strings `str1 = [s1, n1]` and `str2 = [s2, n2]`.

Return _the maximum integer_`m` _such that_`str = [str2, m]`_can be obtained from_`str1`.

**Example 1:**
    
    
    **Input:** s1 = "acb", n1 = 4, s2 = "ab", n2 = 2
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** s1 = "acb", n1 = 1, s2 = "acb", n2 = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 100`
  * `s1` and `s2` consist of lowercase English letters.
  * `1 <= n1, n2 <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: 💥💥 Runtime beats 99.21%, Memory beats 98.43% || Java || Optimal Solution || Dynamic Programming — [`Solution0466_CountTheRepetitions_Approach1.java`](./Solution0466_CountTheRepetitions_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem asks how many times we can fully form the string s2 (repeated n2 times) from the string s1 (repeated n1 times). We need to efficiently count how often s2 fits into s1 as we repeat s1 multiple times. The key is to look for patterns to avoid unnecessary work.

**Approach**

1. Match s2 in s1: Start matching s2 within each repetition of s1. Track how many times you can fully form s2.

2. Detect Patterns: As you match, keep track of your progress. If you notice the same progress repeating, you've found a pattern. Use this pattern to jump ahead and skip redundant work.

3. Final Count: Once all repetitions of s1 are processed, calculate how many complete s2 strings you were able to form and divide by n2 to get the result.

**Complexity**

- Time complexity:
$$O(s1.length * s2.length):$$ In the worst case, we might have to iterate through every character of s1 for each character of s2 until we detect a loop or exhaust the repetitions.

- Space complexity:
$$O(s2.length):$$ The space is primarily used by the dictionary that tracks the states (index in s2). This dictionary has a size proportional to the length of s2.

_Explanation source: [original post](https://leetcode.com/problems/count-the-repetitions/solutions/8354549/)_

```java
import java.util.*;

public class Solution0466_CountTheRepetitions_Approach1 {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
         int l1 = s1.length(), l2 = s2.length();
        int[] next = new int[l2 + 1];
        int[] count = new int[l2 + 1];
        int cnt = 0, p = 0;
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < l1; j++) {
                if (s1.charAt(j) == s2.charAt(p)) {
                    p++;
                }
                if (p == l2) {
                    cnt++;
                    p = 0;
                }
            }
            count[i] = cnt;
            next[i] = p;
            for (int j = 0; j < i; j++) {
                if (next[j] == p) {
                    int prev_count = count[j];
                    int pattern_count = (count[i] - count[j]) * ((n1 - j - 1) / (i - j));
                    int remain_count = count[j + (n1 - j - 1) % (i - j)] - count[j];
                    return (prev_count + pattern_count + remain_count) / n2;
                }
            }
        }
        return count[n1 - 1] / n2;
    }
}
```

### 💡 Approach 2: Java Solution :) — [`Solution0466_CountTheRepetitions_Approach2.java`](./Solution0466_CountTheRepetitions_Approach2.java)

```java
import java.util.*;

public class Solution0466_CountTheRepetitions_Approach2 {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int l1 = s1.length(), l2 = s2.length();
        int[] nxt = new int[l2+1], cnt = new int[l2+1];
        int count = 0, p = 0;
        for(int i=0;i<n1;i++){
            for(int j=0;j<l1;j++){
                if(s1.charAt(j)==s2.charAt(p)){
                    p++;
                }
                if(p==l2){
                    count++;
                    p=0;
                }
            }
            cnt[i] = count;
            nxt[i] = p;
            for(int j=0;j<i;j++){
                if(nxt[j]==p){
                    int prevCnt = cnt[j];
                    int patternCnt = (cnt[i]-cnt[j])*((n1-j-1)/(i-j));
                    int remainCnt = cnt[j+(n1-j-1)%(i-j)]-cnt[j];
                    return (prevCnt+patternCnt+remainCnt)/n2;
                }
            }
        }
        return cnt[n1-1]/n2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0466_CountTheRepetitions_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0466_count_the_repetitions/java/Solution0466_CountTheRepetitions_Approach1Test.java)
- [`Solution0466_CountTheRepetitions_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0466_count_the_repetitions/java/Solution0466_CountTheRepetitions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
