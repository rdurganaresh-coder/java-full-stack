<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1436 — Destination City

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1436** | 🟢 Easy | Array, Hash Table, String | [`Solution1436_DestinationCity_Approach1.java`](./Solution1436_DestinationCity_Approach1.java) · [`Solution1436_DestinationCity_Approach2.java`](./Solution1436_DestinationCity_Approach2.java) · [`Solution1436_DestinationCity_Approach3.java`](./Solution1436_DestinationCity_Approach3.java) | [Open Problem](https://leetcode.com/problems/destination-city/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the array `paths`, where `paths[i] = [cityA_i, cityB_i]` means there exists a direct path going from `cityA_i` to `cityB_i`. _Return the destination city, that is, the city without any path outgoing to another city._

It is guaranteed that the graph of paths forms a line without any loop, therefore, there will be exactly one destination city.

**Example 1:**
    
    
    **Input:** paths = [["London","New York"],["New York","Lima"],["Lima","Sao Paulo"]]
    **Output:** "Sao Paulo" 
    **Explanation:** Starting at "London" city you will reach "Sao Paulo" city which is the destination city. Your trip consist of: "London" -> "New York" -> "Lima" -> "Sao Paulo".
    

**Example 2:**
    
    
    **Input:** paths = [["B","C"],["D","B"],["C","A"]]
    **Output:** "A"
    **Explanation:** All possible trips are: 
    "D" -> "B" -> "C" -> "A". 
    "B" -> "C" -> "A". 
    "C" -> "A". 
    "A". 
    Clearly the destination city is "A".
    

**Example 3:**
    
    
    **Input:** paths = [["A","Z"]]
    **Output:** "Z"
    

**Constraints:**

  * `1 <= paths.length <= 100`
  * `paths[i].length == 2`
  * `1 <= cityA_i.length, cityB_i.length <= 10`
  * `cityA_i != cityB_i`
  * All strings consist of lowercase and uppercase English letters and the space character.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1436_DestinationCity_Approach1.java`](./Solution1436_DestinationCity_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves finding the destination city, which is the city without any outgoing path. We can approach this problem by first identifying all cities with outgoing paths. Then, among the destination cities, we find the one that has no outgoing path.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize a HashSet `cities` to store all cities with outgoing paths.
2. Iterate through the paths and add the starting city of each path to the `cities` set.
3. Iterate through the paths again and check the destination city of each path. If the destination city is not in the `cities` set, it means there is no outgoing path from that city, so return it as the destination city.

**Complexity**

- Time complexity: The time complexity is `O(n)` because we iterate through the paths twice.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The space complexity is `O(n)` for storing the set of cities.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/destination-city/solutions/4406251/)_

```java
import java.util.*;

public class Solution1436_DestinationCity_Approach1 {
    public String destCity(List<List<String>> paths) {
        for (int i = 0; i < paths.size(); i++) {
            String candidate = paths.get(i).get(1);
            boolean good = true;
            
            for (int j = 0; j < paths.size(); j++) {
                if (paths.get(j).get(0).equals(candidate)) {
                    good = false;
                    break;
                }
            }

            if (good) {
                return candidate;
            }
        }
        
        return "";
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1436_DestinationCity_Approach2.java`](./Solution1436_DestinationCity_Approach2.java)

```java
import java.util.*;

public class Solution1436_DestinationCity_Approach2 {
    public String destCity(List<List<String>> paths) {
        Set<String> hasOutgoing = new HashSet();
        for (int i = 0; i < paths.size(); i++) {
            hasOutgoing.add(paths.get(i).get(0));
        }
        
        for (int i = 0; i < paths.size(); i++) {
            String candidate = paths.get(i).get(1);
            if (!hasOutgoing.contains(candidate)) {
                return candidate;
            }
        }
        
        return "";
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1436_DestinationCity_Approach3.java`](./Solution1436_DestinationCity_Approach3.java)

```java
import java.util.*;

public class Solution1436_DestinationCity_Approach3 {
    public String destCity(List<List<String>> paths) {
        Set<String> set = new HashSet<>();
        for(List<String> path: paths){
            String city = path.get(0);
            set.add(city);
        }

        for(List<String> path: paths){
            String city = path.get(1);
            if(!set.contains(city))
                return city;
        }
        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1436_DestinationCity_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1436_destination_city/java/Solution1436_DestinationCity_Approach1Test.java)
- [`Solution1436_DestinationCity_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1436_destination_city/java/Solution1436_DestinationCity_Approach2Test.java)
- [`Solution1436_DestinationCity_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1436_destination_city/java/Solution1436_DestinationCity_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
