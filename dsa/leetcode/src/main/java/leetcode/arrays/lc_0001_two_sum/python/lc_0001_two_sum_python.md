[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1 — Two Sum (Python)

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `target`, return _indices of the two numbers such that they add up to`target`_.

You may assume that each input would have **_exactly_ one solution**, and you may not use the _same_ element twice.

You can return the answer in any order.

**Example 1:**

**Input:** `nums = [2,7,11,15], target = 9`

**Output:** `[0,1]`

**Explanation:**

The sum of `nums[0]` and `nums[1]` is `2 + 7 = 9`, which equals the target. Therefore, the indices `[0, 1]` are returned.

**Example 2:**

**Input:** `nums = [3,2,4], target = 6`

**Output:** `[1,2]`

**Explanation:**

The sum of `nums[1]` and `nums[2]` is `2 + 4 = 6`, which equals the target. Therefore, the indices `[1, 2]` are returned.

**Example 3:**

**Input:** `nums = [3,3], target = 6`

**Output:** `[0,1]`

**Explanation:**

The sum of `nums[0]` and `nums[1]` is `3 + 3 = 6`, which equals the target. Therefore, the indices `[0, 1]` are returned.

**Constraints:**

  * `2 <= nums.length <= 10^4`
  * `-10^9 <= nums[i] <= 10^9`
  * `-10^9 <= target <= 10^9`
  * **Only one valid answer exists.**



**Follow-up:** Can you come up with an algorithm that is less than `O(n^2)` time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0001_TwoSum_Approach1_test.py`](../../../../../../test/python/arrays/lc_0001_two_sum/Solution0001_TwoSum_Approach1_test.py) · [`Solution0001_TwoSum_Approach2_test.py`](../../../../../../test/python/arrays/lc_0001_two_sum/Solution0001_TwoSum_Approach2_test.py) · [`Solution0001_TwoSum_Approach3_test.py`](../../../../../../test/python/arrays/lc_0001_two_sum/Solution0001_TwoSum_Approach3_test.py)

### 🐍 Python 1: 【Video】Step by Step Easy Solution — [`Solution0001_TwoSum_Approach1.py`](./Solution0001_TwoSum_Approach1.py)

#### 📝 Explanation

**Intuition**

Use HashMap to keep numbers and their indices we found.

---

**Solution Video Link**

**[⭐️ Two Sum video is available from here](https://youtu.be/WB2SZ3_QK28)**

**Includes both a solution explanation and the interview-oriented problem-solving approach.**

Thank you for your support!

---

**Approach**

If you check all possible pairs, we need two loops which is $$O(n^2)$$.

All possible pairs are

And then, we need to find the right pair among them. They are including invalid pairs but at least we need to iterate input array `16` times which is `4^2`. `4` is the length of input array.

Looping `16` times is not a big deal. But what if we have `100` or `1000` numbers as an input array. Do we loop `10000` or `1000000` times?

That's why if we can improve the time complexity to $$O(n)$$, we will loop `100` or `1000` at most. It's much much much better right?

**How can we improve the time complexity?**

My answer is to use a memory to keep results of something my solution code has done.

---

⭐️ Points

Use a memory to keep data for something to improve time complexity.

---

In this case, `HashMap` is good data structure.

**What is data we should keep with HashMap?**

Let's take a look at input array and target number.

In this case, if we subtract current number in input array from target number, we can get a number we need to create the target number.

For example,

`7` is a number we need when current number is `2`. So if we have `7` and index number of `7`, we can create `9` with the current(= `2`) number and `7`.

From this example, what we should keep in `HashMap` is

---

⭐️ Points

Keep numbers(elements) as keys and index numbers as values in the input array.

---

Let's iterate through one by one.

Let's call the `HashMap` `pair_idx`.

We found `2`. we need `7` to create `9`, so check if we have `7` in `pair_idx`. But now `pair_idx` is empty, so just add current number and its index to `pair_idx`.

Then move next.

We found `7`, so we need `2`. Check if we have `2` in `pair_idx`. And yes we have `2`.

The description says "You can return the answer in any order".

We already found the answer but if we continue that

Easy!😄
Let's see solution codes and step by step algorithm!

---

**[⭐️ What Two Sum Teaches Us About Problem Solving video is available from here](https://youtu.be/0COo00ANy3s)**

**In the video, I'm talking about not only data structure but also core concept that we should learn from Two Sum.**

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
`n` is number of elements in input array.

- Space complexity: $$O(n)$$
`n` is number of elements in input array. In the worst case, we put all numbers in `pair_idx`.

**Step by step algorithm**

1. **Initializing a Dictionary:**

   - We initialize an empty dictionary called `pair_idx`. This dictionary will be used to store the indices of numbers encountered during the iteration.

2. **Iterating Through the List:**

   - We use the `enumerate()` function to iterate through the `nums` list along with their indices.
   - At each iteration, `i` represents the index of the current number, and `num` represents the actual value.

3. **Checking for Complementary Pair:**

   - We check if the difference `target - num` exists as a key in the `pair_idx` dictionary.
   - If it exists, it means that we have found a pair of numbers whose sum equals the target.

4. **Returning the Result:**

   - If we find the complementary pair, we return a list containing the indices of the current number `i` and the index of the complementary number stored in the `pair_idx` dictionary.

5. **Storing Number Indices:**

   - If the complementary pair is not found, we store the current number `num` along with its index `i` in the `pair_idx` dictionary.
   - This allows us to later look up whether the complementary number exists in the list.

In summary, this algorithm efficiently finds a pair of numbers in the `nums` list whose sum equals the `target` value. It does so by using a dictionary to store the indices of numbers encountered so far and checking for the existence of complementary numbers during the iteration.

---

---

**Next Question**

**[⭐️ 2. Add Two Numbers is available from here](https://youtu.be/DFDTaCGlzTY)**

---

_Explanation source: [original post](https://leetcode.com/problems/two-sum/solutions/6754748/)_

```python
class Solution0001_TwoSum_Approach1:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        pair_idx = {}

        for i, num in enumerate(nums):
            if target - num in pair_idx:
                return [i, pair_idx[target - num]]
            pair_idx[num] = i
```

### 🐍 Python 2: Beats 100% 🔥 | Beginner Friendly ✅ | Hash Map — [`Solution0001_TwoSum_Approach2.py`](./Solution0001_TwoSum_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When first tackling this problem, the most natural thought is to check every possible pair of numbers to see if they add up to the target. This is the brute-force method. We could use a nested loop: the outer loop picks a number, and the inner loop iterates through the rest of the array, checking if the sum matches the target.

This approach would look like this:

1. Take the first number, nums[0].

2. Add it to every other number in the array (nums[1], nums[2], ...).

3. If a pair sums to the target, we're done.

4. If not, move to the second number, nums[1], and repeat the process.

For an array of size n, this means we'd be doing roughly n×n operations, leading to a time complexity of $$O(n^2)$$. Given the problem constraints (up to $$10^4$$ elements), an $$O(n^2)$$ algorithm would be far too slow and would likely time out.

This clear inefficiency leads us to a crucial question: How can we find the second number (the "complement") faster than a linear search? We need a data structure that can tell us if we've seen a number before, and do it in constant time. This is the perfect job for a hash map.
**Approach: One-Pass Hash Map**

<!-- Describe your approach to solving the problem. -->
To achieve a faster solution, we can trade a bit of memory for a significant speed boost. The idea is to iterate through the array a single time, using a hash map to keep track of the numbers we've seen so far and their indices.

For each element in the array, we do the following:

1. Calculate the complement we need to find (i.e., `complement = target - current_number`).

2. Check if this complement already exists as a key in our hash map.

- If it exists, we've found our solution! The value associated with the complement's key is its index, and we have the index of our current number. We can return these two indices immediately.

- If it does not exist, we add the current number and its index to the hash map. This prepares us for future iterations, in case the current number is the complement for a number we haven't seen yet.

This one-pass strategy is extremely efficient because the hash map lookup is so fast.
**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We iterate through the array of n elements exactly once. For each element, the hash map lookup and insertion operations take constant time on average, O(1). Therefore, the total time complexity is linear.
- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The extra space required is for the hash map. In the worst-case scenario, we might need to store all n elements in the map before finding a solution (e.g., if the two numbers are the last two in the array). Thus, the space complexity is proportional to the size of the input array.
**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/two-sum/solutions/7266755/)_

```python
class Solution0001_TwoSum_Approach2(object):
    def twoSum(self, nums, target):
        num_map = {}
        for i, num in enumerate(nums):
            complement = target - num
            if complement in num_map:
                return [num_map[complement], i]
            num_map[num] = i
```

### 🐍 Python 3: ✅ Hash Table | Python | C++ | Java | JS | C# | Go | Rust | Swift | Kotlin | PHP | Dart — [`Solution0001_TwoSum_Approach3.py`](./Solution0001_TwoSum_Approach3.py)

#### 📝 Explanation

**Intuition**

We need to find two numbers in the array that sum up to a given target. Instead of using a brute-force approach that checks all pairs (which would be too slow), we can leverage a **hash table** (dictionary) to store numbers we’ve seen so far and quickly check if their complement exists.

**Approach**

1. Create a hash table (`num_map`) to store numbers along with their indices.
2. Iterate through the array:
    - Compute the complement of the current number (`target - num`).
    - Check if the complement is already in the hash table.
    - If it is, return the indices of the complement and the current number.
    - Otherwise, store the current number with its index in the hash table.
3. Since there is exactly one solution, we are guaranteed to find a valid pair.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/two-sum/solutions/6483290/)_

```python
class Solution0001_TwoSum_Approach3:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        num_map = {}  # Hash table to store number and its index
        for i, num in enumerate(nums):
            complement = target - num  # Find the complement
            if complement in num_map:
                return [num_map[complement], i]  # Return indices of complement and current number
            num_map[num] = i  # Store the number with its index
```
