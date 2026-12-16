<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2960 — Count Tested Devices After Test Operations

### *Arrays, Hashing & Greedy · Array, Simulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2960** | 🟢 Easy | Array, Simulation, Counting | [`Solution2960_CountTestedDevicesAfterTestOperations.java`](./Solution2960_CountTestedDevicesAfterTestOperations.java) | [Open Problem](https://leetcode.com/problems/count-tested-devices-after-test-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `batteryPercentages` having length `n`, denoting the battery percentages of `n` **0-indexed** devices.

Your task is to test each device `i` **in order** from `0` to `n - 1`, by performing the following test operations:

  * If `batteryPercentages[i]` is **greater** than `0`: 
    * **Increment** the count of tested devices.
    * **Decrease** the battery percentage of all devices with indices `j` in the range `[i + 1, n - 1]` by `1`, ensuring their battery percentage **never goes below** `0`, i.e, `batteryPercentages[j] = max(0, batteryPercentages[j] - 1)`.
    * Move to the next device.
  * Otherwise, move to the next device without performing any test.



Return _an integer denoting the number of devices that will be tested after performing the test operations in order._

**Example 1:**
    
    
    **Input:** batteryPercentages = [1,1,2,1,3]
    **Output:** 3
    **Explanation:** Performing the test operations in order starting from device 0:
    At device 0, batteryPercentages[0] > 0, so there is now 1 tested device, and batteryPercentages becomes [1,0,1,0,2].
    At device 1, batteryPercentages[1] == 0, so we move to the next device without testing.
    At device 2, batteryPercentages[2] > 0, so there are now 2 tested devices, and batteryPercentages becomes [1,0,1,0,1].
    At device 3, batteryPercentages[3] == 0, so we move to the next device without testing.
    At device 4, batteryPercentages[4] > 0, so there are now 3 tested devices, and batteryPercentages stays the same.
    So, the answer is 3.
    

**Example 2:**
    
    
    **Input:** batteryPercentages = [0,1,2]
    **Output:** 2
    **Explanation:** Performing the test operations in order starting from device 0:
    At device 0, batteryPercentages[0] == 0, so we move to the next device without testing.
    At device 1, batteryPercentages[1] > 0, so there is now 1 tested device, and batteryPercentages becomes [0,1,1].
    At device 2, batteryPercentages[2] > 0, so there are now 2 tested devices, and batteryPercentages stays the same.
    So, the answer is 2.
    

**Constraints:**

  * `1 <= n == batteryPercentages.length <= 100 `
  * `0 <= batteryPercentages[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2960_CountTestedDevicesAfterTestOperations.java`](./Solution2960_CountTestedDevicesAfterTestOperations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Assume `k` is the number of tested devices.

One pass every `a` in `A`,
Increment the count of tested devices if `a > k`.

Finally return `k`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/count-tested-devices-after-test-operations/solutions/4384489/)_

```java
import java.util.*;

public class Solution2960_CountTestedDevicesAfterTestOperations {
    public int countTestedDevices(int[] batteryPercentages) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2960_CountTestedDevicesAfterTestOperationsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2960_count_tested_devices_after_test_operations/java/Solution2960_CountTestedDevicesAfterTestOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
