<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #229 — Majority Element II

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting, Boyer–Moore Majority Vote Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#229** | 🟡 Medium | Array, Hash Table, Sorting, Counting, Boyer–Moore Majority Vote Algorithm | [`Solution0229_MajorityElementIi_Approach1.java`](./Solution0229_MajorityElementIi_Approach1.java) · [`Solution0229_MajorityElementIi_Approach2.java`](./Solution0229_MajorityElementIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/majority-element-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array of size `n`, find all elements that appear more than `⌊n / 3⌋` times.

**Example 1:**
    
    
    **Input:** nums = [3,2,3]
    **Output:** [3]
    

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** [1]
    

**Example 3:**
    
    
    **Input:** nums = [1,2]
    **Output:** [1,2]
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `-10^9 <= nums[i] <= 10^9`



**Follow up:** Could you solve the problem in linear time and in `O(1)` space?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】How we think about a solution - Boyer-Moore Majority Vote Algorithm — [`Solution0229_MajorityElementIi_Approach1.java`](./Solution0229_MajorityElementIi_Approach1.java)

#### 📝 Explanation

**Intuition**

Find two majority candidates at first.

**Approach**

---

**Solution Video**

■ Timeline of the video
`0:00` Read the question of Majority Element II
`1:03` How we think about a solution
`3:47` Demonstrate solution with an example
`5:42` Explain Boyer-Moore Majority Vote Algorithm with visualization
`9:19` Coding
`12:49` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**How we think about a solution**

Simply, we can solve the question like this.

But there is a constraint saying "Could you solve the problem in linear time and in $$O(1)$$ space?" That solution should be $$O(n)$$ space.

Let's think about $$O(1)$$ space. we have a hint to solve the question. The description says "more than n/3 times".

Let's start with the simplest case.

 In this case, `n/3 is 1` and occurence of all numbers are `1`, so we don't find majority numbers.

In this case, `n/3 is 1` and occurence of `1` is `2`, so we find 1 majority number.

In this case, `n/3 is 1.333...` and occurence of `1` and `2` are both `2`, so we find 2 majority numbers.

In this case, `n/3 is 1.666...` occurence of `1` and `2` are both are `2`, so we find 2 majority numbers.

In this case, `n/3 is 2` all numbers are `2`, so we don't find majority numbers.

---
⭐️ Points

From exmaples above, We can find **2 majority numbers at most**.

To prove that, we can calculate like this.

From `[1,2,3]` and `[1,2,1]` cases, to make some number majority element, we need n/3 + 1 of some number. If we multiply 3 with n/3 + 1, the answer is definitely longer than length of original input array. That's why we can't create 3 majority elements.

That's why we can find **2 majority numbers at most**.

---

But there is an case where we find 1 majority number, we are not sure we have 1 or 2 majority numbers.

That's why at first, it's good idea to find `two majority candidates` in the array whether they are more than `n/3 or not`.

Let's see this input.

Iterate through the input array and it turns out two majority candidates are `4` and `3`. Let me explain how we find the two majority candidates later.

Then, we iterate through the input array again to count occurence of `4` and `3`.

At last, if occurence of `4` and `3` is more than len(input) // 3, then we find majority numbers.

- **How can we find majority candidates?**

Since we can't use data structure like `HashMap`, simply we use two variables for majority candidates and two `counts` variables.

But let's simplify the question. try to find 1 majority number.

Iterate through one by one

In this case, we find `2`, add `-1` to `count` which is number of occurence of `1`, but still `1` is a majority number.

Again, add `-1` to `count` which is number of occurence of `1`. Now `count` is `0` which means `next number should will be majority number`.

In early index, we just found `1` twice. That's why `1` is majority number `so far`, but from index `2`, we found `2` twice. Now occurence of `1` and `2` is the same.

Now `count` means occurence of `2` instead of `1`, because at index 4, `2` is majority number so far.

Now `count` is `0`, so next number will be a majority number.

Actually, I use the same algorithm for majority number Ⅰ. I solved it about a year ago.

---

**Boyer-Moore Majority Vote Algorithm**

The algorithm above is known as Boyer-Moore Majority Vote Algorithm.

The Boyer-Moore Majority Vote Algorithm is an efficient algorithm used to find the majority element (an element that appears more than half of the time) in a given array. This algorithm operates in linear time and requires O(1) additional space.

Here are the basic steps of the Boyer-Moore Majority Vote Algorithm:

1. **Candidate Element Selection**: Choose the first element of the array as the candidate element and initialize a counter.

2. **Element Counting**: Traverse through the array. If the current element matches the candidate element, increment the counter. If they don't match, decrement the counter.

3. **Check Counter**: If the counter becomes zero, choose the current element as the new candidate element and reset the counter to one.

4. **Final Candidate Verification**: After these steps, verify if the selected candidate is indeed the majority element.

By following these steps, the algorithm efficiently identifies the most frequently occurring element, if one exists, in linear time O(n) in the worst case. This efficiency is achieved by carefully selecting candidate elements and comparing them against other elements.

---

We use this idea for two majority candidates. Let's see real algorithm!

**Algorithm Overview**

1. Initialize `majority1`, `majority2`, `count1`, and `count2` to track the majority elements and their counts.
2. Iterate through the input list `nums` to find the two majority elements.
3. Iterate through `nums` again to verify the counts of the two majority elements.
4. Return a list of majority elements that appear more than `len(nums) // 3` times.

**Detailed Explanation**

1. **Initialization:**
   - Initialize `majority1`, `majority2`, `count1`, and `count2` to 0. These variables will be used to keep track of the majority elements and their counts.

2. **First Iteration to Find Majority Elements:**
   - Iterate through the input list `nums`.
   - If the current number is equal to `majority1`, increment `count1`.
   - If the current number is equal to `majority2`, increment `count2`.
   - If `count1` is 0, update `majority1` to the current number and increment `count1`.
   - If `count2` is 0, update `majority2` to the current number and increment `count2`.
   - If both `count1` and `count2` are non-zero and the current number is not equal to either majority, decrement `count1` and `count2`.

3. **Second Iteration to Verify Counts:**
   - Reset `count1` and `count2` to 0.
   - Iterate through `nums` again.
   - Count the occurrences of `majority1` and `majority2` by incrementing `count1` and `count2` accordingly.

4. **Result Generation:**
   - Create an empty list `res` to store the majority elements.
   - If `count1` is greater than `len(nums) // 3`, add `majority1` to `res`.
   - If `count2` is greater than `len(nums) // 3`, add `majority2` to `res`.
   - Return the list `res` containing the majority elements that appear more than `len(nums) // 3` times.

The algorithm uses the Boyer-Moore Majority Vote algorithm to find the majority elements in `nums` efficiently and then verifies their counts to ensure they appear more than `len(nums) // 3` times before returning the result.

---

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

---

Thank you for reading my post.

⭐️ My previous post and video

post
https://leetcode.com/problems/missing-number/solutions/4894173/video-using-index-numbers/

_Explanation source: [original post](https://leetcode.com/problems/majority-element-ii/solutions/6750650/)_

```java
import java.util.*;

public class Solution0229_MajorityElementIi_Approach1 {
    public List<Integer> majorityElement(int[] nums) {
        Integer majority1 = 0;
        Integer majority2 = 0;
        int count1 = 0;
        int count2 = 0;

        for (int num : nums) {
            if (num == majority1) {
                count1++;
            } else if (num == majority2) {
                count2++;
            } else if (count1 == 0) {
                majority1 = num;
                count1++;
            } else if (count2 == 0) {
                majority2 = num;
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;

        for (int num : nums) {
            if (num == majority1) {
                count1++;
            } else if (num == majority2) {
                count2++;
            }
        }

        List<Integer> res = new ArrayList<>();
        int n = nums.length;

        if (count1 > n / 3) {
            res.add(majority1);
        }
        if (count2 > n / 3) {
            res.add(majority2);
        }

        return res;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0229_MajorityElementIi_Approach2.java`](./Solution0229_MajorityElementIi_Approach2.java)

```java
import java.util.*;

public class Solution0229_MajorityElementIi_Approach2 {
    /**
     * First solution utilizes a hashmap and then does the due diligience of adding the 
     * appropriate values that appear more than n/3 times
     * Runtime O(n) : Space O(n)
     */
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) 
                map.put(nums[i], map.get(nums[i]) + 1);
            else 
                map.put(nums[i], 1);
        }

        for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
            int potentialCandidate = entry.getValue();
            if (potentialCandidate > nums.length / 3)
                res.add(entry.getKey());
        }

        return res;
    }


    /**
     * This is called Boyer-Moore Vote algorithm and the idea here is having candidates 
     * with diff values and two counters. 
     * For each number in the array we see if it equals the candidate and increment the count. 
     * The two numbers left after this process are the majority candidates. 
     * Loop through the array again then make sure that each candidate does indeed have more than n/3 occurrences
     * 
     * Runtime O(n) : Space O(1)
     */
    public List<Integer> majorityElement_2(int[] nums) {
        int candidate1 = 0, candidate2 = 0, count1 = 0, count2 = 0;

        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
            else if (count1 == 0) {
                candidate1 = num;
                count1++;
            } else if (count2 == 0) {
                candidate2 = num;
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        List<Integer> res = new ArrayList<>();
        if (count1 > nums.length / 3) res.add(candidate1);
        if (count2 > nums.length / 3) res.add(candidate2);
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0229_MajorityElementIi_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0229_majority_element_ii/java/Solution0229_MajorityElementIi_Approach1Test.java)
- [`Solution0229_MajorityElementIi_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0229_majority_element_ii/java/Solution0229_MajorityElementIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
