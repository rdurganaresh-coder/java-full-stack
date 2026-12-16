<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #726 — Number of Atoms

### *Stacks & Queues · Hash Table, String, Stack, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#726** | 🔴 Hard | Hash Table, String, Stack, Sorting | [`Solution0726_NumberOfAtoms_Approach1.java`](./Solution0726_NumberOfAtoms_Approach1.java) · [`Solution0726_NumberOfAtoms_Approach2.java`](./Solution0726_NumberOfAtoms_Approach2.java) · [`Solution0726_NumberOfAtoms_Approach3.java`](./Solution0726_NumberOfAtoms_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-atoms/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `formula` representing a chemical formula, return _the count of each atom_.

The atomic element always starts with an uppercase character, then zero or more lowercase letters, representing the name.

One or more digits representing that element's count may follow if the count is greater than `1`. If the count is `1`, no digits will follow.

  * For example, `"H2O"` and `"H2O2"` are possible, but `"H1O2"` is impossible.



Two formulas are concatenated together to produce another formula.

  * For example, `"H2O2He3Mg4"` is also a formula.



A formula placed in parentheses, and a count (optionally added) is also a formula.

  * For example, `"(H2O2)"` and `"(H2O2)3"` are formulas.



Return the count of all elements as a string in the following form: the first name (in sorted order), followed by its count (if that count is more than `1`), followed by the second name (in sorted order), followed by its count (if that count is more than `1`), and so on.

The test cases are generated so that all the values in the output fit in a **32-bit** integer.

**Example 1:**
    
    
    **Input:** formula = "H2O"
    **Output:** "H2O"
    **Explanation:** The count of elements are {'H': 2, 'O': 1}.
    

**Example 2:**
    
    
    **Input:** formula = "Mg(OH)2"
    **Output:** "H2MgO2"
    **Explanation:** The count of elements are {'H': 2, 'Mg': 1, 'O': 2}.
    

**Example 3:**
    
    
    **Input:** formula = "K4(ON(SO3)2)2"
    **Output:** "K4N2O14S4"
    **Explanation:** The count of elements are {'K': 4, 'N': 2, 'O': 14, 'S': 4}.
    

**Constraints:**

  * `1 <= formula.length <= 1000`
  * `formula` consists of English letters, digits, `'('`, and `')'`.
  * `formula` is always valid.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0726_NumberOfAtoms_Approach1.java`](./Solution0726_NumberOfAtoms_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                Making better choices takes work. There is a daily give and take, but it is worth the effort.
            </b>
        </p>
        <p>
            --- Tom Rath ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given a string `formula` which represents some valid chemical formula. Your task sounds very easy - you need to count chemical elements in this string (for details look description)

**\uD83D\uDCE5\u2935\uFE0F Input**

- String array `formula` representing a valid chemical formula

**\uD83D\uDCE4\u2934\uFE0F Output**

Counted elements as new string sorted by elements\' names (element followed by irs number in formula)

---

**1\uFE0F\u20E3\uD83E\uDDE0 Approach: Stack Of Hashmaps**

**\uD83E\uDD14 Intuition**

This problem just blew my mind. At first glance it seems like an easy task, but when you think about implementation...
- First of all, when problem asks you to process some string which contains brackets it\'s already a good tip for using stack.
- But what we want to store in stack? Since in one pair of brackets we can have multiple elements and since we want to somehow efficiently count them and multiply counters if we find multiplier after bracket it\'s a good choice to store every "pair of bracket" in stack as a hashmap (dictionary) where key is element\'s name and value is its counter for current bracket.
- Let\'s think about how we want to process characters in the `formula`:
    - First of all, as long as character we\'re considering now is not `"(" or ")"` we understand that we\'re looking at normal formula without brackets, so we will jave only letters and numbers. But where we want to add this counters? If are currently not in bracket then we want to add this counter to final result, in the other case we want to add this counter to the LAST pair of brackets we founded (this is idea behind using stack)
    - If we found `"("` all we want to do is to add new element in the stack -> just append empty hashmap to the stack.
    - If we found `")"` we know for sure that we have at least one element in stack. We want to parse multiplier for this bracket if it exists and then add counter multiplied by multiplier to the:
        - Result hashmap if there\'s no more elements in stack (this was one-level nesting and we ended up in normal formula without brackets)
        - Hashmap in stack that was before this, since that means that this pair of brackets was nested in some other pair
- After we counted all elements in result hashmap we want to sort them and create string as required in problem statement

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize `result_counter` as an empty dictionary to store the counts of each element.
- Initialize `parenthesis_stack` as an empty list to store dictionaries for counts of elements inside parentheses.
- Initialize `cur_ind` to 0 to serve as the current index while iterating through the formula.

- Start a while loop that runs until `cur_ind` is less than `n`.
- If `cur_char` is an opening parenthesis `(`:
  - Increment `cur_ind` by 1.
  - Append an empty dictionary to `parenthesis_stack`.
- If `cur_char` is a closing parenthesis `)`:
  - Initialize `mult` as an empty string to store the multiplier.
  - Increment `cur_ind` by 1.
  - While the current character is a digit, append it to `mult` and increment `cur_ind`.
  - Pop the last dictionary from `parenthesis_stack` into `last_counter`.
  - Set `target` to the last dictionary in `parenthesis_stack` if it exists, otherwise set it to `result_counter`.
  - For each element and count in `last_counter`, add the count multiplied by `mult` (or 1 if `mult` is empty) to the corresponding count in `target`.
- If `cur_char` is not any of brackets:
    - Initialize `cur_elem` as an empty string to store the current element.
    - Initialize `cur_counter` as an empty string to store the current element\'s count.
    - Set `target` to the last dictionary in `parenthesis_stack` if it exists, otherwise set it to `result_counter`.
    - While the current character is not a parenthesis and the index is within bounds:
        - If the character is an alphabet:
            - If the character is uppercase and `cur_elem` is not empty, add `cur_elem` to `target` with its count.
            - Reset `cur_counter` and `cur_elem`.
            - Append the character to `cur_elem`.
        - Otherwise, append the character to `cur_counter`.
        - Increment `cur_ind` by 1 and update `cur_char`.
    - Add the last element and its count to `target`.
- Construct the output by joining element names and their counts (if greater than 1) sorted by element names.
- Return the resulting string.

**\uD83D\uDCD8 Complexity Analysis**

- \u23F0 Time complexity: O(n^2), since at the end we use sorting (n log n), but in the loop we constantly readding characters from hashmap to hashmap and in the worst case we will do this `n // 2` times with every hashmap containing up to `n - (number of brackets` so in total this result in `O(n^2)` TC
- \uD83E\uDDFA Space complexity: O(n), since `stack` will have size up to `n // 2` -> O(n)

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/number-of-atoms/solutions/5474227/)_

```java
import java.util.*;

public class Solution0726_NumberOfAtoms_Approach1 {

    // Global variable
    int index = 0;

    public String countOfAtoms(String formula) {
        // Recursively parse the formula
        Map<String, Integer> finalMap = parseFormula(formula);

        // Sort the final map
        TreeMap<String, Integer> sortedMap = new TreeMap<>(finalMap);

        // Generate the answer string
        StringBuilder ans = new StringBuilder();
        for (String atom : sortedMap.keySet()) {
            ans.append(atom);
            if (sortedMap.get(atom) > 1) {
                ans.append(sortedMap.get(atom));
            }
        }

        return ans.toString();
    }

    // Recursively parse the formula
    private Map<String, Integer> parseFormula(String formula) {
        // Local variable
        Map<String, Integer> currMap = new HashMap<>();
        String currAtom = new String();
        String currCount = new String();

        // Iterate until the end of the formula
        while (index < formula.length()) {
            // UPPERCASE LETTER
            if (Character.isUpperCase(formula.charAt(index))) {
                if (!currAtom.isEmpty()) {
                    if (currCount.isEmpty()) {
                        currMap.put(
                            currAtom,
                            currMap.getOrDefault(currAtom, 0) + 1
                        );
                    } else {
                        currMap.put(
                            currAtom,
                            currMap.getOrDefault(currAtom, 0) +
                            Integer.parseInt(currCount)
                        );
                    }
                }

                currAtom = String.valueOf(formula.charAt(index));
                currCount = "";
                index++;
            }
            // lowercase letter
            else if (Character.isLowerCase(formula.charAt(index))) {
                currAtom += formula.charAt(index);
                index++;
            }
            // Digit. Concatenate the count
            else if (Character.isDigit(formula.charAt(index))) {
                currCount += formula.charAt(index);
                index++;
            }
            // Left Parenthesis
            else if (formula.charAt(index) == '(') {
                index++;
                Map<String, Integer> nestedMap = parseFormula(formula);
                for (String atom : nestedMap.keySet()) {
                    currMap.put(
                        atom,
                        currMap.getOrDefault(atom, 0) + nestedMap.get(atom)
                    );
                }
            }
            // Right Parenthesis
            else if (formula.charAt(index) == ')') {
                // Save the last atom and count of nested formula
                if (!currAtom.isEmpty()) {
                    if (currCount.isEmpty()) {
                        currMap.put(
                            currAtom,
                            currMap.getOrDefault(currAtom, 0) + 1
                        );
                    } else {
                        currMap.put(
                            currAtom,
                            currMap.getOrDefault(currAtom, 0) +
                            Integer.parseInt(currCount)
                        );
                    }
                }

                index++;
                StringBuilder multiplier = new StringBuilder();
                while (
                    index < formula.length() &&
                    Character.isDigit(formula.charAt(index))
                ) {
                    multiplier.append(formula.charAt(index));
                    index++;
                }
                if (multiplier.length() > 0) {
                    int mult = Integer.parseInt(multiplier.toString());
                    for (String atom : currMap.keySet()) {
                        currMap.put(atom, currMap.get(atom) * mult);
                    }
                }

                return currMap;
            }
        }

        // Save the last atom and count
        if (!currAtom.isEmpty()) {
            if (currCount.isEmpty()) {
                currMap.put(currAtom, currMap.getOrDefault(currAtom, 0) + 1);
            } else {
                currMap.put(
                    currAtom,
                    currMap.getOrDefault(currAtom, 0) +
                    Integer.parseInt(currCount)
                );
            }
        }

        return currMap;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0726_NumberOfAtoms_Approach2.java`](./Solution0726_NumberOfAtoms_Approach2.java)

```java
import java.util.*;

public class Solution0726_NumberOfAtoms_Approach2 {

    // Global variable
    int index = 0;

    public String countOfAtoms(String formula) {
        // Recursively parse the formula
        Map<String, Integer> finalMap = parseFormula(formula);

        // Sort the final map
        TreeMap<String, Integer> sortedMap = new TreeMap<>(finalMap);

        // Generate the answer string
        StringBuilder ans = new StringBuilder();
        for (String atom : sortedMap.keySet()) {
            ans.append(atom);
            if (sortedMap.get(atom) > 1) {
                ans.append(sortedMap.get(atom));
            }
        }

        return ans.toString();
    }

    // Recursively parse the formula
    private Map<String, Integer> parseFormula(String formula) {
        // Local variable
        Map<String, Integer> currMap = new HashMap<>();

        // Iterate until right parenthesis or end of the formula
        while (index < formula.length() && formula.charAt(index) != ')') {
            // If left parenthesis, do recursion
            if (formula.charAt(index) == '(') {
                index++;
                Map<String, Integer> nestedMap = parseFormula(formula);
                for (String atom : nestedMap.keySet()) {
                    currMap.put(
                        atom,
                        currMap.getOrDefault(atom, 0) + nestedMap.get(atom)
                    );
                }
            }
            // Otherwise, it should be UPPERCASE LETTER
            // Extract the atom and count in one go.
            else {
                StringBuilder currAtom = new StringBuilder();
                currAtom.append(formula.charAt(index));
                index++;
                while (
                    index < formula.length() &&
                    Character.isLowerCase(formula.charAt(index))
                ) {
                    currAtom.append(formula.charAt(index));
                    index++;
                }

                StringBuilder currCount = new StringBuilder();
                while (
                    index < formula.length() &&
                    Character.isDigit(formula.charAt(index))
                ) {
                    currCount.append(formula.charAt(index));
                    index++;
                }

                if (currCount.length() == 0) {
                    currMap.put(
                        currAtom.toString(),
                        currMap.getOrDefault(currAtom.toString(), 0) + 1
                    );
                } else {
                    currMap.put(
                        currAtom.toString(),
                        currMap.getOrDefault(currAtom.toString(), 0) +
                        Integer.parseInt(currCount.toString())
                    );
                }
            }
        }

        // If the right parenthesis, extract the multiplier
        // and multiply the count of atoms in the curr_map
        index++;
        StringBuilder multiplier = new StringBuilder();
        while (
            index < formula.length() && Character.isDigit(formula.charAt(index))
        ) {
            multiplier.append(formula.charAt(index));
            index++;
        }
        if (multiplier.length() > 0) {
            int mult = Integer.parseInt(multiplier.toString());
            for (String atom : currMap.keySet()) {
                currMap.put(atom, currMap.get(atom) * mult);
            }
        }

        return currMap;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0726_NumberOfAtoms_Approach3.java`](./Solution0726_NumberOfAtoms_Approach3.java)

```java
import java.util.*;

public class Solution0726_NumberOfAtoms_Approach3 {

    public String countOfAtoms(String formula) {
        // Stack to keep track of the atoms and their counts
        Stack<Map<String, Integer>> stack = new Stack<>();
        stack.push(new HashMap<>());

        // Index to keep track of the current character
        int index = 0;

        // Parse the formula
        while (index < formula.length()) {
            // If left parenthesis, insert a new hashmap to the stack. It will
            // keep track of the atoms and their counts in the nested formula
            if (formula.charAt(index) == '(') {
                stack.push(new HashMap<>());
                index++;
            }
            // If right parenthesis, pop the top element from the stack
            // Multiply the count with the multiplicity of the nested formula
            else if (formula.charAt(index) == ')') {
                Map<String, Integer> currMap = stack.pop();
                index++;
                StringBuilder multiplier = new StringBuilder();
                while (
                    index < formula.length() &&
                    Character.isDigit(formula.charAt(index))
                ) {
                    multiplier.append(formula.charAt(index));
                    index++;
                }
                if (multiplier.length() > 0) {
                    int mult = Integer.parseInt(multiplier.toString());
                    for (String atom : currMap.keySet()) {
                        currMap.put(atom, currMap.get(atom) * mult);
                    }
                }

                for (String atom : currMap.keySet()) {
                    stack
                        .peek()
                        .put(
                            atom,
                            stack.peek().getOrDefault(atom, 0) +
                            currMap.get(atom)
                        );
                }
            }
            // Otherwise, it must be a UPPERCASE LETTER. Extract the complete
            // atom with frequency, and update the most recent hashmap
            else {
                StringBuilder currAtom = new StringBuilder();
                currAtom.append(formula.charAt(index));
                index++;
                while (
                    index < formula.length() &&
                    Character.isLowerCase(formula.charAt(index))
                ) {
                    currAtom.append(formula.charAt(index));
                    index++;
                }

                StringBuilder currCount = new StringBuilder();
                while (
                    index < formula.length() &&
                    Character.isDigit(formula.charAt(index))
                ) {
                    currCount.append(formula.charAt(index));
                    index++;
                }

                int count = currCount.length() > 0
                    ? Integer.parseInt(currCount.toString())
                    : 1;
                stack
                    .peek()
                    .put(
                        currAtom.toString(),
                        stack.peek().getOrDefault(currAtom.toString(), 0) +
                        count
                    );
            }
        }

        // Sort the final map
        TreeMap<String, Integer> finalMap = new TreeMap<>(stack.peek());

        // Generate the answer string
        StringBuilder ans = new StringBuilder();
        for (String atom : finalMap.keySet()) {
            ans.append(atom);
            if (finalMap.get(atom) > 1) {
                ans.append(finalMap.get(atom));
            }
        }

        return ans.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0726_NumberOfAtoms_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0726_number_of_atoms/java/Solution0726_NumberOfAtoms_Approach1Test.java)
- [`Solution0726_NumberOfAtoms_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0726_number_of_atoms/java/Solution0726_NumberOfAtoms_Approach2Test.java)
- [`Solution0726_NumberOfAtoms_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0726_number_of_atoms/java/Solution0726_NumberOfAtoms_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
