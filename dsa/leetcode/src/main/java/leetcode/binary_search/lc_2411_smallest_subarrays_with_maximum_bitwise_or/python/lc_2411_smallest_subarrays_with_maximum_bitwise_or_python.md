[← Back to Binary Search](../../README.md)

# 🧩 #2411 — Smallest Subarrays With Maximum Bitwise OR (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2411_smallest_subarrays_with_maximum_bitwise_or/Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1_test.py) · [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2411_smallest_subarrays_with_maximum_bitwise_or/Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2_test.py) · [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2411_smallest_subarrays_with_maximum_bitwise_or/Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1.py`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1.py)

```python
class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach1:
    def smallestSubarrays(self, nums: List[int]) -> List[int]:
        n = len(nums)
        pos = [-1] * 31
        ans = [0] * n
        for i in range(n - 1, -1, -1):
            j = i
            for bit in range(31):
                if (nums[i] & (1 << bit)) == 0:
                    if pos[bit] != -1:
                        j = max(j, pos[bit])
                else:
                    pos[bit] = i
            ans[i] = j - i + 1
        return ans
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 93.24% 🔥 | 🌟 O(N) 🌟 | 🔥 BM + Greedy + SW 🔥 — [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2.py`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2.py)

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

```python
class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach2:
    def smallestSubarrays(self, nums: List[int]) -> List[int]:
        n = len(nums)
        result = [0] * n

        # Step 2: Initialize latest array to track last seen position of each bit
        latest = [-1] * 32

        # Step 3: Traverse the array from right to left
        for i in range(n - 1, -1, -1):
            farthest = i  # Default: subarray ends at i

            # Step 4: Update latest seen positions for bits set in nums[i]
            for b in range(32):
                if (nums[i] >> b) & 1:
                    latest[b] = i

                # Step 5: For each bit, if seen, update farthest position needed
                if latest[b] != -1:
                    farthest = max(farthest, latest[b])

            # Step 6: Store the length of smallest subarray starting at i
            result[i] = farthest - i + 1

        # Step 7: Return the result array
        return result
```

### 🐍 Python 3: Ultimate Dry Run Explanation Sliding Window + Suffix OR , NO GPT || Very Easy Code — [`Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3.py`](./Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3.py)

#### 📝 Explanation

**Video Explanation**

[ Video is in Hindi, But English Audio available in setting in few hours ]

**Lecture Notes & Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

>
<details>
<summary><b>Question Explanation + Brute</b> (click)</summary>

</details>

>
<details>
<summary><b>Observation Deduction</b> (click)</summary>

>[ Note : I mistakenly write wrong current window OR = 4, correct is 6 ]

</details>

>

> Time complexity: `O( N * 32 )` Space complexity: `O( N )`

_Explanation source: [original post](https://leetcode.com/problems/smallest-subarrays-with-maximum-bitwise-or/solutions/7019247/)_

```python
class Solution2411_SmallestSubarraysWithMaximumBitwiseOr_Approach3:
    def is_set(self, num, pos):
        return (num & (1 << pos)) != 0

    def smallestSubarrays(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [0] * n
        suf = [0] * n

        # suffix OR
        suf[n - 1] = nums[n - 1]
        for i in range(n - 2, -1, -1):
            suf[i] = suf[i + 1] | nums[i]

        l = r = 0
        cur = nums[0]
        freq = [0] * 32

        for j in range(32):
            if self.is_set(nums[0], j):
                freq[j] += 1

        while l < n:
            while r + 1 < n and cur != suf[l]:
                r += 1
                cur |= nums[r]
                for j in range(32):
                    if self.is_set(nums[r], j):
                        freq[j] += 1

            res[l] = max(1, r - l + 1)

            for j in range(32):
                if self.is_set(nums[l], j):
                    freq[j] -= 1
                    if freq[j] == 0:
                        cur &= ~(1 << j)

            l += 1

        return res
```
