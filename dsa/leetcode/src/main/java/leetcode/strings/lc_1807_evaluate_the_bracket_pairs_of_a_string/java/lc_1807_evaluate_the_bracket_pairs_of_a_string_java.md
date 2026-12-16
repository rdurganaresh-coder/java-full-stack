<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1807 — Evaluate the Bracket Pairs of a String

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1807** | 🟡 Medium | Array, Hash Table, String | [`Solution1807_EvaluateTheBracketPairsOfAString_Approach1.java`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach1.java) · [`Solution1807_EvaluateTheBracketPairsOfAString_Approach2.java`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach2.java) · [`Solution1807_EvaluateTheBracketPairsOfAString_Approach3.java`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` that contains some bracket pairs, with each pair containing a **non-empty** key.

  * For example, in the string `"(name)is(age)yearsold"`, there are **two** bracket pairs that contain the keys `"name"` and `"age"`.



You know the values of a wide range of keys. This is represented by a 2D string array `knowledge` where each `knowledge[i] = [key_i, value_i]` indicates that key `key_i` has a value of `value_i`.

You are tasked to evaluate **all** of the bracket pairs. When you evaluate a bracket pair that contains some key `key_i`, you will:

  * Replace `key_i` and the bracket pair with the key's corresponding `value_i`.
  * If you do not know the value of the key, you will replace `key_i` and the bracket pair with a question mark `"?"` (without the quotation marks).



Each key will appear at most once in your `knowledge`. There will not be any nested brackets in `s`.

Return _the resulting string after evaluating**all** of the bracket pairs._

**Example 1:**
    
    
    **Input:** s = "(name)is(age)yearsold", knowledge = [["name","bob"],["age","two"]]
    **Output:** "bobistwoyearsold"
    **Explanation:**
    The key "name" has a value of "bob", so replace "(name)" with "bob".
    The key "age" has a value of "two", so replace "(age)" with "two".
    

**Example 2:**
    
    
    **Input:** s = "hi(name)", knowledge = [["a","b"]]
    **Output:** "hi?"
    **Explanation:** As you do not know the value of the key "name", replace "(name)" with "?".
    

**Example 3:**
    
    
    **Input:** s = "(a)(a)(a)aaa", knowledge = [["a","yes"]]
    **Output:** "yesyesyesaaa"
    **Explanation:** The same key can appear multiple times.
    The key "a" has a value of "yes", so replace all occurrences of "(a)" with "yes".
    Notice that the "a"s not in a bracket pair are not evaluated.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= knowledge.length <= 10^5`
  * `knowledge[i].length == 2`
  * `1 <= key_i.length, value_i.length <= 10`
  * `s` consists of lowercase English letters and round brackets `'('` and `')'`.
  * Every open bracket `'('` in `s` will have a corresponding close bracket `')'`.
  * The key in each bracket pair of `s` will be non-empty.
  * There will not be any nested bracket pairs in `s`.
  * `key_i` and `value_i` consist of lowercase English letters.
  * Each `key_i` in `knowledge` is unique.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1807_EvaluateTheBracketPairsOfAString_Approach1.java`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach1.java)

```java
import java.util.*;

public class Solution1807_EvaluateTheBracketPairsOfAString_Approach1 {

    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> dict = new HashMap<>();
        for (List<String> kd : knowledge) {
            dict.put(kd.get(0), kd.get(1));
        }
        boolean addKey = false;
        StringBuilder key = new StringBuilder();
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                addKey = true;
            } else if (c == ')') {
                if (dict.containsKey(key.toString())) {
                    res.append(dict.get(key.toString()));
                } else {
                    res.append('?');
                }
                addKey = false;
                key.setLength(0);
            } else if (addKey) {
                key.append(c);
            } else {
                res.append(c);
            }
        }
        return res.toString();
    }
}
```

### 💡 Approach 2: HashMap + String Parsing Solution | Java, Python, C++, JavaScript | O(n) Time | O(n) Space — [`Solution1807_EvaluateTheBracketPairsOfAString_Approach2.java`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach2.java)

#### 📝 Explanation

**Intuition**

The string contains normal characters and keys **enclosed in parentheses**.

For every key:

If the key exists in `knowledge`, replace it with its corresponding value.
If the key does not exist, replace it with `"?"`.
Characters outside parentheses are added directly to the result.

A `HashMap` gives fast key lookup, while a `StringBuilder` efficiently constructs the final string.
**Approach**

**1️⃣ Store the Knowledge**

Convert the `knowledge` list into a `HashMap`:

- Key → `list.get(0)`
- Value → `list.get(1)`

This allows us to find a key's value in `O(1)` average time.

**2️⃣ Traverse the String**

Process each character one by one.

Maintain a boolean `flag`:

- `true` → currently reading a key inside parentheses.
- `false` → currently processing normal text.
**3️⃣ Start Reading a Key**

When '(' is encountered, set:

The following characters are collected in `key`.

**4️⃣ Resolve the Key**

When `')'` is encountered:

- Check whether the key exists in the map.
- If it exists, append its value.
- Otherwise, append `"?"`.

Then clear the `key` and continue processing.

**5️⃣ Append Normal Characters**

If we are not inside parentheses, append the character directly to `res`.
**Complexity**

- Time complexity:
   - $$O(n)$$

- Space complexity:
   - $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/solutions/8540305/)_

```java
import java.util.*;

public class Solution1807_EvaluateTheBracketPairsOfAString_Approach2 {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String,String> map = new HashMap<>();
        for(List<String> list : knowledge) {
            map.put(list.get(0),list.get(1));
        }

        StringBuilder key = new StringBuilder();
        StringBuilder res = new StringBuilder();
        boolean flag = false;

        for(char ch : s.toCharArray()) {
            if(ch == '(') {
                flag = true;
            }
            else if(ch == ')') {
                if(map.containsKey(key.toString())) {
                    res.append(map.get(key.toString()));
                }
                else {
                    res.append("?");
                }
                flag = false;
                key.setLength(0);
            }
            else if(flag) {
                key.append(ch);
            }
            else {
                res.append(ch);
            }
        }
        return res.toString();
    }
}
```

### 💡 Approach 3: Beats 100 % ✅ | No BS + Easy explanation With Breakdown💯 |HashMap + String Traversal — [`Solution1807_EvaluateTheBracketPairsOfAString_Approach3.java`](./Solution1807_EvaluateTheBracketPairsOfAString_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Store all key -> value pairs in a HashMap for quick lookup.
- Traverse the string from left to right.
- Add normal characters directly to the answer.
- When ( is found, locate the next ) and extract the key inside.
- Look up the key in the HashMap.
- Add its value if found; otherwise, add ?.
- Move to the closing ) and continue scanning
**Approach**

<!-- Describe your approach to solving the problem. -->
- Build a HashMap using the given knowledge.
- Traverse the string character by character.
- Add normal characters directly to the result.
- For (, find ), extract the key, and look up its value.
- Add the value or ? to the result.
- Skip the processed bracket pair.
- Return the final string.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
`O(n + k)`
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
`O(k)`

_Explanation source: [original post](https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/solutions/8540390/)_

```java
import java.util.*;

public class Solution1807_EvaluateTheBracketPairsOfAString_Approach3 {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> knowledgeMap = new HashMap<>(knowledge.size());

        for (List<String> pair : knowledge) {
            knowledgeMap.put(pair.get(0), pair.get(1));
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                int closingBracketIndex = s.indexOf(')', i + 1);
                String key = s.substring(i + 1, closingBracketIndex);

                result.append(knowledgeMap.getOrDefault(key, "?"));
                i = closingBracketIndex;
            } else {
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1807_EvaluateTheBracketPairsOfAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1807_evaluate_the_bracket_pairs_of_a_string/java/Solution1807_EvaluateTheBracketPairsOfAString_Approach1Test.java)
- [`Solution1807_EvaluateTheBracketPairsOfAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1807_evaluate_the_bracket_pairs_of_a_string/java/Solution1807_EvaluateTheBracketPairsOfAString_Approach2Test.java)
- [`Solution1807_EvaluateTheBracketPairsOfAString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1807_evaluate_the_bracket_pairs_of_a_string/java/Solution1807_EvaluateTheBracketPairsOfAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
