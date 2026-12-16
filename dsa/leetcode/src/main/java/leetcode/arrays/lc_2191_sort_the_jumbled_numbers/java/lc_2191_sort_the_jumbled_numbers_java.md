<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2191 — Sort the Jumbled Numbers

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2191** | 🟡 Medium | Array, Sorting | [`Solution2191_SortTheJumbledNumbers_Approach1.java`](./Solution2191_SortTheJumbledNumbers_Approach1.java) · [`Solution2191_SortTheJumbledNumbers_Approach2.java`](./Solution2191_SortTheJumbledNumbers_Approach2.java) | [Open Problem](https://leetcode.com/problems/sort-the-jumbled-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `mapping` which represents the mapping rule of a shuffled decimal system. `mapping[i] = j` means digit `i` should be mapped to digit `j` in this system.

The **mapped value** of an integer is the new integer obtained by replacing each occurrence of digit `i` in the integer with `mapping[i]` for all `0 <= i <= 9`.

You are also given another integer array `nums`. Return _the array_`nums` _sorted in**non-decreasing** order based on the **mapped values** of its elements._

**Notes:**

  * Elements with the same mapped values should appear in the **same relative order** as in the input.
  * The elements of `nums` should only be sorted based on their mapped values and **not be replaced** by them.



**Example 1:**
    
    
    **Input:** mapping = [8,9,4,0,2,1,3,5,7,6], nums = [991,338,38]
    **Output:** [338,38,991]
    **Explanation:** 
    Map the number 991 as follows:
    1. mapping[9] = 6, so all occurrences of the digit 9 will become 6.
    2. mapping[1] = 9, so all occurrences of the digit 1 will become 9.
    Therefore, the mapped value of 991 is 669.
    338 maps to 007, or 7 after removing the leading zeros.
    38 maps to 07, which is also 7 after removing leading zeros.
    Since 338 and 38 share the same mapped value, they should remain in the same relative order, so 338 comes before 38.
    Thus, the sorted array is [338,38,991].
    

**Example 2:**
    
    
    **Input:** mapping = [0,1,2,3,4,5,6,7,8,9], nums = [789,456,123]
    **Output:** [123,456,789]
    **Explanation:** 789 maps to 789, 456 maps to 456, and 123 maps to 123. Thus, the sorted array is [123,456,789].
    

**Constraints:**

  * `mapping.length == 10`
  * `0 <= mapping[i] <= 9`
  * All the values of `mapping[i]` are **unique**.
  * `1 <= nums.length <= 3 * 10^4`
  * `0 <= nums[i] < 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2191_SortTheJumbledNumbers_Approach1.java`](./Solution2191_SortTheJumbledNumbers_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                Shoot for the moon. Even if you miss, you\'ll land among the stars.
            </b>
        </p>
        <p>
            --- Norman Vincent Peale ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given an integer array `nums` and integer array `mapping`. You know that digit `i` is mapped to the digit `mapping[i]`. You want to sort `nums` based on what numbers you will get if you perform mapping on every its number (but you mustn\'t change the numbers in the output themselves)

**\uD83D\uDCE5\u2935\uFE0F Input**

- Integer array `nums`      | length <= 3 * 10^4 ; 0 <= nums[i] < 10^9
- Integer array `mapping`   | length = 10 and every value is unique

**\uD83D\uDCE4\u2934\uFE0F Output**

Sorted array based on mapping

---

**1\uFE0F\u20E3\uD83C\uDFC6 Approach 1: Data Type Conversion**

**\uD83E\uDD14 Intuition**

- So, as it turns out, it\u2019s impossible to solve this problem without \u201Ctranslating\u201D each number (or at least I haven\u2019t found such a way, would be grateful if you share one if you found)
- Thus, the task becomes quite easy (you just need "translate" every number and map to it the original), although the effectiveness of the solutions remains in question (converting every number digit by digit even with second approach seems very unefficient and probably would fail with really big number).
- Okay, this is quite uncomfortable to change digits in the number as integer (though possible, check next approach) so let\'s convert every number to the str (or array in Python, for example) and then back to integer

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Inside `sortJumbled`, define a helper function `translate_integer`:
  - Convert the integer `num` to a array of its digits as strings.
  - Replace each digit with the corresponding value from the `mapping` array.
  - Join the modified digits back into a single string and convert it to an integer.
- Create an empty hashmap `number_mapping`.
- Iterate over each number in `nums`:
  - Use the `translate_integer` function to convert the number.
  - Store the result in `number_mapping` with the original number as the key.
- Sort the `nums` array using a lambda function that sorts based on the translated values from `number_mapping`.
- Return the sorted `nums` array.

**\uD83D\uDCD7 Complexity Analysis**

- \u23F0 Time complexity: O(n * log n), since we use built-in sort functions (usually n * log n) and also perform many strings/array manipulations
- \uD83E\uDDFA Space complexity: O(n), since sorts algorithms usually take extra space (O(n) of O(log n) depending on language) and we use `number_mapping` with size n -> O(n) anyway

**\uD83D\uDCBB Code**

**2\uFE0F\u20E3\uD83D\uDE0E Approach 2: Directly Translate Integer**

**\uD83E\uDD14 Intuition**

- As I said in previous approach we can avoid converting integer to any other data type and convert integer directly, though other logic will be the same and this is only a matter of one function implementation.
- We will translate integer digit-by-digit starting from the last one.

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Inside `sortJumbled`, define a helper function `translate_integer`:
  - Handle the edge case where `num` is 0 by directly returning the mapped value of 0.
  - Initialize `res` to 0 for storing the translated number and `cur_mult` to 1 for constructing the number.
  - Use a while loop to process each digit of `num`:
    - Extract the last digit of `num` using modulo 10.
    - Update `num` by removing the last digit using integer division by 10.
    - Add the mapped value of the digit to `res`, scaled by `cur_mult`.
    - Multiply `cur_mult` by 10 to move to the next digit place.
  - Return the constructed translated integer `res`.
- Create an empty hashmap `number_mapping`.
- Iterate over each number in `nums`:
  - Use the `translate_integer` function to convert the number.
  - Store the result in `number_mapping` with the original number as the key.
- Sort the `nums` array using a lambda function that sorts based on the translated values from `number_mapping`.
- Return the sorted `nums` array.

**\uD83D\uDCD2 Complexity Analysis**

- \u23F0 Time complexity: O(n * log n), since we still use built-in sort functions and change every number digit by digit (though I believe that due to the inner implementation (integers are something computer understands in bits) work with integers are way faster)
- \uD83E\uDDFA Space complexity: O(n), since we still use `number_mapping` hashmap

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/sort-the-jumbled-numbers/solutions/5526114/)_

```java
import java.util.*;

public class Solution2191_SortTheJumbledNumbers_Approach1 {

    public int[] sortJumbled(int[] mapping, int[] nums) {
        ArrayList<Integer[]> storePairs = new ArrayList<>();

        for (int i = 0; i < nums.length; ++i) {
            // Convert current value to string
            String number = Integer.toString(nums[i]);
            String formed = "";
            for (int j = 0; j < number.length(); ++j) {
                formed = formed +
                Integer.toString(mapping[number.charAt(j) - '0']);
            }
            // Store the mapped value.
            int mappedValue = Integer.parseInt(formed);
            // Push a pair consisting of mapped value and original value's index.
            storePairs.add(new Integer[] { mappedValue, i });
        }

        // Sort the array in non-decreasing order by the first value (default).
        Collections.sort(
            storePairs,
            new Comparator<Integer[]>() {
                @Override
                public int compare(Integer[] o1, Integer[] o2) {
                    return o1[0].compareTo(o2[0]);
                }
            }
        );

        int[] answer = new int[nums.length];
        for (int i = 0; i < storePairs.size(); i++) {
            answer[i] = nums[storePairs.get(i)[1]];
        }
        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2191_SortTheJumbledNumbers_Approach2.java`](./Solution2191_SortTheJumbledNumbers_Approach2.java)

```java
import java.util.*;

public class Solution2191_SortTheJumbledNumbers_Approach2 {

    public int[] sortJumbled(int[] mapping, int[] nums) {
        List<int[]> storePairs = new ArrayList<int[]>();

        for (int i = 0; i < nums.length; i++) {
            int mappedValue = 0;
            int temp = nums[i];
            int place = 1;

            if (temp == 0) {
                storePairs.add(new int[] { mapping[0], i });
                continue;
            }
            while (temp != 0) {
                mappedValue = place * mapping[temp % 10] + mappedValue;
                place *= 10;
                temp /= 10;
            }
            storePairs.add(new int[] { mappedValue, i });
        }

        Collections.sort(storePairs, (a, b) -> a[0] - b[0]);

        int[] answer = new int[nums.length];
        for (int i = 0; i < storePairs.size(); i++) {
            answer[i] = nums[storePairs.get(i)[1]];
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2191_SortTheJumbledNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2191_sort_the_jumbled_numbers/java/Solution2191_SortTheJumbledNumbers_Approach1Test.java)
- [`Solution2191_SortTheJumbledNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2191_sort_the_jumbled_numbers/java/Solution2191_SortTheJumbledNumbers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
