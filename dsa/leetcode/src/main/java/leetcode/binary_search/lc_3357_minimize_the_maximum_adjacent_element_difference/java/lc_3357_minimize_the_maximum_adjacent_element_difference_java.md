<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3357 — Minimize the Maximum Adjacent Element Difference

### *Binary Search · Array, Binary Search, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3357** | 🔴 Hard | Array, Binary Search, Greedy | [`Solution3357_MinimizeTheMaximumAdjacentElementDifference.java`](./Solution3357_MinimizeTheMaximumAdjacentElementDifference.java) | [Open Problem](https://leetcode.com/problems/minimize-the-maximum-adjacent-element-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums`. Some values in `nums` are **missing** and are denoted by -1.

You must choose a pair of **positive** integers `(x, y)` **exactly once** and replace each **missing** element with _either_ `x` or `y`.

You need to **minimize****** the**maximum** **absolute difference** between _adjacent_ elements of `nums` after replacements.

Return the **minimum** possible difference.

**Example 1:**

**Input:** nums = [1,2,-1,10,8]

**Output:** 4

**Explanation:**

By choosing the pair as `(6, 7)`, nums can be changed to `[1, 2, 6, 10, 8]`.

The absolute differences between adjacent elements are:

  * `|1 - 2| == 1`
  * `|2 - 6| == 4`
  * `|6 - 10| == 4`
  * `|10 - 8| == 2`



**Example 2:**

**Input:** nums = [-1,-1,-1]

**Output:** 0

**Explanation:**

By choosing the pair as `(4, 4)`, nums can be changed to `[4, 4, 4]`.

**Example 3:**

**Input:** nums = [-1,10,-1,8]

**Output:** 1

**Explanation:**

By choosing the pair as `(11, 9)`, nums can be changed to `[11, 10, 9, 8]`.

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `nums[i]` is either -1 or in the range `[1, 10^9]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Search on diff. || maintain range L - R and if R-L>=1... detailed explanation. MUST CHECK!! — [`Solution3357_MinimizeTheMaximumAdjacentElementDifference.java`](./Solution3357_MinimizeTheMaximumAdjacentElementDifference.java)

#### 📝 Explanation

---

- Hard problem made easy.
- Observation + Binary Search  = AC
- Reconstruct array bcz repeatation of adjacent element does'nt affect solution and consecutive 2 and more -1 can be treated as 2, -1's.
- Since we know, our abs. diff should not exceed "x", so every possible -1 and its adjacent req = [(x - arr[i]) ... (x + arr[i])]
- And compute this range for every -1 with keep on truncating the range and at last if range L to R satisfies R-L >=1 then true.
- If R-L == 0, then replace every -1 with R(or L) & then check if array satisfies the abs diff condition of "x" or not, if yes then true else false.
- If L > R then we have only two posiibilities for -1 replacement as either 'L' or 'R', check if array satisfies the abs diff condition of "x" or not by replacing -1 with either of L or R, if yes then true else false.

---

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n.logn)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-adjacent-element-difference/solutions/6054017/)_

```java
import java.util.*;

public class Solution3357_MinimizeTheMaximumAdjacentElementDifference {

    static int[] reConstruct(int[] nums) {
        int n = nums.length, i = 0, x = 0, freq = 0;
        int[] temp = new int[n];
        while (i < n) {
            int current = nums[i];
            freq = 0;
            while (i < n && current == nums[i]) {
                freq++;
                i++;
            }
            if (current == -1 && freq >= 2) {
                temp[x++] = current;
            }
            temp[x++] = current;
        }
        int[] res = new int[x];
        for (int j = 0; j < x; j++) {
            res[j] = temp[j];
        }
        return res;
    }

    static int maxStartDiff(int[] arr) {
        int n = arr.length, max = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] != -1 && arr[i + 1] != -1) {
                max = Math.max(max, Math.abs(arr[i] - arr[i + 1]));
            }
        }
        return max;
    }

    static public int minDifference(int[] nums) {
        nums = reConstruct(nums);
        int ans = -1;
        int start = maxStartDiff(nums), end = 1000000000, mid = 0;
        while (start <= end) {
            mid = start + (end - start) / 2;
            boolean can = canBe(nums, mid);
            if (can) {
                ans = mid;
                end = mid - 1;
            } else
                start = mid + 1;
        }

        return ans;
    }

    static boolean canBe(int[] arr, int mid) {
        int to = Integer.MAX_VALUE, from = -1, n = arr.length;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == -1) {
                if (i > 0) {
                    if (arr[i - 1] != -1) {
                        int left = -1;
                        left = arr[i - 1] - mid;
                        int right = mid + arr[i - 1];
                        from = Math.max(from, left);
                        to = Math.min(to, right);
                    }
                }
                if (i < n - 1) {
                    if (arr[i + 1] != -1) {
                        int left = arr[i + 1] - mid;
                        int right = mid + arr[i + 1];
                        from = Math.max(from, left);
                        to = Math.min(to, right);
                    }
                }
            }
        }
        if (from < to)
            return true;

        if (from == to) {
            int[] temp = Arrays.copyOf(arr, n);
            int maxDiff = -1;
            for (int i = 0; i < n; i++) {
                if (arr[i] == -1)
                    temp[i] = from;
            }
            for (int i = 0; i < n - 1; i++) {
                maxDiff = Math.max(maxDiff, Math.abs(temp[i] - temp[i + 1]));
            }
            if (maxDiff > mid)
                return false;
            return true;
        }

        int[] temp = Arrays.copyOf(arr, n);
        for (int i = 0; i < n; i++) {
            if (temp[i] == -1) {
                if (i == 0) {
                    if (temp[i + 1] != -1) {
                        if (Math.abs(temp[i + 1] - from) <= mid) {
                            temp[i] = from;
                        } else if (Math.abs(temp[i + 1] - to) <= mid) {
                            temp[i] = to;
                        }else
                            return false;
                    }
                } else if (i == n - 1) {
                    if (temp[i - 1] != -1) {
                        if (Math.abs(temp[i - 1] - from) <= mid) {
                            temp[i] = from;
                        } else if (Math.abs(temp[i - 1] - to) <= mid) {
                            temp[i] = to;
                        }else
                            return false;
                    }
                } else {
                    if (temp[i - 1] == -1) {
                        if (Math.abs(temp[i + 1] - from) <= mid) {
                            temp[i] = from;
                        } else if (Math.abs(temp[i + 1] - to) <= mid) {
                            temp[i] = to;
                        } else
                            return false;
                    } else {
                        if (temp[i + 1] == -1) {
                            if (Math.abs(temp[i - 1] - from) <= mid) {
                                temp[i] = from;
                            } else if (Math.abs(temp[i - 1] - to) <= mid) {
                                temp[i] = to;
                            } else
                                return false;
                        } else {

                            if (Math.abs(temp[i - 1] - from) <= mid && Math.abs(temp[i + 1] - from) <= mid)
                                temp[i] = from;
                            else if (Math.abs(temp[i - 1] - to) <= mid && Math.abs(temp[i + 1] - to) <= mid)
                                temp[i] = to;
                            else
                                return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3357_MinimizeTheMaximumAdjacentElementDifferenceTest.java`](../../../../../../test/java/leetcode/binary_search/lc_3357_minimize_the_maximum_adjacent_element_difference/java/Solution3357_MinimizeTheMaximumAdjacentElementDifferenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
