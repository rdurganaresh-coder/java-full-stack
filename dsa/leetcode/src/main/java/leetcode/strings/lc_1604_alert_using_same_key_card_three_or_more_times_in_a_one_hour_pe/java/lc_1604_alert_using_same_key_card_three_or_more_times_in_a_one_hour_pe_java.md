<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1604 — Alert Using Same Key-Card Three or More Times in a One Hour Period

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1604** | 🟡 Medium | Array, Hash Table, String, Sorting | [`Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod.java`](./Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod.java) | [Open Problem](https://leetcode.com/problems/alert-using-same-key-card-three-or-more-times-in-a-one-hour-period/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

LeetCode company workers use key-cards to unlock office doors. Each time a worker uses their key-card, the security system saves the worker's name and the time when it was used. The system emits an **alert** if any worker uses the key-card **three or more times** in a one-hour period.

You are given a list of strings `keyName` and `keyTime` where `[keyName[i], keyTime[i]]` corresponds to a person's name and the time when their key-card was used **in a** **single day**.

Access times are given in the **24-hour time format "HH:MM"** , such as `"23:51"` and `"09:49"`.

Return a _list of unique worker names who received an alert for frequent keycard use_. Sort the names in **ascending order alphabetically**.

Notice that `"10:00"` \- `"11:00"` is considered to be within a one-hour period, while `"22:51"` \- `"23:52"` is not considered to be within a one-hour period.

**Example 1:**
    
    
    **Input:** keyName = ["daniel","daniel","daniel","luis","luis","luis","luis"], keyTime = ["10:00","10:40","11:00","09:00","11:00","13:00","15:00"]
    **Output:** ["daniel"]
    **Explanation:** "daniel" used the keycard 3 times in a one-hour period ("10:00","10:40", "11:00").
    

**Example 2:**
    
    
    **Input:** keyName = ["alice","alice","alice","bob","bob","bob","bob"], keyTime = ["12:01","12:00","18:00","21:00","21:20","21:30","23:00"]
    **Output:** ["bob"]
    **Explanation:** "bob" used the keycard 3 times in a one-hour period ("21:00","21:20", "21:30").
    

**Constraints:**

  * `1 <= keyName.length, keyTime.length <= 10^5`
  * `keyName.length == keyTime.length`
  * `keyTime[i]` is in the format **"HH:MM"**.
  * `[keyName[i], keyTime[i]]` is **unique**.
  * `1 <= keyName[i].length <= 10`
  * `keyName[i] contains only lowercase English letters.`

---

## ☕ Java Solutions

### 💡 Approach 1: [java] sort — [`Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod.java`](./Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

3 Key point to choosen data structure to avoid sorting:

a) As we need all value of keyTime for individual keyname : use HashMap to map key and time.
b) keyTime(TreeSet) : use TreeSet bacuse treeset has a property to store value in sorted order,  sorting matters because we need to calculate any worker uses the key-card three or more times in a one-hour period.
c) return result in soreted order so again store value in Treeset.

Algorithm:
1. Map keyname as key and keyTime as value with convert time in minutes.
2. Traverse map and check differnce every 3rd to 1st time within 1hour.

```
public List<String> alertNames(String[] keyName, String[] keyTime) {
        Map<String, TreeSet<Integer>> map = new HashMap<>();
        Set<String> res = new TreeSet<>();
        for(int i=0; i<keyName.length; i++) {
            if(!map.containsKey(keyName[i])) {
                map.put(keyName[i], new TreeSet<>());
            }
            String[] time = keyTime[i].split(":");
            int min = Integer.parseInt(time[0])*60 + Integer.parseInt(time[1]);
            map.get(keyName[i]).add(min);
        }

        for(Map.Entry<String, TreeSet<Integer>> m : map.entrySet()) {
            List<Integer> time = new ArrayList<>(m.getValue());
            for(int i=2; i<time.size(); i++) {
            if((time.get(i)-time.get(i-2)) <= 60) {
                res.add(m.getKey());
                break;
                }
            }
        }
        return new ArrayList<>(res);
    }

_Explanation source: [original post](https://leetcode.com/problems/alert-using-same-key-card-three-or-more-times-in-a-one-hour-period/solutions/878329/)_

```java
import java.util.*;

public class Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriod {
    public List<String> alertNames(String[] kn, String[] kt) {
        Map<String,List<Integer>> map=new HashMap<>();
        for(int i=0;i<kn.length;i++) {
            String x=kn[i];
            String t[]=kt[i].split(":");
            int time=Integer.parseInt(t[0])*60+Integer.parseInt(t[1]);
            map.computeIfAbsent(x,k->new ArrayList<>()).add(time);
        }
        List<String> ans=new ArrayList<>();
        for(String name : map.keySet()) {
            List<Integer> times=map.get(name);
            Collections.sort(times);
            for(int i=2;i<times.size();i++) {
                int diff=times.get(i)-times.get(i-2);
                if(diff<=60) {
                    ans.add(name);
                    break;
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriodTest.java`](../../../../../../test/java/leetcode/strings/lc_1604_alert_using_same_key_card_three_or_more_times_in_a_one_hour_pe/java/Solution1604_AlertUsingSameKeyCardThreeOrMoreTimesInAOneHourPeriodTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
