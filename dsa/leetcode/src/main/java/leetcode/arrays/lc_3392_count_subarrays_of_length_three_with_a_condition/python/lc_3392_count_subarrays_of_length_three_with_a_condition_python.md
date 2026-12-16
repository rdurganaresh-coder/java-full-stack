[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3392 — Count Subarrays of Length Three With a Condition (Python)

## 📖 Problem Statement

Given an integer array `nums`, return the number of subarrays of length 3 such that the sum of the first and third numbers equals _exactly_ half of the second number.

**Example 1:**

**Input:** nums = [1,2,1,4,1]

**Output:** 1

**Explanation:**

Only the subarray `[1,4,1]` contains exactly 3 elements where the sum of the first and third numbers equals half the middle number.

**Example 2:**

**Input:** nums = [1,1,1]

**Output:** 0

**Explanation:**

`[1,1,1]` is the only subarray of length 3. However, its first and third numbers do not add to half the middle number.

**Constraints:**

  * `3 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1_test.py`](../../../../../../test/python/arrays/lc_3392_count_subarrays_of_length_three_with_a_condition/Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1_test.py) · [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2_test.py`](../../../../../../test/python/arrays/lc_3392_count_subarrays_of_length_three_with_a_condition/Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2_test.py) · [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3_test.py`](../../../../../../test/python/arrays/lc_3392_count_subarrays_of_length_three_with_a_condition/Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1.py`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1.py)

```python
class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1:
    def countSubarrays(self, nums: List[int]) -> int:
        n = len(nums)
        ans = 0
        for i in range(1, n - 1):
            if nums[i] == (nums[i - 1] + nums[i + 1]) * 2:
                ans += 1
        return ans
```

### 🐍 Python 2: Simple Solution ||📏✨ Count Arithmetic Triplets in Array — [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2.py`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

We are asked to find triplets of consecutive elements where the middle element is exactly the average of the two outer elements. This hints directly at checking **if three numbers form an arithmetic sequence**.

**🔍 Approach**

1. Loop through the array from index `0` to `n-3` (as we need three elements).
2. For each triplet `nums[i], nums[i+1], nums[i+2]`, check:
   - If `nums[i] + nums[i+2] == 2 * nums[i+1]`.
3. If true, increment the result counter.
4. Return the total count after the loop.

**📊 Complexity**

- **Time complexity:** $$O(n)$$
  Single pass through the array.

- **Space complexity:** $$O(1)$$
  Only constant space for counters.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/solutions/6690433/)_

```python
class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach2:
    def countSubarrays(self, nums: List[int]) -> int:
        count = 0
        for i in range(len(nums) - 2):
            if (nums[i] + nums[i+2]) * 2 == nums[i+1]:
                count += 1
        return count
```

### 🐍 Python 3: 🔥 AOT: COUNT GOOD SQUADS!? TATAKAE⚔️ | Non-Anime & Anime Friendly 🔥 — [`Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3.py`](./Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3.py)

#### 📝 Explanation

**❓ **"What Do You See, Eren?"**

**(A Count and Say AOT-Style Walkthrough)**

---

**🧠 **Problem in Real Words**

Soldiers (numbers) are lined up.

- Look at **every 3 consecutive soldiers**.
- Check if the **first + third** soldier equals **half of the second soldier**.

**Rule**:
- **first + third == (second) ÷ 2**

<br>

> If Yes ➔ **Good Squad** ✅
> If No ➔ **Trash Squad** ❌

You need to **count** how many of the squads are good.

---

💬 "**Middle guy carries the weight of two others... No pressure, bro.**"

💬 "**If you fail the math, it's straight to Titan feeding grounds. 😱**"

💬 "**Commander Erwin doesn’t have time for squads that can't even add properly. 🤨**"

---

**⚔️ **Levi’s Brutal Plan (Simple Approach)**

💬 "**Armin panicking: 'Wait... numbers can be divided?!'**"

💬 "**Mikasa serious mode: 'Check. Move. Check again.'**"

💬 "**Hange chaos: 'What if the squad is upside down?! 😂'**"

Alright, here's how we do it.

- Walk from **left to right** through the numbers.
- Look at each **group of 3 soldiers** and check if they meet the rule.

**Equation**:
- **nums[i] + nums[i+2] == nums[i+1] / 2**

If they match ➔ **Count++**.

👉 **No need for deep thinking like Armin...** just **check** and **move**.
👉 **Mikasa mode**: Focus. Check. Move.

---

**🔥 **Code**

---

**🧪 **Dry Run (Example)**

Let's go through this step by step.

**Input**

**nums = [1, 2, 1, 4, 1]**

**Checking squads**

**Squad 1** ➔ **[1, 2, 1]**

- **1 + 1 = 2**
- **2 / 2 = 1**
- **2 ≠ 1** ➔ **❌** (Levi facepalm.)

**Squad 2** ➔ **[2, 1, 4]**

- **2 + 4 = 6**
- **1 / 2 = 0.5**
- **6 ≠ 0.5** ➔ **❌** (Hange laughing.)

**Squad 3** ➔ **[1, 4, 1]**

- **1 + 1 = 2**
- **4 / 2 = 2**
- **2 == 2** ➔ **✅** (Eren screams "Tatakae!")

**Total Good Squads**: **1**

---

**🧹 **Time and Space**

**Time**: **O(n)**
- We're just going through the list once, checking each group of 3. No big deal.

**Space**: **O(1)**
- We’re not using extra space, just moving and counting. Simple.

---

**✨ **Key Takeaways**

- **Simple checks**, brutal math.
- Walk left to right, check 3 soldiers at a time.
- **Good Squad** = first + third == second / 2.
- If not, move on, no time to waste!

💥 **Simple math**
💥 **Brutal checks**.
💥 **No mercy**.

**As Levi would say:**
💬 "If you fail the math, move on. No time for whining."

---

**KEEP CODING! ⚔️💥**

**PLEASE UPVOTE! 💪🏻🔥**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/solutions/6690386/)_

```python
class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach3:
    def countSubarrays(self, nums: List[int]) -> int:
        count = 0  # Count of Good Squads
        n = len(nums)

        # Check each group of 3 consecutive soldiers
        for i in range(n - 2):
            first = nums[i]
            middle = nums[i + 1]
            third = nums[i + 2]

            # Check if the squad is a Good Squad
            if (first + third) * 2 == middle:
                count += 1  # Good Squad!

        return count  # Return total Good Squads count
```
