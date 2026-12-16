<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3224 — Minimum Array Changes to Make Differences Equal

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3224** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1.java`](./Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1.java) · [`Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2.java`](./Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-array-changes-to-make-differences-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of size `n` where `n` is **even** , and an integer `k`.

You can perform some changes on the array, where in one change you can replace **any** element in the array with **any** integer in the range from `0` to `k`.

You need to perform some changes (possibly none) such that the final array satisfies the following condition:

  * There exists an integer `X` such that `abs(a[i] - a[n - i - 1]) = X` for all `(0 <= i < n)`.



Return the **minimum** number of changes required to satisfy the above condition.

**Example 1:**

**Input:** nums = [1,0,1,2,4,3], k = 4

**Output:** 2

**Explanation:**  
We can perform the following changes:

  * Replace `nums[1]` by 2. The resulting array is `nums = [1,_**2**_ ,1,2,4,3]`.
  * Replace `nums[3]` by 3. The resulting array is `nums = [1,2,1,_**3**_ ,4,3]`.



The integer `X` will be 2.

**Example 2:**

**Input:** nums = [0,1,2,3,3,6,5,4], k = 6

**Output:** 2

**Explanation:**  
We can perform the following operations:

  * Replace `nums[3]` by 0. The resulting array is `nums = [0,1,2,_**0**_ ,3,6,5,4]`.
  * Replace `nums[4]` by 4. The resulting array is `nums = [0,1,2,0,**_4_** ,6,5,4]`.



The integer `X` will be 4.

**Constraints:**

  * `2 <= n == nums.length <= 10^5`
  * `n` is even.
  * `0 <= nums[i] <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 12 Line Solution | NO HASHMAP | ONE SINGLE ARRAY | 3ms Beats 100% — [`Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1.java`](./Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-array-changes-to-make-differences-equal/solutions/7293043/)_

```java
import java.util.*;

public class Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1 {
    public int minChanges(int[] nums, int k) {
        int n = nums.length, count = n / 2, ans = n;
        int[] diff = new int[k + 2];
        for(int i = 0; i < n / 2; i++) {
            int a = Math.min(nums[i], nums[n - 1 - i]), b = Math.max(nums[i], nums[n - 1 - i]);
            diff[Math.max(k - a, b) + 1]++;
            diff[b - a]--;
            diff[b - a + 1]++;
        }
        for(int i = 0; i <= k; i++) {
            count += diff[i];
            ans = Math.min(ans, count);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Just one pattern and boom the problem is done !!! Easiest solution  — [`Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2.java`](./Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2.java)

#### 📝 Explanation

**Intuition**

Consider this a problem of converting n/2 pairs with a common difference
There is one thing to note here is that for any difference x that is supposed to be the common difference of entire array . To convert any pair for this difference x you need to either :
i) Change 0 numbers in a pair
ii) Change 1 number of the pair
iii) Change both the numbers of the pair

Now lets see the cases where we need to do this
i) Change 0 numbers in a pair -> When the pair already has a difference of x

ii) Change 1 number in a pair ->

    ***Understand this very clearly this is the main part of the problem ***
Let the pair consist of two numbers x ( min of them) and y ( max of them )
Now
-> if the difference if between 0 and y you can change x to any number between 0 and y and the change will be 1
->  if the difference if between 0 and K-x you can change x to any number between 0 and y and the change will be 1
So till the max diff of (y,k-x) you need to make only one change in the pair
For any difference greater than this you need to make changes to both the numbers of the pair

One more thing  was proved here is if for any pair for a difference x if u need to make change of 2 for x+1 also you need to make change of 2
**Approach**

<!-- Describe your approach to solving the problem. -->
We will keep an array of size k+1 and store here the pairs for which 2 changes are required . twoChangesRequired
And a map that will store the count of pairs for a specific difference

We will iterate through all the pairs and see the max limit after which they need to make changes of 2 .
Consider this a prefix sum array
We will get the total numbers of pairs for a particular diff which will require a change of both the numbers of the array

Now we will iterate through all the differences ( 0 to k )
for a difference i the number of changes required in the array are
twoChangesRequired[i]*2 ( as two changes are required) +
  (total_pairs -
  pairs_already_having_i_diiff (no need to change them) -
  twoChangesRequired[i] (as these pairs are already counted ) )

Answer will be the minimum of all of them
**Complexity**

Time Complexity
- O(n+k)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Space Complexity
- O(k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-array-changes-to-make-differences-equal/solutions/7022040/)_

```java
import java.util.*;

public class Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2 {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[k+1];
        int i = 0, j = n-1;
        HashMap<Integer,Integer> m = new HashMap<>();
        while(i<j){
            int x = Math.min(nums[i],nums[j]),
                y = Math.max(nums[i],nums[j]);
            i++;j--;
            m.put(y-x,m.getOrDefault(y-x,0)+1);
            int diff = Math.max(y,k-x);
            if(diff >= k) continue;
            
            ans[diff+1]++;
        }
        
        for(i=1;i<=k;i++)
            ans[i]+=ans[i-1];
        int res = n;
        
        for(i=0;i<ans.length;i++){
            res = Math.min(res, ans[i]*2 +
                + (n/2 - ans[i] - m.getOrDefault(i,0)));
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3224_minimum_array_changes_to_make_differences_equal/java/Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach1Test.java)
- [`Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3224_minimum_array_changes_to_make_differences_equal/java/Solution3224_MinimumArrayChangesToMakeDifferencesEqual_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
