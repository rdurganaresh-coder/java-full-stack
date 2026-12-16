[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3321 — Find X-Sum of All K-Long Subarrays II (Python)

## 📖 Problem Statement

You are given an array `nums` of `n` integers and two integers `k` and `x`.

The **x-sum** of an array is calculated by the following procedure:

  * Count the occurrences of all elements in the array.
  * Keep only the occurrences of the top `x` most frequent elements. If two elements have the same number of occurrences, the element with the **bigger** value is considered more frequent.
  * Calculate the sum of the resulting array.



**Note** that if an array has less than `x` distinct elements, its **x-sum** is the sum of the array.

Return an integer array `answer` of length `n - k + 1` where `answer[i]` is the **x-sum** of the subarray `nums[i..i + k - 1]`.

**Example 1:**

**Input:** nums = [1,1,2,2,3,4,2,3], k = 6, x = 2

**Output:** [6,10,12]

**Explanation:**

  * For subarray `[1, 1, 2, 2, 3, 4]`, only elements 1 and 2 will be kept in the resulting array. Hence, `answer[0] = 1 + 1 + 2 + 2`.
  * For subarray `[1, 2, 2, 3, 4, 2]`, only elements 2 and 4 will be kept in the resulting array. Hence, `answer[1] = 2 + 2 + 2 + 4`. Note that 4 is kept in the array since it is bigger than 3 and 1 which occur the same number of times.
  * For subarray `[2, 2, 3, 4, 2, 3]`, only elements 2 and 3 are kept in the resulting array. Hence, `answer[2] = 2 + 2 + 2 + 3 + 3`.



**Example 2:**

**Input:** nums = [3,8,7,8,7,5], k = 2, x = 2

**Output:** [11,15,15,15,12]

**Explanation:**

Since `k == x`, `answer[i]` is equal to the sum of the subarray `nums[i..i + k - 1]`.

**Constraints:**

  * `nums.length == n`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= x <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1_test.py`](../../../../../../test/python/heaps/lc_3321_find_x_sum_of_all_k_long_subarrays_ii/Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1_test.py) · [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2_test.py`](../../../../../../test/python/heaps/lc_3321_find_x_sum_of_all_k_long_subarrays_ii/Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2_test.py) · [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3_test.py`](../../../../../../test/python/heaps/lc_3321_find_x_sum_of_all_k_long_subarrays_ii/Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1.py`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1.py)

```python
class Helper:
    def __init__(self, x):
        self.x = x
        self.result = 0
        self.large = SortedList()
        self.small = SortedList()
        self.occ = defaultdict(int)

    def insert(self, num):
        if self.occ[num] > 0:
            self.internal_remove((self.occ[num], num))
        self.occ[num] += 1
        self.internal_insert((self.occ[num], num))

    def remove(self, num):
        self.internal_remove((self.occ[num], num))
        self.occ[num] -= 1
        if self.occ[num] > 0:
            self.internal_insert((self.occ[num], num))

    def get(self):
        return self.result

    def internal_insert(self, p):
        if len(self.large) < self.x or p > self.large[0]:
            self.result += p[0] * p[1]
            self.large.add(p)
            if len(self.large) > self.x:
                to_remove = self.large[0]
                self.result -= to_remove[0] * to_remove[1]
                self.large.remove(to_remove)
                self.small.add(to_remove)
        else:
            self.small.add(p)

    def internal_remove(self, p):
        if p >= self.large[0]:
            self.result -= p[0] * p[1]
            self.large.remove(p)
            if self.small:
                to_add = self.small[-1]
                self.result += to_add[0] * to_add[1]
                self.small.remove(to_add)
                self.large.add(to_add)
        else:
            self.small.remove(p)


class Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1:
    def findXSum(self, nums, k, x):
        helper = Helper(x)
        ans = []

        for i in range(len(nums)):
            helper.insert(nums[i])
            if i >= k:
                helper.remove(nums[i - k])
            if i >= k - 1:
                ans.append(helper.get())

        return ans
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 BEATS 95.24% 🔥 | 🌟 SLIDING WINDOW 🌟 — [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2.py`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

The **key** intuition **behind this problem is to maintain a dynamic view of the most** frequent `elements` as we **slide a window of size** `k` across the `array`. For each window, the `x-sum` depends not just on **element values but also on how frequently they occur**, with ties broken by the larger `element` value. Instead of recomputing **frequencies** and **sorting** from scratch for every window which would be too slow we maintain running **frequency** counts and two balanced structures: one for the top `x` most frequent elements `topX` and another for the rest. As the **window slides, we increment the frequency of the new element entering the window and decrement the frequency of the one leaving**, adjusting their positions between `topX` and the remaining set accordingly. This **ensures that at any moment**, `topX` always contains the most relevant elements that contribute to the current `x-sum`. By updating the total `sum` incrementally whenever elements **shift between the two sets**, we efficiently preserve the correct sum in `O(log k)` time per step. This approach smartly blends the efficiency of **sliding-window techniques with frequency-based ordering, allowing the algorithm to handle large inputs while maintaining accuracy in dynamic frequency ranking**.

**📜🔢 Approach**

`Step 1` **Initialize structures**
- Create freq `map`: `value -> count`
- **Create two ordered sets**
    - `topX`
    - `rest`
- Define `sumTop = 0` to hold **contribution** of `topX`.
- Let `ans` be an array of length `n - k + 1`.

`Step 2` **Define ordering / comparator**

- **Priority = higher frequency first** on tie, larger value **first**.
- For languages with **ascending-ordered sets**, implement comparator as (`freq[a], a`) ascending so:
	- `topX.first() = worst in topX`
	- `rest.last() = best candidate in rest`

`Step 3` **Remove-before-update rule**
- Before changing `freq[val]`, remove `val` from whichever set contains it `topX` | `rest`.
- If removed from `topX`,
    - subtract `freq_old * val` from `sumTop`.
- Then update `freq[val]` and reinsert usually into `rest` and `rebalance`.

`Step 4` **Rebalance routine**
- While `topX.size() < min(x, distinct_count)` and `rest` not `empty`:
    - Move `best = rest.last() → rest.remove(best)`
    - `topX.add(best)`
    - `sumTop += freq[best] * best`.
- While `topX.size() > x`:
    - Move `worst = topX.first()` → `topX.remove(worst)`
    - `rest.add(worst)` sumTop -= freq[worst] * worst.
	- While `topX` and `rest` not empty:
	    - Let `worstTop = topX.first()`
	    - `bestRest = rest.last()`.
	- If `freq[bestRest] > freq[worstTop]` OR `freq equal AND bestRest > worstTop`:
	    - Swap them and update `sumTop += freq[bestRest] * bestRest - freq[worstTop] * worstTop`.
	- Else `break`.

`Step 5` **Add incoming element**
- If `freq[v] > 0`:
	- Remove `v` from its current `set`
	- `freq[v] = freq.get(v, 0) + 1.`
- Insert `v` into **rest**.
- Call `rebalance()`.

`Step 6` **Remove outgoing element when sliding**
- Remove `u` from its **current** `set`.
- If `freq[u] == 1` then
    - remove `u` from `freq`.
- Else
    - `freq[u] = freq[u] - 1`
    - **insert** `u` into **rest**.
- Call `rebalance().`

`Step 7` **Main sliding-window loop**
- For `i` from `0` to `n - 1`:
	- Perform **Add** for `nums[i]`.
	- If `i >= k`:
	    - perform **Remove for** `nums[i - k]`.
	- If `i >= k - 1`:
	    - `ans[i - k + 1] = sumTop`.

`Step 8` **Edge cases**
- If **distinct elements** in `window < x`,
    - `topX` holds all **distinct elements**, algorithm still works.
- Always obey **remove-before-update to keep ordered sets consistent with** `freq`.

`Step 9` **Return result**
- Return `ans`, array of `x-sums` for each **k-length window**.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

Is problem ke peeche ka **main intuition** yeh hai ki hume ek **dynamic view maintain** karna hai un `elements` ka jo sabse zyada frequently appear ho rahe hain, jab hum ek **window of size** `k` ko `array` ke across slide karte hain. Har window ke liye, `x-sum` sirf **element values** par nahi balki unki **frequency** par bhi depend karta hai, aur agar tie ho jaaye toh bada `element` zyada priority rakhta hai. Har window ke liye **frequency** aur **sorting** ko scratch se compute karna bahut slow hota, isliye hum running **frequency counts** aur do balanced structures maintain karte hain ek top `x` most frequent elements ke liye `topX` aur doosra baaki elements ke liye. Jab **window slides**, hum naye element ke enter hone par uski **frequency** badhate hain aur jo element window se nikalta hai uski **frequency** kam karte hain, aur accordingly unhe `topX` aur remaining set ke beech adjust karte hain. Isse yeh **ensure** hota hai ki har moment par `topX` mein wahi elements rahein jo current `x-sum` mein contribute kar rahe hain. Jab bhi elements dono sets ke beech **shift** hote hain, hum total `sum` ko **incrementally update** karte hain, jisse correct sum `O(log k)` time mein efficiently maintain hota rahe. Yeh approach smartly **sliding-window techniques** aur **frequency-based ordering** ka combination use karti hai, jisse algorithm bade inputs ko bhi handle kar sakta hai aur **frequency ranking** mein accuracy banaye rakhta hai.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Structures Initialize Karo**
- Ek freq `map` banao: `value -> count`
- **Do ordered sets banao**
    - `topX`
    - `rest`
- Ek variable `sumTop = 0` rakho jo **topX ka total contribution** store karega.
- Ek array `ans` banao jiska size `n - k + 1` hoga.

`Step 2` **Ordering / Comparator Define Karo**
- **Priority** aise define karo: pehle higher frequency, aur agar tie ho toh bada value **pehle**.
- Agar language mein **ascending-ordered set** use hota hai, toh comparator aise implement karo: (`freq[a]`, `a`) ascending order mein jisse:
	- `topX.first()` = topX ka sabse **worst element**
	- `rest.last()` = rest ka **best candidate**

`Step 3` **Remove-before-update Rule**
- Jab bhi `freq[val]` badalna ho, usse pehle `val` ko uske current set (`topX` ya `rest`) se **remove** karo.
- Agar `val` ko `topX` se remove kar rahe ho:
    - toh `sumTop` me se `freq_old * val` **subtract** karo.
- Phir `freq[val]` update karo aur `val` ko `rest` me reinsert karo.
- Uske baad `rebalance()` call karo.

`Step 4` **Rebalance Routine**
- Jab tak `topX.size() < min(x, distinct_count)` aur `rest` empty na ho:
    - `best = rest.last()` lo → `rest.remove(best)`
    - `topX.add(best)` karo
    - `sumTop += freq[best] * best`
- Agar `topX.size() > x` ho:
    - `worst = topX.first()` lo → `topX.remove(worst)`
    - `rest.add(worst)`
    - `sumTop -= freq[worst] * worst`
- Phir jab tak `topX` aur `rest` dono empty na ho:
    - `worstTop = topX.first()`
    - `bestRest = rest.last()`
    - Agar `freq[bestRest] > freq[worstTop]` **ya** (`freq equal aur bestRest > worstTop`):
        - Dono ko swap karo aur `sumTop` update karo:
          `sumTop += freq[bestRest] * bestRest - freq[worstTop] * worstTop`
    - Nahi toh `break`.

`Step 5` **Incoming Element Add Karo**
- Agar `freq[v] > 0` ho:
	- Pehle `v` ko uske current `set` se remove karo.
- Phir `freq[v] = freq.get(v, 0) + 1` update karo.
- `v` ko **rest** me insert karo.
- `rebalance()` call karo.

`Step 6` **Outgoing Element Remove Jab Window Slide Kare**
- `u` ko uske current `set` se remove karo.
- Agar `freq[u] == 1` hai:
    - toh `u` ko `freq` se completely remove karo.
- Warna:
    - `freq[u] = freq[u] - 1`
    - aur `u` ko **rest** me insert karo.
- `rebalance()` call karo.

`Step 7` **Main Sliding-Window Loop**
- For `i` in `0` se `n - 1` tak:
	- **Add** perform karo `nums[i]` ke liye.
	- Agar `i >= k`:
	    - **Remove** karo `nums[i - k]` ko.
	- Agar `i >= k - 1`:
	    - `ans[i - k + 1] = sumTop` store karo.

`Step 8` **Edge Cases Handle Karo**
- Agar `window` me **distinct elements < x** hain:
    - Toh `topX` me saare distinct elements rahenge, algorithm sahi kaam karega.
- Hamesha **remove-before-update** rule follow karo taaki ordered sets aur `freq` consistent rahein.

`Step 9` **Final Result Return Karo**
- `ans` array return karo, jisme har `k-length window` ka `x-sum` hoga.

**⏳📊 Complexity**

- **Time Complexity** : $$O(N * X * Log(N))$$
- **Space Complexity** : $$O(N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-ii/solutions/7327592/)_

```python
from sortedcontainers import SortedList
from collections import defaultdict

class Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2:
    def findXSum(self, nums, k, x):
        n = len(nums)
        freq = defaultdict(int)
        ans = []

        # Step 1: Initialize structures
        def key(val):
            return (freq[val], val)

        topX = SortedList(key=key)
        rest = SortedList(key=key)
        sumTop = 0

        # Step 2: Ordering / comparator defined via key above

        def rebalance():
            nonlocal sumTop
            # Step 4
            while len(topX) < min(x, len(freq)) and rest:
                best = rest.pop(-1)
                topX.add(best)
                sumTop += freq[best] * best
            while len(topX) > x:
                worst = topX.pop(0)
                sumTop -= freq[worst] * worst
                rest.add(worst)
            while topX and rest:
                worstTop = topX[0]
                bestRest = rest[-1]
                if (freq[bestRest] > freq[worstTop] or
                   (freq[bestRest] == freq[worstTop] and bestRest > worstTop)):
                    topX.remove(worstTop)
                    rest.remove(bestRest)
                    topX.add(bestRest)
                    rest.add(worstTop)
                    sumTop += freq[bestRest] * bestRest - freq[worstTop] * worstTop
                else:
                    break

        # Step 3, 5, 6 and Step 7: Main sliding-window loop
        for i, v in enumerate(nums):
            # Remove-before-update for incoming
            if freq[v] > 0:
                if v in topX:
                    topX.remove(v)
                    sumTop -= freq[v] * v
                else:
                    rest.remove(v)
            # Update freq and insert
            freq[v] += 1
            rest.add(v)
            rebalance()

            if i >= k:
                u = nums[i - k]
                # Remove outgoing
                if u in topX:
                    topX.remove(u)
                    sumTop -= freq[u] * u
                else:
                    rest.remove(u)
                if freq[u] == 1:
                    del freq[u]
                else:
                    freq[u] -= 1
                    rest.add(u)
                rebalance()

            if i >= k - 1:
                ans.append(sumTop)

        # Step 9: Return result
        return ans
```

### 🐍 Python 3: Sliding Window + Balanced Sets | [Python / C++] — [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3.py`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3.py)

#### 📝 Explanation

**Problem Recap**

You’re given:

* An integer array `nums`
* Two integers `k` (window size) and `x` (number of top frequent elements)

For every subarray of size `k`, we must:

1. Count how many times each number appears.
2. Keep **only** the `x` most frequent elements.

   * If two elements have the same frequency, prefer the **larger** value.
3. Compute the **sum of all occurrences** of these `x` elements.

Return an array `answer` such that `answer[i]` is the x-sum of `nums[i..i+k-1]`.

**Example**

**Input:**
`nums = [1,1,2,2,3,4,2,3], k = 6, x = 2`

**Output:**
`[6, 10, 12]`

**Explanation:**

* Subarray `[1,1,2,2,3,4]` → keep 1 & 2 → sum = `1+1+2+2 = 6`
* Subarray `[1,2,2,3,4,2]` → keep 2 & 4 → sum = `2+2+2+4 = 10`
* Subarray `[2,2,3,4,2,3]` → keep 2 & 3 → sum = `2+2+2+3+3 = 12`

**Naive Approach (Brute Force)**

For each window:

1. Use a `Counter` to count frequencies.
2. Sort by `(frequency desc, value desc)`.
3. Take the top `x` elements.
4. Sum all occurrences of those elements in the window.

**Complexity**

* Sorting for every window → `O((n - k + 1) * k log k)`
* Works for small arrays but **too slow** for `n = 10⁵`.

---

**Optimized Idea**

> ### (Sliding Window + Ordered Structures)

Instead of recomputing from scratch:

* Use a **sliding window** to move one step at a time.
* Maintain:

  * `freq` = frequency of each number in the current window.
  * Two ordered sets:

    * `top`: top `x` most frequent elements.
    * `rest`: the remaining ones.
  * `top_sum`: running sum of all occurrences of elements in `top`.

When the window slides:

* One element goes out, another comes in.
* We update `freq`, and rebalance which elements belong to `top` vs `rest`.
* `top_sum` is adjusted *incrementally*, so we never recompute from scratch.

**Intuition**

We always want `top` to contain the `x` elements that are:

* Most frequent, and
* Highest in value when frequencies tie.

We can store tuples `(freq, value)` inside a balanced structure (`SortedList` from `sortedcontainers`), since it automatically keeps order.

By maintaining this invariant as the window slides, we get a **fully dynamic** and **efficient** solution.

---

**Time Complexity**

* Each add/remove → `O(log n)` due to `SortedList`
* Each balance step keeps total reordering small

**Overall**:
> ## **O(n log n)**

   Handles up to `n = 10⁵` smoothly
**Space Complexity**

freq map → stores at most n distinct elements → O(n)

top + rest multisets together store all current window elements (up to k) → O(k), bounded by O(n) in worst case.

>  ### O(n)

**Takeaways**

* This problem tests **frequency ranking + sliding window maintenance**.
* Direct sorting kills performance so incremental rebalancing saves time.
* `SortedList` or balanced trees are perfect for maintaining ordered top elements efficiently.

---

_Explanation source: [original post](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-ii/solutions/7327313/)_

```python
class Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3:
    def findXSum(self, nums, k, x):
        freq = Counter()
        top = SortedList()
        rest = SortedList()
        top_sum = 0
        ans = []

        def balance():# keeps top and rest balanced
            nonlocal top_sum
            while len(top) < x and rest:
                f, v = rest.pop()
                top.add((f, v))
                top_sum += f * v
            while len(top) > x:
                f, v = top.pop(0)
                top_sum -= f * v
                rest.add((f, v))
            while rest and top and rest[-1] > top[0]:
                f1, v1 = rest.pop()
                f2, v2 = top.pop(0)
                top_sum += f1 * v1 - f2 * v2
                top.add((f1, v1))
                rest.add((f2, v2))

        def add(num):
            nonlocal top_sum
            old = (freq[num], num)
            if old in top:
                top.remove(old)
                top_sum -= old[0] * old[1]
            elif old in rest:
                rest.remove(old)
            freq[num] += 1
            new = (freq[num], num)
            rest.add(new)
            balance()

        def remove(num):
            nonlocal top_sum
            old = (freq[num], num)
            if old in top:
                top.remove(old)
                top_sum -= old[0] * old[1]
            else:
                rest.remove(old)
            freq[num] -= 1
            if freq[num] > 0:
                rest.add((freq[num], num))
            else:
                del freq[num]
            balance()

        for i in range(k):# initial window
            add(nums[i])
        ans.append(top_sum)

        for i in range(k, len(nums)):# slide the window
            remove(nums[i - k])
            add(nums[i])
            ans.append(top_sum)

        return ans
```
