<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1353 — Maximum Number of Events That Can Be Attended

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1353** | 🟡 Medium | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1.java`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1.java) · [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2.java`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2.java) · [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3.java`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `events` where `events[i] = [startDay_i, endDay_i]`. Every event `i` starts at `startDay_i`_ and ends at `endDay_i`.

You can attend an event `i` at any day `d` where `startDay_i <= d <= endDay_i`. You can only attend one event at any time `d`.

Return _the maximum number of events you can attend_.

**Example 1:**

![](./images/lc_1353_maximum_number_of_events_that_can_be_attended_img1.png)
    
    
    **Input:** events = [[1,2],[2,3],[3,4]]
    **Output:** 3
    **Explanation:** You can attend all the three events.
    One way to attend them all is as shown.
    Attend the first event on day 1.
    Attend the second event on day 2.
    Attend the third event on day 3.
    

**Example 2:**
    
    
    **Input:** events= [[1,2],[2,3],[3,4],[1,2]]
    **Output:** 4
    

**Constraints:**

  * `1 <= events.length <= 10^5`
  * `events[i].length == 2`
  * `1 <= startDay_i <= endDay_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1.java`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1.java)

```java
import java.util.*;

public class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1 {

    public int maxEvents(int[][] events) {
        int n = events.length;
        int maxDay = 0;
        for (int[] event : events) {
            maxDay = Math.max(maxDay, event[1]);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Arrays.sort(events, (a, b) -> a[0] - b[0]);
        int ans = 0;
        for (int i = 1, j = 0; i <= maxDay; i++) {
            while (j < n && events[j][0] <= i) {
                pq.offer(events[j][1]);
                j++;
            }
            while (!pq.isEmpty() && pq.peek() < i) {
                pq.poll();
            }
            if (!pq.isEmpty()) {
                pq.poll();
                ans++;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 93.13% 🔥 | 🌟 O(N Log N) 🌟 | 🔥 Min Heap 🔥 — [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2.java`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2.java)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

Imagine **you're trying to attend** as many `events` as possible, but **each event only happens on a specific range of days** like from `day 1` to `day 3`. You can attend only one `event` per **day**. To get the most **events**, you want to always **pick the event that ends soonest**, so you don’t **miss out on it**. That’s because if **you skip an event that ends early**, you may not **get another chance later**, while **events with longer ranges can still be attended on future days**. So, for each day, we keep **track of which events are available and always attend the one that ends the earliest**.

**📜🔢 Approach**

`Step 1` **Sort the events list by start day so that we can process events in order of when they begin.**

`Step 2` **Create a min-heap (priority queue) to store end days of events that are currently active. This helps us quickly pick the event that ends the earliest.**

`Step 3` **Figure out the last possible day you might need to consider. This is the maximum of all end days in the input.**

`Step 4` **Loop over each day from 1 to last_day:**
- Add all `events` that `start` **today into** the `min-heap`.
- Remove from the `heap` any **events whose end day is before today — they’ve already expired**.
- If there’s at least **one event in the heap**
    - attend the **one with the earliest end day**.

`Step 5` **If all events are added and the heap is empty, break early to save time.**

`Step 6` **Return the total number of events attended.**

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Imagine **tum koshish kar rahe ho** jitne zyada `events` ho sake attend karne ki, lekin **har event sirf ek specific range of days** mein hota hai jaise `day 1` se `day 3` tak. Tum **har din sirf ek hi `event` attend** kar sakte ho. Zyada se zyada **events attend karne ke liye**, tumhe hamesha **wo event choose karna chahiye jo sabse jaldi khatam ho raha ho**, taki tum usse **miss na karo**. Kyunki agar **tumne ek aisa event skip kar diya jo jaldi end ho raha tha**, to tumhe **baad mein dobara mauka nahi milega**, jabki **jin events ka duration zyada hai unhe tum baad mein bhi attend kar sakte ho**. Isliye, har din hum **ye track rakhte hain ki kaunse events available hain aur hamesha us event ko attend karte hain jo sabse pehle khatam ho raha ho**.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Events list ko start day ke hisaab se sort karo taaki hum events ko unke shuru hone ke order mein process kar sakein.**

`Step 2` **Ek min-heap (priority queue) banao jo un events ke end days ko store kare jo currently active hain. Ye humein jaldi se wo event pick karne mein madad karta hai jo sabse pehle khatam ho raha hai.**

`Step 3` **Ye pata karo ki aakhri kaunsa din hai jisko consider karna padega. Ye input mein diye gaye sabhi end days ka maximum hoga.**

`Step 4` **Har din ke liye loop chalao, 1 se lekar last_day tak:**
- Saare `events` jo aaj `start` ho rahe hain unhe `min-heap` mein daal do.
- Heap se un `events` ko hata do **jin ka end day aaj se pehle tha — wo expire ho chuke hain**.
- Agar `heap` mein kam se kam **ek event hai**
    - to us event ko attend karo **jo sabse jaldi khatam ho raha ho**.

`Step 5` **Agar saare events add ho chuke hain aur heap bhi empty hai, to time bachane ke liye loop ko break kar do.**

`Step 6` **Total jitne events attend kiye gaye hain unka count return karo.**

**⏳📊 Complexity**

- **Time Complexity** : $$O(N * Log N)$$
- **Space Complexity** : $$O(N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/solutions/6929427/)_

```java
import java.util.*;

public class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2 
{
    public int maxEvents(int[][] events) 
    {
        // Step 1: Sort events by start day
        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));

        // Step 2: Min-heap for event end days
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); 
        
        int i = 0;
        int count = 0;
        int n = events.length;

        // Step 3: Find the last day to simulate
        int lastDay = 0;
        for (int[] e : events) 
        {
            lastDay = Math.max(lastDay, e[1]);
        }

        // Step 4: Simulate each day
        for (int day = 1; day <= lastDay; day++) 
        {
            // Step 4.1: Add all events starting today
            while (i < n && events[i][0] == day) 
            {
                minHeap.offer(events[i][1]);
                i++;
            }

            // Step 4.2: Remove expired events
            while (!minHeap.isEmpty() && minHeap.peek() < day) 
            {
                minHeap.poll();
            }

            // Step 4.3: Attend the event with earliest end
            if (!minHeap.isEmpty()) 
            {
                minHeap.poll();
                count++;
            }

            // Step 5: Break early if done
            if (i == n && minHeap.isEmpty())
            {
                break;
            } 
        }

        // Step 6: Return total attended events
        return count;
    }
}
```

### 💡 Approach 3: Disjoint Set || Greedy — [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3.java`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3.java)

#### 📝 Explanation

$\textbf{HOW TO SOLVE:}$
---
**Approach: Greedy + Union-Find (Disjoint Set)**

The solution uses a greedy strategy combined with a Disjoint Set (Union-Find) to track the next available day efficiently.

---

**Step-by-Step Explanation**

1. **Sort Events by End Day**

    - Prioritize events that end earlier to keep future days available for later events.

2. **Initialize Disjoint Set**

    - `nextDay[d]` keeps track of the next available day ≥ `d`.
    - Initialized so each day initially points to itself.

3. **Union-Find Search Function**

    - Finds the next available day ≥ `day`.
    - Uses path compression for efficiency.

4. **Attend Events Greedily**

    - For each event, try to attend it on the earliest available day within its interval.
    - After attending on day `d`, mark day `d` as unavailable by linking it to the next day.

5. **Return the Maximum Count**

---
**Time Complexity** $O(n \log n)$
**Space Complexity** $O(maxEnd)$

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended/solutions/6929189/)_

```java
import java.util.*;

public class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3 {
    int search(int[] nextDay, int day) {
        if (nextDay[day] != day) {
            nextDay[day] = search(nextDay, nextDay[day]);
        }
        return nextDay[day];
    }

    public int maxEvents(int[][] events) {
        Arrays.sort(events, (a, b) -> a[1] - b[1]);

        int[] nextDay = new int[events[events.length - 1][1] + 2];
        for (int d = 0; d < nextDay.length; d++) {
            nextDay[d] = d;
        }

        int count = 0;
        for (int[] evt : events) {
            int start = evt[0];
            int end = evt[1];
            int day = search(nextDay, start);
            if (day <= end) {
                count++;
                nextDay[day] = search(nextDay, day + 1);
            }
        }

        return count;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_1353_maximum_number_of_events_that_can_be_attended/java/Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1Test.java)
- [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_1353_maximum_number_of_events_that_can_be_attended/java/Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2Test.java)
- [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_1353_maximum_number_of_events_that_can_be_attended/java/Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
