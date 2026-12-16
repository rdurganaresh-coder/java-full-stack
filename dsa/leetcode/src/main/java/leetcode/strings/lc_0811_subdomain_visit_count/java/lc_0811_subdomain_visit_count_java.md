<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #811 — Subdomain Visit Count

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#811** | 🟡 Medium | Array, Hash Table, String, Counting | [`Solution0811_SubdomainVisitCount_Approach1.java`](./Solution0811_SubdomainVisitCount_Approach1.java) · [`Solution0811_SubdomainVisitCount_Approach2.java`](./Solution0811_SubdomainVisitCount_Approach2.java) | [Open Problem](https://leetcode.com/problems/subdomain-visit-count/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A website domain `"discuss.leetcode.com"` consists of various subdomains. At the top level, we have `"com"`, at the next level, we have `"leetcode.com"` and at the lowest level, `"discuss.leetcode.com"`. When we visit a domain like `"discuss.leetcode.com"`, we will also visit the parent domains `"leetcode.com"` and `"com"` implicitly.

A **count-paired domain** is a domain that has one of the two formats `"rep d1.d2.d3"` or `"rep d1.d2"` where `rep` is the number of visits to the domain and `d1.d2.d3` is the domain itself.

  * For example, `"9001 discuss.leetcode.com"` is a **count-paired domain** that indicates that `discuss.leetcode.com` was visited `9001` times.



Given an array of **count-paired domains** `cpdomains`, return _an array of the**count-paired domains** of each subdomain in the input_. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** cpdomains = ["9001 discuss.leetcode.com"]
    **Output:** ["9001 leetcode.com","9001 discuss.leetcode.com","9001 com"]
    **Explanation:** We only have one website domain: "discuss.leetcode.com".
    As discussed above, the subdomain "leetcode.com" and "com" will also be visited. So they will all be visited 9001 times.
    

**Example 2:**
    
    
    **Input:** cpdomains = ["900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"]
    **Output:** ["901 mail.com","50 yahoo.com","900 google.mail.com","5 wiki.org","5 org","1 intel.mail.com","951 com"]
    **Explanation:** We will visit "google.mail.com" 900 times, "yahoo.com" 50 times, "intel.mail.com" once and "wiki.org" 5 times.
    For the subdomains, we will visit "mail.com" 900 + 1 = 901 times, "com" 900 + 50 + 1 = 951 times, and "org" 5 times.
    

**Constraints:**

  * `1 <= cpdomain.length <= 100`
  * `1 <= cpdomain[i].length <= 100`
  * `cpdomain[i]` follows either the `"rep_i d1_i.d2_i.d3_i"` format or the `"rep_i d1_i.d2_i"` format.
  * `rep_i` is an integer in the range `[1, 10^4]`.
  * `d1_i`, `d2_i`, and `d3_i` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0811_SubdomainVisitCount_Approach1.java`](./Solution0811_SubdomainVisitCount_Approach1.java)

```java
import java.util.*;

public class Solution0811_SubdomainVisitCount_Approach1 {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> counts = new HashMap();
        for (String domain: cpdomains) {
            String[] cpinfo = domain.split("\\s+");
            String[] frags = cpinfo[1].split("\\.");
            int count = Integer.valueOf(cpinfo[0]);
            String cur = "";
            for (int i = frags.length - 1; i >= 0; --i) {
                cur = frags[i] + (i < frags.length - 1 ? "." : "") + cur;
                counts.put(cur, counts.getOrDefault(cur, 0) + count);
            }
        }

        List<String> ans = new ArrayList();
        for (String dom: counts.keySet())
            ans.add("" + counts.get(dom) + " " + dom);
        return ans;
    }
}
```

### 💡 Approach 2: Pummy- Efficient Code and Easy for a medium level . Not  94.57% — [`Solution0811_SubdomainVisitCount_Approach2.java`](./Solution0811_SubdomainVisitCount_Approach2.java)

#### 📝 Explanation

**Intuition**

At its core, this problem is about breaking down a compound domain into all possible subdomains and aggregating visit counts for each.

**Approach**

Given a list of strings like "9001 discuss.leetcode.com", for each domain, we must:

1-Count visits to the full domain (e.g., "discuss.leetcode.com"),

2-Also count visits to each subdomain (e.g., "leetcode.com" and "com"),

3-Return a list like: "9001 discuss.leetcode.com", "9001 leetcode.com", "9001 com"

**Complexity**

- Time complexity:O(N * M)
N = number of strings, M = average subdomains per string (max 3)

- Space complexity: O(D)
D = number of unique subdomains (keys in the map)

_Explanation source: [original post](https://leetcode.com/problems/subdomain-visit-count/solutions/6956890/)_

```java
import java.util.*;

public class Solution0811_SubdomainVisitCount_Approach2 {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> map = new HashMap<>();

        for (String domainCount : cpdomains) {
            int spaceIndex = domainCount.indexOf(' ');
            int count = Integer.parseInt(domainCount.substring(0, spaceIndex));
            String domain = domainCount.substring(spaceIndex + 1);

            // Process each subdomain
            while (true) {
                map.merge(domain, count, Integer::sum);
                int dotIndex = domain.indexOf('.');
                if (dotIndex == -1) break;
                domain = domain.substring(dotIndex + 1);
            }
        }

        List<String> result = new ArrayList<>(map.size());
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            result.add(entry.getValue() + " " + entry.getKey());
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0811_SubdomainVisitCount_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0811_subdomain_visit_count/java/Solution0811_SubdomainVisitCount_Approach1Test.java)
- [`Solution0811_SubdomainVisitCount_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0811_subdomain_visit_count/java/Solution0811_SubdomainVisitCount_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
