<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #929 — Unique Email Addresses

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#929** | 🟢 Easy | Array, Hash Table, String | [`Solution0929_UniqueEmailAddresses_Approach1.java`](./Solution0929_UniqueEmailAddresses_Approach1.java) · [`Solution0929_UniqueEmailAddresses_Approach2.java`](./Solution0929_UniqueEmailAddresses_Approach2.java) | [Open Problem](https://leetcode.com/problems/unique-email-addresses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Every **valid email** consists of a **local name** and a **domain name** , separated by the `'@'` sign. Besides lowercase letters, the email may contain one or more `'.'` or `'+'`.

  * For example, in `"alice@leetcode.com"`, `"alice"` is the **local name** , and `"leetcode.com"` is the **domain name**.



If you add periods `'.'` between some characters in the **local name** part of an email address, mail sent there will be forwarded to the same address without dots in the local name. Note that this rule **does not apply** to **domain names**.

  * For example, `"alice.z@leetcode.com"` and `"alicez@leetcode.com"` forward to the same email address.



If you add a plus `'+'` in the **local name** , everything after the first plus sign **will be ignored**. This allows certain emails to be filtered. Note that this rule **does not apply** to **domain names**.

  * For example, `"m.y+name@email.com"` will be forwarded to `"my@email.com"`.



It is possible to use both of these rules at the same time.

Given an array of strings `emails` where we send one email to each `emails[i]`, return _the number of different addresses that actually receive mails_.

**Example 1:**
    
    
    **Input:** emails = ["test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"]
    **Output:** 2
    **Explanation:** "testemail@leetcode.com" and "testemail@lee.tcode.com" actually receive mails.
    

**Example 2:**
    
    
    **Input:** emails = ["a@leetcode.com","b@leetcode.com","c@leetcode.com"]
    **Output:** 3
    

**Constraints:**

  * `1 <= emails.length <= 100`
  * `1 <= emails[i].length <= 100`
  * `emails[i]` consist of lowercase English letters, `'+'`, `'.'` and `'@'`.
  * Each `emails[i]` contains exactly one `'@'` character.
  * All local and domain names are non-empty.
  * Local names do not start with a `'+'` character.
  * Domain names end with the `".com"` suffix.
  * Domain names must contain at least one character before `".com"` suffix.

---

## ☕ Java Solutions

### 💡 Approach 1: 4MS || ✅🔥BEATS 100% PROOF🔥 || 💡CONCISE CODE✅ || 🌟JAVA || 🧑‍💻 BEGINNER FREINDLY — [`Solution0929_UniqueEmailAddresses_Approach1.java`](./Solution0929_UniqueEmailAddresses_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

**Explanation**

---

1. Initialize a Set for Unique Emails:`unique_emails = set()`
- A set called unique_emails is created to store unique email addresses as tuples. Sets are used here because they automatically handle duplicates (only unique items are stored).

2. Loop Through Each Email:`for email in emails:`
- For each email in the input list emails, the method performs the following steps to normalize the email address.
3. Split the Email Address:`local, domain = email.split(\'@\')`
- The email is split into two parts: `local` (the part before `@`) and `domain` (the part after `@`).
4. Process the Local Part:`local = local.split(\'+\')[0]`

- If there is a `+` in the `local` part, everything after the `+` is ignored by taking only the part before the `+`. This is because anything after `+` in the local part is considered irrelevant according to the problem.

5. Remove Periods in the Local Part:`local = local.replace(\'.\', \'\')`
- All periods . are removed from the local part, as they do not affect the actual email address.

6. Add the Processed Email to the Set:`unique_emails.add((local, domain))`
- The processed `local` and `domain` parts are combined into a tuple and added to `unique_emails`. The set ensures that only unique email addresses are kept.

7. Return the Count of Unique:`Emails:return len(unique_emails)`

- Method returns the number of unique email addresses by taking the length of the `unique_emails` set.

---

**Most common Array Interview Problems**

List based on my research (interviews, reddit, github) Probably not 100% accurate but very close to my recruitments. Leetcode Premium is probably more accurate [I don\'t have]

**Easy:** [[1. Two Sum]](https://leetcode.com/problems/two-sum/solutions/5999466/beats-100-explained-step-by-step-list-most-common-array-inverview) **(common warm-up)** [[121. Best Time to Buy and Sell Stock]](https://leetcode.com/discuss/topic/6027720/solution/) [[88. Merge Sorted Array]](https://leetcode.com/problems/merge-sorted-array/solutions/6031394/beats-100-explained-step-by-step-list-most-common-string-interview-problems) [[27. Remove Element]](https://leetcode.com/problems/remove-element/solutions/6031528/beats-100-explained-step-by-step-list-most-common-array-interview-problems) [[929. Unique Email Addresses]](https://leetcode.com/problems/unique-email-addresses/solutions/6031687/explained-step-by-step-video-list-most-common-array-interview-problems)

**Medium/Hard:** [[15. 3Sum]](https://leetcode.com/problems/3sum/description/) [[42. Trapping Rain Water]](https://leetcode.com/problems/trapping-rain-water/?envType=problem-list-v2&envId=atbyk0mj) [[56. Merge Intervals]](https://leetcode.com/problems/merge-intervals/description/) [[57. Insert Interval]](https://leetcode.com/problems/insert-interval/description/) [[46. Permutations]](https://leetcode.com/problems/permutations/description/) [[53. Maximum Subarray]](https://leetcode.com/problems/maximum-subarray/description/) [[73. Set Matrix Zeroes]](https://leetcode.com/problems/set-matrix-zeroes/description/) [[284. Peeking Iterator]](https://leetcode.com/problems/peeking-iterator/description/)

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

**Interview Priorities**

| Patterns                | Difficulty | Interview Frequently           |
|----------------------|---------------------|----------------------|
| **Basic [Array](https://leetcode.com/problems/two-sum/solutions/5999466/beats-100-explained-step-by-step-list-most-common-array-inverview) / [String](https://leetcode.com/problems/valid-parentheses/solutions/6013115/solution)**                 | **Easy**              | **Very High**               |
| **Two Pointers**         | **Easy**                | **High**                 |
| **Sliding Window**       | **Easy**                | **High**                 |
| **Breadth-First Search** | **Easy**                | **High**                 |
| **Depth-First Search**   | **Medium**              | **High**                 |
| **[Backtracking](https://leetcode.com/problems/letter-combinations-of-a-phone-number/solutions/5976064/complex-backtracking-interview-prepare-list-of-backtracking-questions-beats-100)**         | **High**                | **High**                 |
| Heap                 | Medium              | Medium               |
| Binary Search        | Easy                | Medium               |
| [Dynamic Programming](https://leetcode.com/problem-list/atwflvk7/)  | High                | Medium               |
| Divide and Conquer   | Medium              | Low                  |
| Trie                 | Medium              | Low                  |
| Union Find           | Medium              | Low                  |
| Greedy               | High                | Low                  |

_Explanation source: [original post](https://leetcode.com/problems/unique-email-addresses/solutions/6031687/)_

```java
import java.util.*;

public class Solution0929_UniqueEmailAddresses_Approach1 {
    public int numUniqueEmails(String[] emails) {
        Set<String> uniqueEmails = new HashSet<>();
        for (String email: emails) {
            uniqueEmails.add(normalizeEmail(email));
        }
        return uniqueEmails.size();
    }

    private String normalizeEmail(String email) {
        int domainIndex = email.indexOf('@');
        StringBuilder sb = new StringBuilder(email.length());
        
        // Build local part
        for (int index = 0; index < domainIndex; index++) {
            char ch = email.charAt(index);
            if (ch == '+') break;  // Ignore the rest of the local part
            if (ch != '.') sb.append(ch);  // Ignore dots
        }
        
        // Append the domain part
        sb.append(email.substring(domainIndex));
        
        return sb.toString();
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0929_UniqueEmailAddresses_Approach2.java`](./Solution0929_UniqueEmailAddresses_Approach2.java)

```java
import java.util.*;

public class Solution0929_UniqueEmailAddresses_Approach2 {
    private String getFormattedEmail(String email) {
        String[] arr = email.split("@");
        String localName = arr[0];
        String domainName = arr[1];

        // Only keep the first part of "+" sign
        String[] arrLocalWithPlus = localName.split("\\+");
        localName = arrLocalWithPlus[0];

        // Replace "."/dots
        localName = localName.replace(".", "");

        return localName + "@" + domainName;
    }
    
    public int numUniqueEmails(String[] emails) {
        Set<String> uniqueEmails = new HashSet<>();
        for(String email: emails) {
            String formattedEmail = getFormattedEmail(email);
            uniqueEmails.add(formattedEmail);
        }
        return uniqueEmails.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0929_UniqueEmailAddresses_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0929_unique_email_addresses/java/Solution0929_UniqueEmailAddresses_Approach1Test.java)
- [`Solution0929_UniqueEmailAddresses_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0929_unique_email_addresses/java/Solution0929_UniqueEmailAddresses_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
