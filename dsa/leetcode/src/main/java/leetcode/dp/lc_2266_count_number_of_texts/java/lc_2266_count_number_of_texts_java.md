<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2266 — Count Number of Texts

### *Dynamic Programming · Hash Table, Math, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2266** | 🟡 Medium | Hash Table, Math, String, Dynamic Programming | [`Solution2266_CountNumberOfTexts.java`](./Solution2266_CountNumberOfTexts.java) | [Open Problem](https://leetcode.com/problems/count-number-of-texts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice is texting Bob using her phone. The **mapping** of digits to letters is shown in the figure below.

![](./images/lc_2266_count_number_of_texts_img1.png)

In order to **add** a letter, Alice has to **press** the key of the corresponding digit `i` times, where `i` is the position of the letter in the key.

  * For example, to add the letter `'s'`, Alice has to press `'7'` four times. Similarly, to add the letter `'k'`, Alice has to press `'5'` twice.
  * Note that the digits `'0'` and `'1'` do not map to any letters, so Alice **does not** use them.



However, due to an error in transmission, Bob did not receive Alice's text message but received a **string of pressed keys** instead.

  * For example, when Alice sent the message `"bob"`, Bob received the string `"2266622"`.



Given a string `pressedKeys` representing the string received by Bob, return _the**total number of possible text messages** Alice could have sent_.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** pressedKeys = "22233"
    **Output:** 8
    **Explanation:**
    The possible text messages Alice could have sent are:
    "aaadd", "abdd", "badd", "cdd", "aaae", "abe", "bae", and "ce".
    Since there are 8 possible messages, we return 8.
    

**Example 2:**
    
    
    **Input:** pressedKeys = "222222222222222222222222222222222222"
    **Output:** 82876089
    **Explanation:**
    There are 2082876103 possible text messages Alice could have sent.
    Since we need to return the answer modulo 10^9 + 7, we return 2082876103 % (10^9 + 7) = 82876089.
    

**Constraints:**

  * `1 <= pressedKeys.length <= 10^5`
  * `pressedKeys` only consists of digits from `'2'` \- `'9'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2266_CountNumberOfTexts.java`](./Solution2266_CountNumberOfTexts.java)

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

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-texts/solutions/8447395/)_

```java
import java.util.*;

public class Solution2266_CountNumberOfTexts {
    int mod = 1000000007;
    public int countTexts(String s) {
        int n = s.length();
        long dp[]=new long[n+1];
        dp[0]=1;
        for(int i=1;i<=n;i++)
            {
                dp[i]=dp[i-1];
                char ch = s.charAt(i-1);
                if(i>=2 && s.charAt(i-2)==ch) dp[i]=(dp[i]+dp[i-2])%mod;
                else continue;
                if(i>=3 && s.charAt(i-3)==ch) dp[i]=(dp[i]+dp[i-3])%mod;
                else continue;

                if((ch=='7' || ch=='9') && i>=4 && s.charAt(i-4)==ch)dp[i]=(dp[i]+dp[i-4])%mod; 
            }
        return (int)(dp[n]%mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2266_CountNumberOfTextsTest.java`](../../../../../../test/java/leetcode/dp/lc_2266_count_number_of_texts/java/Solution2266_CountNumberOfTextsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
