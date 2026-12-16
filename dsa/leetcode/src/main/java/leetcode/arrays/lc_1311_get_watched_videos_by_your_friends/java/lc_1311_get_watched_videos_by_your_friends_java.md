<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1311 — Get Watched Videos by Your Friends

### *Arrays, Hashing & Greedy · Array, Hash Table, Breadth-First Search, Graph Theory, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1311** | 🟡 Medium | Array, Hash Table, Breadth-First Search, Graph Theory, Sorting | [`Solution1311_GetWatchedVideosByYourFriends_Approach1.java`](./Solution1311_GetWatchedVideosByYourFriends_Approach1.java) · [`Solution1311_GetWatchedVideosByYourFriends_Approach2.java`](./Solution1311_GetWatchedVideosByYourFriends_Approach2.java) · [`Solution1311_GetWatchedVideosByYourFriends_Approach3.java`](./Solution1311_GetWatchedVideosByYourFriends_Approach3.java) | [Open Problem](https://leetcode.com/problems/get-watched-videos-by-your-friends/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` people, each person has a unique _id_ between `0` and `n-1`. Given the arrays `watchedVideos` and `friends`, where `watchedVideos[i]` and `friends[i]` contain the list of watched videos and the list of friends respectively for the person with `id = i`.

Level **1** of videos are all watched videos by your friends, level **2** of videos are all watched videos by the friends of your friends and so on. In general, the level `k` of videos are all watched videos by people with the shortest path **exactly** equal to `k` with you. Given your `id` and the `level` of videos, return the list of videos ordered by their frequencies (increasing). For videos with the same frequency order them alphabetically from least to greatest. 

**Example 1:**

**![](./images/lc_1311_get_watched_videos_by_your_friends_img1.png)**
    
    
    **Input:** watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 1
    **Output:** ["B","C"] 
    **Explanation:** 
    You have id = 0 (green color in the figure) and your friends are (yellow color in the figure):
    Person with id = 1 -> watchedVideos = ["C"] 
    Person with id = 2 -> watchedVideos = ["B","C"] 
    The frequencies of watchedVideos by your friends are: 
    B -> 1 
    C -> 2
    

**Example 2:**

**![](./images/lc_1311_get_watched_videos_by_your_friends_img2.png)**
    
    
    **Input:** watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 2
    **Output:** ["D"]
    **Explanation:** 
    You have id = 0 (green color in the figure) and the only friend of your friends is the person with id = 3 (yellow color in the figure).
    

**Constraints:**

  * `n == watchedVideos.length == friends.length`
  * `2 <= n <= 100`
  * `1 <= watchedVideos[i].length <= 100`
  * `1 <= watchedVideos[i][j].length <= 8`
  * `0 <= friends[i].length < n`
  * `0 <= friends[i][j] < n`
  * `0 <= id < n`
  * `1 <= level < n`
  * if `friends[i]` contains `j`, then `friends[j]` contains `i`

---

## ☕ Java Solutions

### 💡 Approach 1: [Java] Easy BFS solution — [`Solution1311_GetWatchedVideosByYourFriends_Approach1.java`](./Solution1311_GetWatchedVideosByYourFriends_Approach1.java)

```java
import java.util.*;

public class Solution1311_GetWatchedVideosByYourFriends_Approach1 {
    public List<String> watchedVideosByFriends(final List<List<String>> watchedVideos, final int[][] friends, final int id, int level) {
        final Queue<Integer> queue = new LinkedList<>();
        final boolean[] explored = new boolean[friends.length];

        queue.offer(id);

        explored[id] = true;

        while(!queue.isEmpty() && level > 0) {
            final int size = queue.size();

            for(int i = 0; i < size; ++i) {
                int idx = queue.poll();

                for(final int friend : friends[idx]) {
                    if(!explored[friend])
                        queue.offer(friend);

                    explored[friend] = true;
                }
            }

            level--;
        }

        final Map<String, Integer> count = new HashMap<>();

        while(!queue.isEmpty()) {
            final int idx = queue.poll();

            for(final String video : watchedVideos.get(idx))
                count.put(video, count.getOrDefault(video, 0) + 1);
        }

        final List<String> watched = new ArrayList<>();

        for(final String video : count.keySet())
            watched.add(video);

        Collections.sort(watched, (a, b) -> count.get(a) == count.get(b) ? a.compareTo(b) : count.get(a) - count.get(b));

        return watched;
    }
}
```

### 💡 Approach 2: Java Solution ☕: Standard BFS & Sorting  — [`Solution1311_GetWatchedVideosByYourFriends_Approach2.java`](./Solution1311_GetWatchedVideosByYourFriends_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To find the videos watched by friends at a specific level from a given person, we can traverse the friend network using `breadth-first search (BFS)` up to the desired level.

Then collect and count the frequency of videos watched by those friends. Finally, `sort` the videos by frequency and lexicographical order to return the desired list.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use BFS starting from the given `id` to visit friends and their friends up to the given level.
2. Maintain a `visited` array to prevent revisiting nodes.
3. After reaching the level, all nodes in the queue represent friends exactly `level` distance away.
4. Count the frequency of all videos watched by these friends into a map.
5. Sort the map entries first by frequency (ascending), then by the video name lexicographically.
6. Return the sorted list of video names.

**Complexity**

- Time complexity: O(n + m + k log k)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n + k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

where:
    n = number of people (nodes)
    m = total number of friends connections (edges)
    k = number of unique videos watched by friends at the target level

_Explanation source: [original post](https://leetcode.com/problems/get-watched-videos-by-your-friends/solutions/7166515/)_

```java
import java.util.*;

public class Solution1311_GetWatchedVideosByYourFriends_Approach2 {
    public List<String> watchedVideosByFriends(
        List<List<String>> watchedVideos, int[][] friends, int id, int level
    ) {
        int n = friends.length;

        // Perform BFS upto k levels from 'id'
        boolean visited[] = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(id);
        visited[id] = true;

        for (int i = 0; i < level && !q.isEmpty(); i++) {
            int size = q.size();
            for (int j = 0; j < size; j++) {
                int curr = q.poll();
                for (int next : friends[curr]) {
                    if (!visited[next]) {
                        q.offer(next);
                        visited[next] = true;
                    }
                }
            }
        }

        // The queue now contains neighbors at exactly k distance
        // Store frequency of the videos watched by them
        Map<String, Integer> map = new HashMap<>();

        while (!q.isEmpty()) {
            int curr = q.poll();
            for (String video : watchedVideos.get(curr)) {
                map.put(video, map.getOrDefault(video, 0) + 1);
            }
        }

        // Sort the entries by frequency or else in lex order
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
        Collections.sort(entries, (a, b) -> {
            int valueCompare = Integer.compare(a.getValue(), b.getValue());
            return valueCompare != 0 ? valueCompare : a.getKey().compareTo(b.getKey());
        });

        List<String> kthLevelVideos = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : entries) {
            kthLevelVideos.add(entry.getKey());
        }
        return kthLevelVideos;
    }
}
```

### 💡 Approach 3: Get Watched Videos by Your Friends — [`Solution1311_GetWatchedVideosByYourFriends_Approach3.java`](./Solution1311_GetWatchedVideosByYourFriends_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/get-watched-videos-by-your-friends/solutions/8452609/)_

```java
import java.util.*;

public class Solution1311_GetWatchedVideosByYourFriends_Approach3 {
    public List<String> watchedVideosByFriends(
            List<List<String>> watchedVideos, 
            int[][] friends, 
            int id, 
            int level) {

        int n = friends.length;

        // Step 1: BFS
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[n];

        queue.offer(id);
        visited[id] = true;

        int currLevel = 0;

        while (!queue.isEmpty() && currLevel < level) {
            int size = queue.size();
            currLevel++;

            for (int i = 0; i < size; i++) {
                int person = queue.poll();

                for (int f : friends[person]) {
                    if (!visited[f]) {
                        visited[f] = true;
                        queue.offer(f);
                    }
                }
            }
        }

        // Step 2: Count videos
        Map<String, Integer> freq = new HashMap<>();

        for (int person : queue) {
            for (String video : watchedVideos.get(person)) {
                freq.put(video, freq.getOrDefault(video, 0) + 1);
            }
        }

        // Step 3: Sort
        List<String> result = new ArrayList<>(freq.keySet());

        Collections.sort(result, (a, b) -> {
            if (!freq.get(a).equals(freq.get(b))) {
                return freq.get(a) - freq.get(b); // frequency
            }
            return a.compareTo(b); // lexicographical
        });

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1311_GetWatchedVideosByYourFriends_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1311_get_watched_videos_by_your_friends/java/Solution1311_GetWatchedVideosByYourFriends_Approach1Test.java)
- [`Solution1311_GetWatchedVideosByYourFriends_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1311_get_watched_videos_by_your_friends/java/Solution1311_GetWatchedVideosByYourFriends_Approach2Test.java)
- [`Solution1311_GetWatchedVideosByYourFriends_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1311_get_watched_videos_by_your_friends/java/Solution1311_GetWatchedVideosByYourFriends_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
