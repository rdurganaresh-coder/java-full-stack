[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #219 — Contains Duplicate II (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return `true` _if there are two**distinct indices** _`i` _and_`j` _in the array such that_`nums[i] == nums[j]`_and_`abs(i - j) <= k`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1], k = 3
    **Output:** true
    

**Example 2:**
    
    
    **Input:** nums = [1,0,1,1], k = 1
    **Output:** true
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,1,2,3], k = 2
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`
  * `0 <= k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0219_ContainsDuplicateIi_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0219_contains_duplicate_ii/Solution0219_ContainsDuplicateIi_Approach1_test.py) · [`Solution0219_ContainsDuplicateIi_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0219_contains_duplicate_ii/Solution0219_ContainsDuplicateIi_Approach2_test.py) · [`Solution0219_ContainsDuplicateIi_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0219_contains_duplicate_ii/Solution0219_ContainsDuplicateIi_Approach3_test.py)

### 🐍 Python 1: 【Video】2 solutions - HashMap & Set — [`Solution0219_ContainsDuplicateIi_Approach1.py`](./Solution0219_ContainsDuplicateIi_Approach1.py)

#### 📝 Explanation

**Intuition**

Keep target numbers and their indices.

**Solution Video**

**[⭐️ 219. Contains Duplicate II video is available from here](https://youtu.be/g0lG6kdEgD8)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Solution 1 - HashMap**

In solution 1, we use `HashMap`.

**What data should we keep with the HashMap?**

Of course, we should have numbers we already saw in the loop. Let's keep the numbers as a key for `HashMap`.

Do you guess what data is for values of `HashMap`?

...😩

...😅

...😃!

---

⭐️ Points

My strategy is to keep track of the latest index at which each number appears, which I'll call index `j`. This index represents the closest position for that number from the current index.

This approach works because we need to find duplicate numbers within a distance of `k` from the current index `i`, so the closer the previous index `j` is to the current index i, the more likely we are to find an answer.

---

**How it works**

Let's see this example.

First of all, we don't have numbers in `HashMap`. Just add a current number and index to `seen`.

Next

We don't have `0` in `seen`, so just add `0` and index `1` to `seen`.

Next

We have `1` in `seen`. Let's calculate distance of `i - j`.

That is not an answer. Just update `1` in `seen` with index `2`.

Next

We have `1` in `seen`. Let's calculate distance of `i - j`.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Initialize a dictionary to keep track of the last seen indices.**

**Explanation**:
We create an empty dictionary called `seen`. This dictionary will store each number as a key and the index at which it was last seen as the corresponding value. This allows us to quickly check the last occurrence of each number in `nums`.

**Step 2: Iterate through each element in the `nums` list with its index.**

**Explanation**:
We use a `for` loop with `enumerate` to iterate over the list `nums`. `enumerate` provides both the index `i` and the value `val` at each step in the list. This allows us to track the position of each number as we loop through `nums`.

**Step 3: Check if the current number is already in `seen` and if the distance is within the limit `k`.**

**Explanation**:
In this step, we check two conditions:
1. If `val` is already in `seen`. This means we’ve seen this number before and need to check if the duplicate is within the allowed distance.
2. If `i - seen[val] <= k`. This calculates the distance between the current index `i` and the last seen index `seen[val]` for this number. If this distance is less than or equal to `k`, we have found a valid pair of duplicate indices that are within the allowed distance. In this case, we immediately return `True`.

**Step 4: Update the last seen index of the current number.**

**Explanation**:
If the conditions in Step 3 are not met, we update `seen[val]` with the current index `i`. This keeps track of the latest occurrence of `val` in `nums`. Updating `seen[val]` ensures that any future checks will only compare against the most recent occurrence of `val`, minimizing the distance between indices.

**Step 5: Return `False` if no valid pairs were found.**

**Explanation**:
If we finish the loop without finding any duplicate pairs within the distance `k`, we return `False`. This indicates that no such pairs exist in the list `nums`.

---

**Solution 2 - Set**

In solution 1, each time I found a nearby number and its index from the current index, I kept track of them. The basic idea in Solution 2 is similar, but the method of keeping track of nearby numbers is different.

Let's see how it works.

Basically, we add each number to `Set` every time.

We found `0` at index `1`. If we have `0` in `Set`, we can return `true`, but there is no `0`, so just add `0` to `Set`.

Next

Here is an important point before checking `Set` and adding `2` to `Set`. Now we are at index `3` and we have `k = 2` from input. Since `k = 2`, the search range for duplicate numbers from index `3` only goes back to index `1`. **This means that the number at index 0 is outside the target range and should be removed from the set of possible duplicates. Even if we have `2` at index 0, that is not answer.**

Formula to calculate out of bounds position is very simple.

---
⭐️ Points

For example,

---

We should remove the number at index `0` which is `2`.

Let's see solution codes!

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$

**Step by Step Algorithm**

**Step 1**

**Explanation**:
This line initializes an empty set called `seen`, which will be used to keep track of the numbers we’ve encountered within the last `k` indices. Using a set is efficient because checking for the presence of an element in a set is faster than in a list (average time complexity is $$O(1)$$).

---

**Step 2**

**Explanation**:
This line starts a `for` loop, iterating through each element in `nums` with `enumerate`, which gives us both the index (`i`) and the value (`val`) of each element in `nums`.

---

**Step 3**

**Explanation**:
This condition checks if the current index `i` is greater than `k`. If so, it means that we have moved past the `k`-distance window for duplicates.
- `nums[i - k - 1]` is the number that is `k + 1` indices behind the current position.
- We remove this number from the `seen` set to keep only numbers within the last `k` indices in the set.

This helps ensure that only the most recent `k` indices are tracked for duplicates.

---

**Step 4**

**Explanation**:
This condition checks if the current value `val` already exists in the `seen` set.
- If `val` is found in `seen`, it means we’ve encountered a duplicate within the last `k` indices.
- In this case, we return `True`, as we’ve found a nearby duplicate within the specified range.

---

**Step 5**

**Explanation**:
If `val` was not in `seen`, we add it to the set. This ensures that we’re tracking the most recent values as we move through the `nums` array, within the `k` distance.

---

**Step 6**

**Explanation**:
If the loop completes without finding any nearby duplicates, the function returns `False`, indicating that no duplicates were found within a distance of `k`.

---

---

**Related question**

**[⭐️ 217. Contains Duplicate video is available from here](https://youtu.be/3iHn7KBuX-0)**

_Explanation source: [original post](https://leetcode.com/problems/contains-duplicate-ii/solutions/6743852/)_

```python
class Solution0219_ContainsDuplicateIi_Approach1:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        seen = {}

        for i, val in enumerate(nums):
            if val in seen and i - seen[val] <= k:
                return True
            else:
                seen[val] = i

        return False
```

### 🐍 Python 2: Beginner friendly>>single loop used>>easy code — [`Solution0219_ContainsDuplicateIi_Approach2.py`](./Solution0219_ContainsDuplicateIi_Approach2.py)

#### 📝 Explanation

**Intuition**

Imagine you are walking down a long street looking at house numbers. You want to know if you see the same house number twice, but only if the two houses are close to each other (within k steps).

The Constraint: You have a "short-term memory" that can only hold k numbers.

**The Process:**

As you walk past a house, you check your memory: "Have I seen this number recently?"

If yes, you shout "Found it!" (return True).

If no, you memorize this new number.

Crucial Step: If your memory gets too full (more than k numbers), you "forget" the oldest number you saw to make room for new ones.

This concept of maintaining a fixed-size range as you move forward is called a Sliding Window.
**Approach**

**We use a Hash Set to represent this "sliding window" or "short-term memory."**

**Initialize a Set**: Create an empty set called window. This will store the elements currently in our range.

**Iterate**: Loop through the array nums one by one using index i.

**Check for Duplicate**: Before adding nums[i], check if it is already in the window set.

If it is, it means we saw this number recently (within the last k indices), so return True.

**Add to Window:** Add nums[i] to the set.

**Maintain Window Size**: Check if the size of the set is now greater than k.

If it is, we must remove the element that is now too far away. That element is located at nums[i - k].

Removing it ensures our set only checks numbers within the valid distance.

**Finish**: If the loop finishes without finding a match, return False.

**Complexity**

- Time complexity:
$O(N)$

- Space complexity:
$O(min(N, k))$.

_Explanation source: [original post](https://leetcode.com/problems/contains-duplicate-ii/solutions/7564500/)_

```python
class Solution0219_ContainsDuplicateIi_Approach2:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        window = set()
        for i in range(len(nums)):
            if nums[i] in window:
                return True

            window.add(nums[i])

            if len(window) > k:
                window.remove(nums[i-k])

        return False
```

### 🐍 Python 3: NeetCode Python — [`Solution0219_ContainsDuplicateIi_Approach3.py`](./Solution0219_ContainsDuplicateIi_Approach3.py)

```python
class Solution0219_ContainsDuplicateIi_Approach3:
    def containsNearbyDuplicate(self, nums: List[int], k: int) -> bool:
        window = set()
        L = 0

        for R in range(len(nums)):
            if R - L > k:
                window.remove(nums[L])
                L += 1
            if nums[R] in window:
                return True
            window.add(nums[R])
        return False
```
