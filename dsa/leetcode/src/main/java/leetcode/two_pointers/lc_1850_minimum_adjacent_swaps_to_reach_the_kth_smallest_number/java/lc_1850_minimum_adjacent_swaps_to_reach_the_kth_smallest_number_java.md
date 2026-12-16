<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1850 — Minimum Adjacent Swaps to Reach the Kth Smallest Number

### *Sliding Window & Two Pointers · Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1850** | 🟡 Medium | Two Pointers, String, Greedy | [`Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1.java`](./Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1.java) · [`Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2.java`](./Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num`, representing a large integer, and an integer `k`.

We call some integer **wonderful** if it is a **permutation** of the digits in `num` and is **greater in value** than `num`. There can be many wonderful integers. However, we only care about the **smallest-valued** ones.

  * For example, when `num = "5489355142"`: 
    * The 1^st smallest wonderful integer is `"5489355214"`.
    * The 2^nd smallest wonderful integer is `"5489355241"`.
    * The 3^rd smallest wonderful integer is `"5489355412"`.
    * The 4^th smallest wonderful integer is `"5489355421"`.



Return _the**minimum number of adjacent digit swaps** that needs to be applied to _`num` _to reach the_`k^th` _**smallest wonderful** integer_.

The tests are generated in such a way that `k^th` smallest wonderful integer exists.

**Example 1:**
    
    
    **Input:** num = "5489355142", k = 4
    **Output:** 2
    **Explanation:** The 4^th smallest wonderful number is "5489355421". To get this number:
    - Swap index 7 with index 8: "5489355 _14_ 2" -> "5489355 _41_ 2"
    - Swap index 8 with index 9: "54893554 _12_ " -> "54893554 _21_ "
    

**Example 2:**
    
    
    **Input:** num = "11112", k = 4
    **Output:** 4
    **Explanation:** The 4^th smallest wonderful number is "21111". To get this number:
    - Swap index 3 with index 4: "111 _12_ " -> "111 _21_ "
    - Swap index 2 with index 3: "11 _12_ 1" -> "11 _21_ 1"
    - Swap index 1 with index 2: "1 _12_ 11" -> "1 _21_ 11"
    - Swap index 0 with index 1: "_12_ 111" -> "_21_ 111"
    

**Example 3:**
    
    
    **Input:** num = "00123", k = 1
    **Output:** 1
    **Explanation:** The 1^st smallest wonderful number is "00132". To get this number:
    - Swap index 3 with index 4: "001 _23_ " -> "001 _32_ "
    

**Constraints:**

  * `2 <= num.length <= 1000`
  * `1 <= k <= 1000`
  * `num` only consists of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Java Clean Code || Beginner Friendly || Beats 82.76% ✅ — [`Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1.java`](./Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1.java)

#### 📝 Explanation

**Similar Problems**

https://leetcode.com/problems/next-permutation/description/
https://leetcode.com/problems/next-greater-element-iii/description/

**Complexity**

- Time complexity: O(N * K)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/solutions/7514145/)_

```java
import java.util.*;

public class Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1 {
    public int getMinSwaps(String num, int k) {
        int [] nums = new int[num.length()];

        for(int i=0; i<num.length(); i++){
            nums[i] = num.charAt(i) - '0';
        }

        int [] kthSmallestPerm = findKthPermutation(nums.clone(), k);

        int minSwaps = findMinSwaps(nums, kthSmallestPerm);
        return minSwaps;

    }

    private int[] findKthPermutation(int [] arr, int k){
        while(k-->0){
            computeNextPerm(arr);
        }
        return arr;
    }
    private void computeNextPerm(int [] arr){
        int i = arr.length-2;

       // find the first element value which is smaller than next element breaks the non decreasing order from right
        while(i>=0 && arr[i] >= arr[i+1]) i--;

         //find index which is just greater than that index value
        if(i>=0){
            int j = arr.length-1;
            while(j>=0 && arr[i] >= arr[j]) j--;
            swaps(arr, i,j);
        }
        // we know that the right section is in decreasing order so we can revers it to get smallest permutation
        reverse(arr, i+1);
    }
    private void swaps(int [] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private void reverse(int [] arr, int i){
        int j = arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    private int findMinSwaps(int [] nums, int [] kthPermutation ){
        int i=0;
        int n = nums.length;

        int cntMinSwaps =0;

        while(i<n){

            // find the correct position of matched value
            int j = i;
            while(j< n && nums[i]  != kthPermutation[j]) j++;

            
            while(j>i){
                swaps(kthPermutation,j-1, j );
                cntMinSwaps++;
                j--;
            }
            i++;
        }
        return cntMinSwaps;

    }

}
```

### 💡 Approach 2: Minimum Adjacent Swaps to Reach the Kth Smallest Number | Greedy | Two pointers — [`Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2.java`](./Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/solutions/8626874/)_

```java
import java.util.*;

public class Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2 {
    private char[] arr;
    private int m;

    public int getMinSwaps(String num, int k) {
        this.m = num.length();
        this.arr = num.toCharArray();

        while (--k > -1) {
            char prev = arr[m - 1];
            int x = -1, y = -1;

            for (int i = m - 2; i >= 0; i--) {
                char cur = arr[i];

                if (cur < prev) {
                    int mnIndx = i + 1;
                    char mn = arr[mnIndx];

                    for (int j = i + 1; j < m; j++) {
                        char d = arr[j];

                        if ((d > cur) && (d <= mn)) {
                            mn = d; mnIndx = j;
                        }
                    }

                    x = i; y = mnIndx; 
                    swap(x, y);
                    break;
                } 

                prev = cur;
            } 
        } 

        char[] str = num.toCharArray();

        int cnt = 0;

        for (int i = 0; i < m; i++) {
            char a = str[i], b = arr[i];

            if (a != b) {
                int indx = i + 1; 

                for (int j = i + 1; j < m; j++) {
                    if (str[j] == b) {
                        cnt += j - i;

                        for (int u = j - 1; u >= i; u--) {
                            char help = str[u + 1];
                            str[u + 1] = str[u];
                            str[u] = help;
                        }

                        break;
                    } 
                }
            }
        }

        return cnt;
    } 

    public void swap(int x, int y) {
        char temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;

        int left = x + 1, right = m - 1;
        while (left < right) {
            char t = arr[left];
            arr[left] = arr[right];
            arr[right] = t;

            left++; right--;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1850_minimum_adjacent_swaps_to_reach_the_kth_smallest_number/java/Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1Test.java)
- [`Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1850_minimum_adjacent_swaps_to_reach_the_kth_smallest_number/java/Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
