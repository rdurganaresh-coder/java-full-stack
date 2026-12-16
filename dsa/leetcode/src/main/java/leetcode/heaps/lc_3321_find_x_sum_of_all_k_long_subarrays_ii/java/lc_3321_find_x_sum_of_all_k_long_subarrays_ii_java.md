<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3321 — Find X-Sum of All K-Long Subarrays II

### *Heaps & Priority Queues · Array, Hash Table, Sliding Window, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3321** | 🔴 Hard | Array, Hash Table, Sliding Window, Heap (Priority Queue) | [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1.java`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1.java) · [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2.java`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2.java) · [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3.java`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1.java`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1.java)

```java
import java.util.*;

class Helper {

    private int x;
    private long result;
    private TreeSet<Pair> large, small;
    private Map<Integer, Integer> occ;

    private static class Pair implements Comparable<Pair> {

        int first;
        int second;

        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }

        @Override
        public int compareTo(Pair other) {
            if (this.first != other.first) {
                return Integer.compare(this.first, other.first);
            }
            return Integer.compare(this.second, other.second);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Pair pair = (Pair) obj;
            return first == pair.first && second == pair.second;
        }

        @Override
        public int hashCode() {
            return Objects.hash(first, second);
        }
    }

    public Helper(int x) {
        this.x = x;
        this.result = 0;
        this.large = new TreeSet<>();
        this.small = new TreeSet<>();
        this.occ = new HashMap<>();
    }

    public void insert(int num) {
        if (occ.containsKey(num) && occ.get(num) > 0) {
            internalRemove(new Pair(occ.get(num), num));
        }
        occ.put(num, occ.getOrDefault(num, 0) + 1);
        internalInsert(new Pair(occ.get(num), num));
    }

    public void remove(int num) {
        internalRemove(new Pair(occ.get(num), num));
        occ.put(num, occ.get(num) - 1);
        if (occ.get(num) > 0) {
            internalInsert(new Pair(occ.get(num), num));
        }
    }

    public long get() {
        return result;
    }

    private void internalInsert(Pair p) {
        if (large.size() < x || p.compareTo(large.first()) > 0) {
            result += (long) p.first * p.second;
            large.add(p);
            if (large.size() > x) {
                Pair toRemove = large.first();
                result -= (long) toRemove.first * toRemove.second;
                large.remove(toRemove);
                small.add(toRemove);
            }
        } else {
            small.add(p);
        }
    }

    private void internalRemove(Pair p) {
        if (p.compareTo(large.first()) >= 0) {
            result -= (long) p.first * p.second;
            large.remove(p);
            if (!small.isEmpty()) {
                Pair toAdd = small.last();
                result += (long) toAdd.first * toAdd.second;
                small.remove(toAdd);
                large.add(toAdd);
            }
        } else {
            small.remove(p);
        }
    }
}

public class Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1 {

    public long[] findXSum(int[] nums, int k, int x) {
        Helper helper = new Helper(x);
        List<Long> ans = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            helper.insert(nums[i]);
            if (i >= k) {
                helper.remove(nums[i - k]);
            }
            if (i >= k - 1) {
                ans.add(helper.get());
            }
        }

        return ans.stream().mapToLong(Long::longValue).toArray();
    }
}
```

### 💡 Approach 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥 BEATS 95.24% 🔥 | 🌟 SLIDING WINDOW 🌟 — [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2.java`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2.java)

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

```java
import java.util.*;

public class Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2 
{
    public long[] findXSum(int[] nums, int k, int x) 
    {
        int n = nums.length;
        long[] ans = new long[n - k + 1];

        // Step 1: Initialize structures
        HashMap<Integer, Integer> freq = new HashMap<>();
        Comparator<Integer> cmp = (a, b) -> {
            int fa = freq.getOrDefault(a, 0), fb = freq.getOrDefault(b, 0);
            if (fa != fb) return Integer.compare(fa, fb);
            return Integer.compare(a, b);
        };

        TreeSet<Integer> topX = new TreeSet<>(cmp);
        TreeSet<Integer> rest = new TreeSet<>(cmp);
        long sumTop = 0L;

        // Step 2: Define ordering / comparator
        // (Defined above in cmp)

        for (int i = 0; i < n; i++) 
        {
            int v = nums[i];

            // Step 3: Remove-before-update rule (for incoming element)
            int old = freq.getOrDefault(v, 0);
            if (old > 0) 
            {
                if (topX.remove(v)) 
                {
                    sumTop -= (long) old * v;
                } 
                else 
                {
                    rest.remove(v);
                }
            }

            // Update frequency for v
            freq.put(v, old + 1);
            // Insert into rest
            rest.add(v);

            // Step 4: Rebalance routine
            sumTop = rebalance(topX, rest, freq, x, sumTop);

            // Step 5 & 6: Add incoming and Remove outgoing if needed
            if (i >= k) 
            {
                int u = nums[i - k];
                int oldU = freq.get(u);

                if (topX.remove(u)) 
                {
                    sumTop -= (long) oldU * u;
                } 
                else 
                {
                    rest.remove(u);
                }

                if (oldU == 1) 
                {
                    freq.remove(u);
                } 
                else 
                {
                    freq.put(u, oldU - 1);
                    rest.add(u);
                }

                sumTop = rebalance(topX, rest, freq, x, sumTop);
            }

            // Step 7: Main sliding-window loop – record result
            if (i >= k - 1) 
            {
                ans[i - k + 1] = sumTop;
            }
        }

        // Step 9: Return result
        return ans;
    }

    public long rebalance(TreeSet<Integer> topX, TreeSet<Integer> rest, Map<Integer,Integer> freq, int x, long sumTop) 
    {
        // Step 4 logic inline
        while (topX.size() < x && !rest.isEmpty()) 
        {
            int best = rest.last();
            rest.remove(best);
            topX.add(best);
            sumTop += (long) freq.get(best) * best;
        }

        while (topX.size() > x) 
        {
            int worst = topX.first();
            topX.remove(worst);
            rest.add(worst);
            sumTop -= (long) freq.get(worst) * worst;
        }

        while (!topX.isEmpty() && !rest.isEmpty()) 
        {
            int worstTop = topX.first();
            int bestRest = rest.last();
            int fw = freq.get(worstTop), fr = freq.get(bestRest);

            if (fr > fw || (fr == fw && bestRest > worstTop)) 
            {
                topX.remove(worstTop);
                rest.remove(bestRest);
                topX.add(bestRest);
                rest.add(worstTop);
                sumTop += (long) fr * bestRest - (long) fw * worstTop;
            } 
            else 
            {
                break;
            }
        }
        
        return sumTop;
    }
}
```

### 💡 Approach 3: 🌟 198ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3.java`](./Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. Slide a fixed window of length `k`.
2. Track counts in a hashmap `cnt`.
3. Maintain two ordered containers:

   * `TOP`: a set (or heap) of size ≤ `x`, ordered by (freq desc, value desc).
   * `REST`: all other elements with the same ordering.
4. Keep `topSum = Σ value*freq` over `TOP`.
5. For each step:

   * **Add right element**: remove its old `(f,v)` from its container, set `f+1`, put in `TOP`, trim `TOP` to size `x` (demote smallest if needed).
   * **Remove left element**: remove its old `(f,v)`, set `f-1`. If `f>0`, put in `REST`. If `TOP` has room, promote the best from `REST`.
   * Record `topSum`.

---

_Explanation source: [original post](https://leetcode.com/problems/find-x-sum-of-all-k-long-subarrays-ii/solutions/7327432/)_

```java
import java.util.*;

public class Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3 {
    private static final class Pair {
        final int f, v;
        Pair(int f, int v){ this.f = f; this.v = v; }
        @Override public boolean equals(Object o){
            if (this == o) return true;
            if (!(o instanceof Pair)) return false;
            Pair p = (Pair)o; return f == p.f && v == p.v;
        }
        @Override public int hashCode(){ return Objects.hash(f, v); }
    }
    private static final Comparator<Pair> DESC = (a, b) -> {
        if (a.f != b.f) return Integer.compare(b.f, a.f);
        return Integer.compare(b.v, a.v);
    };

    private Map<Integer,Integer> cnt;
    private TreeSet<Pair> top, rest;
    private long topSum;

    private void pull(int v, int f){
        Pair key = new Pair(f, v);
        if (top.remove(key)) {
            topSum -= 1L * f * v;
        } else {
            rest.remove(key);
        }
    }
    private void pushToTop(int v, int f){
        top.add(new Pair(f, v));
        topSum += 1L * f * v;
    }
    private void insertVal(int v, int x){
        int f = cnt.getOrDefault(v, 0);
        if (f > 0) pull(v, f);
        f += 1;
        cnt.put(v, f);
        pushToTop(v, f);
        if (top.size() > x){
            Pair worst = top.last();
            top.remove(worst);
            topSum -= 1L * worst.f * worst.v;
            rest.add(worst);
        }
    }
    private void eraseVal(int v, int x){
        Integer F = cnt.get(v);
        if (F == null || F == 0) return;
        int f = F;
        pull(v, f);
        f -= 1;
        if (f == 0) cnt.remove(v);
        else {
            cnt.put(v, f);
            rest.add(new Pair(f, v));
        }
        if (top.size() < x && !rest.isEmpty()){
            Pair best = rest.first();
            rest.remove(best);
            top.add(best);
            topSum += 1L * best.f * best.v;
        }
    }

    public long[] findXSum(int[] nums, int k, int x) {
        int n = nums.length;
        long[] ans = new long[n - k + 1];
        cnt = new HashMap<>(Math.max(16, n * 2));
        top = new TreeSet<>(DESC);
        rest = new TreeSet<>(DESC);
        topSum = 0;

        for (int i = 0; i < k; ++i) insertVal(nums[i], x);
        ans[0] = topSum;
        for (int i = k; i < n; ++i){
            eraseVal(nums[i - k], x);
            insertVal(nums[i], x);
            ans[i - k + 1] = topSum;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_3321_find_x_sum_of_all_k_long_subarrays_ii/java/Solution3321_FindXSumOfAllKLongSubarraysIi_Approach1Test.java)
- [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_3321_find_x_sum_of_all_k_long_subarrays_ii/java/Solution3321_FindXSumOfAllKLongSubarraysIi_Approach2Test.java)
- [`Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_3321_find_x_sum_of_all_k_long_subarrays_ii/java/Solution3321_FindXSumOfAllKLongSubarraysIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
