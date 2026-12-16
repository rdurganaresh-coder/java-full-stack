<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1152 — Analyze User Website Visit Pattern

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1152** | 🟡 Medium | Array, Hash Table, String, Sorting | [`Solution1152_AnalyzeUserWebsiteVisitPattern.java`](./Solution1152_AnalyzeUserWebsiteVisitPattern.java) | [Open Problem](https://leetcode.com/problems/analyze-user-website-visit-pattern/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/analyze-user-website-visit-pattern/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1152_AnalyzeUserWebsiteVisitPattern.java`](./Solution1152_AnalyzeUserWebsiteVisitPattern.java)

```java
import java.util.*;

class Node {

    String name;
    int timestamp;
    String website;

    Node(String name, int timestamp, String website) {
        this.name = name;
        this.timestamp = timestamp;
        this.website = website;
    }
}

public class Solution1152_AnalyzeUserWebsiteVisitPattern {

    public List<String> mostVisitedPattern(
        String[] username,
        int[] timestamp,
        String[] website
    ) {
        List<Node> nodes = new ArrayList<>();
        for (int i = 0; i < username.length; i++) {
            nodes.add(new Node(username[i], timestamp[i], website[i]));
        }
        nodes.sort((a, b) -> a.timestamp - b.timestamp);
        Map<String, List<Node>> userVisits = new HashMap<>();
        for (Node node : nodes) {
            userVisits
                .computeIfAbsent(node.name, k -> new ArrayList<>())
                .add(node);
        }
        Map<List<String>, Integer> route = new HashMap<>();
        for (List<Node> visits : userVisits.values()) {
            Set<List<String>> tmp = new HashSet<>();
            for (int i = 0; i < visits.size(); i++) {
                for (int j = i + 1; j < visits.size(); j++) {
                    for (int k = j + 1; k < visits.size(); k++) {
                        List<String> path = Arrays.asList(
                            visits.get(i).website,
                            visits.get(j).website,
                            visits.get(k).website
                        );
                        tmp.add(path);
                    }
                }
            }
            for (List<String> path : tmp) {
                route.put(path, route.getOrDefault(path, 0) + 1);
            }
        }

        List<String> result = null;
        int max = -1;
        for (Map.Entry<List<String>, Integer> entry : route.entrySet()) {
            if (
                entry.getValue() > max ||
                (entry.getValue() == max &&
                    entry.getKey().toString().compareTo(result.toString()) < 0)
            ) {
                max = entry.getValue();
                result = entry.getKey();
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1152_AnalyzeUserWebsiteVisitPatternTest.java`](../../../../../../test/java/leetcode/strings/lc_1152_analyze_user_website_visit_pattern/java/Solution1152_AnalyzeUserWebsiteVisitPatternTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
