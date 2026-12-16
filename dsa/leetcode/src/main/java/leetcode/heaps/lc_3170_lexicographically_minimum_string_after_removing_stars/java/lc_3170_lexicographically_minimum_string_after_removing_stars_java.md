<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3170 — Lexicographically Minimum String After Removing Stars

### *Heaps & Priority Queues · Hash Table, String, Stack, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3170** | 🟡 Medium | Hash Table, String, Stack, Greedy, Heap (Priority Queue) | [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1.java`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1.java) · [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2.java`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2.java) · [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3.java`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3.java) | [Open Problem](https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. It may contain any number of `'*'` characters. Your task is to remove all `'*'` characters.

While there is a `'*'`, do the following operation:

  * Delete the leftmost `'*'` and the **smallest** non-`'*'` character to its _left_. If there are several smallest characters, you can delete any of them.



Return the lexicographically smallest resulting string after removing all `'*'` characters.

**Example 1:**

**Input:** s = "aaba*"

**Output:** "aab"

**Explanation:**

We should delete one of the `'a'` characters with `'*'`. If we choose `s[3]`, `s` becomes the lexicographically smallest.

**Example 2:**

**Input:** s = "abc"

**Output:** "abc"

**Explanation:**

There is no `'*'` in the string.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters and `'*'`.
  * The input is generated such that it is possible to delete all `'*'` characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1.java`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1.java)

```java
import java.util.*;

public class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1 {

    public String clearStars(String s) {
        Deque<Integer>[] cnt = new Deque[26];
        for (int i = 0; i < 26; i++) {
            cnt[i] = new ArrayDeque<>();
        }
        char[] arr = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != '*') {
                cnt[arr[i] - 'a'].push(i);
            } else {
                for (int j = 0; j < 26; j++) {
                    if (!cnt[j].isEmpty()) {
                        arr[cnt[j].pop()] = '*';
                        break;
                    }
                }
            }
        }

        StringBuilder ans = new StringBuilder();
        for (char c : arr) {
            if (c != '*') {
                ans.append(c);
            }
        }
        return ans.toString();
    }
}
```

### 💡 Approach 2: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% beats ||😊easy to understand — [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2.java`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2.java)

#### 📝 Explanation

**🫅FOR CPP🫅**

**Intuition**

To handle the stars (`*`) in the string, we need to remove the **lexicographically smallest character** that appears **before** each star.
Our goal is to efficiently track the characters and their positions, and be able to find and remove the smallest character every time we encounter a `*`.

---
**Approach**

We use a **min-heap (priority queue)** to always access the lexicographically smallest character seen so far.
We also maintain a **hash map** from characters to a list of their positions in the original string to track the most recent indices of each character.

Additionally, we use a **boolean vector** to track whether a character should be included in the final result.

**Step-by-step**

1. Traverse the string from left to right.
2. If the current character is `*`:
   - Use the priority queue to get the **smallest character** added before.
   - Get the **last recorded index** of that character from the map.
   - Mark both the `*` and that character as **invalid** using the boolean vector.
3. If the character is not a `*`:
   - Push it into the priority queue.
   - Save its index in the map for future lookup.
4. After processing the entire string:
   - Construct the final result by **appending characters not marked invalid**.
---
**Complexity**

- **Time complexity**:
  $$O(n \log n)$$
  - Inserting and removing from the priority queue takes $$O(\log n)$$ per operation.
  - We traverse the string once — $$O(n)$$.

- **Space complexity**:
  $$O(n)$$
  - For the priority queue, map, and boolean array.
---
**🫅FOR JAVA🫅**

**Intuition**

To handle the stars (`*`) in the string, we need to remove the **lexicographically smallest character** that appears **before** each star.
We need a way to efficiently find and remove the smallest character at any point before a `*`.

---
**Approach**

We use a **min-heap (priority queue)** to always get the lexicographically smallest character seen so far.
We also use a **map** from characters to a list of their indices to track positions of characters.

A **boolean array** helps mark the characters that should be removed due to the `*` operations.

**Step-by-step**

1. Traverse the string from left to right.
2. If the current character is `*`:
   - Use the priority queue to get the **smallest character** inserted before.
   - Fetch the last recorded index of that character from the map.
   - Mark both the current star and that character as **removed** using the boolean array.
3. If it's a regular character:
   - Add it to the priority queue and map its index.
4. After processing the entire string, rebuild the result by appending only the characters not marked as removed.

---
**Complexity**

- **Time complexity**:
  $$O(n \log n)$$
  - Each priority queue operation is $$O(\log n)$$.
  - Linear pass over the string is $$O(n)$$.

- **Space complexity**:
  $$O(n)$$
  - For priority queue, map of character positions, and boolean array.

---
**🫅FOR PYTHON🫅**

**Intuition**

We need to remove the **lexicographically smallest character before each `*`** in the string.
To solve this efficiently:
- We need a way to **track and retrieve the smallest character** so far.
- We also need to **track its position** to remove it from the final result.

---
**Approach**

We use the following data structures:
- A **min-heap (`pq`)** to always access the smallest character.
- A **dictionary of deques (`m`)** to map each character to a list of its indices (to know where to remove it).
- A **boolean list (`keep`)** to track which characters to keep in the final string.

**Steps**

1. Iterate over the string:
   - If the current character is `*`:
     - Pop the smallest character from the heap.
     - Remove its last occurrence from the dictionary and mark both the current `*` and that character as removed in the `keep` list.
   - If it's not `*`:
     - Add the character to the min-heap.
     - Add its index to the corresponding deque in the map.
2. Build the final string using characters marked `True` in the `keep` list.

---
**Complexity**

- **Time complexity**:
  $$O(n \log n)$$
  - Each `heapq` operation is $$O(\log n)$$.
  - Looping over the string and building the result is $$O(n)$$.

- **Space complexity**:
  $$O(n)$$
  - For the heap, dictionary of indices, and the `keep` list.

---

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/solutions/6818352/)_

```java
import java.util.*;

public class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2 {
    public String clearStars(String s) {
        int n = s.length();
        PriorityQueue<Character> pq = new PriorityQueue<>();
        Map<Character, Deque<Integer>> map = new HashMap<>();
        boolean[] keep = new boolean[n];
        Arrays.fill(keep, true);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '*') {
                char smallest = pq.poll();
                int indexToRemove = map.get(smallest).removeLast();
                keep[i] = false;               // Remove '*'
                keep[indexToRemove] = false;   // Remove smallest char
            } else {
                pq.offer(c);
                map.putIfAbsent(c, new ArrayDeque<>());
                map.get(c).add(i);
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (keep[i]) {
                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }
}
```

### 💡 Approach 3: Using Min Heap |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3.java`](./Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3.java)

#### 📝 Explanation

**🚀 Using Min Heap**

- For those who are unaware with how priority queues / heaps work kindly check out this post : [All About Priority Queues.](https://leetcode.com/discuss/post/6533263/all-about-priority-queues-or-heaps-by-sa-3pd3/)
- For every `*` that we encounter in the string, we have to remove any **lexographically smallest non-star** character to its **left**.
- So for every non-star character, we can basically maintain a **pair min heap** which stores `[the char, its index]`.
- Later if we encounter a `*` while traversing through the string, then we can simply mark the **right-most non-star** character , which is also the **smallest character** so far as `true` in our unordered map (`mpp`).
- `True` means that we need to **delete** that character / **skip** it while building our result string.
- Lastly we just return our result string by skipping the deleted / `*` characters.
---
**🚶‍♂️ Example Walkthrough**

---
**🛠️ Implementation**

---
**💻 Optimized Implementation**

- This is basically the same idea as the above, just using a size 26 char array to reduce the time complexity.
- This helps reducing the runtime to a much lower value.

---

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-minimum-string-after-removing-stars/solutions/6818111/)_

```java
import java.util.*;

public class Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3 {
    public String clearStars(String s) {
        int n = s.length();
        PriorityQueue<int[]> minh = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });
        boolean[] deleted = new boolean[n];
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '*') {
                int[] top = minh.poll();
                deleted[-top[1]] = true;
            } else {
                minh.offer(new int[]{c, -i});
            }
        }
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (deleted[i] || s.charAt(i) == '*') continue;
            res.append(s.charAt(i));
        }
        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3170_lexicographically_minimum_string_after_removing_stars/java/Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach1Test.java)
- [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3170_lexicographically_minimum_string_after_removing_stars/java/Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach2Test.java)
- [`Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3170_lexicographically_minimum_string_after_removing_stars/java/Solution3170_LexicographicallyMinimumStringAfterRemovingStars_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
