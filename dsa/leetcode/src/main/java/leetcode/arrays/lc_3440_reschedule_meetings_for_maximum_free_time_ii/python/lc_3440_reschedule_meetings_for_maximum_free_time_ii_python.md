[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3440 — Reschedule Meetings for Maximum Free Time II (Python)

## 📖 Problem Statement

You are given an integer `eventTime` denoting the duration of an event. You are also given two integer arrays `startTime` and `endTime`, each of length `n`.

These represent the start and end times of `n` **non-overlapping** meetings that occur during the event between time `t = 0` and time `t = eventTime`, where the `i^th` meeting occurs during the time `[startTime[i], endTime[i]].`

You can reschedule **at most** one meeting by moving its start time while maintaining the **same duration** , such that the meetings remain non-overlapping, to **maximize** the **longest** _continuous period of free time_ during the event.

Return the **maximum** amount of free time possible after rearranging the meetings.

**Note** that the meetings can **not** be rescheduled to a time outside the event and they should remain non-overlapping.

**Note:** _In this version_ , it is **valid** for the relative ordering of the meetings to change after rescheduling one meeting.

**Example 1:**

**Input:** eventTime = 5, startTime = [1,3], endTime = [2,5]

**Output:** 2

**Explanation:**

![](../java/images/lc_3440_reschedule_meetings_for_maximum_free_time_ii_img1.png)

Reschedule the meeting at `[1, 2]` to `[2, 3]`, leaving no meetings during the time `[0, 2]`.

**Example 2:**

**Input:** eventTime = 10, startTime = [0,7,9], endTime = [1,8,10]

**Output:** 7

**Explanation:**

![](../java/images/lc_3440_reschedule_meetings_for_maximum_free_time_ii_img2.png)

Reschedule the meeting at `[0, 1]` to `[8, 9]`, leaving no meetings during the time `[0, 7]`.

**Example 3:**

**Input:** eventTime = 10, startTime = [0,3,7,9], endTime = [1,4,8,10]

**Output:** 6

**Explanation:**

**![](../java/images/lc_3440_reschedule_meetings_for_maximum_free_time_ii_img3.png)**

Reschedule the meeting at `[3, 4]` to `[8, 9]`, leaving no meetings during the time `[1, 7]`.

**Example 4:**

**Input:** eventTime = 5, startTime = [0,1,2,3,4], endTime = [1,2,3,4,5]

**Output:** 0

**Explanation:**

There is no time during the event not occupied by meetings.

**Constraints:**

  * `1 <= eventTime <= 10^9`
  * `n == startTime.length == endTime.length`
  * `2 <= n <= 10^5`
  * `0 <= startTime[i] < endTime[i] <= eventTime`
  * `endTime[i] <= startTime[i + 1]` where `i` lies in the range `[0, n - 2]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1_test.py`](../../../../../../test/python/arrays/lc_3440_reschedule_meetings_for_maximum_free_time_ii/Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1_test.py) · [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2_test.py`](../../../../../../test/python/arrays/lc_3440_reschedule_meetings_for_maximum_free_time_ii/Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2_test.py) · [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3_test.py`](../../../../../../test/python/arrays/lc_3440_reschedule_meetings_for_maximum_free_time_ii/Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1.py`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1.py)

```python
class Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach1:
    def maxFreeTime(
        self, eventTime: int, startTime: list[int], endTime: list[int]
    ) -> int:
        n = len(startTime)
        q = [False] * n
        t1 = 0
        t2 = 0
        for i in range(n):
            if endTime[i] - startTime[i] <= t1:
                q[i] = True
            t1 = max(t1, startTime[i] - (0 if i == 0 else endTime[i - 1]))

            if endTime[n - i - 1] - startTime[n - i - 1] <= t2:
                q[n - i - 1] = True
            t2 = max(
                t2,
                (eventTime if i == 0 else startTime[n - i])
                - endTime[n - i - 1],
            )

        res = 0
        for i in range(n):
            left = 0 if i == 0 else endTime[i - 1]
            right = eventTime if i == n - 1 else startTime[i + 1]
            if q[i]:
                res = max(res, right - left)
            else:
                res = max(res, right - left - (endTime[i] - startTime[i]))
        return res
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🌟 O(N * Log N) 🌟 | 🔥 Greedy + Sorting + Pre-Suff 🔥 — [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2.py`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

Imagine **you have a full day from** time `0` to `eventTime` and **several meetings scheduled during that day**, each with a `start` and `end` time. The time between meetings **when you're not in any meeting** is your **free time**. First, we calculate all these free **slots or gaps** — before the **first meeting, between meetings, and after the last one**. Now, what if you were allowed to reschedule one meeting and place it **somewhere else** — **into a different, bigger free gap?** That could potentially free up the `time` where the meeting originally was, **creating a longer stretch of uninterrupted free time. So, for each meeting, we try removing it and calculate how much free time would be created** by combining the `time` **before** and **after** it, and then check if we **could fit that meeting elsewhere**. We keep track of the best possible scenario, either by just using the **biggest existing gap or by reshuffling a meeting for maximum gain**. This way, we find the **maximum free time you could have during the day, even after optimizing by moving one meeting**.

**📜🔢 Approach**

`Step 1` **Represent the meetings as intervals**

- Combine `startTime[i]` and `endTime[i]` into a list of `[start, end]`.
- Example `startTime = [2, 5]`, `endTime = [4, 7]`
- intervals = `[[2,4], [5,7]]`

`Step 2` **Sort all meetings by their start time**

- This makes **sure we go through meetings in time order**.
- Why? Because we want to **calculate** gaps **between** meetings easily.

`Step 3` **Calculate free time (gaps)**

- Gaps are time **before the first meeting**, **between meetings**, and **after the last meeting**:
    - **First gap:** `intervals[0][0]`
    - **Between meetings:** `interval[i][start] - interval[i-1][end]`
    - **Last gap:** `eventTime - lastMeetingEnd`
- Store **all these gaps in a list called** `gaps[]`
- **Edge Case:**
    - If all meetings are **back-to-back**
        -  gaps can be **zero**.
    - If there's only **one meeting**
        -  you’ll only get two gaps : **before** and **after**.

`Step 4` **Precompute maximum gaps before and after each meeting**

- Create two arrays:
    - `maxBefore[i]`: largest gap **before** the `i-th` meeting
    - `maxAfter[i]`: largest gap **after** the `i-th` meeting
- Why? To know where we could possibly **reschedule** a meeting.

`Step 5` **Try removing each meeting and check the gain**

- For each meeting `i`:
    - **Remove the meeting**.
    - Combine the gaps **before** and **after** it.
    - Try to **fit the meeting** into the **best other gap**
    - `maxBefore` or `maxAfter`.
        - If it **fits**,
            - you **get back both original gaps** **plus** the meeting time.
        - If it **doesn’t fit**,
            -  you can **only use the combined gap as free time**.
    - Keep track of the **maximum free time** possible.
- **Edge Cases:**
    - **First meeting:** has no `left` **gap before** it.
    - **Last meeting:** has no `right` **gap after** it.
    - **Only one meeting:** just calculate **gaps** `before` and `after`.

`Step 6` **Also consider no rescheduling**

- Maybe the biggest **free time is just one large existing gap**.
- Compare all `gaps[]` **directly and store** the `max`.

`Step 7` **Return the maximum free time**

- This is the **largest stretch of time you can be completely free**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Imagine **tumhare paas ek poora din hai** time `0` se lekar `eventTime` tak, aur **us din ke andar kuch meetings already scheduled hain, har** ek ka `start` aur `end` time diya gaya hai. Meetings ke beech ka jo samay hai jab tum kisi meeting mein nahi ho — woh tumhara **free time** hai. Sabse pehle hum ye free **slots ya gaps** nikalte hain — pehli meeting se pehle, **do meetings ke beech mein, aur aakhri meeting ke baad.Ab socho agar tumhe ek meeting ko reschedule karne** **ki permission mil jaye**, aur use **kisi aur badi free gap** mein shift kar sako — to isse jo jagah chhuti, wo ek **lambe continuous free time** mein badal sakti hai. Isliye, har meeting ke liye, hum use hata kar dekhte hain ki uske **pehle aur baad** ka time milakar kitna free time ban raha hai, aur fir dekhte hain kya hum us meeting ko **kisi aur badi gap mein fit** kar sakte hain. Hum har possible scenario ko track karte hain — ya to jo **biggest existing gap** hai use use karke, ya fir **kisi meeting ko reshuffle karke maximum benefit** nikalke. Aise hum find karte hain ki **maximum free time** tumhe din ke andar mil sakta hai, **chahe ek meeting ko shift karke optimize kyu na karna pade**.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Meetings ko intervals ke form mein represent karo**

- **Combine** `startTime[i]` aur `endTime[i]` ko `[start, end]` format mein.
- Example `startTime = [2, 5]`, `endTime = [4, 7]`
- **intervals** : `[[2,4], [5,7]]`

`Step 2` **Sabhi meetings ko unke start time ke hisaab se sort karo**

- Ye ensure karta hai ki **hum meetings ko time order mein process karein**.
- Kyun? Kyunki hume **meetings ke beech ke gaps calculate** karne hote hain easily.

`Step 3` **Free time (gaps) calculate karo**

- Gaps ka matlab hai time **pehli meeting se pehle**, **meetings ke beech mein**, aur **aakhri meeting ke baad**:
    - **First gap:** `intervals[0][0]`
    - **Between meetings:** `interval[i][start] - interval[i-1][end]`
    - **Last gap:** `eventTime - lastMeetingEnd`
- Ye sab gaps ek list `gaps[]` mein store karo
- **Edge Case:**
    - Agar sab meetings **back-to-back hain**
        - to gaps **zero** ho sakte hain.
    - Agar sirf **ek hi meeting** hai
        - to sirf do gaps milenge: **pehle** aur **baad mein**.

`Step 4` **Maximum gaps ko precompute karo har meeting ke liye**

- **Do arrays banao**:
    - `maxBefore[i]`: sabse **bada gap** jo `i-th` meeting se **pehle** aata hai
    - `maxAfter[i]`: sabse **bada gap** jo `i-th` meeting ke **baad** aata hai
- Kyun? Taaki **hum check kar sakein** ki koi meeting ko **kahin aur reschedule** kiya ja sakta hai ya nahi.

`Step 5` **Har meeting ko remove karke check karo kya gain milta hai**

- Har meeting `i` ke liye:
    - **Us meeting ko temporarily hata do.**
    - Uske **pehle aur baad** ke gaps ko combine karo.
    - Try karo meeting ko **kisi aur best gap** mein fit karna
    - Use karo `maxBefore` ya `maxAfter`.
        - Agar wo **fit ho jaye**,
            - to tumhe **original dono gaps wapas milte hain** **plus** meeting ka time bhi.
        - Agar wo **fit nahi hoti**,
            - to tum sirf **combined gap ko hi free time** maan sakte ho.
    - Har baar check karo ki **maximum free time** kya ban sakta hai.
- **Edge Cases:**
    - **Pehli meeting:** uske paas `left` side pe **koi gap nahi** hota.
    - **Aakhri meeting:** uske baad koi `right` **gap nahi** hota.
    - **Agar sirf ek hi meeting hai:** to bas **pehle aur baad** ke gap calculate karo.

`Step 6` **Ye bhi consider karo ki koi rescheduling na ho**

- Ho sakta hai ki sabse bada **free time already kisi ek gap mein ho**.
- Saare `gaps[]` ko directly compare karo aur `max` store karo.

`Step 7` **Maximum free time return karo**

- Ye hoga **sabse lamba time jisme tum completely free ho sakte ho**.

**⏳📊 Complexity**

- **Time Complexity** : $$O(N * Log N)$$
- **Space Complexity** : $$O(N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-ii/solutions/6941114/)_

```python
class Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach2:
    def maxFreeTime(self, eventTime: int, startTime: List[int], endTime: List[int]) -> int:
        n = len(startTime)

        # Step 1: Combine start and end times into intervals
        intervals = sorted(zip(startTime, endTime))

        # Step 2: Sort intervals by start time (already done in one line above)

        # Step 3: Calculate free time gaps
        gaps = [intervals[0][0]]  # before the first meeting
        for i in range(1, n):
            gaps.append(intervals[i][0] - intervals[i - 1][1])  # between meetings
        gaps.append(eventTime - intervals[-1][1])  # after the last meeting

        # Step 4: Precompute max gaps before and after each meeting
        maxBefore = [0] * (n + 2)
        maxAfter = [0] * (n + 2)
        for i in range(1, n + 1):
            maxBefore[i] = max(maxBefore[i - 1], gaps[i - 1])
        for i in range(n, 0, -1):
            maxAfter[i] = max(maxAfter[i + 1], gaps[i])

        maxFree = 0

        # Step 5: Try removing each meeting and calculate impact
        for i in range(n):
            duration = intervals[i][1] - intervals[i][0]
            leftGap = gaps[i]
            rightGap = gaps[i + 1]
            combinedGap = leftGap + rightGap

            bestGap = max(maxBefore[i] if i > 0 else 0,
                          maxAfter[i + 2] if i < n - 1 else 0)

            if duration <= bestGap:
                maxFree = max(maxFree, combinedGap + duration)
            else:
                maxFree = max(maxFree, combinedGap)

        # Step 6: Consider largest original gap without rescheduling
        for gap in gaps:
            maxFree = max(maxFree, gap)

        # Step 7: Return the result
        return maxFree
```

### 🐍 Python 3: Solution OF THE Day 695/695 testcases passed — [`Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3.py`](./Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/reschedule-meetings-for-maximum-free-time-ii/solutions/6941118/)_

```python
class Solution3440_RescheduleMeetingsForMaximumFreeTimeIi_Approach3:
    def maxFreeTime(self, eventTime: int, startTime: List[int], endTime: List[int]) -> int:
        size = len(startTime)
        gapsArr,left = [],0
        for i in range(size):
            gap = startTime[i] - left
            gapsArr.append(gap)
            left = endTime[i]
        gapsArr.append(eventTime - endTime[-1])
        maxGapPrefix,maxGapSuffix = [0 for i in range(size)],[0 for i in range(size)]
        maxGapPrefix[0] = gapsArr[0]
        maxGapSuffix[size-1] = gapsArr[-1]

        # calculate left right max
        for i in range(1,size):
            maxGapPrefix[i]= max(maxGapPrefix[i-1],gapsArr[i])
        for i in range(size-1,0,-1):
            maxGapSuffix[i-1]= max(maxGapSuffix[i],gapsArr[i])

        ans = 0
        for i in range(size):
            curr = gapsArr[i]+gapsArr[i+1]
            barSize = endTime[i] - startTime[i]
            isValid = False
            if(i-1 >= 0):
                isValid = isValid or maxGapPrefix[i-1] >= barSize
            if(i+1 < size):
                isValid = isValid or maxGapSuffix[i+1] >= barSize
            if(isValid):
                curr += barSize
            ans = max(ans, curr)
        return ans
```
