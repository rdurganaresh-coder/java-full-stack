<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2528 — Maximize the Minimum Powered City

### *Stacks & Queues · Array, Binary Search, Greedy, Queue, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2528** | 🔴 Hard | Array, Binary Search, Greedy, Queue, Sliding Window, Prefix Sum | [`Solution2528_MaximizeTheMinimumPoweredCity_Approach1.java`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach1.java) · [`Solution2528_MaximizeTheMinimumPoweredCity_Approach2.java`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach2.java) · [`Solution2528_MaximizeTheMinimumPoweredCity_Approach3.java`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-the-minimum-powered-city/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `stations` of length `n`, where `stations[i]` represents the number of power stations in the `i^th` city.

Each power station can provide power to every city in a fixed **range**. In other words, if the range is denoted by `r`, then a power station at city `i` can provide power to all cities `j` such that `|i - j| <= r` and `0 <= i, j <= n - 1`.

  * Note that `|x|` denotes **absolute** value. For example, `|7 - 5| = 2` and `|3 - 10| = 7`.



The **power** of a city is the total number of power stations it is being provided power from.

The government has sanctioned building `k` more power stations, each of which can be built in any city, and have the same range as the pre-existing ones.

Given the two integers `r` and `k`, return _the**maximum possible minimum power** of a city, if the additional power stations are built optimally._

**Note** that you can build the `k` power stations in multiple cities.

**Example 1:**
    
    
    **Input:** stations = [1,2,4,5,0], r = 1, k = 2
    **Output:** 5
    **Explanation:** 
    One of the optimal ways is to install both the power stations at city 1. 
    So stations will become [1,4,4,5,0].
    - City 0 is provided by 1 + 4 = 5 power stations.
    - City 1 is provided by 1 + 4 + 4 = 9 power stations.
    - City 2 is provided by 4 + 4 + 5 = 13 power stations.
    - City 3 is provided by 5 + 4 = 9 power stations.
    - City 4 is provided by 5 + 0 = 5 power stations.
    So the minimum power of a city is 5.
    Since it is not possible to obtain a larger power, we return 5.
    

**Example 2:**
    
    
    **Input:** stations = [4,4,4,4], r = 0, k = 3
    **Output:** 4
    **Explanation:** 
    It can be proved that we cannot make the minimum power of a city greater than 4.
    

**Constraints:**

  * `n == stations.length`
  * `1 <= n <= 10^5`
  * `0 <= stations[i] <= 10^5`
  * `0 <= r <= n - 1`
  * `0 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2528_MaximizeTheMinimumPoweredCity_Approach1.java`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach1.java)

```java
import java.util.*;

public class Solution2528_MaximizeTheMinimumPoweredCity_Approach1 {

    public long maxPower(int[] stations, int r, int k) {
        int n = stations.length;
        long[] cnt = new long[n + 1];

        for (int i = 0; i < n; i++) {
            int left = Math.max(0, i - r);
            int right = Math.min(n, i + r + 1);
            cnt[left] += stations[i];
            cnt[right] -= stations[i];
        }

        long lo = Arrays.stream(stations).min().getAsInt();
        long hi = Arrays.stream(stations).asLongStream().sum() + k;
        long res = 0;

        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            if (check(cnt, mid, r, k)) {
                res = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return res;
    }

    private boolean check(long[] cnt, long val, int r, int k) {
        int n = cnt.length - 1;
        long[] diff = cnt.clone();
        long sum = 0;
        long remaining = k;

        for (int i = 0; i < n; i++) {
            sum += diff[i];
            if (sum < val) {
                long add = val - sum;
                if (remaining < add) {
                    return false;
                }
                remaining -= add;
                int end = Math.min(n, i + 2 * r + 1);
                diff[end] -= add;
                sum += add;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: ||💯ALL LANGUAGE SOLUTIONS💯||⚡️0MS⚡️||🚀BEAT 100%🚀||💯ALL IN ONE💯|| — [`Solution2528_MaximizeTheMinimumPoweredCity_Approach2.java`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach2.java)

```java
import java.util.*;

public class Solution2528_MaximizeTheMinimumPoweredCity_Approach2 {
    public long maxPower(int[] stations, int r, long k) {
        int n = stations.length;
        long[] power = new long[n];
        long window = 0;
        int windowSize = 2 * r + 1;
        for (int j = 0; j <= Math.min(n - 1, r); j++) window += stations[j];
        for (int i = 0; i < n; i++) {
            power[i] = window;
            int removeIdx = i - r;
            if (removeIdx >= 0) window -= stations[removeIdx];
            int addIdx = i + r + 1;
            if (addIdx < n) window += stations[addIdx];
        }
        long low = 0;
        long high = Arrays.stream(power).max().orElse(0L) + k;
        long best = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (canReach(power, r, k, mid)) {
                best = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return best;
    }
    private boolean canReach(long[] power, int r, long k, long target) {
        int n = power.length;
        long used = 0L;
        long[] diff = new long[n + 1];
        long curAdd = 0L;

        for (int i = 0; i < n; i++) {
            curAdd += diff[i];
            long total = power[i] + curAdd;
            if (total < target) {
                long need = target - total;
                used += need;
                if (used > k) return false;
                curAdd += need;
                int end = Math.min(n, i + 2 * r + 1);
                diff[end] -= need;
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution2528_MaximizeTheMinimumPoweredCity_Approach3.java`](./Solution2528_MaximizeTheMinimumPoweredCity_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have a row of cities, each with some existing power stations. Each power station can provide electricity not only to its own city but also to neighboring cities within a certain radius `r`. We're given `k` additional power stations to build anywhere we want, and our goal is to maximize the minimum power level across all cities.

**Key Insight:** Instead of guessing where to place the stations, we use binary search to find the maximum achievable minimum power level, then verify if we can reach that level with our available stations.

---

We combine three powerful techniques: prefix sums for efficiency, binary search for the answer, and a greedy sliding window for placement.

> We're trying to find the highest number `X` such that we can make every city have at least `X` power by adding at most `k` stations. Instead of brute force, we use binary search to narrow down `X` and verify each candidate efficiently.

When a city needs more power, we add stations as far to the right as possible while still helping the current city. This way, each new station benefits the maximum number of cities.

> Think of it like this: if you're walking through the cities from left to right and find one that's struggling, you call for help from the farthest position that can still reach back to help. This ensures your limited resources help as many cities as possible.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Initial city powers: [3,7,11,9,5] (each city gets power from itself + neighbors within radius 1)
- Minimum power is 3 (city 0)
- After adding 2 stations at city 1: new stations = [1,4,4,5,0]
- New powers: [5,9,13,9,5] → minimum becomes 5
- **Answer:** 5

**💠 **Example 2**

**Analysis:**
- With r=0, each station only powers its own city
- Initial powers: [4,4,4,4] → minimum is 4
- We can boost some cities higher but cannot raise the minimum above 4 with only 3 additional stations
- **Answer:** 4

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: COMPUTING INITIAL POWER WITH PREFIX SUMS</span>**

**Building prefix sums:** We create an array where each position `prefix[i+1]` contains the sum of the first `i` elements. This lets us quickly calculate the sum of any subarray later.

**Calculating initial power for each city:** For city `i`, we calculate how many stations are within its influence range `[i-r, i+r]`. Using prefix sums, we get this in $$O(1)$$ time instead of $$O(r)$$.

**What this means:** Each city's starting power is the total number of stations that can reach it, considering the radius `r` and array boundaries.

---

**<span style="color:#1E90FF">STEP 2: BINARY SEARCH FOR THE ANSWER</span>**

**Setting search bounds:** We search from 0 to a very large number `(10^15)` to cover all possible answers. The actual maximum can't exceed the total of all existing stations plus all new stations.

**Binary search logic:** We're looking for the highest number where `canAchieve()` returns true. The mid calculation uses `(right - left + 1) / 2` to avoid infinite loops and ensure we find the maximum.

**The intuition:** Like guessing a number between 1 and 100 - each guess tells us whether to go higher or lower, and we converge to the exact answer efficiently.

---

**<span style="color:#1E90FF">STEP 3: VERIFYING IF A TARGET IS ACHIEVABLE</span>**

**Initializing tracking variables:**
- `add[i]` records how many stations we add at city `i`
- `currAdd` tracks how many added stations are currently affecting the city we're examining
- `used` counts total additional stations deployed

**Removing expired influence:** When we move to city `i`, stations added at city `i-r-1` no longer affect the current city (they're too far left). We subtract their influence from our running total.

**Think of it like:** As you walk through the cities, help that was provided from behind eventually becomes too far away to matter.

---

**Checking for deficit and resources:** If the current city doesn't meet the target power, calculate how many additional stations we need. If we don't have enough stations left, this target is impossible.

---

**Strategic station placement:** When a city needs help, we add stations at the farthest position (`i + r`) that can still help the current city. This greedy approach ensures each new station helps the maximum number of future cities.

**Why this works:** By placing stations as far right as possible while still helping the current needy city, we make them available to help more cities down the line.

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

_Explanation source: [original post](https://leetcode.com/problems/maximize-the-minimum-powered-city/solutions/7332771/)_

```java
import java.util.*;

public class Solution2528_MaximizeTheMinimumPoweredCity_Approach3 {
    public long maxPower(int[] stations, int r, int k) {
        int n = stations.length;
        
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stations[i];
        }
        
        long[] power = new long[n];
        for (int i = 0; i < n; i++) {
            int left = Math.max(0, i - r);
            int right = Math.min(n - 1, i + r);
            power[i] = prefix[right + 1] - prefix[left];
        }
        
        long left = 0, right = (long) 1e15;
        
        while (left < right) {
            long mid = left + (right - left + 1) / 2;
            
            if (canAchieve(power, r, k, mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        
        return left;
    }
    
    private boolean canAchieve(long[] power, int r, int k, long target) {
        int n = power.length;
        long[] add = new long[n];
        long currAdd = 0;
        long used = 0;
        
        for (int i = 0; i < n; i++) {
            if (i > r) {
                currAdd -= add[i - r - 1];
            }
            
            if (power[i] + currAdd < target) {
                long need = target - power[i] - currAdd;
                if (need > k - used) return false;
                
                int pos = Math.min(n - 1, i + r);
                add[pos] += need;
                currAdd += need;
                used += need;
            }
        }
        
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2528_MaximizeTheMinimumPoweredCity_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2528_maximize_the_minimum_powered_city/java/Solution2528_MaximizeTheMinimumPoweredCity_Approach1Test.java)
- [`Solution2528_MaximizeTheMinimumPoweredCity_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2528_maximize_the_minimum_powered_city/java/Solution2528_MaximizeTheMinimumPoweredCity_Approach2Test.java)
- [`Solution2528_MaximizeTheMinimumPoweredCity_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2528_maximize_the_minimum_powered_city/java/Solution2528_MaximizeTheMinimumPoweredCity_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
