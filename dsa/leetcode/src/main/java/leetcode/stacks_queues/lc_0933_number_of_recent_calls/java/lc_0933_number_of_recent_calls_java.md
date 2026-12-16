<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #933 — Number of Recent Calls

### *Stacks & Queues · Design, Queue, Data Stream*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#933** | 🟢 Easy | Design, Queue, Data Stream | [`Solution0933_NumberOfRecentCalls_Approach1.java`](./Solution0933_NumberOfRecentCalls_Approach1.java) · [`Solution0933_NumberOfRecentCalls_Approach2.java`](./Solution0933_NumberOfRecentCalls_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-recent-calls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a `RecentCounter` class which counts the number of recent requests within a certain time frame.

Implement the `RecentCounter` class:

  * `RecentCounter()` Initializes the counter with zero recent requests.
  * `int ping(int t)` Adds a new request at time `t`, where `t` represents some time in milliseconds, and returns the number of requests that have happened in the inclusive range `[t - 3000, t]`, that is, the new request plus every earlier request that is no more than `3000` milliseconds older.



It is **guaranteed** that every call to `ping` uses a strictly larger value of `t` than the previous call.

**Example 1:**
    
    
    **Input**
    ["RecentCounter", "ping", "ping", "ping", "ping"]
    [[], [1], [100], [3001], [3002]]
    **Output**
    [null, 1, 2, 3, 3]
    
    **Explanation**
    RecentCounter recentCounter = new RecentCounter();
    recentCounter.ping(1);     // requests = [_1_], range is [-2999,1], return 1
    recentCounter.ping(100);   // requests = [_1_ , _100_], range is [-2900,100], return 2
    recentCounter.ping(3001);  // requests = [_1_ , _100_ , _3001_], range is [1,3001], return 3
    recentCounter.ping(3002);  // requests = [1, _100_ , _3001_ , _3002_], range is [2,3002], return 3
    

**Constraints:**

  * `1 <= t <= 10^9`
  * Each test case will call `ping` with **strictly increasing** values of `t`.
  * At most `10^4` calls will be made to `ping`.

---

## ☕ Java Solutions

### 💡 Approach 1: FIFO Queue Approach | Complete Guide | Multiple Languages | Beat 100% ✔️ — [`Solution0933_NumberOfRecentCalls_Approach1.java`](./Solution0933_NumberOfRecentCalls_Approach1.java)

#### 📝 Explanation

<!-- # RecentCounter Problem - Complete Explanation -->

**Intuition**

Think of this like a bouncer at a club who needs to keep track of how many people entered in the last 3 seconds. Every time someone new comes in, the bouncer:
1. Records the new person's entry time
2. Forgets about anyone who came more than 3 seconds ago
3. Counts how many people are currently "recent" (within the last 3 seconds)

The key insight is that we only care about requests within a sliding window of 3000 milliseconds. Since requests come in chronological order, we can use a queue (first-in-first-out) to efficiently maintain this window.

**Approach**

We'll use a **queue** to store timestamps of requests. Why is a queue perfect for this problem?
- Requests come in chronological order (newer timestamps are always larger)
- We need to remove old requests from the front
- We need to add new requests to the back
- Queue gives us $$O(1)$$ operations for both!

**Visual Flow of Operations**

**ASCII Flowchart**

**Visual Example Walkthrough**

Let's trace through the example step by step:

**Time Window Visualization**

**Complexity Analysis**

**Time Complexity: **$$O(1)$$ amortized**

- Adding to queue: $$O(1)$$
- Each element is added once and removed at most once
- Over $$n$$ operations, we do at most n additions and $$n$$ removals
- Total: $$O(n)$$ for n operations → $$O(1)$$ per operation on average

**Space Complexity: **$$O(W)$$** where $$W$$ is the window size**

- In worst case, all requests fall within the 3000ms window
- Maximum queue size = number of requests in 3000ms window
- For this problem: $$O(3000)$$ in the worst case if one request per millisecond

**Test Cases**

**Test Case 1: Given Example**

**Test Case 2: Rapid Fire Requests**

**Test Case 3: Large Time Gaps**

**Key Details**

**Why Queue is Perfect**

1. **FIFO Nature**: Older requests naturally move to the front
2. **Efficient Removal**: We only ever need to remove from the front
3. **Chronological Order**: Since requests come in order, queue maintains this naturally

**Alternative Approaches (and why they're worse)**

- **Vector/Array**: Removing from front is $$O(n)$$
- **Set/Map**: Overkill, we don't need sorting within the window
- **Circular Buffer**: More complex to implement, same complexity

<!-- ## Code Implementation

 -->

<!-- ### Key Code Insights:
- **Line 7**: We don't need a constructor since queue initializes empty by default
- **Line 10**: Always add first, then clean up - this ensures the new request is counted
- **Line 14**: The while loop is crucial - multiple old requests might need removal
- **Line 18**: Size gives us the count directly, no need for separate counter -->

<!-- The beauty of this solution is its simplicity - just 6 lines of actual logic that efficiently maintain a sliding time window! 🎉 -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-recent-calls/solutions/7175370/)_

```java
public class Solution0933_NumberOfRecentCalls_Approach1 {
    import java.util.*;
    
    class RecentCounter {
        Queue<Integer> q = new LinkedList<>();
        public RecentCounter() {}
        public int ping(int t) {
            q.offer(t);
            while (q.peek() < t - 3000) q.poll(); // clear old
            return q.size();
        }
    }
}
```

### 💡 Approach 2: Easy & Optimized Solution ✅| Sliding Window🚀| JAVA/C++/Python/JS | O(n) Time & O(n) Space — [`Solution0933_NumberOfRecentCalls_Approach2.java`](./Solution0933_NumberOfRecentCalls_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

At first, it may seem like we need to store all past calls and check which ones fall in the last 3000 milliseconds every time.

But we notice that older calls (outside the time window) are never useful again. So we only need to keep the **recent calls within the last 3000 ms**.

👉 This makes it a classic **sliding window problem**, best handled using a queue.

---

**⚙️ Approach**

* Use a queue to store timestamps of incoming calls.
* For every new call at time `t`:

  * Add `t` into the queue.
  * Remove all elements from the front of the queue that are **less than `t - 3000`**.
* The remaining elements in the queue represent all valid recent calls.
* Return the size of the queue.

👉 The queue always maintains a valid time window.

---

**⏱️ Complexity**

* **Time complexity:** O(n)
  (Each element is added and removed at most once)

* **Space complexity:** O(n)
  (Queue stores only recent valid calls)

_Explanation source: [original post](https://leetcode.com/problems/number-of-recent-calls/solutions/8347075/)_

```java
import java.util.*;

public class Solution0933_NumberOfRecentCalls_Approach2 {
    class RecentCounter {
    
        Queue<Integer> q = new LinkedList<>();
    
        public RecentCounter() {
            
        }
        
        public int ping(int t){
            q.add(t);
    
            while(!q.isEmpty() && q.peek() < t - 3000){
                q.poll();
            }
    
            return q.size();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0933_NumberOfRecentCalls_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0933_number_of_recent_calls/java/Solution0933_NumberOfRecentCalls_Approach1Test.java)
- [`Solution0933_NumberOfRecentCalls_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0933_number_of_recent_calls/java/Solution0933_NumberOfRecentCalls_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
