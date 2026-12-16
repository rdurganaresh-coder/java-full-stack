<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1733 — Minimum Number of People to Teach

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1733** | 🟡 Medium | Array, Hash Table, Greedy | [`Solution1733_MinimumNumberOfPeopleToTeach_Approach1.java`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach1.java) · [`Solution1733_MinimumNumberOfPeopleToTeach_Approach2.java`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach2.java) · [`Solution1733_MinimumNumberOfPeopleToTeach_Approach3.java`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-people-to-teach/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

On a social network consisting of `m` users and some friendships between users, two users can communicate with each other if they know a common language.

You are given an integer `n`, an array `languages`, and an array `friendships` where:

  * There are `n` languages numbered `1` through `n`,
  * `languages[i]` is the set of languages the `i^​​​​​​th`​​​​ user knows, and
  * `friendships[i] = [u_​​​​​​i​​​, v_​​​​​​i]` denotes a friendship between the users `u^​​​​​_​​​​​​i`​​​​​ and `v_i`.



You can choose **one** language and teach it to some users so that all friends can communicate with each other. Return _the_ _**minimum** __number of users you need to teach._

Note that friendships are not transitive, meaning if `x` is a friend of `y` and `y` is a friend of `z`, this doesn't guarantee that `x` is a friend of `z`. 

**Example 1:**
    
    
    **Input:** n = 2, languages = [[1],[2],[1,2]], friendships = [[1,2],[1,3],[2,3]]
    **Output:** 1
    **Explanation:** You can either teach user 1 the second language or user 2 the first language.
    

**Example 2:**
    
    
    **Input:** n = 3, languages = [[2],[1,3],[1,2],[3]], friendships = [[1,4],[1,2],[3,4],[2,3]]
    **Output:** 2
    **Explanation:** Teach the third language to users 1 and 3, yielding two users to teach.
    

**Constraints:**

  * `2 <= n <= 500`
  * `languages.length == m`
  * `1 <= m <= 500`
  * `1 <= languages[i].length <= n`
  * `1 <= languages[i][j] <= n`
  * `1 <= u_​​​​​​i < v_​​​​​​i <= languages.length`
  * `1 <= friendships.length <= 500`
  * All tuples `(u_​​​​​i, v_​​​​​​i)` are unique
  * `languages[i]` contains only unique values

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1733_MinimumNumberOfPeopleToTeach_Approach1.java`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach1.java)

```java
import java.util.*;

public class Solution1733_MinimumNumberOfPeopleToTeach_Approach1 {

    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        Set<Integer> cncon = new HashSet<>();
        for (int[] friendship : friendships) {
            Map<Integer, Integer> mp = new HashMap<>();
            boolean conm = false;
            for (int lan : languages[friendship[0] - 1]) {
                mp.put(lan, 1);
            }
            for (int lan : languages[friendship[1] - 1]) {
                if (mp.containsKey(lan)) {
                    conm = true;
                    break;
                }
            }
            if (!conm) {
                cncon.add(friendship[0] - 1);
                cncon.add(friendship[1] - 1);
            }
        }
        int max_cnt = 0;
        int[] cnt = new int[n + 1];
        for (int friendship : cncon) {
            for (int lan : languages[friendship]) {
                cnt[lan]++;
                max_cnt = Math.max(max_cnt, cnt[lan]);
            }
        }
        return cncon.size() - max_cnt;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution1733_MinimumNumberOfPeopleToTeach_Approach2.java`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach2.java)

#### 📝 Explanation

----
-----

---

**Intuition**

The problem is about ensuring that all friendships can communicate in at least one common language. If two friends cannot communicate, at least one of them must learn a new language. We need to find the minimum number of users that must be taught to achieve this.

---

**Approach**

1. Iterate through all friendships.
2. For each friendship, check if the two users already share a language.
3. If not, mark both users as candidates for learning.
4. For each possible language:

   * Count how many of the candidate users don’t already know it.
   * This gives the number of users we’d need to teach if we chose that language.
5. Return the minimum count across all languages.

---

**Complexity**

* **Time Complexity:**
  For each friendship, we compare languages → worst case **O(F × L²)** where `F = number of friendships`, `L = average number of languages per user`.
  Checking each language across all users → **O(U × L × T)** where `U = number of users`, `T = totalLanguages`.
  Overall, it stays efficient for typical constraints.

* **Space Complexity:**
  We mainly use a set of candidate users → **O(U)**.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-people-to-teach/solutions/7174307/)_

```java
import java.util.*;

public class Solution1733_MinimumNumberOfPeopleToTeach_Approach2 {
    public int minimumTeachings(int totalLanguages, int[][] userLanguages, int[][] friendships) {
        Set<Integer> usersToTeach = new HashSet<>();
        
        // Step 1: Find users who cannot communicate
        for (int[] friendship : friendships) {
            int u1 = friendship[0] - 1;
            int u2 = friendship[1] - 1;
            boolean canCommunicate = false;
            
            for (int lang1 : userLanguages[u1]) {
                for (int lang2 : userLanguages[u2]) {
                    if (lang1 == lang2) {
                        canCommunicate = true;
                        break;
                    }
                }
                if (canCommunicate) break;
            }
            
            if (!canCommunicate) {
                usersToTeach.add(u1);
                usersToTeach.add(u2);
            }
        }
        
        int minUsersToTeach = userLanguages.length + 1;
        
        // Step 2: Try each language
        for (int lang = 1; lang <= totalLanguages; lang++) {
            int count = 0;
            
            for (int user : usersToTeach) {
                boolean knows = false;
                for (int l : userLanguages[user]) {
                    if (l == lang) {
                        knows = true;
                        break;
                    }
                }
                if (!knows) count++;
            }
            
            minUsersToTeach = Math.min(minUsersToTeach, count);
        }
        
        return minUsersToTeach;
    }
}
```

### 💡 Approach 3: 100% Working Code (Java/Go/C/C++/Python3) — [`Solution1733_MinimumNumberOfPeopleToTeach_Approach3.java`](./Solution1733_MinimumNumberOfPeopleToTeach_Approach3.java)

```java
import java.util.*;
public class Solution1733_MinimumNumberOfPeopleToTeach_Approach3 {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        Set<Integer> need = new HashSet<>();
        
        for (int[] p : friendships) {
            int u = p[0] - 1, v = p[1] - 1;
            boolean ok = false;
            for (int x : languages[u]) {
                for (int y : languages[v]) {
                    if (x == y) {
                        ok = true;
                        break;
                    }
                }
                if (ok) break;
            }
            if (!ok) {
                need.add(u);
                need.add(v);
            }
        }
        
        int ans = languages.length + 1;
        for (int i = 1; i <= n; ++i) {
            int cans = 0;
            for (int v : need) {
                boolean found = false;
                for (int c : languages[v]) {
                    if (c == i) {
                        found = true;
                        break;
                    }
                }
                if (!found) cans++;
            }
            ans = Math.min(ans, cans);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1733_MinimumNumberOfPeopleToTeach_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1733_minimum_number_of_people_to_teach/java/Solution1733_MinimumNumberOfPeopleToTeach_Approach1Test.java)
- [`Solution1733_MinimumNumberOfPeopleToTeach_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1733_minimum_number_of_people_to_teach/java/Solution1733_MinimumNumberOfPeopleToTeach_Approach2Test.java)
- [`Solution1733_MinimumNumberOfPeopleToTeach_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1733_minimum_number_of_people_to_teach/java/Solution1733_MinimumNumberOfPeopleToTeach_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
