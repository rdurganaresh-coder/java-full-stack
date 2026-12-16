<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #777 — Swap Adjacent in LR String

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#777** | 🟡 Medium | Two Pointers, String | [`Solution0777_SwapAdjacentInLrString_Approach1.java`](./Solution0777_SwapAdjacentInLrString_Approach1.java) · [`Solution0777_SwapAdjacentInLrString_Approach2.java`](./Solution0777_SwapAdjacentInLrString_Approach2.java) | [Open Problem](https://leetcode.com/problems/swap-adjacent-in-lr-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a string composed of `'L'`, `'R'`, and `'X'` characters, like `"RXXLRXRXL"`, a move consists of either replacing one occurrence of `"XL"` with `"LX"`, or replacing one occurrence of `"RX"` with `"XR"`. Given the starting string `start` and the ending string `result`, return `True` if and only if there exists a sequence of moves to transform `start` to `result`.

**Example 1:**
    
    
    **Input:** start = "RXXLRXRXL", result = "XRLXXRRLX"
    **Output:** true
    **Explanation:** We can transform start to result following these steps:
    RXXLRXRXL ->
    XRXLRXRXL ->
    XRLXRXRXL ->
    XRLXXRRXL ->
    XRLXXRRLX
    

**Example 2:**
    
    
    **Input:** start = "X", result = "L"
    **Output:** false
    

**Constraints:**

  * `1 <= start.length <= 10^4`
  * `start.length == result.length`
  * Both `start` and `result` will only consist of characters in `'L'`, `'R'`, and `'X'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple and Easy Explained || aao chill kr k dekhe || java || C++|| python  — [`Solution0777_SwapAdjacentInLrString_Approach1.java`](./Solution0777_SwapAdjacentInLrString_Approach1.java)

#### 📝 Explanation

**🧠 Intuition(Thoda Chill Style mein):-**

<!-- Describe your first thoughts on how to solve this problem. -->

Soch lo tumhare paas 2 strings hain — start aur result.
Ye strings sirf 'L', 'R', aur 'X' se bani hoti hain:

- 'L' → lazy banda, sirf left ja sakta hai 😴

- 'R' → racer type banda, sirf right bhaagta hai 🏃‍♂️

- 'X' → khaali seat, bas chill kar rahi hai 😎

Ab tumhe check karna hai:
Kya hum start ko result mein convert kar sakte hain, bina rules todhe?

**✅ Approach:-**

<!-- Describe your approach to solving the problem. -->
1) Do pointer lo, i for start, aur j for result.

2) Jab tak dono strings finish nahi hote:

   - 'X' mil jaaye? Kya tension? Skip karo — vo toh side character hai 😅

    - Jab real characters milte hain (i.e. 'L' ya 'R'), tab:

       - Agar start[i] != result[j] → mismatch hai bhai! Return false ❌

       - Agar character 'L' hai aur j > i → Bhai ye left jaane wala banda right chala gaya? Rule break! ❌

       - Agar 'R' hai aur j < i → Racer peeche kaise aa gaya? Rule break again! ❌

3)  Agar koi ek pointer end pe pahuch gaya aur doosra nahi — mismatch hai → return false.

4) Agar sab kuch sahi chala, no rule break, no mismatch → return true ✅
Matlab transformation is valid!

**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/swap-adjacent-in-lr-string/solutions/6929618/)_

```java
import java.util.*;

public class Solution0777_SwapAdjacentInLrString_Approach1 {
    public boolean canTransform(String start, String result) {
        int n = start.length();
        int i = 0, j = 0;

        while (i < n || j < n) {
            while (i < n && start.charAt(i) == 'X') i++;
            while (j < n && result.charAt(j) == 'X') j++;

            if ((i == n) ^ (j == n)) return false;

            if (i < n && j < n) {
                char c1 = start.charAt(i);
                char c2 = result.charAt(j);

                if (c1 != c2) return false;
                if (c1 == 'L' && j > i) return false;
                if (c1 == 'R' && j < i) return false;
            }

            i++;
            j++;
        }

        return true;
    }
}
```

### 💡 Approach 2: Simple and Very Easy explanation || Two Pointer Approach || Easy to understand — [`Solution0777_SwapAdjacentInLrString_Approach2.java`](./Solution0777_SwapAdjacentInLrString_Approach2.java)

#### 📝 Explanation

**Approach**

We use two pointers `i` and `j` to traverse `start` and `result`.

1. Skip all `X` characters because they represent empty spaces.
2. The order of `L` and `R` must remain the same in both strings.
3. `L` can move only to the left, so its position in `start` must be greater than or equal to its position in `result`.
4. `R` can move only to the right, so its position in `start` must be less than or equal to its position in `result`.
5. If all conditions are satisfied, return `true`.

**Why It Works**

The allowed moves are:

- `XL -> LX` : `L` moves left.
- `RX -> XR` : `R` moves right.

Therefore, `L` can never move right and `R` can never move left. Also, `L` and `R` can never cross each other.

**Complexity**

- Time Complexity: `O(n)`
- Space Complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/swap-adjacent-in-lr-string/solutions/8492698/)_

```java
import java.util.*;

public class Solution0777_SwapAdjacentInLrString_Approach2 {
    public boolean canTransform(String start, String result) {
        
        int i=0;
        int j=0;
        int n=start.length();

        while(i<n || j<n){

            while(i<n && start.charAt(i)=='X') i++;
            while(j<n && result.charAt(j)=='X')j++;

            if(i==n || j==n){
                return i==n && j==n;
            }

            if(start.charAt(i)!=result.charAt(j)) return false;
            
            if(start.charAt(i)=='L'&& i<j) return false;

            if(start.charAt(i)=='R'&& i>j) return false;

            i++;
            j++;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0777_SwapAdjacentInLrString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0777_swap_adjacent_in_lr_string/java/Solution0777_SwapAdjacentInLrString_Approach1Test.java)
- [`Solution0777_SwapAdjacentInLrString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0777_swap_adjacent_in_lr_string/java/Solution0777_SwapAdjacentInLrString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
