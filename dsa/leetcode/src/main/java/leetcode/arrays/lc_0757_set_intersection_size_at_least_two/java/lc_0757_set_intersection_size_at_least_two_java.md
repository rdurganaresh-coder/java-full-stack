<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #757 — Set Intersection Size At Least Two

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#757** | 🔴 Hard | Array, Greedy, Sorting | [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach1.java`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach1.java) · [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach2.java`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach2.java) · [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach3.java`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach3.java) | [Open Problem](https://leetcode.com/problems/set-intersection-size-at-least-two/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `intervals` where `intervals[i] = [start_i, end_i]` represents all the integers from `start_i` to `end_i` inclusively.

A **containing set** is an array `nums` where each interval from `intervals` has **at least two** integers in `nums`.

  * For example, if `intervals = [[1,3], [3,7], [8,9]]`, then `[1,2,4,7,8,9]` and `[2,3,4,8,9]` are **containing sets**.



Return _the minimum possible size of a containing set_.

**Example 1:**
    
    
    **Input:** intervals = [[1,3],[3,7],[8,9]]
    **Output:** 5
    **Explanation:** let nums = [2, 3, 4, 8, 9].
    It can be shown that there cannot be any containing array of size 4.
    

**Example 2:**
    
    
    **Input:** intervals = [[1,3],[1,4],[2,5],[3,5]]
    **Output:** 3
    **Explanation:** let nums = [2, 3, 4].
    It can be shown that there cannot be any containing array of size 2.
    

**Example 3:**
    
    
    **Input:** intervals = [[1,2],[2,3],[2,4],[4,5]]
    **Output:** 5
    **Explanation:** let nums = [1, 2, 3, 4, 5].
    It can be shown that there cannot be any containing array of size 4.
    

**Constraints:**

  * `1 <= intervals.length <= 3000`
  * `intervals[i].length == 2`
  * `0 <= start_i < end_i <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach1.java`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have multiple intervals on a number line, and we need to choose the smallest set of numbers such that every interval contains at least two numbers from our set. The challenge is to pick numbers strategically to maximize coverage while minimizing the total count.

**Key Insight:** Instead of picking numbers randomly, we can use a greedy approach by always selecting the largest possible numbers from each interval. This way, we maximize the chance that these numbers will also cover future intervals.

---

The trick is to sort the intervals by their end point, and then for each interval, check how many numbers from our current set already fall into it. If we're missing numbers, we add the largest possible numbers from that interval - specifically `end-1` and `end`.

Why these particular numbers? Because they're the most likely to be useful for future intervals that end at or beyond our current position. It's like leaving the door open for the next guest - you want to position yourself in the most convenient spot for what's coming next.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Sort by end: already sorted as `[[1,3],[3,7],[8,9]]`
- Process [1,3]: current set has 0 numbers in [1,3] → add 2 and 3 → set = [2,3]
- Process [3,7]: current set has 1 number (3) in [3,7] → add 7 → set = [2,3,7]
- Process [8,9]: current set has 0 numbers in [8,9] → add 8 and 9 → set = [2,3,7,8,9]
- Total numbers: 5
- **Answer:** 5

**💠 **Example 2**

**Analysis:**
- Sort by end: `[[1,3],[1,4],[2,5],[3,5]]` (same order because ends are 3,4,5,5)
- Process [1,3]: 0 numbers → add 2,3 → set = [2,3]
- Process [1,4]: has 2 numbers (2,3) in [1,4] → skip
- Process [2,5]: has 2 numbers (2,3) in [2,5] → skip
- Process [3,5]: has 1 number (3) in [3,5] → add 5 → set = [2,3,5]
- Total numbers: 3
- **Answer:** 3

**💠 **Example 3**

**Analysis:**
- Sort by end: `[[1,2],[2,3],[2,4],[4,5]]`
- Process [1,2]: 0 numbers → add 1,2 → set = [1,2]
- Process [2,3]: has 1 number (2) in [2,3] → add 3 → set = [1,2,3]
- Process [2,4]: has 2 numbers (2,3) in [2,4] → skip
- Process [4,5]: has 0 numbers in [4,5] → add 4,5 → set = [1,2,3,4,5]
- Total numbers: 5
- **Answer:** 5

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SORTING THE INTERVALS</span>**

**What we are doing:**
- We sort the intervals primarily by their end point (`a[1]` and `b[1]`) in ascending order
- If two intervals have the same end point, we sort them by start point in descending order (`b[0] - a[0]`)

**Why this specific sorting:**
- Sorting by end point allows us to process intervals from left to right
- When ends are equal, putting intervals with larger starts first ensures we handle tighter intervals before wider ones
- This ordering maximizes our chances of reusing numbers across multiple intervals

---

**<span style="color:#1E90FF">STEP 2: INITIALIZATION</span>**

**What we are doing:**
- `nums` will store the actual numbers we choose for our containing set
- `cnt` will keep track of how many numbers we've added (we could also use `nums.size()` at the end)

**Why both?**
- We use `nums` to check coverage of future intervals
- We use `cnt` for the final return value
- Note: The list naturally stays sorted because we always add larger numbers

---

**<span style="color:#1E90FF">STEP 3: PROCESSING EACH INTERVAL</span>**

**What we are doing for each interval:**
- We extract the `start` and `end` of the current interval
- We initialize `count` to track how many numbers from our set fall into this interval
- We iterate backwards through `nums` (checking largest numbers first) to count coverage

**Why iterate backwards:**
- Since `nums` is naturally sorted (we always add larger numbers), checking from the end is more efficient
- We can break early once we find two numbers that cover the interval
- This avoids unnecessary checks on smaller numbers that are less likely to help

---

**<span style="color:#1E90FF">STEP 4: ADDING MISSING NUMBERS</span>**

**The core logic:**
- **If count == 0**: No numbers from our set cover this interval → we add the two largest numbers (`end-1` and `end`)
- **If count == 1**: One number already covers this interval → we add just the largest number (`end`)
- **If count == 2**: Interval already has sufficient coverage → we do nothing

**Why add the largest numbers:**
- By adding `end-1` and `end`, we choose numbers that are most likely to appear in future intervals
- Since we process intervals sorted by end, future intervals will have ends ≥ current end
- This greedy choice maximizes reuse across intervals

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/set-intersection-size-at-least-two/solutions/7362696/)_

```java
import java.util.*;

public class Solution0757_SetIntersectionSizeAtLeastTwo_Approach1 {
    List<Integer> nums = new ArrayList<>();
    int cnt = 0;
}
```

### 💡 Approach 2: ⚡BEATS 💯%⚡ ALL LANGUAGES C, C++, JAVA, PYTHON — [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach2.java`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach2.java)

```java
import java.util.*;

public class Solution0757_SetIntersectionSizeAtLeastTwo_Approach2 {
    public int intersectionSizeTwo(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> 
            a[1] == b[1] ? b[0] - a[0] : a[1] - b[1]
        );

        int ans = 0;
        int a = -1, b = -1;

        for (int[] it : intervals) {
            int l = it[0], r = it[1];

            if (l > b) {
                a = r - 1;
                b = r;
                ans += 2;
            } else if (l > a) {
                a = b;
                b = r;
                ans += 1;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# || — [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach3.java`](./Solution0757_SetIntersectionSizeAtLeastTwo_Approach3.java)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/set-intersection-size-at-least-two/solutions/7361588/)_

```java
import java.util.*;

public class Solution0757_SetIntersectionSizeAtLeastTwo_Approach3 {
    public int intersectionSizeTwo(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int prev1 = intervals[0][1] - 1;
        int prev2 = intervals[0][1];
        int count = 2;
        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end   = intervals[i][1];
            if (prev2 < start) {
                prev1 = end - 1;
                prev2 = end;
                count += 2;
            }
            else if (prev1 < start) {
                if (end == prev2) {
                    prev1 = end - 1;
                } else {
                    prev1 = end;
                }
                if (prev1 > prev2) {
                    int temp = prev1;
                    prev1 = prev2;
                    prev2 = temp;
                }
                count += 1;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0757_set_intersection_size_at_least_two/java/Solution0757_SetIntersectionSizeAtLeastTwo_Approach1Test.java)
- [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0757_set_intersection_size_at_least_two/java/Solution0757_SetIntersectionSizeAtLeastTwo_Approach2Test.java)
- [`Solution0757_SetIntersectionSizeAtLeastTwo_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0757_set_intersection_size_at_least_two/java/Solution0757_SetIntersectionSizeAtLeastTwo_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
