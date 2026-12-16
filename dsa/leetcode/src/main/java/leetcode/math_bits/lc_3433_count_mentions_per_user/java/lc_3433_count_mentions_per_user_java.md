<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3433 — Count Mentions Per User

### *Bit Manipulation & Math · Array, Math, Sorting, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3433** | 🟡 Medium | Array, Math, Sorting, Simulation | [`Solution3433_CountMentionsPerUser_Approach1.java`](./Solution3433_CountMentionsPerUser_Approach1.java) · [`Solution3433_CountMentionsPerUser_Approach2.java`](./Solution3433_CountMentionsPerUser_Approach2.java) · [`Solution3433_CountMentionsPerUser_Approach3.java`](./Solution3433_CountMentionsPerUser_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-mentions-per-user/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `numberOfUsers` representing the total number of users and an array `events` of size `n x 3`.

Each `events[i]` can be either of the following two types:

  1. **Message Event:** `["MESSAGE", "timestamp_i", "mentions_string_i"]`
     * This event indicates that a set of users was mentioned in a message at `timestamp_i`.
     * The `mentions_string_i` string can contain one of the following tokens: 
       * `id<number>`: where `<number>` is an integer in range `[0,numberOfUsers - 1]`. There can be **multiple** ids separated by a single whitespace and may contain duplicates. This can mention even the offline users.
       * `ALL`: mentions **all** users.
       * `HERE`: mentions all **online** users.
  2. **Offline Event:** `["OFFLINE", "timestamp_i", "id_i"]`
     * This event indicates that the user `id_i` had become offline at `timestamp_i` for **60 time units**. The user will automatically be online again at time `timestamp_i + 60`.



Return an array `mentions` where `mentions[i]` represents the number of mentions the user with id `i` has across all `MESSAGE` events.

All users are initially online, and if a user goes offline or comes back online, their status change is processed _before_ handling any message event that occurs at the same timestamp.

**Note** that a user can be mentioned **multiple** times in a **single** message event, and each mention should be counted **separately**.

**Example 1:**

**Input:** numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","71","HERE"]]

**Output:** [2,2]

**Explanation:**

Initially, all users are online.

At timestamp 10, `id1` and `id0` are mentioned. `mentions = [1,1]`

At timestamp 11, `id0` goes **offline.**

At timestamp 71, `id0` comes back **online** and `"HERE"` is mentioned. `mentions = [2,2]`

**Example 2:**

**Input:** numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","12","ALL"]]

**Output:** [2,2]

**Explanation:**

Initially, all users are online.

At timestamp 10, `id1` and `id0` are mentioned. `mentions = [1,1]`

At timestamp 11, `id0` goes **offline.**

At timestamp 12, `"ALL"` is mentioned. This includes offline users, so both `id0` and `id1` are mentioned. `mentions = [2,2]`

**Example 3:**

**Input:** numberOfUsers = 2, events = [["OFFLINE","10","0"],["MESSAGE","12","HERE"]]

**Output:** [0,1]

**Explanation:**

Initially, all users are online.

At timestamp 10, `id0` goes **offline.**

At timestamp 12, `"HERE"` is mentioned. Because `id0` is still offline, they will not be mentioned. `mentions = [0,1]`

**Constraints:**

  * `1 <= numberOfUsers <= 100`
  * `1 <= events.length <= 100`
  * `events[i].length == 3`
  * `events[i][0]` will be one of `MESSAGE` or `OFFLINE`.
  * `1 <= int(events[i][1]) <= 10^5`
  * The number of `id<number>` mentions in any `"MESSAGE"` event is between `1` and `100`.
  * `0 <= <number> <= numberOfUsers - 1`
  * It is **guaranteed** that the user id referenced in the `OFFLINE` event is **online** at the time the event occurs.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3433_CountMentionsPerUser_Approach1.java`](./Solution3433_CountMentionsPerUser_Approach1.java)

```java
import java.util.*;

public class Solution3433_CountMentionsPerUser_Approach1 {

    public int[] countMentions(int numberOfUsers, List<List<String>> events) {
        events.sort((a, b) -> {
            int timeA = Integer.parseInt(a.get(1));
            int timeB = Integer.parseInt(b.get(1));
            if (timeA != timeB) {
                return Integer.compare(timeA, timeB);
            }
            boolean aIsMessage = a.get(0).equals("MESSAGE");
            boolean bIsMessage = b.get(0).equals("MESSAGE");
            return Boolean.compare(aIsMessage, bIsMessage);
        });

        int[] count = new int[numberOfUsers];
        int[] nextOnlineTime = new int[numberOfUsers];

        for (List<String> event : events) {
            int curTime = Integer.parseInt(event.get(1));
            String type = event.get(0);

            if (type.equals("MESSAGE")) {
                String target = event.get(2);
                if (target.equals("ALL")) {
                    for (int i = 0; i < numberOfUsers; i++) {
                        count[i]++;
                    }
                } else if (target.equals("HERE")) {
                    for (int i = 0; i < numberOfUsers; i++) {
                        if (nextOnlineTime[i] <= curTime) {
                            count[i]++;
                        }
                    }
                } else {
                    String[] users = target.split(" ");
                    for (String user : users) {
                        int idx = Integer.parseInt(user.substring(2));
                        count[idx]++;
                    }
                }
            } else {
                int idx = Integer.parseInt(event.get(2));
                nextOnlineTime[idx] = curTime + 60;
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: 🌟 31ms | Beats 64.54% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3433_CountMentionsPerUser_Approach2.java`](./Solution3433_CountMentionsPerUser_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach (step-by-step)**

1. Parse events and group them by timestamp (so we can process all actions at a timestamp together).
2. Keep arrays:

   * `mentions` (length = numberOfUsers) to accumulate counts.
   * `isOnline` (bool) to track online status. Initially all `true`.
   * `offlineUntil` (int) storing the time when a user automatically becomes online again (0 if online).
3. Iterate timestamps in increasing order:

   * First, bring back online any users with `offlineUntil <= current_timestamp`.
   * Then run all `OFFLINE` events at that timestamp: mark the user offline and set `offlineUntil = timestamp + 60`.
   * Then run all `MESSAGE` events at that timestamp:

     * Split the mentions string into tokens.
     * For each token:

       * `ALL`: increment all users (including offline).
       * `HERE`: increment only users where `isOnline == true`.
       * `idX`: parse X and increment that user's count.
4. At the end return `mentions`.

---

_Explanation source: [original post](https://leetcode.com/problems/count-mentions-per-user/solutions/7407916/)_

```java
import java.util.*;

public class Solution3433_CountMentionsPerUser_Approach2 {
    public int[] countMentions(int numberOfUsers, List<List<String>> events) {
        TreeMap<Integer, List<List<String>>> byTime = new TreeMap<>();
        for (List<String> ev : events) {
            int t = Integer.parseInt(ev.get(1));
            byTime.computeIfAbsent(t, k -> new ArrayList<>()).add(ev);
        }

        int[] mentions = new int[numberOfUsers];
        boolean[] isOnline = new boolean[numberOfUsers];
        int[] offlineUntil = new int[numberOfUsers];
        Arrays.fill(isOnline, true);

        for (Map.Entry<Integer, List<List<String>>> entry : byTime.entrySet()) {
            int t = entry.getKey();
            List<List<String>> evs = entry.getValue();

            for (int i = 0; i < numberOfUsers; ++i) {
                if (!isOnline[i] && offlineUntil[i] <= t) {
                    isOnline[i] = true;
                    offlineUntil[i] = 0;
                }
            }

            for (List<String> ev : evs) {
                if (ev.get(0).equals("OFFLINE")) {
                    int id = Integer.parseInt(ev.get(2));
                    isOnline[id] = false;
                    offlineUntil[id] = t + 60;
                }
            }

            for (List<String> ev : evs) {
                if (!ev.get(0).equals("MESSAGE")) continue;
                String mentionsStr = ev.get(2);
                String[] tokens = mentionsStr.split("\\s+");
                for (String token : tokens) {
                    if (token.equals("ALL")) {
                        for (int i = 0; i < numberOfUsers; ++i) mentions[i]++;
                    } else if (token.equals("HERE")) {
                        for (int i = 0; i < numberOfUsers; ++i)
                            if (isOnline[i]) mentions[i]++;
                    } else if (token.startsWith("id")) {
                        int id = Integer.parseInt(token.substring(2));
                        if (id >= 0 && id < numberOfUsers) mentions[id]++;
                    }
                }
            }
        }

        return mentions;
    }
}
```

### 💡 Approach 3: Beats 100% | Sorting | Solution for LeetCode#3433 — [`Solution3433_CountMentionsPerUser_Approach3.java`](./Solution3433_CountMentionsPerUser_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves tracking mentions and offline status for users in a messaging system. We need to process events chronologically and update user mentions based on different types of messages and offline statuses.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the events based on timestamp, with MESSAGE events taking precedence over OFFLINE events if timestamps are equal.
2. Process events sequentially:
	- For MESSAGE events, update mentions based on the message content (ALL, HERE, or specific user mentions).
	- For OFFLINE events, update the offline time for specified users.
3. Handle the "HERE" mention by checking if users are online or have been offline for less than 60 minutes.

**Complexity**

- Time complexity: O(n log n + m)
n log n for sorting events
m for processing events (m is the total number of words in all messages)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-mentions-per-user/solutions/6330064/)_

```java
import java.util.*;

public class Solution3433_CountMentionsPerUser_Approach3 {
    public int[] countMentions(int numberOfUsers, List<List<String>> events) {
        int[] mentions=new int[numberOfUsers];
        int[] offTime=new int[numberOfUsers];

        Collections.sort(events, (a,b)->Integer.parseInt(a.get(1))==Integer.parseInt(b.get(1))? b.get(0).compareTo(a.get(0)): Integer.parseInt(a.get(1))-Integer.parseInt(b.get(1))
                        );
        
        for(int i=0; i<events.size(); i++){
            if(events.get(i).get(0).equals("MESSAGE")){
                messageFunc(events.get(i), mentions, offTime);
            }
            else if(events.get(i).get(0).equals("OFFLINE")){
                offlineFunc(events.get(i), mentions, offTime);
            }
        }

        return mentions;
    }

    void messageFunc(List<String> event, int[] mentions, int[] offTime){
        int time=Integer.parseInt(event.get(1));
        String[] str=event.get(2).split(" ");

        for(String s:str){
            if(s.equals("ALL")){
                for(int i=0; i<mentions.length; i++){
                    mentions[i]+=1;
                }
            }
            else if(s.equals("HERE")){
                for(int i=0; i<mentions.length; i++){
                    if(offTime[i]==0){ //Only online
                        mentions[i]+=1;
                    }
                    else if(offTime[i]+60<=time){
                        mentions[i]+=1;
                        offTime[i]=0;
                    }
                }
            }
            else{
                int idx=Integer.parseInt( s.substring("id".length()) );
                mentions[idx]+=1;
            }
        }
    }

    void offlineFunc(List<String> event, int[] mentions, int[] offTime){
        int time=Integer.parseInt(event.get(1));
        String[] str=event.get(2).split(" ");
        
        for(String s:str){
            int idx=Integer.parseInt(s);
            offTime[idx]=time;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3433_CountMentionsPerUser_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3433_count_mentions_per_user/java/Solution3433_CountMentionsPerUser_Approach1Test.java)
- [`Solution3433_CountMentionsPerUser_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3433_count_mentions_per_user/java/Solution3433_CountMentionsPerUser_Approach2Test.java)
- [`Solution3433_CountMentionsPerUser_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3433_count_mentions_per_user/java/Solution3433_CountMentionsPerUser_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
