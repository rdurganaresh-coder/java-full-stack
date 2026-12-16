<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2899 — Last Visited Integers

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2899** | 🟢 Easy | Array, Simulation | [`Solution2899_LastVisitedIntegers_Approach1.java`](./Solution2899_LastVisitedIntegers_Approach1.java) · [`Solution2899_LastVisitedIntegers_Approach2.java`](./Solution2899_LastVisitedIntegers_Approach2.java) · [`Solution2899_LastVisitedIntegers_Approach3.java`](./Solution2899_LastVisitedIntegers_Approach3.java) | [Open Problem](https://leetcode.com/problems/last-visited-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` where `nums[i]` is either a positive integer or `-1`. We need to find for each `-1` the respective positive integer, which we call the last visited integer.

To achieve this goal, let's define two empty arrays: `seen` and `ans`.

Start iterating from the beginning of the array `nums`.

  * If a positive integer is encountered, prepend it to the **front** of `seen`.
  * If `-1` is encountered, let `k` be the number of **consecutive** `-1`s seen so far (including the current `-1`), 
    * If `k` is less than or equal to the length of `seen`, append the `k`-th element of `seen` to `ans`.
    * If `k` is strictly greater than the length of `seen`, append `-1` to `ans`.



Return the array __`ans`.

**Example 1:**

**Input:** nums = [1,2,-1,-1,-1]

**Output:** [2,1,-1]

**Explanation:**

Start with `seen = []` and `ans = []`.

  1. Process `nums[0]`: The first element in nums is `1`. We prepend it to the front of `seen`. Now, `seen == [1]`.
  2. Process `nums[1]`: The next element is `2`. We prepend it to the front of `seen`. Now, `seen == [2, 1]`.
  3. Process `nums[2]`: The next element is `-1`. This is the first occurrence of `-1`, so `k == 1`. We look for the first element in seen. We append `2` to `ans`. Now, `ans == [2]`.
  4. Process `nums[3]`: Another `-1`. This is the second consecutive `-1`, so `k == 2`. The second element in `seen` is `1`, so we append `1` to `ans`. Now, `ans == [2, 1]`.
  5. Process `nums[4]`: Another `-1`, the third in a row, making `k = 3`. However, `seen` only has two elements (`[2, 1]`). Since `k` is greater than the number of elements in `seen`, we append `-1` to `ans`. Finally, `ans == [2, 1, -1]`.



**Example 2:**

**Input:** nums = [1,-1,2,-1,-1]

**Output:** [1,2,1]

**Explanation:**

Start with `seen = []` and `ans = []`.

  1. Process `nums[0]`: The first element in nums is `1`. We prepend it to the front of `seen`. Now, `seen == [1]`.
  2. Process `nums[1]`: The next element is `-1`. This is the first occurrence of `-1`, so `k == 1`. We look for the first element in `seen`, which is `1`. Append `1` to `ans`. Now, `ans == [1]`.
  3. Process `nums[2]`: The next element is `2`. Prepend this to the front of `seen`. Now, `seen == [2, 1]`.
  4. Process `nums[3]`: The next element is `-1`. This `-1` is not consecutive to the first `-1` since `2` was in between. Thus, `k` resets to `1`. The first element in `seen` is `2`, so append `2` to `ans`. Now, `ans == [1, 2]`.
  5. Process `nums[4]`: Another `-1`. This is consecutive to the previous `-1`, so `k == 2`. The second element in `seen` is `1`, append `1` to `ans`. Finally, `ans == [1, 2, 1]`.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `nums[i] == -1` or `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: simplest solution beats 100% — [`Solution2899_LastVisitedIntegers_Approach1.java`](./Solution2899_LastVisitedIntegers_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given a stream of integers where:

A positive integer should be remembered.

A -1 means: "retrieve the most recently remembered integer," where k is the number of positive numbers seen so far.

The task is to simulate this behavior and return a list of values returned by -1 queries.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use a seen list to store all integers as they appear.

2. Keep a counter count to track how many numbers are there in the seen.

3. loop through the list of nums and if you see a positive add it into seen and change the counter into size of seen(this helps us to know how many numbers are there).

4. when you encounter -1 check is counter is equal to 0 that means all other element of seen are used this very crucial for handeling continous streem of -1's.

5. if count is not 0 add the coursponding element to answer list.
6. use --count not count-- because we are starting from size of the seen list so it will leave in IndexOutOfBoundsException.

**Complexity**

- Time complexity:
 O(n)-for looping through list once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity:
 O(n)-for storing the seen and answer list.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/last-visited-integers/solutions/6948102/)_

```java
import java.util.*;

public class Solution2899_LastVisitedIntegers_Approach1 {
    public List<Integer> lastVisitedIntegers(int[] nums) {
        List<Integer> lis = new LinkedList<Integer>();
        int count = 0;
        List<Integer> seen = new ArrayList<Integer>();
        for(int i =0;i<nums.length;i++){
            if(nums[i]!=-1){
                seen.add(nums[i]);
                count = seen.size();
            }
            else if(count==0){
                lis.add(-1);
            }
            else{
                lis.add(seen.get(--count));
            }
        }
        return lis;
    }
}
```

### 💡 Approach 2: Easy | Beats 100% | Java — [`Solution2899_LastVisitedIntegers_Approach2.java`](./Solution2899_LastVisitedIntegers_Approach2.java)

#### 📝 Explanation

**Approach**

- List `seen` stores visited integers with the most recent at index `0`, list `ans` accumulates results
- Variable `k` tracks how many consecutive `-1` values have been encountered
- Iterate through each element `num` in `nums`
	- If `num` is not `-1`, reset `k` to `0` and add `num` to `seen` at index `0`
	- If `num` is `-1`, increment `k`
		- If `k` exceeds `seen.size()`, append `-1` to `ans` (not enough visited integers)
		- Otherwise, append `seen.get(k - 1)` to `ans`, the k-th most recently visited integer
- Return `ans`

**Complexity**

- Time complexity:
O(n * n) - Inserting elements at the beginning of an `ArrayList` using `seen.add(0, num)` requires shifting existing elements, which may take O(n) time per insertion

- Space complexity:
O(n) - `seen` stores all visited integers and `ans` stores the results

_Explanation source: [original post](https://leetcode.com/problems/last-visited-integers/solutions/8323344/)_

```java
import java.util.*;

public class Solution2899_LastVisitedIntegers_Approach2 {
    public List<Integer> lastVisitedIntegers(int[] nums) {

        List<Integer> seen = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int k = 0;

        for (int num : nums) {

            if (num != -1) {
                k = 0;
                seen.add(0, num);
            } else {
                k++;

                if (k > seen.size()) {
                    ans.add(-1);
                } else {
                    ans.add(seen.get(k - 1));
                }
            }

        }

        return ans;
    }
}
```

### 💡 Approach 3: last-visited-integers || Java Solution — [`Solution2899_LastVisitedIntegers_Approach3.java`](./Solution2899_LastVisitedIntegers_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/last-visited-integers/solutions/7664492/)_

```java
import java.util.*;

public class Solution2899_LastVisitedIntegers_Approach3 {
    public List<Integer> lastVisitedIntegers(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        List<Integer> seen=new ArrayList<>();
        int y=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                seen.add(0,nums[i]);
                y=1;
            }
            else if(nums[i]==-1){
                if(y<=seen.size()){
                  ans.add(seen.get(y-1));
                   y++;
                }
                else{
                    ans.add(-1);
                }
            }
            
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2899_LastVisitedIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2899_last_visited_integers/java/Solution2899_LastVisitedIntegers_Approach1Test.java)
- [`Solution2899_LastVisitedIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2899_last_visited_integers/java/Solution2899_LastVisitedIntegers_Approach2Test.java)
- [`Solution2899_LastVisitedIntegers_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2899_last_visited_integers/java/Solution2899_LastVisitedIntegers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
