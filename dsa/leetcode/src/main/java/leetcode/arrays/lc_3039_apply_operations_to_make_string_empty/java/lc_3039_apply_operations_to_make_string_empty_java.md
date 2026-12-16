<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3039 — Apply Operations to Make String Empty

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3039** | 🟡 Medium | Array, Hash Table, Sorting, Counting | [`Solution3039_ApplyOperationsToMakeStringEmpty.java`](./Solution3039_ApplyOperationsToMakeStringEmpty.java) | [Open Problem](https://leetcode.com/problems/apply-operations-to-make-string-empty/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`.

Consider performing the following operation until `s` becomes **empty** :

  * For **every** alphabet character from `'a'` to `'z'`, remove the **first** occurrence of that character in `s` (if it exists).



For example, let initially `s = "aabcbbca"`. We do the following operations:

  * Remove the underlined characters `s = "_**a**_ a** _bc_** bbca"`. The resulting string is `s = "abbca"`.
  * Remove the underlined characters `s = "_**ab**_ b _**c**_ a"`. The resulting string is `s = "ba"`.
  * Remove the underlined characters `s = "_**ba**_ "`. The resulting string is `s = ""`.



Return _the value of the string_`s` _right**before** applying the **last** operation_. In the example above, answer is `"ba"`.

**Example 1:**
    
    
    **Input:** s = "aabcbbca"
    **Output:** "ba"
    **Explanation:** Explained in the statement.
    

**Example 2:**
    
    
    **Input:** s = "abcd"
    **Output:** "abcd"
    **Explanation:** We do the following operation:
    - Remove the underlined characters s = "_**abcd**_ ". The resulting string is s = "".
    The string just before the last operation is "abcd".
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^5`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java solution using hashmap  — [`Solution3039_ApplyOperationsToMakeStringEmpty.java`](./Solution3039_ApplyOperationsToMakeStringEmpty.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Key Observation:** Most common characters will be the solution.
1. Count the occurrences of the characters in `s`;
2. Find the frequency of the most common ones;
3. Reverse traverse `s`, find the most common characters;
4. Reverse the order of the characters found in 3.

**Analysis:**

Time: `O(n)`, space: `O(1)`.

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-make-string-empty/solutions/4742321/)_

```java
import java.util.*;

public class Solution3039_ApplyOperationsToMakeStringEmpty {
    public String lastNonEmptyString(String s) {

        HashMap<Character, ArrayList<Integer>> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (!map.containsKey(s.charAt(i))) {
                ArrayList<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(s.charAt(i), list);

            } else {
                map.get(s.charAt(i)).add(i);
            }
        }
        int mF = 0;
        int c = 0;
        for (Map.Entry<Character, ArrayList<Integer>> ele : map.entrySet()) {
            mF = Math.max(mF, ele.getValue().size());

        }

        Iterator<Map.Entry<Character, ArrayList<Integer>>> it = map.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<Character, ArrayList<Integer>> ele = it.next();
            if (mF == ele.getValue().size()) {
                c++;
            } else {
                it.remove();
            }
        }
         StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            if (map.containsKey(ch)) {
                sb.append(ch);
                map.remove(ch);
            }

            if (sb.length() == c) {
                break;
            }
        }

        return sb.reverse().toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3039_ApplyOperationsToMakeStringEmptyTest.java`](../../../../../../test/java/leetcode/arrays/lc_3039_apply_operations_to_make_string_empty/java/Solution3039_ApplyOperationsToMakeStringEmptyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
