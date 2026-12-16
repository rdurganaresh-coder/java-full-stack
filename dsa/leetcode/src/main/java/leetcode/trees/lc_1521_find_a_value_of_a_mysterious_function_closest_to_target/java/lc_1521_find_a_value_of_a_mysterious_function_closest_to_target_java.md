<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1521 — Find a Value of a Mysterious Function Closest to Target

### *Trees & Tries · Array, Binary Search, Bit Manipulation, Segment Tree, Sparse Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1521** | 🔴 Hard | Array, Binary Search, Bit Manipulation, Segment Tree, Sparse Table | [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1.java`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1.java) · [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2.java`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2.java) · [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3.java`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

![](./images/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target_img1.png)

Winston was given the above mysterious function `func`. He has an integer array `arr` and an integer `target` and he wants to find the values `l` and `r` that make the value `|func(arr, l, r) - target|` minimum possible.

Return _the minimum possible value_ of `|func(arr, l, r) - target|`.

Notice that `func` should be called with the values `l` and `r` where `0 <= l, r < arr.length`.

**Example 1:**
    
    
    **Input:** arr = [9,12,3,7,15], target = 5
    **Output:** 2
    **Explanation:** Calling func with all the pairs of [l,r] = [[0,0],[1,1],[2,2],[3,3],[4,4],[0,1],[1,2],[2,3],[3,4],[0,2],[1,3],[2,4],[0,3],[1,4],[0,4]], Winston got the following results [9,12,3,7,15,8,0,3,7,0,0,3,0,0,0]. The value closest to 5 is 7 and 3, thus the minimum difference is 2.
    

**Example 2:**
    
    
    **Input:** arr = [1000000,1000000,1000000], target = 1
    **Output:** 999999
    **Explanation:** Winston called the func with all possible values of [l,r] and he always got 1000000, thus the min difference is 999999.
    

**Example 3:**
    
    
    **Input:** arr = [1,2,4,8,16], target = 0
    **Output:** 0
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `1 <= arr[i] <= 10^6`
  * `0 <= target <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Java n*log(max(arr)) solution, beats 83% — [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1.java`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1.java)

#### 📝 Explanation

**Intuition**

Sliding window that leverage the property of bitwise AND - performing AND can only decrese the value, so we can keep adding elements until we reach the value lesser than target. In that case there is no point in decreasing te value further because it will only make it further from the target. Instead we will start removing the elements from the left side until the value is bigger than target again.

**Complexity**

instead of calculating the size of bitCount array i've just hardcoded it to 21, but in theory it is proporionate to $$log(max(arr))$$
$$max(arr)$$ - biggest element in the array
- Time complexity:
 $$O(n * log(max(arr)))$$

- Space complexity:
$$O(log(max(arr))$$

_Explanation source: [original post](https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/solutions/7627703/)_

```java
import java.util.*;

public class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1 {
    
    public int closestToTarget(int[] arr, int target) {
        int left = 0;
        int right = 0;
        int[] bitCount = new int[21];
        int ans = Integer.MAX_VALUE;
        addToBitCount(bitCount, arr[0]);
        while (left < arr.length) {
            int val = bitwiseAndFromCount(bitCount);
            ans = Math.min(ans, Math.abs(target - val));
            if (val >= target && right < arr.length - 1) {
                right++;
                addToBitCount(bitCount, arr[right]);
            } else {
                removeFromBitCount(bitCount, arr[left]);
                if (left == right && left == arr.length - 1) {
                    break;
                } else if (left == right) {
                    left++;
                    right++;
                    addToBitCount(bitCount, arr[right]);
                } else {
                    left++;
                }
            }
        }
        return ans;
    }


    void addToBitCount(int[] arr, int val) {
        arr[20]++;
        for (int i = 0; i < 20; i++) {
            arr[i] += (val & (1 << i)) > 0 ? 1 : 0;
        }
    }

    void removeFromBitCount(int[] arr, int val) {
        arr[20]--;
        for (int i = 0; i < 20; i++) {
            arr[i] -= (val & (1 << i)) > 0 ? 1 : 0;
        }
    }

    int bitwiseAndFromCount(int[] arr) {
        int all = arr[20];
        int result = 0;
        for (int i = 0; i < 20; i++) {
            result |= arr[i] == all ? 1 << i : 0;
        }
        return result;
    }
}
```

### 💡 Approach 2: Solving the question using the Concepts of Bit Manipulation — [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2.java`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2.java)

#### 📝 Explanation

**Intuition**

The AND of a subarray only decreases as we extend the subarray, because adding more numbers can only turn 1-bits into 0, never the opposite. So for each starting index, we can maintain the AND values of subarrays ending at different points. This monotonic property lets us shrink the search space and find the minimum difference efficiently.

**Approach**

- Maintain a set `prevSet` of all possible AND values of subarrays ending at the previous index.
- For the current element `num`, build a new set `currSet`:
  - Start with `num` itself.
  - For each value in `prevSet`, compute `val & num` and insert it into `currSet`.
- While updating `currSet`, keep track of the minimum absolute difference between each candidate AND value and `target`.
- After processing the current element, replace `prevSet` with `currSet`.
- Finally, return the global minimum difference.

This works because the set of AND values shrinks quickly — each new AND operation can only reduce values, and there are at most `O(log(max(arr)))` distinct values per step.

**Complexity**

- **Time complexity:**
  - Each element generates at most `O(log(max(arr)))` distinct AND values.
  - For `n` elements, total complexity is **O(n · log(max(arr)))**.

- **Space complexity:**
  - We store sets of size at most `O(log(max(arr)))`.
  - So total space is **O(log(max(arr)))**.

_Explanation source: [original post](https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/solutions/7155197/)_

```java
import java.util.*;

public class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2 {
    public int closestToTarget(int[] arr, int target) {
        int ans = Integer.MAX_VALUE;
        Set<Integer> prevSet = new HashSet<>();

        for (int num : arr) {
            Set<Integer> currSet = new HashSet<>();
            currSet.add(num);
            ans = Math.min(ans, Math.abs(num - target));

            for (int val : prevSet) {
                int newVal = val & num;
                currSet.add(newVal);
                ans = Math.min(ans, Math.abs(newVal - target));
            }

            prevSet = currSet; // reuse for next iteration
        }

        return ans;
    }
}
```

### 💡 Approach 3: java segment Tree — [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3.java`](./Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/solutions/6948204/)_

```java
import java.util.*;

public class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3 {
    public int closestToTarget(int[] arr, int target) {
        SegTree sg = new SegTree(arr.length, arr);
        int ans = Integer.MAX_VALUE, n = arr.length;
        for (int i = 0; i < n; i++) {
            int l = i, r = n - 1;
            while (l <= r) {
                int mid = l + (r - l) / 2;
                int x = sg.find(0, 0, n - 1, i, mid, arr[i]);
                ans = Math.min(Math.abs(x - target), ans);
                if (x <= target) {
                    r = mid - 1;
                } else
                    l = mid + 1;
            }
        }

        return ans;
    }

    class SegTree {
        int[] seg;
        int[] arr;

        public SegTree(int n, int[] arr) {
            seg = new int[4 * n];
            this.arr = arr;
            build(0, 0, n - 1);
        }

        public void build(int i, int l, int r) {
            if (l == r) {
                seg[i] = arr[l];
                return;
            }
            int mid = l + (r - l) / 2;
            build(2 * i + 1, l, mid);
            build(2 * i + 2, mid + 1, r);
            seg[i] = seg[2 * i + 1] & seg[2 * i + 2];
        }

        public int find(int i, int tl, int tr, int l, int r, int ans) {
            // no overlap
            if (r < tl || l > tr) {
                return ans;
            }

            // full overlap
            if (l <= tl && tr <= r) {
                return seg[i] & ans;
            }
            // partial overlap
            int mid = tl + (tr - tl) / 2;
            if (r <= mid) {
                return find(2 * i + 1, tl, mid, l, r, ans);
            } else if (l > mid) {
                return find(2 * i + 2, mid + 1, tr, l, r, ans);
            }
            return find(2 * i + 1, tl, mid, l, r, ans) & find(2 * i + 2, mid + 1, tr, l, r, ans);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target/java/Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1Test.java)
- [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target/java/Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach2Test.java)
- [`Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1521_find_a_value_of_a_mysterious_function_closest_to_target/java/Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
