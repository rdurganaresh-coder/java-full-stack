[← Back to Dynamic Programming](../../README.md)

# 🧩 #3202 — Find the Maximum Length of Valid Subsequence II (Python)

## 📖 Problem Statement

You are given an integer array `nums` and a **positive** integer `k`. 

A subsequence `sub` of `nums` with length `x` is called **valid** if it satisfies:

  * `(sub[0] + sub[1]) % k == (sub[1] + sub[2]) % k == ... == (sub[x - 2] + sub[x - 1]) % k.`

Return the length of the **longest** **valid** subsequence of `nums`. 

**Example 1:**

**Input:** nums = [1,2,3,4,5], k = 2

**Output:** 5

**Explanation:**

The longest valid subsequence is `[1, 2, 3, 4, 5]`.

**Example 2:**

**Input:** nums = [1,4,2,3,1,4], k = 3

**Output:** 4

**Explanation:**

The longest valid subsequence is `[1, 4, 1, 4]`.

**Constraints:**

  * `2 <= nums.length <= 10^3`
  * `1 <= nums[i] <= 10^7`
  * `1 <= k <= 10^3`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1_test.py`](../../../../../../test/python/dp/lc_3202_find_the_maximum_length_of_valid_subsequence_ii/Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1_test.py) · [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2_test.py`](../../../../../../test/python/dp/lc_3202_find_the_maximum_length_of_valid_subsequence_ii/Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2_test.py) · [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3_test.py`](../../../../../../test/python/dp/lc_3202_find_the_maximum_length_of_valid_subsequence_ii/Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1.py`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1.py)

```python
class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1:
    def maximumLength(self, nums: List[int], k: int) -> int:
        dp = [[0] * k for _ in range(k)]
        res = 0
        for num in nums:
            num %= k
            for prev in range(k):
                dp[prev][num] = dp[num][prev] + 1
                res = max(res, dp[prev][num])
        return res
```

### 🐍 Python 2: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 100% 🔥 | 🌟 O(N * K) 🌟 | 🔥 2-DP + MA 🔥 — [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2.py`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2.py)

#### 📝 Explanation

---

---

---

**😁 ENGLISH 😁**

---

**💡 Intuition**

The idea is to find the **longest subsequence in the array where the pattern** of `remainders` when **each number is divided by** `k` follows a **consistent transition**. Instead of remembering the **actual numbers, we focus on how their remainders change** — for example, going from a number that leaves remainder `1` to one that **leaves** remainder `2`, and so on. To track **this efficiently**, we use a **2D** table `dp[prev_rem][curr_rem]`, which stores the length of the **longest subsequence that ends with a number having** `curr_rem` and was **previously a number** with `prev_rem`. For each number in the array, we **update this table by checking how it can extend previous sequences**. Over time, this table keeps growing the possible transitions, and at the end, **we simply return the largest sequence length we found**. This avoids checking all **subsequences and gives us an efficient way to build the longest valid one based on** `remainder` patterns.

**📜🔢 Approach**

`Step 1` **Understand the Problem**

- Find the **longest subsequence** where the **numbers follow** a **pattern** based on `remainder % k`.
- if `k = 3`
    - remainders can be
        - `0`
        - `1`
        - `2`.

`Step 2` **Create a 2D DP Table**

- Define a table `dp[k][k]`.
- `dp[prev_rem][curr_rem]` holds the length of the **longest subsequence** where:
  - The **second-to-last number had** `remainder` `prev_rem`
  - The last number had `remainder` `curr_rem`

`Step 3` **Loop Through the Input `code`Array**

- For each number `num` in `nums`:
  - Compute its remainder: `current_rem = num % k`

`Step 4` **Try to Extend Previous Sequences**

- For each possible `prev_rem` from `0` to `k - 1`:
  - Update the DP table:
    - `dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1`
  - If there was a chain ending in `(current_rem → prev_rem)`
  - We can now extend it to `(prev_rem → current_rem)`.

`Step 5` **Track the Maximum Length**

- After updating `dp[prev_rem][current_rem]`
- update the **result**:
  - `maxLength = max(maxLength, dp[prev_rem][current_rem])`

`Step 6` **Return the Final Answer**

- After processing all **numbers**, return `maxLength`.

---

**🌝 HINGLISH 🌝**

---

**🤔 💭 Pehla Khayal**

**Idea yeh hai ki humein array** mein **longest subsequence** dhoondhni hai jahan pe numbers ka `remainder` jab unhe `k` se **divide kiya jaye** ek **consistent pattern** follow kare. Hum actual numbers ko yaad rakhne ki jagah, sirf unke **remainders ke changes** pe dhyan dete hain — jaise agar ek number ka remainder `1` hai aur agla number ka remainder `2`, toh hum is transition ko track karte hain.Isko efficiently track karne ke liye, hum ek **2D table** use karte hain: `dp[prev_rem][curr_rem]`. Ye table batata hai ki ab tak ka **longest subsequence** kitna hai jo aise end hota hai jisme last number ka `remainder` `curr_rem` hai, aur usse pehle wale ka `prev_rem`. Har number ke liye, hum check karte hain ki kya wo kisi purani sequence ko **extend kar sakta hai**. Agar haan, toh hum `dp` **table ko accordingly update kar dete hain. Time ke sath-sath ye table** saare possible remainder transitions ko grow karta hai.Last mein, hum **sabse bada sequence length** return karte hain jo humne `dp` table mein build kiya. **Is tareeke se hum saari subsequences check kiye bina hi ek efficient solution nikaalte hain**, jo ki `remainder` pattern pe based hota hai.

**🚀🛠️ Takneeki Rasta**

`Step 1` **Understand the Problem**

- Humein **longest subsequence** dhoondhni hai jisme **numbers** ek specific **pattern follow karein** based on `remainder % k`.
- Agar `k = 3` ho,
    - toh possible remainders honge:
        - `0`
        - `1`
        - `2`

`Step 2` **Create a 2D DP Table**

- Ek 2D table banayein `dp[k][k]`
- `dp[prev_rem][curr_rem]` store karta hai us **longest subsequence ka length**, jisme:
  - **Second-last number ka** `remainder` tha `prev_rem`
  - Aur **last number ka** `remainder` hai `curr_rem`

`Step 3` **Loop Through the Input `code`Array**

- Har number `num` ke liye `nums` array mein:
  - Uska remainder nikaalein: `current_rem = num % k`

`Step 4` **Try to Extend Previous Sequences**

- Har possible `prev_rem` ke liye, `0` se leke `k - 1` tak:
  - DP table update karein:
    - `dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1`
  - Agar koi pehle se chain exist karti ho `current_rem → prev_rem` ke form mein,
  - Toh chain ko extend karke `prev_rem → current_rem` bana sakte hain

`Step 5` **Track the Maximum Length**

- Jab bhi `dp[prev_rem][current_rem]` update ho,
- Tabhi current **maximum length** ko bhi update karein:
  - `maxLength = max(maxLength, dp[prev_rem][current_rem])`

`Step 6` **Return the Final Answer**

- Saare **numbers process karne** ke baad,
- Final answer return karo: `maxLength`

**⏳📊 Complexity**

- **Time Complexity** : $$O(N * K)$$
- **Space Complexity** : $$O(1)$$

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/solutions/6968937/)_

```python
class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2:
    def maximumLength(self, nums: list[int], k: int) -> int:
        # Step 1: Create a 2D DP table to track remainder transitions
        dp = [[0] * k for _ in range(k)]  # dp[prev_rem][curr_rem]
        maxLength = 0

        # Step 2: Loop through each number in the array
        for num in nums:
            current_rem = num % k

            # Step 3: Try to extend existing sequences
            for prev_rem in range(k):
                # Step 4: Update the DP table if a transition is possible
                dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1

                # Step 5: Track the longest subsequence found so far
                maxLength = max(maxLength, dp[prev_rem][current_rem])

        # Step 6: Return the maximum length found
        return maxLength
```

### 🐍 Python 3: ✅ Four Simple Lines of Code — [`Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3.py`](./Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3.py)

#### 📝 Explanation

**Code #1**

Time complexity: $$O(k^2+n×k)$$. Space complexity: $$O(k^2)$$.

**Code #2**

Time complexity: $$O(k^2+n×k)$$. Space complexity: $$O(k^2)$$.

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/solutions/6966426/)_

```python
class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach3:
    def maximumLength(self, a: List[int], k: int) -> int:
        z = Counter()
        for p in product((v%k for v in a),range(k)):
            z[p] = z[p[::-1]]+1

        return max(z.values())
```
