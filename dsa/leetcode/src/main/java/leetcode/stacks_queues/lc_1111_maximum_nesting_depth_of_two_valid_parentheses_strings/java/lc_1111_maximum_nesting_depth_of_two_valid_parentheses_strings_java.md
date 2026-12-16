<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1111 — Maximum Nesting Depth of Two Valid Parentheses Strings

### *Stacks & Queues · String, Stack, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1111** | 🟡 Medium | String, Stack, Bracket Sequences | [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1.java`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1.java) · [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2.java`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2.java) · [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3.java`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string is a _valid parentheses string_ (denoted VPS) if and only if it consists of `"("` and `")"` characters only, and:

  * It is the empty string, or
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are VPS's, or
  * It can be written as `(A)`, where `A` is a VPS.



We can similarly define the _nesting depth_ `depth(S)` of any VPS `S` as follows:

  * `depth("") = 0`
  * `depth(A + B) = max(depth(A), depth(B))`, where `A` and `B` are VPS's
  * `depth("(" + A + ")") = 1 + depth(A)`, where `A` is a VPS.



For example, `""`, `"()()"`, and `"()(()())"` are VPS's (with nesting depths 0, 1, and 2), and `")("` and `"(()"` are not VPS's.

Given a VPS seq, split it into two disjoint subsequences `A` and `B`, such that `A` and `B` are VPS's (and `A.length + B.length = seq.length`). The subsequences may not necessarily be contiguous.

For example, for the sequence `123456789`, one possible split is:

  * `A = {1, 3, 5, 7, 9}`,

  * `B = {2, 4, 6, 8}`.




This corresponds to the output `[0, 1, 0, 1, 0, 1, 0, 1, 0]` where 0 indicates membership in `A` and 1 indicates membership in `B`.

Now choose **any** such `A` and `B` such that `max(depth(A), depth(B))` is the minimum possible value.

Return an `answer` array (of length `seq.length`) that encodes such a choice of `A` and `B`: `answer[i] = 0` if `seq[i]` is part of `A`, else `answer[i] = 1`. Note that even though multiple answers may exist, you may return any of them.

**Example 1:**
    
    
    **Input:** seq = "(()())"
    **Output:** [0,1,1,1,1,0]
    

**Example 2:**
    
    
    **Input:** seq = "()(())()"
    **Output:** [0,0,0,1,1,0,1,1]
    

**Constraints:**

  * `1 <= seq.size <= 10000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1.java`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1.java)

```java
import java.util.*;

public class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1 {

    public int[] maxDepthAfterSplit(String seq) {
        int d = 0;
        int length = seq.length();
        int[] ans = new int[length];
        for (int i = 0; i < length; i++) {
            if (seq.charAt(i) == '(') {
                ++d;
                ans[i] = d % 2;
            } else {
                ans[i] = d % 2;
                --d;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2.java`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2.java)

```java
import java.util.*;

public class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2 {

    public int[] maxDepthAfterSplit(String seq) {
        int length = seq.length();
        int[] ans = new int[length];
        for (int i = 0; i < length; ++i) {
            ans[i] = (i & 1) ^ (seq.charAt(i) == '(' ? 1 : 0);
        }
        return ans;
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3.java`](./Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Start with `depth = 0`.
2. Traverse the string from left to right.
3. For `'('`:
   - Increase `depth`.
   - Assign `depth % 2` as its group.
4. For `')'`:
   - Assign `depth % 2` first.
   - Then decrease `depth`.
5. This makes matching parentheses go to the same group.
6. Since consecutive nesting levels get different groups, the maximum depth of either group is minimized.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/solutions/8547745/)_

```java
import java.util.*;

public class Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3 { 
    public int[] maxDepthAfterSplit(String seq) { 
        int n = seq.length();
        int[] ans = new int[n];
        int depth = 0;
        for (int i = 0; i < n; ++i) {
            if (seq.charAt(i) == '(') {
                ++depth;
                ans[i] = depth % 2;
            } else {
                ans[i] = depth % 2;
                --depth;
            }
        }
        return ans;
    } 
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings/java/Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach1Test.java)
- [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings/java/Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach2Test.java)
- [`Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1111_maximum_nesting_depth_of_two_valid_parentheses_strings/java/Solution1111_MaximumNestingDepthOfTwoValidParenthesesStrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
