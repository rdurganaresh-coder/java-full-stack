<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2288 — Apply Discount to Prices

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2288** | 🟡 Medium | String | [`Solution2288_ApplyDiscountToPrices_Approach1.java`](./Solution2288_ApplyDiscountToPrices_Approach1.java) · [`Solution2288_ApplyDiscountToPrices_Approach2.java`](./Solution2288_ApplyDiscountToPrices_Approach2.java) | [Open Problem](https://leetcode.com/problems/apply-discount-to-prices/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **sentence** is a string of single-space separated words where each word can contain digits, lowercase letters, and the dollar sign `'$'`. A word represents a **price** if it is a sequence of digits preceded by a dollar sign.

  * For example, `"$100"`, `"$23"`, and `"$6"` represent prices while `"100"`, `"$"`, and `"$1e5"` do not.



You are given a string `sentence` representing a sentence and an integer `discount`. For each word representing a price, apply a discount of `discount%` on the price and **update** the word in the sentence. All updated prices should be represented with **exactly two** decimal places.

Return _a string representing the modified sentence_.

Note that all prices will contain **at most** `10` digits.

**Example 1:**
    
    
    **Input:** sentence = "there are $1 $2 and 5$ candies in the shop", discount = 50
    **Output:** "there are $0.50 $1.00 and 5$ candies in the shop"
    **Explanation:** 
    The words which represent prices are "$1" and "$2". 
    - A 50% discount on "$1" yields "$0.50", so "$1" is replaced by "$0.50".
    - A 50% discount on "$2" yields "$1". Since we need to have exactly 2 decimal places after a price, we replace "$2" with "$1.00".
    

**Example 2:**
    
    
    **Input:** sentence = "1 2 $3 4 $5 $6 7 8$ $9 $10$", discount = 100
    **Output:** "1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$"
    **Explanation:** 
    Applying a 100% discount on any price will result in 0.
    The words representing prices are "$3", "$5", "$6", and "$9".
    Each of them is replaced by "$0.00".
    

**Constraints:**

  * `1 <= sentence.length <= 10^5`
  * `sentence` consists of lowercase English letters, digits, `' '`, and `'$'`.
  * `sentence` does not have leading or trailing spaces.
  * All words in `sentence` are separated by a single space.
  * All prices will be **positive** numbers without leading zeros.
  * All prices will have **at most** `10` digits.
  * `0 <= discount <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: easiest regex solution in java with 2 ms run time — [`Solution2288_ApplyDiscountToPrices_Approach1.java`](./Solution2288_ApplyDiscountToPrices_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/apply-discount-to-prices/solutions/6748253/)_

```java
import java.util.*;

import java.util.regex.*;

public class Solution2288_ApplyDiscountToPrices_Approach1 {
    public String discountPrices(String sentence, int discount) {
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        
        for (String word : words) {
            if (word.startsWith("$") && word.length() > 1 && word.substring(1).matches("\\d+")) {
                double price = Double.parseDouble(word.substring(1));
                double discountedPrice = price * (1 - discount / 100.0);
                result.append(String.format("$%.2f ", discountedPrice));
            } else {
                result.append(word).append(" ");
            }
        }
        
        return result.toString().trim();
    }
}
```

### 💡 Approach 2: Apply Discount to Prices Understandable code — [`Solution2288_ApplyDiscountToPrices_Approach2.java`](./Solution2288_ApplyDiscountToPrices_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/apply-discount-to-prices/solutions/7582622/)_

```java
import java.util.*;

public class Solution2288_ApplyDiscountToPrices_Approach2 {
    public String discountPrices(String sen, int discount) {
        StringBuilder sb = new StringBuilder();
        int n = sen.length();

        for(int i = 0; i < n; i++) {
            int start = i;

            while(i < n && sen.charAt(i) != ' ') {
                i++;
            }

            String s = sen.substring(start, i);

            if(s.startsWith("$")) {
                long digit = 0;

                for(int j = 1; j < s.length(); j++) {
                    if(Character.isDigit(s.charAt(j))) {
                        digit = digit * 10 + (s.charAt(j) - '0');
                    } else {
                        digit = 0;
                        break;
                    }
                }

                if(digit != 0) {
                    double dis = digit * (discount / 100.0);
                    double finalDis = digit - dis;

                    sb.append('
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2288_ApplyDiscountToPrices_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2288_apply_discount_to_prices/java/Solution2288_ApplyDiscountToPrices_Approach1Test.java)
- [`Solution2288_ApplyDiscountToPrices_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2288_apply_discount_to_prices/java/Solution2288_ApplyDiscountToPrices_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
