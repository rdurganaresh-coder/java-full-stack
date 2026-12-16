<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3527 — Find the Most Common Response

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3527** | 🟡 Medium | Array, Hash Table, String, Counting | [`Solution3527_FindTheMostCommonResponse_Approach1.java`](./Solution3527_FindTheMostCommonResponse_Approach1.java) · [`Solution3527_FindTheMostCommonResponse_Approach2.java`](./Solution3527_FindTheMostCommonResponse_Approach2.java) · [`Solution3527_FindTheMostCommonResponse_Approach3.java`](./Solution3527_FindTheMostCommonResponse_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-most-common-response/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D string array `responses` where each `responses[i]` is an array of strings representing survey responses from the `i^th` day.

Return the **most common** response across all days after removing **duplicate** responses within each `responses[i]`. If there is a tie, return the _lexicographically smallest_ response.

**Example 1:**

**Input:** responses = [["good","ok","good","ok"],["ok","bad","good","ok","ok"],["good"],["bad"]]

**Output:** "good"

**Explanation:**

  * After removing duplicates within each list, `responses = [["good", "ok"], ["ok", "bad", "good"], ["good"], ["bad"]]`.
  * `"good"` appears 3 times, `"ok"` appears 2 times, and `"bad"` appears 2 times.
  * Return `"good"` because it has the highest frequency.



**Example 2:**

**Input:** responses = [["good","ok","good"],["ok","bad"],["bad","notsure"],["great","good"]]

**Output:** "bad"

**Explanation:**

  * After removing duplicates within each list we have `responses = [["good", "ok"], ["ok", "bad"], ["bad", "notsure"], ["great", "good"]]`.
  * `"bad"`, `"good"`, and `"ok"` each occur 2 times.
  * The output is `"bad"` because it is the lexicographically smallest amongst the words with the highest frequency.



**Constraints:**

  * `1 <= responses.length <= 1000`
  * `1 <= responses[i].length <= 1000`
  * `1 <= responses[i][j].length <= 10`
  * `responses[i][j]` consists of only lowercase English letters

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Easy to Understand Java Solution - Detailed Explanation !!!! 🧠 — [`Solution3527_FindTheMostCommonResponse_Approach1.java`](./Solution3527_FindTheMostCommonResponse_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to find which response (word) appears on the most days.
Each day can have repeated responses, but we only count each word once per day.
If two responses appear the same number of times, we choose the one that comes first alphabetically.

**Approach**

1. Create a HashMap to count how many days each word appears in.
2. For each day:
- Use a HashSet to remove duplicate words.
- Add each unique word to the map, increasing its count by 1.
3. After counting, go through the map
- Keep track of the most common word (ans) and its count (max).
- If a word has a higher count → update answer.
- If it has the same count but is alphabetically smaller → also update.
4. Return the final answer.

**Complexity**

- Time complexity: O(N × M) - (N = number of days, M = average number of responses per day)

- Space: O(U) - (U = number of unique responses)

_Explanation source: [original post](https://leetcode.com/problems/find-the-most-common-response/solutions/7343541/)_

```java
import java.util.*;

public class Solution3527_FindTheMostCommonResponse_Approach1 {
    public String findCommonResponse(List<List<String>> responses) {
        
        // Map to store how many days each response appears in
        Map<String, Integer> map = new HashMap<>();

        // Go through each day's list of responses
        for(List<String> day :responses)
        {

            // Use a Set to remove duplicate responses from the same day
            Set<String> set = new HashSet<>();
            for(String res : day)
            {
                set.add(res);
            }
            // For each unique response in this day
            for(String op : set)
            {
                // Increase its count by 1 (means it appeared on one more day)
                map.put(op,map.getOrDefault(op,0)+1);
            }
        }
    
    String ans = "";
    int max = 0;

    // Go through all responses in the map
    for(String key : map.keySet())
    {
        // If this response has higher count OR
        // same count but comes earlier alphabetically
        int freq = map.get(key);
        if(freq>max || (freq == max && key.compareTo(ans)<0))
        {
            max = freq;
            ans = key;
        }
    }
    
    return ans;
    }
}
```

### 💡 Approach 2: HashMap  — [`Solution3527_FindTheMostCommonResponse_Approach2.java`](./Solution3527_FindTheMostCommonResponse_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-most-common-response/solutions/6689353/)_

```java
import java.util.*;

public class Solution3527_FindTheMostCommonResponse_Approach2 {
    public String findCommonResponse(List<List<String>> responses) {
        HashMap<String,Integer> map = new HashMap<String,Integer>();
        int n = responses.size();
        for(int i = 0;i<n;i++){
            int m = responses.get(i).size();
            HashSet<String> set = new HashSet<String>();
            for(int j = 0;j<m;j++)
                set.add(responses.get(i).get(j));
            for(String s:set)
                map.put(s,map.getOrDefault(s,0)+1);
        }
        int max = 0;
        String ans = "";
        for(Map.Entry<String,Integer> m:map.entrySet()){
            if(max < m.getValue()){
                ans = m.getKey();
                max = m.getValue();
            }
            else if( max == m.getValue()){
                if(ans.compareTo(m.getKey())>0){
                    ans = m.getKey();
                    max = m.getValue();
                }
            }
        }
        return  ans;
    }
}
```

### 💡 Approach 3: HashMap || Beginner friendly — [`Solution3527_FindTheMostCommonResponse_Approach3.java`](./Solution3527_FindTheMostCommonResponse_Approach3.java)

```java
import java.util.*;

public class Solution3527_FindTheMostCommonResponse_Approach3 {
    public String findCommonResponse(List<List<String>> responses) {
        HashMap<String, Integer> map = new HashMap<>();
        for(List<String> list : responses){
            HashSet<String> set = new HashSet<>(list);
            for(String str : set){
                map.put(str, map.getOrDefault(str, 0) + 1);
            }
        }
        int maxFreq = 0;
        String ans = "";
        for(String response : map.keySet()){
            int freq = map.get(response);
            if(freq > maxFreq){
                maxFreq = freq;
                ans = response;
            }
            else if(freq == maxFreq && response.compareTo(ans) < 0){
                    ans = response;
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3527_FindTheMostCommonResponse_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3527_find_the_most_common_response/java/Solution3527_FindTheMostCommonResponse_Approach1Test.java)
- [`Solution3527_FindTheMostCommonResponse_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3527_find_the_most_common_response/java/Solution3527_FindTheMostCommonResponse_Approach2Test.java)
- [`Solution3527_FindTheMostCommonResponse_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3527_find_the_most_common_response/java/Solution3527_FindTheMostCommonResponse_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
