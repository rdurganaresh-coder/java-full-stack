<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2560 — House Robber IV

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2560** | 🟡 Medium | Array, Binary Search, Dynamic Programming, Greedy | [`Solution2560_HouseRobberIv_Approach1.java`](./Solution2560_HouseRobberIv_Approach1.java) · [`Solution2560_HouseRobberIv_Approach2.java`](./Solution2560_HouseRobberIv_Approach2.java) · [`Solution2560_HouseRobberIv_Approach3.java`](./Solution2560_HouseRobberIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/house-robber-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are several consecutive houses along a street, each of which has some money inside. There is also a robber, who wants to steal money from the homes, but he **refuses to steal from adjacent homes**.

The **capability** of the robber is the maximum amount of money he steals from one house of all the houses he robbed.

You are given an integer array `nums` representing how much money is stashed in each house. More formally, the `i^th` house from the left has `nums[i]` dollars.

You are also given an integer `k`, representing the **minimum** number of houses the robber will steal from. It is always possible to steal at least `k` houses.

Return _the**minimum** capability of the robber out of all the possible ways to steal at least _`k` _houses_.

**Example 1:**
    
    
    **Input:** nums = [2,3,5,9], k = 2
    **Output:** 5
    **Explanation:** 
    There are three ways to rob at least 2 houses:
    - Rob the houses at indices 0 and 2. Capability is max(nums[0], nums[2]) = 5.
    - Rob the houses at indices 0 and 3. Capability is max(nums[0], nums[3]) = 9.
    - Rob the houses at indices 1 and 3. Capability is max(nums[1], nums[3]) = 9.
    Therefore, we return min(5, 9, 9) = 5.
    

**Example 2:**
    
    
    **Input:** nums = [2,7,9,3,1], k = 2
    **Output:** 2
    **Explanation:** There are 7 ways to rob the houses. The way which leads to minimum capability is to rob the house at index 0 and 4. Return max(nums[0], nums[4]) = 2.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= (nums.length + 1)/2`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2560_HouseRobberIv_Approach1.java`](./Solution2560_HouseRobberIv_Approach1.java)

```java
import java.util.*;

public class Solution2560_HouseRobberIv_Approach1 {

    public int minCapability(int[] nums, int k) {
        // Store the maximum nums value in maxReward.
        int minReward = 1;
        int maxReward = Arrays.stream(nums).max().getAsInt();
        int totalHouses = nums.length;

        // Use binary search to find the minimum reward possible.
        while (minReward < maxReward) {
            int midReward = (minReward + maxReward) / 2;
            int possibleThefts = 0;

            for (int index = 0; index < totalHouses; ++index) {
                if (nums[index] <= midReward) {
                    possibleThefts += 1;
                    index++; // Skip the next house to maintain the
                    // non-adjacent condition
                }
            }

            if (possibleThefts >= k) maxReward = midReward;
            else minReward = midReward + 1;
        }

        return minReward;
    }
}
```

### 💡 Approach 2: ✔️ Binary Search | Python | C++ | Java | JS | C# | Go | Swift | Rust | Kotlin — [`Solution2560_HouseRobberIv_Approach2.java`](./Solution2560_HouseRobberIv_Approach2.java)

#### 📝 Explanation

**Intuition**

The robber's capability is defined as the maximum amount of money he steals from one house. We want to minimize this capability while ensuring the robber steals from at least k houses. This is a problem where we can apply **binary search** on the answer.
The key insight is that if the robber can steal from at least k houses with a capability of x, then he can also do so with any capability > x. Conversely, if he cannot steal from k houses with capability x, then he cannot do so with any capability < x. This monotonicity makes the problem suitable for **binary search**.

**Approach**

1. Use binary search on the possible capability values, which range from the minimum to maximum value in the nums array.
2. For each capability value `mid`, check if it's possible to steal at least `k` houses:
   - Create a greedy algorithm: always steal from the current house if its value is ≤ capability, then skip the adjacent house.
    - If we can steal at least `k` houses with this capability, try a lower capability (search in the left half).
    - Otherwise, search in the right half.
3. Return the minimum capability that allows stealing at least `k` houses.
**Complexity**

- Time complexity: `O(n log m)` - where n is the length of nums and m is the maximum value in nums
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(1)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/house-robber-iv/solutions/6537473/)_

```java
import java.util.*;

public class Solution2560_HouseRobberIv_Approach2 {
    private boolean canStealKHouses(int[] nums, int k, int capability) {
        int count = 0;
        int i = 0;
        while (i < nums.length) {
            if (nums[i] <= capability) {
                count++;
                i += 2;
            } else {
                i++;
            }
        }
        return count >= k;
    }
    
    public int minCapability(int[] nums, int k) {
        int left = Arrays.stream(nums).min().getAsInt();
        int right = Arrays.stream(nums).max().getAsInt();
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canStealKHouses(nums, k, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
}
```

### 💡 Approach 3: ✅Binary Search 🔥| Visualization ✨| Math | Python | C++ | Java ✨ — [`Solution2560_HouseRobberIv_Approach3.java`](./Solution2560_HouseRobberIv_Approach3.java)

#### 📝 Explanation

**Approach**

**Complexity**

- Time complexity:   $$O(log(max(nums)).n)$$

- Space complexity:  $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/house-robber-iv/solutions/6537753/)_

```java
import java.util.*;

public class Solution2560_HouseRobberIv_Approach3 {
    public boolean canRob(int[] nums, int mid, int k) {
        int count = 0, n = nums.length;
        for (int i = 0; i < n; i++) {
            if (nums[i] <= mid) {
                count++;
                i++;
            }
        }
        return count >= k;
    }

    public int minCapability(int[] nums, int k) {
        int left = 1, right = Arrays.stream(nums).max().getAsInt(), ans = right;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (canRob(nums, mid, k)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2560_HouseRobberIv_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2560_house_robber_iv/java/Solution2560_HouseRobberIv_Approach1Test.java)
- [`Solution2560_HouseRobberIv_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2560_house_robber_iv/java/Solution2560_HouseRobberIv_Approach2Test.java)
- [`Solution2560_HouseRobberIv_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2560_house_robber_iv/java/Solution2560_HouseRobberIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
