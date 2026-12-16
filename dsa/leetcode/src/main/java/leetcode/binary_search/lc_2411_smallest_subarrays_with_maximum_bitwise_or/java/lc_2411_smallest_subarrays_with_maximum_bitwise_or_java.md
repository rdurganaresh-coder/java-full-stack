<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2411 — Smallest Subarrays With Maximum Bitwise OR

### *Binary Search · Array, Binary Search, Bit Manipulation, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2411** | 🟡 Medium | Array, Binary Search, Bit Manipulation, Sliding Window | [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1.java`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1.java) · [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2.java`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2.java) · [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3.java`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-subarrays-with-maximum-bitwise-or/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of length `n`, consisting of non-negative integers. For each index `i` from `0` to `n - 1`, you must determine the size of the **minimum sized** non-empty subarray of `nums` starting at `i` (**inclusive**) that has the **maximum** possible **bitwise OR**.

  * In other words, let `B_ij` be the bitwise OR of the subarray `nums[i...j]`. You need to find the smallest subarray starting at `i`, such that bitwise OR of this subarray is equal to `max(B_ik)` where `i <= k <= n - 1`.



The bitwise OR of an array is the bitwise OR of all the numbers in it.

Return _an integer array_`answer` _of size_`n` _where_`answer[i]`_is the length of the**minimum** sized subarray starting at _`i` _with**maximum** bitwise OR._

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,0,2,1,3]
    **Output:** [3,3,2,2,1]
    **Explanation:**
    The maximum possible bitwise OR starting at any index is 3. 
    - Starting at index 0, the shortest subarray that yields it is [1,0,2].
    - Starting at index 1, the shortest subarray that yields the maximum bitwise OR is [0,2,1].
    - Starting at index 2, the shortest subarray that yields the maximum bitwise OR is [2,1].
    - Starting at index 3, the shortest subarray that yields the maximum bitwise OR is [1,3].
    - Starting at index 4, the shortest subarray that yields the maximum bitwise OR is [3].
    Therefore, we return [3,3,2,2,1]. 
    

**Example 2:**
    
    
    **Input:** nums = [1,2]
    **Output:** [2,1]
    **Explanation:** Starting at index 0, the shortest subarray that yields the maximum bitwise OR is of length 2.
    Starting at index 1, the shortest subarray that yields the maximum bitwise OR is of length 1.
    Therefore, we return [2,1].
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1.java`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1.java)

```java
import java.util.*;

public class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1 {

    public int[] smallestSubarrays(int[] nums) {
        int n = nums.length;
        int[] pos = new int[31];
        Arrays.fill(pos, -1);
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; --i) {
            int j = i;
            for (int bit = 0; bit < 31; ++bit) {
                if ((nums[i] & (1 << bit)) == 0) {
                    if (pos[bit] != -1) {
                        j = Math.max(j, pos[bit]);
                    }
                } else {
                    pos[bit] = i;
                }
            }
            ans[i] = j - i + 1;
        }
        return ans;
    }
}
```

### 💡 Approach 2: [ULTIMATE VISUAL ANALOGY] || Smallest Subarrays With Maximum Bitwise OR || BEATS 100% — [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2.java`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2.java)

#### 📝 Explanation

$\large{\text{SIMULATION:}}$

<details>
<summary>
<strong>[ SHOW INDIVIDUAL STEPS ]

</strong>
</summary>

---

We raise the ground at each $index$ to simulate floor levels.

- At each floor, a lamp is placed that illuminates the entire area.
- We aim to determine the maximum height the light reaches.
- In simple terms, we want to find: $\underline{\text{THE MAXIMUM HEIGHT OF THE CANOPY PLATFORM}}$ at each floor level.

---

---

</details>

---
> EDIT: OLD CODE REMOVED

$\large\text{STATE-DIFFUSSION-BASED APPROACH}:$

In this method, each new number updates and informs the $OR$ state of earlier subarrays.

It avoids bitwise bookkeeping by relying on the natural behavior of $OR$ accumulation.

---
**Time Complexity: $O(n)\sim~O(n^2) \{worst~case\}$**
**Space Complexity: $O(1)^*$**

---
<div align='left'>

_Explanation source: [original post](https://leetcode.com/problems/smallest-subarrays-with-maximum-bitwise-or/solutions/7017720/)_

```java
import java.util.*;

public class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2 {
    public int[] smallestSubarrays(int[] nums) {
        int len = nums.length;
        int[] res = new int[len];
        Arrays.fill(res, 1);
        for (int i = 0; i < len; i++) {
            int x = nums[i];
            res[i] = 1;
            int j = i - 1;
            while (j >= 0 && ( (nums[j] | x) != nums[j]) ) {
                res[j] = i - j + 1;
                nums[j] |= x;
                j--;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 93.24% 🔥 | 🌟 O(N) 🌟 | 🔥 BM + Greedy + SW 🔥 — [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3.java`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3.java)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

**Imagine each number in the array as a light bulb that turns on some specific** `bits` like switches labeled from `0` to `31`. For every **starting position in the array, we want the smallest possible group of numbers** a subarray that together turn on **all the bits** that can be turned on **from that position to the end of the array**. To do this, we go **backward through the array** from `right` to `left`, and for every `bit`, we remember the **latest position** where it was last turned on. Then, for each `index`, we find the **farthest position** we **need to go to collect all those important bits**, which tells us how **long** the smallest subarray should be. This way, **we make sure we’re not missing any "on" bits without going too far**.

**📜🔢 Approach**

`Step 1` **Understand the Goal**

- We **want to find, for each index** `i`
- The shortest **subarray starting** at `i`, such that its **bitwise OR gives the maximum OR possible from that point to the end**.

`Step 2` **Use a Helper Array for Bits**

- Create an array `latest[32]`
- To track the **latest position where each** bit from **bit** `0` to **bit** `31`
- i.e. `1` in the **binary form of any number**.
- Why `32`? Because integers are `32-bit` in most languages.
- Initialize all values of `latest` to `-1`.

`Step 3` **Traverse the Array from Right to Left**

- We go from the **last index to the first index**
- So we can **build up knowledge of all the bits needed from the end of the array toward the start**.

`Step 4` **Update the `latest` Array**

- For the current number at index `i`:
    - Check **which bits are** `set` i.e., `1` in that number using **bit shifting**.
    - For every `bit` that is **set**, update `latest[bit] = i` to **remember this position**.

`Step 5` **Find the Farthest Bit Needed**

- For all 32 bits:
    - If that bit has ever been seen i.e., `latest[bit] != -1`,
        - Then we **may need to include it in our subarray**.
    - So, take the maximum of all such `latest[bit]` **values to find the** farthest `index` we need to **go** to.

`Step 6` **Compute the Answer**

- Now that we know the **farthest** index `farthest`, the length of the **smallest subarray starting at** `i` is:
	- `farthest - i + 1`
- Store **this value in the** `result` array at position `i`.

`Step 7` **Return the Result Array**

- Once you’ve processed all **indices**, return the `result` array.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

**Maan lo ki array mein har number ek bulb ki tarah hai jo kuch specific** `bits` switches labeled from `0` to `31` **ko on karta hai**. Har **starting position ke liye, humein sabse chhota possible group of numbers chahiye** — ek subarray — jo milkar **un sabhi bits ko on kare** jo **us position se lekar array ke end tak on ho sakti hain**. Isko achieve karne ke liye, hum array ko **peeche se aage** traverse karte hain — yani `right` to `left`, aur har `bit` ke liye hum yaad rakhte hain **latest position** jahan wo bit last time on hui thi. Phir, har `index` ke liye hum dekhte hain **sabse door kaunsa index hai jahan tak jaana padega taaki sab important bits mil jaayein**, jo hume batata hai ki **smallest subarray ki length kya honi chahiye**. Is tarah, **hum ensure karte hain ki koi bhi "on" bit miss na ho aur hum unnecessary zyada door na jaayein**.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Understand the Goal**

- Hum **har index** `i` ke liye yeh find karna chahte hain:
- Sabse chhoti **subarray jo `i` se start ho**, jiska **bitwise OR maximum ho jo us point se array ke end tak ho sakta hai**.

`Step 2` **Use a Helper Array for Bits**

- Ek array banao `latest[32]`
- Jo track kare **latest position jahan har** bit (from **bit** `0` to **bit** `31`)
- i.e. `1` dikha ho **kisi number ke binary form mein**.
- Kyun `32`? Kyunki zyada languages mein integers `32-bit` hote hain.
- Sab values ko initially `-1` se fill karo.

`Step 3` **Traverse the Array from Right to Left**

- Hum array ko **last index se first index** tak traverse karte hain
- Taaki hum **end se start tak bits ka pura gyaan build kar sakein**.

`Step 4` **Update the `latest` Array**

- Current number at index `i` ke liye:
    - Dekho kaunse **bits `set` hain**, yani `1` hain using **bit shifting**.
    - Har `bit` jo **set hai**, uske liye `latest[bit] = i` karo taaki uski **position yaad rahe**.

`Step 5` **Find the Farthest Bit Needed**

- Saari 32 bits ke liye:
    - Agar wo bit kabhi dikhi ho i.e., `latest[bit] != -1`,
        - Toh hume **apni subarray mein usse include karna pad sakta hai**.
    - Aise sabhi `latest[bit]` values ka **maximum lo** taaki pata chale hume **sabse door kis index tak jaana hai**.

`Step 6` **Compute the Answer**

- Ab jab hume pata hai **farthest** index `farthest`, toh smallest subarray ki length hogi:
	- `farthest - i + 1`
- Is value ko `result` array mein index `i` par store karo.

`Step 7` **Return the Result Array**

- Jab saare **indices** process ho jaayein, toh `result` array return karo.

**⏳📊 Complexity**

- **Time Complexity** : $$O(N)$$
- **Space Complexity** : $$O(N)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/smallest-subarrays-with-maximum-bitwise-or/solutions/7017924/)_

```java
import java.util.*;

public class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3 
{
    public int[] smallestSubarrays(int[] nums) 
    {
        int n = nums.length;
        int[] result = new int[n];

        // Step 2: Initialize latest array to track last seen position of each bit
        int[] latest = new int[32];
        Arrays.fill(latest, -1);

        // Step 3: Traverse the array from right to left
        for (int i = n - 1; i >= 0; i--) 
        {
            int farthest = i;  // Default: subarray ends at i

            // Step 4: Update latest seen positions for bits set in nums[i]
            for (int b = 0; b < 32; b++) 
            {
                if (((nums[i] >> b) & 1) != 0) 
                {
                    latest[b] = i;
                }

                // Step 5: For each bit, if seen, update farthest position needed
                if (latest[b] != -1) 
                {
                    farthest = Math.max(farthest, latest[b]);
                }
            }

            // Step 6: Store the length of smallest subarray starting at i
            result[i] = farthest - i + 1;
        }

        // Step 7: Return the result array
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2411_smallest_subarrays_with_maximum_bitwise_or/java/Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1Test.java)
- [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2411_smallest_subarrays_with_maximum_bitwise_or/java/Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2Test.java)
- [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2411_smallest_subarrays_with_maximum_bitwise_or/java/Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
