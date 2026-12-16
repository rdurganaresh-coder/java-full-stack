<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #15 — 3Sum

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#15** | 🟡 Medium | Array, Two Pointers, Sorting | [`Solution0015_Problem3sum_Approach1.java`](./Solution0015_Problem3sum_Approach1.java) · [`Solution0015_Problem3sum_Approach2.java`](./Solution0015_Problem3sum_Approach2.java) · [`Solution0015_Problem3sum_Approach3.java`](./Solution0015_Problem3sum_Approach3.java) | [Open Problem](https://leetcode.com/problems/3sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array nums, return all the triplets `[nums[i], nums[j], nums[k]]` such that `i != j`, `i != k`, and `j != k`, and `nums[i] + nums[j] + nums[k] == 0`.

Notice that the solution set must not contain duplicate triplets.

**Example 1:**
    
    
    **Input:** nums = [-1,0,1,2,-1,-4]
    **Output:** [[-1,-1,2],[-1,0,1]]
    **Explanation:** 
    nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0.
    nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0.
    nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0.
    The distinct triplets are [-1,0,1] and [-1,-1,2].
    Notice that the order of the output and the order of the triplets does not matter.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,1]
    **Output:** []
    **Explanation:** The only possible triplet does not sum up to 0.
    

**Example 3:**
    
    
    **Input:** nums = [0,0,0]
    **Output:** [[0,0,0]]
    **Explanation:** The only possible triplet sums up to 0.
    

**Constraints:**

  * `3 <= nums.length <= 3000`
  * `-10^5 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Two Pointer Solution — [`Solution0015_Problem3sum_Approach1.java`](./Solution0015_Problem3sum_Approach1.java)

#### 📝 Explanation

**Intuition**

Using two pointers

---

**Solution Video Link**

**[⭐️ 3Sum videos is available from here](https://youtu.be/9HDVSJn3obo)**

**You can understand my solution with visualization and I have more +450 videos including System Design for technical interviews. Check it out!!**

■ Timeline
`0:04` Understanding a strategy to solve 3Sum
`2:05` Demonstrate how to solve 3Sum
`7:01` Coding
`9:49` Time Complexity and Space Complexity

Thank you for your support!

---

**Approach**

I think it's tough to manage 3 indices at the same time, so my strategy is to fix `i`.

We fix `i` at index `0` at first. Then we have other two indices `j` and `k`. `j` starts from `i + 1` and `k` starts from the last index.

Basically, we calculate a total of 3 numbers, then if the total is `0`, that is one of target triplets.

But there are many cases where the total is not `0`. In that case we should move `j` or `k` to the next, because we fix `i` at index `0` at first. All calculations in a loop this time, we must use `i` number.

---

Question

How can we decide and move `j` or `k` to the next index?

---

My strategy is to sort input array, so that we can decide which index we should move.

---

⭐️ Points

- Why do we need to sort input array?

That's because if the total is greater than `0`, we want small total next time. In that case, we should move `k` to the next because input array is sorted, we are sure that if `k` move to left index, we will get small total compared with the current total.

On the other hand, if the total is smaller than `0`, we want big total next time. In that case we should move `j` to the right index to get big total.

---

Let's see one by one.

We should move `j` to the next.

I'll speed up

Now `j` and `k` are the same index, so we stop iteration. For this question, we have to find all triplets.

Next, we fix `i` at index `1`. `j` starts from `i + 1` and `k` starts from the last index.

We do the same thing.

We found total `0` and 3 indices are different, so current combination meets condition the description says. That is one of answers.

When we found the target triplet, there are several ways to move pointers. I think easiest way is to move `j` once.

But there is problem. What if the next number is the same as current number like this.

In this case, we found [-1,-1,2] again. It's the target triplet but the description says "No duplicate".

To avoid this, when we found one of the target triplets, we move `j` once but we check the number after we move `j`. If the number is the same previous number, we continue to move `j` until we find differnt number, so that we can avoid duplicate combination.

---

⭐️ Points

Move `j` until we find different number when we find one of the target triplets.

---

Let's go back to main topic.

Now the total is greater than `0`. We should move `k` to the left index to get small total.

We found a new triplets that meets the conditions.

This example is example 1 in the description. It says those two combinations are return value, so I stop explanation.

After that, we do the same thing. `j` and `k` are the same index, so we fix `i` at index `2`. `j` starts from `i + 1` and `k` starts from the last index.

In the end,

Easy!😄
Let's see solution codes and step by step algorithm.

---

This question is similar to Two Sum Ⅱ question.

---

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
Depends on language you use. In python, sorting algorithm use Timsort which uses $$O(n)$$ space.

**Step by Step Algorithm**

1. **Initialize Result List**:
   - Create an empty list `res` to store the triplets whose sum is zero.

2. **Sort the Input Array**:
   - Sort the input array `nums` in non-decreasing order. Sorting the array helps in avoiding duplicate triplets.

3. **Iterate Through the Array**:
   - Iterate through each element in the sorted array `nums`.

4. **Skip Duplicate Elements**:
   - Check if the current element is a duplicate of the previous element and skip it if it is.

5. **Initialize Pointers**:
   - Initialize two pointers `j` and `k` to point to the elements next to the current element `i` and at the end of the array, respectively.

6. **Two-Pointer Approach**:
   - Use a two-pointer approach with pointers `j` and `k` to find triplets whose sum equals zero.

7. **Calculate Total**:
   - Calculate the total sum of the current triplet.

8. **Adjust Pointers Based on Total**:
   - If the total sum is greater than zero, decrement the `k` pointer to decrease the total sum.

   - If the total sum is less than zero, increment the `j` pointer to increase the total sum.

   - If the total sum equals zero, add the triplet `[nums[i], nums[j], nums[k]]` to the result list `res`.

9. **Handle Duplicate Triplets**:
   - Increment the `j` pointer to skip any duplicate elements.

10. **Return Result**:
   - Return the list `res` containing all the unique triplets whose sum is zero.

This algorithm efficiently finds all unique triplets in the given array `nums` whose sum equals zero using a two-pointer approach. It avoids duplicate triplets by skipping duplicate elements during traversal.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Next Question**

**[⭐️ Valid Parentheses video is available from here](https://youtu.be/-CGiyb1Loyc)**

_Explanation source: [original post](https://leetcode.com/problems/3sum/solutions/5055810/)_

```java
import java.util.*;

public class Solution0015_Problem3sum_Approach1 {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i-1]) {
                continue;
            }
            
            int j = i + 1;
            int k = nums.length - 1;

            while (j < k) {
                int total = nums[i] + nums[j] + nums[k];

                if (total > 0) {
                    k--;
                } else if (total < 0) {
                    j++;
                } else {
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;

                    while (nums[j] == nums[j-1] && j < k) {
                        j++;
                    }
                }
            }
        }
        return res;        
    }
}
```

### 💡 Approach 2: Just Keep Things Simple 😉 — [`Solution0015_Problem3sum_Approach2.java`](./Solution0015_Problem3sum_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

We need to find all unique triplets in the array that sum to 0.

Brute force would mean checking every possible triplet → that’s O(n³) 😵
Our constraints go up to 3000 elements, so that approach will time out faster than my motivation during exams.

So we use a smarter approach:
👉 Sort + Two Pointers

✨ Key Idea

Sort the array
Sorting helps us:

Avoid duplicate triplets

Use the two-pointer technique efficiently

Fix one number at a time (nums[i])
Now the problem becomes:

Find two numbers after i whose sum is -nums[i]

Use two pointers

j starts from i + 1

k starts from the end

Move pointers based on whether the sum is too small or too large

Skip duplicates
Because no one likes repeated answers — not even the interviewer.

🚶 Step-by-step Example
Example:
nums = [-1, 0, 1, 2, -1, -4]

Step 1: Sort it
[-4, -1, -1, 0, 1, 2]

Step 2: Fix -1 at index i

Now we look for two numbers that sum to 1.

(-1) + (-1) + 2 = 0 ✅ → add [-1, -1, 2]

Move pointers & skip duplicates

(-1) + 0 + 1 = 0 ✅ → add [-1, 0, 1]

Step 3: Skip duplicate -1

No need to repeat the same work again 🙃

🎉 Final Answer
[[-1, -1, 2], [-1, 0, 1]]

**Just Keep Things Simple 😉**

**Please Upvote guyss**

**Have a Nice Day💕✌️✌️**

_Explanation source: [original post](https://leetcode.com/problems/3sum/solutions/7448027/)_

```java
import java.util.*;

public class Solution0015_Problem3sum_Approach2 {
    
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
       int n = nums.length;
       for(int i = 0;i < n - 2;i++){
        int j = i+1,k = n - 1;
        
        if(i > 0 && nums[i] == nums[i-1]) continue;
        
        while(j < k){
            int sum = nums[i] + nums[j] + nums[k];
            if(sum == 0){
            res.add(Arrays.asList(nums[i],nums[j],nums[k]));
            j++;
            k--;
            while(j < k && nums[j] == nums[j-1]) j++;
            }else if(sum < 0) j++;
            else k--;

        }
       }

       return res;



    }
}
```

### 💡 Approach 3: C | java | Python | Two Pointers |Easy Step by Step (Visuals) | Beats 100% 🔥 | O(n²) T & O(1) S — [`Solution0015_Problem3sum_Approach3.java`](./Solution0015_Problem3sum_Approach3.java)

#### 📝 Explanation

**Problem Statement**

1. We are given an array of integers `nums`.
2. Our job is to find all unique groups of 3 numbers (called triplets) from this array such that:
   * If you add the 3 numbers together, the result is 0.
   * Each number in the triplet must come from a different index in the array.
   * You are not allowed to return duplicates — meaning if the same 3 numbers appear again in another order, you only count them once.
   * The order of the triplets in your answer doesn’t matter.

**Example 1**

    Input: nums = [-1, 0, 1, 2, -1, -4]

Triplets that sum to zero:
   * `[-1, 0, 1]`  → because `-1 + 0 + 1 =  0`
   * `[-1, -1, 2]` → because `-1 + -1 + 2 = 0`

**Final Answer: [[-1, -1, 2], [-1, 0, 1]]**

---

**Intuition**

- USing Two pointers we can give the Optimal solution for this problem.
- If you **fix one number** `a = nums[i]`, the problem becomes: find two numbers `b` and `c` (from the remaining elements) such that `b + c = -a`. That is a two-sum problem.
- If the array is **sorted**, two-sum can be solved with **two pointers**:
  - Move `left` forward to increase sum
  - Move `right` backward to decrease sum
- Sorting also helps us easily **skip duplicates**.

---

**Approach (Two pointers)**

**Idea**

Sort `nums`. For each index `i` as the first element:
- Use two pointers (`left = i+1`, `right = n-1`) to find pairs.
- If `nums[left] + nums[right] == -nums[i]` → record triplet.
- Skip duplicates for `i`, `left`, and `right`.
---
**Two-pointer approach**

**1) Sort the array**

- Sort `nums` in non-decreasing order.
- Why: sorting gives order (smaller on left, larger on right) so pointer moves are predictable.
- Benefit: makes it easy to increase/decrease pair sums and to detect/skip duplicates.

**2) Fix one element `nums[i]` as the first of the triplet**

- For each `i` (0 .. n-3) treat `a = nums[i]` as the first element.
- The problem reduces to: find `b` and `c` such that `b + c = -a` (a two-sum).
- Only consider `i` up to `n-3` because you need two more elements after `i`.

**3) Use two pointers on the subarray right of `i`**

- Initialize: `left = i + 1`, `right = n - 1`.
- Let `target = -nums[i]`. We want `nums[left] + nums[right] == target`.
- Because the array is sorted:
  - If `nums[left] + nums[right] < target`, then `left++` (increases pair-sum).
  - If `nums[left] + nums[right] > target`, then `right--` (decreases pair-sum).
- Continue while `left < right`. Every valid pair for this `i` will be found in linear time.

**4) Skip duplicates carefully (avoid repeated triplets)**

- Before two-pointer scan:
  - If `i > 0` and `nums[i] == nums[i-1]`, `continue` (skip same `a`).
- After finding a valid triplet:
  - Move both pointers: `left += 1; right -= 1`.
  - Then skip repeated values:

- This ensures each unique triplet is added exactly once.

**5) Early stopping optimization**

- If `nums[i] > 0` then break the loop:
  - Because array is sorted, `nums[i]` and everything after it is ≥ `nums[i]`, so sum of three positives cannot be `0`.

**6) Quick tips & edge cases**

- If `n < 3`: return `[]`.
- All zeros: algorithm finds `[0,0,0]` once and skips duplicates.
- Large duplicates: duplicate skipping is essential to avoid repeated results and extra work.
- Careful with pointer bounds when skipping duplicates after moving `left`/`right`.

---
**Algorithm (Steps)**

1. **Edge case check**
   - If `len(nums) < 3`: return `[]` (no triplets possible).

2. **Sort the array**
   - Sort `nums` in non-decreasing order.

3. **Initialize result**
   - `res = []` to store all unique triplets.

4. **Iterate through array**
   - For `i` from `0` to `n - 3`:
     1. **Skip duplicates for the first element**
        - If `i > 0` and `nums[i] == nums[i-1]`: `continue`
     2. **Early stopping optimization**
        - If `nums[i] > 0`: `break` (no further triplets possible)
     3. **Set target for two-sum**
        - `target = -nums[i]`
     4. **Initialize two pointers**
        - `left = i + 1`, `right = n - 1`
     5. **Two-pointer scan**
        - While `left < right`:
          - Compute `s = nums[left] + nums[right]`
          - **If `s == target`**:
            - Append `[nums[i], nums[left], nums[right]]` to `res`
            - Move both pointers: `left += 1`, `right -= 1`
            - **Skip duplicates**:
              - `while left < right and nums[left] == nums[left - 1]: left += 1`
              - `while left < right and nums[right] == nums[right + 1]: right -= 1`
          - **Else if `s < target`**: `left += 1` (need a larger sum)
          - **Else (`s > target`)**: `right -= 1` (need a smaller sum)

5. **Return result**
   - After the loop finishes, return `res`

---
**Example Run**

**Input     :** `nums` = `[-1, 0, 1, 2, -1, -4]`
**Initialize:** `res` = `[]`
**Step 0 — Sort:** `nums` → `[-4, -1, -1, 0, 1, 2]` (indices 0..5)

---

**Iteration i = 0 (nums[i] = -4)**

- `target` = `4`
-  `left` = `1`, `right` = `5`

| left idx | left val | right idx | right val | pair sum | Compare with target | Action |
|----------|----------|-----------|-----------|----------|-------------------|--------|
| 1        | -1       | 5         | 2         | 1        | < 4               | left → 2 |
| 2        | -1       | 5         | 2         | 1        | < 4               | left → 3 |
| 3        | 0        | 5         | 2         | 2        | < 4               | left → 4 |
| 4        | 1        | 5         | 2         | 3        | < 4               | left → 5 → stop |

**No triplets found**

---

**Iteration i = 1 (nums[i] = -1)**

- `target` = `1`
- `left` = `2`, `right` = `5`

| left idx | left val | right idx | right val | pair sum | Compare with target | Action / Triplet |
|----------|----------|-----------|-----------|----------|-------------------|----------------|
| 2        | -1       | 5         | 2         | 1        | == 1              | Found [-1,-1,2], left→3, right→4 |
| 3        | 0        | 4         | 1         | 1        | == 1              | Found [-1,0,1], left→4, right→3 → stop |

**res = [`[-1,-1,2]`, `[-1,0,1]`]**

---

**Iteration i = 2 (nums[i] = -1)**

- Duplicate of `nums[1]`, **skip**

---

**Iteration i = 3 (nums[i] = 0)**

- `target` = `0`
- `left` = `4`, `right` = `5`
- pair `sum` = `1` > `0` → `right` → `4` → stop
**No new triplet**

---

**Final Answer:** [`[-1,-1,2]`, `[-1,0,1]`]

---

**Notes:**
- Duplicate skipping ensures `[-1,-1,2]` and `[-1,0,1]` are reported once.
- Two-pointer scan guarantees linear search for each fixed i.
---
**Visuals(Step by Step Example)**

**Visuals color Representation**
- Red → index i
- Green → pointer L (left)
- Blue → pointer R (right)
---
**Input     :** `nums` = `[-1, 0, 1, 2, -1, -4]`
**Initialize:** `res` = `[]`
**Step 0 — Sort:** `nums` → `[-4, -1, -1, 0, 1, 2]` (indices 0..5)

---

**Iteration i = 0 (nums[i] = -4)**

- `target` = `4`
-  `left` = `1`, `right` = `5`

**No triplets found**

---
**Iteration i = 1 (nums[i] = -1)**

- `target` = `1`
- `left` = `2`, `right` = `5`

**res = [`[-1,-1,2]`, `[-1,0,1]`]**

---
**Iteration i = 2 (nums[i] = -1)**

- Duplicate of `nums[1]`, **skip**

---
**Iteration i = 3 (nums[i] = 0)**

- `target` = `0`
- `left` = `4`, `right` = `5`

**No new triplet**

---
**Final Answer:** [`[-1,-1,2]`, `[-1,0,1]`]

---
---
**Complexity**

- **Time: O(n²)**
  - Sorting O(n log n)
  - Outer loop O(n) × inner loop O(n) = O(n²)
- **Space: O(1)**
  - Just uses pointers and result list.
---

_Explanation source: [original post](https://leetcode.com/problems/3sum/solutions/7226046/)_

```java
import java.util.*;

public class Solution0015_Problem3sum_Approach3 {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums.length < 3) return res;

        Arrays.sort(nums);// Sort array

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicates
            if (nums[i] > 0) break; 

            int left = i + 1, right = nums.length - 1;
            int target = -nums[i];

            while (left < right) {
                int sum = nums[left] + nums[right];
                if (sum == target) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    // skip duplicates
                    while (left < right && nums[left] == nums[left - 1]) left++;
                    while (left < right && nums[right] == nums[right + 1]) right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0015_Problem3sum_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0015_3sum/java/Solution0015_Problem3sum_Approach1Test.java)
- [`Solution0015_Problem3sum_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0015_3sum/java/Solution0015_Problem3sum_Approach2Test.java)
- [`Solution0015_Problem3sum_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0015_3sum/java/Solution0015_Problem3sum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
