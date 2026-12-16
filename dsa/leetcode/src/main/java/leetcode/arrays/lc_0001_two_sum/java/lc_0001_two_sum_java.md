<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1 — Two Sum

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1** | 🟢 Easy | Array, Hash Table | [`Solution0001_TwoSum_Approach1.java`](./Solution0001_TwoSum_Approach1.java) · [`Solution0001_TwoSum_Approach2.java`](./Solution0001_TwoSum_Approach2.java) · [`Solution0001_TwoSum_Approach3.java`](./Solution0001_TwoSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/two-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Step by Step Easy Solution — [`Solution0001_TwoSum_Approach1.java`](./Solution0001_TwoSum_Approach1.java)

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

```java
import java.util.*;

public class Solution0001_TwoSum_Approach1 {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> pairIdx = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (pairIdx.containsKey(target - num)) {
                return new int[] { i, pairIdx.get(target - num) };
            }
            pairIdx.put(num, i);
        }

        return new int[] {};        
    }
}
```

### 💡 Approach 2: Solution  - C++/Java/Python  (Both Brute force & Optimized Code) — [`Solution0001_TwoSum_Approach2.java`](./Solution0001_TwoSum_Approach2.java)

#### 📝 Explanation

**Beginner Doubt's -**

- Lets Connect on LinkedIn (Leave a note) - https://www.linkedin.com/in/arajankit/

**2. Time complexity of second solution is O(N ^ 2) OR O(N logN) Instead of O(N)?**

- I have explained well how the time complexity of the second solution is O(N). Its explanation is written below the solution.

**Problem Constraints**

- Test cases written like more than one solution cannot exist. Either solution exist or not.
**Brute Force Approach**

- Run two nested loops to check every possible pair of numbers in the given array to see if they add up to the target sum.
- If they add up to the target sum return the indexes.

**Brute Force Code**

**DRY RUN**

C++ []
**include <unordered_map>**

class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        // Declare an unordered map to store the numbers and their indices
        unordered_map<int, int> mp;

        // Loop through the array
        for(int i = 0; i < nums.size(); i++){
            // Check if the complement of the current number exists in the map
            if(mp.find(target - nums[i]) == mp.end())
                // If not, add the current number and its index to the map
                mp[nums[i]] = i;
            else
                // If yes, return the indices of the current number and its complement
                return {mp[target - nums[i]], i};
        }

        // If no pair is found, return {-1, -1} as a default value
        return {-1, -1};
    }
};

Java []
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (numToIndex.containsKey(target - nums[i])) {
                return new int[] {numToIndex.get(target - nums[i]), i};
            }
            numToIndex.put(nums[i], i);
        }
        return new int[] {};
    }
}

Python []
class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        numToIndex = {}
        for i in range(len(nums)):
            if target - nums[i] in numToIndex:
                return [numToIndex[target - nums[i]], i]
            numToIndex[nums[i]] = i
        return []

class Solution {
public:
    Solution() {
        ios_base ::sync_with_stdio(false);
        cin.tie(NULL);
        cout.tie(NULL);
    }
    vector<int> twoSum(vector<int>& nums, int target) {
        // Declare a hash map to store the numbers and their indices
        unordered_map<int, int> mp;
        // Loop through the array
        for (int i = 0; i < nums.size(); i++) {
            // Calculate the complement of the current number
            int complement = target - nums[i];
            // Check if the complement exists in the hash map
            if (mp.count(complement)) {
                // If yes, return the indices of the current number and its
                // complement
                return {mp[complement], i};
            }
            // If not, add the current number and its index to the hash map
            mp[nums[i]] = i;
        }
        // If no pair is found, return an empty vector as a default value
        return {-1, -1};
    }
};

```
**Complexity**

-   Time complexity: O(N);
-   Space Complexity: O(N);

---
**QN - How the time complexity of above solution is O(N)?**

- First understand about unordered_map implementation -
    1. unordered_map uses a hash table to store the key-value pairs, while map uses a self-balancing binary search tree to store the key-value pairs.
    2. unordered_map does not maintain any order among the elements, while map stores the elements in sorted order by their keys.
    3. unordered_map has an average constant-time complexity for search, insertion & deletion of elements, while map has a logarithmic-time complexity for these operations.

- Now we will know what FIND & COUNT function does in unordered_map -
    1. find(key) method: Searches for an element with the specified key in the unordered_map. And return the iterator pointing to the found element if the key exists.
    2. count(key) method: Counts the number of elements with the specified key in the unordered_map. And return 1 if the key exists &
0 if the key is not found.

- Now we understand when the average case of time complexity arises in unordered_map -
    1. The average case time complexity of O(1) for find and count operations in unordered_map arises when these conditions are met: Good Hash Functon, Reasonable Load Factor, Effective Collision Resolution.
    2. According to the problem statement & Constraints of Two sum problem - Always average case of time complexity arise. Because constraints & There are no collision in the testcases.

So the time complexity of find() & count() is O(1) for this question. And Over All time complexity of tthe solution is O(N).

_Explanation source: [original post](https://leetcode.com/problems/two-sum/solutions/2990807/)_

```java
import java.util.*;

public class Solution0001_TwoSum_Approach2 {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {};
    }
}
```

### 💡 Approach 3: Beats 100% 🔥 | Beginner Friendly ✅ | Hash Map — [`Solution0001_TwoSum_Approach3.java`](./Solution0001_TwoSum_Approach3.java)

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

```java
import java.util.*;

import java.util.HashMap;
import java.util.Map;

public class Solution0001_TwoSum_Approach3 {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numMap = new HashMap<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int complement = target - nums[i];
            if (numMap.containsKey(complement)) {
                return new int[]{numMap.get(complement), i};
            }
            numMap.put(nums[i], i);
        }

        return new int[]{}; // Not reachable
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0001_TwoSum_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0001_two_sum/java/Solution0001_TwoSum_Approach1Test.java)
- [`Solution0001_TwoSum_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0001_two_sum/java/Solution0001_TwoSum_Approach2Test.java)
- [`Solution0001_TwoSum_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0001_two_sum/java/Solution0001_TwoSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
