<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #455 — Assign Cookies

### *Sliding Window & Two Pointers · Array, Two Pointers, Greedy, Sorting, Quicksort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#455** | 🟢 Easy | Array, Two Pointers, Greedy, Sorting, Quicksort | [`Solution0455_AssignCookies_Approach1.java`](./Solution0455_AssignCookies_Approach1.java) · [`Solution0455_AssignCookies_Approach2.java`](./Solution0455_AssignCookies_Approach2.java) · [`Solution0455_AssignCookies_Approach3.java`](./Solution0455_AssignCookies_Approach3.java) | [Open Problem](https://leetcode.com/problems/assign-cookies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Assume you are an awesome parent and want to give your children some cookies. But, you should give each child at most one cookie.

Each child `i` has a greed factor `g[i]`, which is the minimum size of a cookie that the child will be content with; and each cookie `j` has a size `s[j]`. If `s[j] >= g[i]`, we can assign the cookie `j` to the child `i`, and the child `i` will be content. Your goal is to maximize the number of your content children and output the maximum number.

**Example 1:**
    
    
    **Input:** g = [1,2,3], s = [1,1]
    **Output:** 1
    **Explanation:** You have 3 children and 2 cookies. The greed factors of 3 children are 1, 2, 3. 
    And even though you have 2 cookies, since their size is both 1, you could only make the child whose greed factor is 1 content.
    You need to output 1.
    

**Example 2:**
    
    
    **Input:** g = [1,2], s = [1,2,3]
    **Output:** 2
    **Explanation:** You have 2 children and 3 cookies. The greed factors of 2 children are 1, 2. 
    You have 3 cookies and their sizes are big enough to gratify all of the children, 
    You need to output 2.
    

**Constraints:**

  * `1 <= g.length <= 3 * 10^4`
  * `0 <= s.length <= 3 * 10^4`
  * `1 <= g[i], s[j] <= 2^31 - 1`



**Note:** This question is the same as [ 2410: Maximum Matching of Players With Trainers.](https://leetcode.com/problems/maximum-matching-of-players-with-trainers/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0455_AssignCookies_Approach1.java`](./Solution0455_AssignCookies_Approach1.java)

```java
import java.util.*;

public class Solution0455_AssignCookies_Approach1 {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int contentChildren = 0;
        int cookieIndex = 0;
        while (cookieIndex < s.length && contentChildren < g.length) {
            if (s[cookieIndex] >= g[contentChildren]) {
                contentChildren++;
            }
            cookieIndex++;
        }
        return contentChildren;
    }

}
```

### 💡 Approach 2:  [Beats 99.31%🔥] | Using Greedy for Beginners🍪 | Java, Python, C++, JavaScript — [`Solution0455_AssignCookies_Approach2.java`](./Solution0455_AssignCookies_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

We want to satisfy as many children as possible, where each child has a greed factor `g[i]`, and each cookie has a size `s[i]`.
A child will be content only if the cookie's size is **greater than or equal to** their greed.
The greedy approach is to assign the **smallest sufficient cookie** to each child.

---

**🛠️ Approach**

1. Sort both `g` (greed factors) and `s` (cookie sizes).
2. Use two pointers:
   - One for children (`j`)
   - One for cookies (`i`)
3. Traverse through the cookies:
   - If the current cookie satisfies the current child's greed (`s[i] >= g[j]`), assign it and move to the next child (`j++`).
   - Always move to the next cookie (`i++`).
4. The final value of `j` will be the number of content children.

---

**⏱️ Complexity**

- **Time complexity:** $$O(n \log n + m \log m)$$ for sorting `g` and `s`.
- **Space complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/assign-cookies/solutions/6829052/)_

```java
import java.util.*;

public class Solution0455_AssignCookies_Approach2 {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int n = g.length, m = s.length, i = 0, j = 0;

        while (i < m && j < n) {
            if (g[j] <= s[i]) j++;  // Assign cookie to child
            i++;  // Move to next cookie
        }

        return j;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0455_AssignCookies_Approach3.java`](./Solution0455_AssignCookies_Approach3.java)

```java
import java.util.*;

public class Solution0455_AssignCookies_Approach3 {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0, j = 0;
        while(i < g.length){
            while(j < s.length && g[i] > s[j])
                j += 1;
            if(j == s.length)
                break;
            i += 1;
            j += 1;        
        }
        return i;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0455_AssignCookies_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0455_assign_cookies/java/Solution0455_AssignCookies_Approach1Test.java)
- [`Solution0455_AssignCookies_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0455_assign_cookies/java/Solution0455_AssignCookies_Approach2Test.java)
- [`Solution0455_AssignCookies_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0455_assign_cookies/java/Solution0455_AssignCookies_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
