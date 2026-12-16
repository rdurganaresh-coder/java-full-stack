[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1353 — Maximum Number of Events That Can Be Attended (Python)

## 📖 Problem Statement

You are given an array of `events` where `events[i] = [startDay_i, endDay_i]`. Every event `i` starts at `startDay_i`_ and ends at `endDay_i`.

You can attend an event `i` at any day `d` where `startDay_i <= d <= endDay_i`. You can only attend one event at any time `d`.

Return _the maximum number of events you can attend_.

**Example 1:**

![](../java/images/lc_1353_maximum_number_of_events_that_can_be_attended_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1_test.py`](../../../../../../test/python/heaps/lc_1353_maximum_number_of_events_that_can_be_attended/Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1_test.py) · [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2_test.py`](../../../../../../test/python/heaps/lc_1353_maximum_number_of_events_that_can_be_attended/Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1.py`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1.py)

```python
class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach1:
    def maxEvents(self, events: List[List[int]]) -> int:
        n = len(events)
        max_day = max(event[1] for event in events)
        events.sort()
        pq = []
        ans, j = 0, 0
        for i in range(1, max_day + 1):
            while j < n and events[j][0] <= i:
                heapq.heappush(pq, events[j][1])
                j += 1
            while pq and pq[0] < i:
                heapq.heappop(pq)
            if pq:
                heapq.heappop(pq)
                ans += 1

        return ans
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 Beats 93.13% 🔥 | 🌟 O(N Log N) 🌟 | 🔥 Min Heap 🔥 — [`Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2.py`](./Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2.py)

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

```python
import heapq

class Solution1353_MaximumNumberOfEventsThatCanBeAttended_Approach2:
    def maxEvents(self, events: list[list[int]]) -> int:
        # Step 1: Sort events by start day
        events.sort()

        # Step 2: Min-heap to track events by their end day
        min_heap = []  
        i = 0
        n = len(events)
        count = 0

        # Step 3: Determine the last day we need to simulate
        last_day = max(end for _, end in events)

        # Step 4: Simulate each day
        for day in range(1, last_day + 1):
            # Step 4.1: Add all events starting today to heap
            while i < n and events[i][0] == day:
                heapq.heappush(min_heap, events[i][1])
                i += 1

            # Step 4.2: Remove events that already ended
            while min_heap and min_heap[0] < day:
                heapq.heappop(min_heap)

            # Step 4.3: Attend the event that ends earliest
            if min_heap:
                heapq.heappop(min_heap)
                count += 1

            # Step 5: Break early if no events remain
            if i == n and not min_heap:
                break

        # Step 6: Return the number of events attended
        return count
```
