<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #816 — Ambiguous Coordinates

### *Backtracking · String, Backtracking, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#816** | 🟡 Medium | String, Backtracking, Enumeration | [`Solution0816_AmbiguousCoordinates_Approach1.java`](./Solution0816_AmbiguousCoordinates_Approach1.java) · [`Solution0816_AmbiguousCoordinates_Approach2.java`](./Solution0816_AmbiguousCoordinates_Approach2.java) | [Open Problem](https://leetcode.com/problems/ambiguous-coordinates/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We had some 2-dimensional coordinates, like `"(1, 3)"` or `"(2, 0.5)"`. Then, we removed all commas, decimal points, and spaces and ended up with the string s.

  * For example, `"(1, 3)"` becomes `s = "(13)"` and `"(2, 0.5)"` becomes `s = "(205)"`.



Return _a list of strings representing all possibilities for what our original coordinates could have been_.

Our original representation never had extraneous zeroes, so we never started with numbers like `"00"`, `"0.0"`, `"0.00"`, `"1.0"`, `"001"`, `"00.01"`, or any other number that can be represented with fewer digits. Also, a decimal point within a number never occurs without at least one digit occurring before it, so we never started with numbers like `".1"`.

The final answer list can be returned in any order. All coordinates in the final answer have exactly one space between them (occurring after the comma.)

**Example 1:**
    
    
    **Input:** s = "(123)"
    **Output:** ["(1, 2.3)","(1, 23)","(1.2, 3)","(12, 3)"]
    

**Example 2:**
    
    
    **Input:** s = "(0123)"
    **Output:** ["(0, 1.23)","(0, 12.3)","(0, 123)","(0.1, 2.3)","(0.1, 23)","(0.12, 3)"]
    **Explanation:** 0.0, 00, 0001 or 00.01 are not allowed.
    

**Example 3:**
    
    
    **Input:** s = "(00011)"
    **Output:** ["(0, 0.011)","(0.001, 1)"]
    

**Constraints:**

  * `4 <= s.length <= 12`
  * `s[0] == '('` and `s[s.length - 1] == ')'`.
  * The rest of `s` are digits.

---

## ☕ Java Solutions

### 💡 Approach 1: 🎯 Ambiguous Coordinates — Split, Decimal, Enumerate | O(n²) Time · Beats 99% Memory — [`Solution0816_AmbiguousCoordinates_Approach1.java`](./Solution0816_AmbiguousCoordinates_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

📍 You’re given one run of digits in parentheses—no commas, no dots.

Your job: list **every** valid way to turn it into a coordinate pair. That boils down to **two choices**:

- ✂️ **Where do we cut?** → left number + right number
- 🔢 **Where does the decimal go** in each half (or none)?

Try every cut; for each piece, try every way to place—or skip—the decimal.

⚠️ **The only catch:** some forms are illegal.

- ❌ No leading zero in a number (except the digit `0` by itself)
- ❌ No trailing zero after the decimal

So: enumerate freely, then keep only what passes those rules. ✨

---

**Approach**

<!-- Describe your approach to solving the problem. -->

1. 🧹 **Strip** the outer parentheses → work only on the digit string.
2. 🔀 **Backtrack** over split points: choose where the first segment ends; the rest is the second segment.
3. 🛠️ **Helper:** for one segment, return every valid number string — as-is (if no leading zero) + every string with a decimal inserted, skipping invalid leading/trailing zeros.
4. ✅ **Combine:** for each split, take every (left form, right form) from the helper and add `"(left, right)"` (space after comma) to the result.

---

**Complexity**

- ⏱️ **Time complexity:**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$ — $$O(n)$$ split points × $$O(n)$$ decimal placements per segment.

- 💾 **Space complexity:**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$ — recursion depth + string builder.

_Explanation source: [original post](https://leetcode.com/problems/ambiguous-coordinates/solutions/7595196/)_

```java
import java.util.*;

public class Solution0816_AmbiguousCoordinates_Approach1 {
    private List<String> helper(String input) {
        List<String> list = new ArrayList<>();
        if (!(input.length() > 1 && input.charAt(0) == '0'))
            list.add(input);
        for (int i = 1; i < input.length(); i++) {
            StringBuilder sb = new StringBuilder(input);
            sb.insert(i, ".");
            if (sb.substring(0, i).length() > 1 && sb.substring(0, i).charAt(0) == '0') continue;
            if (sb.charAt(sb.length() - 1) == '0') continue;
            list.add(sb.toString());
        }
        return list;
    }

    private void backtrack(String str, int start, StringBuilder sb, int seg, List<String> out) {
        if (seg == 2) {
            if (start == str.length()) out.add("(" + sb + ")");
            return;
        }
        for (int i = start; i < str.length(); i++) {
            String segStr = str.substring(start, i + 1);
            if (segStr.length() > 1) {
                for (String s : helper(segStr)) {
                    sb.append(s);
                    if (seg == 0) sb.append(", ");
                    backtrack(str, i + 1, sb, seg + 1, out);
                    sb.setLength(sb.length() - s.length() - (seg == 0 ? 2 : 0));
                }
            } else {
                sb.append(segStr);
                if (seg == 0) sb.append(", ");
                backtrack(str, i + 1, sb, seg + 1, out);
                sb.setLength(sb.length() - segStr.length() - (seg == 0 ? 2 : 0));
            }
        }
    }

    public List<String> ambiguousCoordinates(String s) {
        String digits = s.substring(1, s.length() - 1);
        List<String> result = new ArrayList<>();
        backtrack(digits, 0, new StringBuilder(), 0, result);
        return result;
    }
}
```

### 💡 Approach 2: JAVA CODE — [`Solution0816_AmbiguousCoordinates_Approach2.java`](./Solution0816_AmbiguousCoordinates_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ambiguous-coordinates/solutions/7432623/)_

```java
import java.util.*;

public class Solution0816_AmbiguousCoordinates_Approach2 {
    public List<String> ambiguousCoordinates(String s) {
        List<String> result = new ArrayList<>();
        String digits = s.substring(1, s.length() - 1);
        
        for (int i = 1; i < digits.length(); i++) {
            String leftPart = digits.substring(0, i);
            String rightPart = digits.substring(i);
            List<String> leftOptions = generateValid(leftPart);
            List<String> rightOptions = generateValid(rightPart);
            
            for (String l : leftOptions) {
                for (String r : rightOptions) {
                    result.add("(" + l + ", " + r + ")");
                }
            }
        }
        return result;
    }
    
    private List<String> generateValid(String s) {
        List<String> res = new ArrayList<>();
        if (s.length() == 1 || s.charAt(0) != '0') {
            res.add(s);
        } else if (s.equals("0")) {
            res.add("0");
        }
        for (int i = 1; i < s.length(); i++) {
            String left = s.substring(0, i);
            String right = s.substring(i);
            if ((left.length() > 1 && left.startsWith("0")) || right.endsWith("0")) continue;
            res.add(left + "." + right);
        }
        return res;
    }
    
    public static void main(String[] args) {
        Solution sol = new Solution0816_AmbiguousCoordinates_Approach2();
        System.out.println(sol.ambiguousCoordinates("(123)"));      // ["(1, 2.3)","(1, 23)","(1.2, 3)","(12, 3)"]
        System.out.println(sol.ambiguousCoordinates("(0123)"));     // ["(0, 1.23)","(0, 12.3)","(0, 123)","(0.1, 2.3)","(0.1, 23)","(0.12, 3)"]
        System.out.println(sol.ambiguousCoordinates("(00011)"));    // ["(0, 0.011)","(0.001, 1)"]
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0816_AmbiguousCoordinates_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0816_ambiguous_coordinates/java/Solution0816_AmbiguousCoordinates_Approach1Test.java)
- [`Solution0816_AmbiguousCoordinates_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0816_ambiguous_coordinates/java/Solution0816_AmbiguousCoordinates_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
