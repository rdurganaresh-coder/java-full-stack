<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #18 — 4Sum

### *Sliding Window & Two Pointers · Array, Two Pointers, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#18** | 🟡 Medium | Array, Two Pointers, Sorting | [`Solution0018_Problem4sum_Approach1.java`](./Solution0018_Problem4sum_Approach1.java) · [`Solution0018_Problem4sum_Approach2.java`](./Solution0018_Problem4sum_Approach2.java) · [`Solution0018_Problem4sum_Approach3.java`](./Solution0018_Problem4sum_Approach3.java) | [Open Problem](https://leetcode.com/problems/4sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of `n` integers, return _an array of all the**unique** quadruplets_ `[nums[a], nums[b], nums[c], nums[d]]` such that:

  * `0 <= a, b, c, d < n`
  * `a`, `b`, `c`, and `d` are **distinct**.
  * `nums[a] + nums[b] + nums[c] + nums[d] == target`



You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** nums = [1,0,-1,0,-2,2], target = 0
    **Output:** [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2], target = 8
    **Output:** [[2,2,2,2]]
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `-10^9 <= nums[i] <= 10^9`
  * `-10^9 <= target <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0018_Problem4sum_Approach1.java`](./Solution0018_Problem4sum_Approach1.java)

```java
import java.util.*;

public class Solution0018_Problem4sum_Approach1 {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        return kSum(nums, target, 0, 4);
    }

    public List<List<Integer>> kSum(int[] nums, long target, int start, int k) {
        List<List<Integer>> res = new ArrayList<>();

        // If we have run out of numbers to add, return res.
        if (start == nums.length) {
            return res;
        }

        // There are k remaining values to add to the sum. The
        // average of these values is at least target / k.
        long average_value = target / k;

        // We cannot obtain a sum of target if the smallest value
        // in nums is greater than target / k or if the largest
        // value in nums is smaller than target / k.
        if (
            nums[start] > average_value || average_value > nums[nums.length - 1]
        ) {
            return res;
        }

        if (k == 2) {
            return twoSum(nums, target, start);
        }

        for (int i = start; i < nums.length; ++i) {
            if (i == start || nums[i - 1] != nums[i]) {
                for (List<Integer> subset : kSum(
                    nums,
                    target - nums[i],
                    i + 1,
                    k - 1
                )) {
                    res.add(new ArrayList<>(Arrays.asList(nums[i])));
                    res.get(res.size() - 1).addAll(subset);
                }
            }
        }

        return res;
    }

    public List<List<Integer>> twoSum(int[] nums, long target, int start) {
        List<List<Integer>> res = new ArrayList<>();
        int lo = start, hi = nums.length - 1;

        while (lo < hi) {
            int currSum = nums[lo] + nums[hi];
            if (currSum < target || (lo > start && nums[lo] == nums[lo - 1])) {
                ++lo;
            } else if (
                currSum > target ||
                (hi < nums.length - 1 && nums[hi] == nums[hi + 1])
            ) {
                --hi;
            } else {
                res.add(Arrays.asList(nums[lo++], nums[hi--]));
            }
        }

        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0018_Problem4sum_Approach2.java`](./Solution0018_Problem4sum_Approach2.java)

```java
import java.util.*;

public class Solution0018_Problem4sum_Approach2 {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        return kSum(nums, target, 0, 4);
    }

    public List<List<Integer>> kSum(int[] nums, long target, int start, int k) {
        List<List<Integer>> res = new ArrayList<>();

        // If we have run out of numbers to add, return res.
        if (start == nums.length) {
            return res;
        }

        // There are k remaining values to add to the sum. The
        // average of these values is at least target / k.
        long average_value = target / k;

        // We cannot obtain a sum of target if the smallest value
        // in nums is greater than target / k or if the largest
        // value in nums is smaller than target / k.
        if (
            nums[start] > average_value || average_value > nums[nums.length - 1]
        ) {
            return res;
        }

        if (k == 2) {
            return twoSum(nums, target, start);
        }

        for (int i = start; i < nums.length; ++i) {
            if (i == start || nums[i - 1] != nums[i]) {
                for (List<Integer> subset : kSum(
                    nums,
                    target - nums[i],
                    i + 1,
                    k - 1
                )) {
                    res.add(new ArrayList<>(Arrays.asList(nums[i])));
                    res.get(res.size() - 1).addAll(subset);
                }
            }
        }

        return res;
    }

    public List<List<Integer>> twoSum(int[] nums, long target, int start) {
        List<List<Integer>> res = new ArrayList<>();
        Set<Long> s = new HashSet<>();

        for (int i = start; i < nums.length; ++i) {
            if (res.isEmpty() || res.get(res.size() - 1).get(1) != nums[i]) {
                if (s.contains(target - nums[i])) {
                    res.add(Arrays.asList((int) target - nums[i], nums[i]));
                }
            }
            s.add((long) nums[i]);
        }

        return res;
    }
}
```

### 💡 Approach 3: Easiest approach exists on earth 🤣🤣 — [`Solution0018_Problem4sum_Approach3.java`](./Solution0018_Problem4sum_Approach3.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
Check Array Length:
First, check if the length of the input array is less than 4. If yes, return an empty array or list because we can't form a valid group of 4 elements.

Sort the Array:
Sort the array in ascending order. Sorting helps us manage duplicates and makes it easier to work with combinations.

Find Unique Combinations:
Use a loop to go through the array and look for groups of 4 numbers. While looping, skip any duplicates by using an if condition to check if the current number is the same as the previous one.

Store Results:
For each valid group of 4 numbers without duplicates, add it to the result list.

Return the Result:
After completing the loops, return the list of unique combinations.

**Complexity**

- Time complexity:O(n3)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**IF YOU LIKE THE SOLUTION THEN PLEASE UPVOTE MY SOLUTION BECAUSE IT GIVES ME MOTIVATION TO REGULARLY POST THE SOLUTION.**

_Explanation source: [original post](https://leetcode.com/problems/4sum/solutions/6316617/)_

```java
import java.util.*;

public class Solution0018_Problem4sum_Approach3 {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> li=new ArrayList<>();
        if(nums==null || nums.length<4){
            return li;
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length-3;i++){
            if(i>0&&nums[i]==nums[i-1]){
                continue;
            }
            for(int j=i+1;j<nums.length-2;j++){
                if(j>i+1&&nums[j]==nums[j-1]){
                    continue;
                }
                int left=j+1; int right=nums.length-1;
                while(left<right){
                    long sum=(long)nums[i]+nums[j]+nums[left]+nums[right];
                    if(sum==target){
                        li.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));
                        while(left<right&&nums[left]==nums[left+1]){
                            left++;
                        }
                        while(left<right&&nums[right]==nums[right+-1]){
                            right--;
                        }
                        left++;
                        right--;
                    }else if(sum<target){
                        left++;
                    }else{
                        right--;
                    }
                }
            }
        }
        return li;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0018_Problem4sum_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0018_4sum/java/Solution0018_Problem4sum_Approach1Test.java)
- [`Solution0018_Problem4sum_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0018_4sum/java/Solution0018_Problem4sum_Approach2Test.java)
- [`Solution0018_Problem4sum_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0018_4sum/java/Solution0018_Problem4sum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
