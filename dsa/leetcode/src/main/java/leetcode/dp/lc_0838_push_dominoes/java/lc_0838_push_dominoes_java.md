<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #838 — Push Dominoes

### *Dynamic Programming · Two Pointers, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#838** | 🟡 Medium | Two Pointers, String, Dynamic Programming | [`Solution0838_PushDominoes_Approach1.java`](./Solution0838_PushDominoes_Approach1.java) · [`Solution0838_PushDominoes_Approach2.java`](./Solution0838_PushDominoes_Approach2.java) · [`Solution0838_PushDominoes_Approach3.java`](./Solution0838_PushDominoes_Approach3.java) | [Open Problem](https://leetcode.com/problems/push-dominoes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` dominoes in a line, and we place each domino vertically upright. In the beginning, we simultaneously push some of the dominoes either to the left or to the right.

After each second, each domino that is falling to the left pushes the adjacent domino on the left. Similarly, the dominoes falling to the right push their adjacent dominoes standing on the right.

When a vertical domino has dominoes falling on it from both sides, it stays still due to the balance of the forces.

For the purposes of this question, we will consider that a falling domino expends no additional force to a falling or already fallen domino.

You are given a string `dominoes` representing the initial state where:

  * `dominoes[i] = 'L'`, if the `i^th` domino has been pushed to the left,
  * `dominoes[i] = 'R'`, if the `i^th` domino has been pushed to the right, and
  * `dominoes[i] = '.'`, if the `i^th` domino has not been pushed.



Return _a string representing the final state_.

**Example 1:**
    
    
    **Input:** dominoes = "RR.L"
    **Output:** "RR.L"
    **Explanation:** The first domino expends no additional force on the second domino.
    

**Example 2:**

![](./images/lc_0838_push_dominoes_img1.png)
    
    
    **Input:** dominoes = ".L.R...LR..L.."
    **Output:** "LL.RR.LLRRLL.."
    

**Constraints:**

  * `n == dominoes.length`
  * `1 <= n <= 10^5`
  * `dominoes[i]` is either `'L'`, `'R'`, or `'.'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0838_PushDominoes_Approach1.java`](./Solution0838_PushDominoes_Approach1.java)

```java
import java.util.*;

public class Solution0838_PushDominoes_Approach1 {
    public String pushDominoes(String dominoes) {
        int N = dominoes.length();
        int[] indexes = new int[N+2];
        char[] symbols = new char[N+2];
        int len = 1;
        indexes[0] = -1;
        symbols[0] = 'L';

        for (int i = 0; i < N; ++i)
            if (dominoes.charAt(i) != '.') {
                indexes[len] = i;
                symbols[len++] = dominoes.charAt(i);
            }

        indexes[len] = N;
        symbols[len++] = 'R';

        char[] ans = dominoes.toCharArray();
        for (int index = 0; index < len - 1; ++index) {
            int i = indexes[index], j = indexes[index+1];
            char x = symbols[index], y = symbols[index+1];
            char write;
            if (x == y) {
                for (int k = i+1; k < j; ++k)
                    ans[k] = x;
            } else if (x > y) { // RL
                for (int k = i+1; k < j; ++k)
                    ans[k] = k-i == j-k ? '.' : k-i < j-k ? 'R' : 'L';
            }
        }

        return String.valueOf(ans);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0838_PushDominoes_Approach2.java`](./Solution0838_PushDominoes_Approach2.java)

```java
import java.util.*;

public class Solution0838_PushDominoes_Approach2 {
    public String pushDominoes(String S) {
        char[] A = S.toCharArray();
        int N = A.length;
        int[] forces = new int[N];

        // Populate forces going from left to right
        int force = 0;
        for (int i = 0; i < N; ++i) {
            if (A[i] == 'R') force = N;
            else if (A[i] == 'L') force = 0;
            else force = Math.max(force - 1, 0);
            forces[i] += force;
        }

        // Populate forces going from right to left
        force = 0;
        for (int i = N-1; i >= 0; --i) {
            if (A[i] == 'L') force = N;
            else if (A[i] == 'R') force = 0;
            else force = Math.max(force - 1, 0);
            forces[i] -= force;
        }

        StringBuilder ans = new StringBuilder();
        for (int f: forces)
            ans.append(f > 0 ? 'R' : f < 0 ? 'L' : '.');
        return ans.toString();
    }
}
```

### 💡 Approach 3: Chain of Still Dominoes |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution0838_PushDominoes_Approach3.java`](./Solution0838_PushDominoes_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given a string `dominoes` which shows the dominoes moving towards a particular direction.
    - `dominoes[i] = 'L'` means that its **moving left**
    - `dominoes[i] = 'R'` means that its **moving right**
    - `dominoes[i] = '.'` means that its **still initially**
- We need to return the **final arrangement** of the dominoes.
- **For example :** for `dominoes = "LR.."`
- The setup of the dominoes is as follows,

- Therefore here simply the two dominoes on the right will be pushed by the dominoes on the left or at index `1`. And these two dominoes will fall towards the right so the final answer is `"LRRR"`.
---
**🚀 Using Two Pointers**

- The approach here is to compute this string in the form on `spans` or `chains of .'s / chain of still dominoes`.
- We use two pointers `curr` and `prev`
    - `curr` → stores the index of the **next L or R**
    - `prev` → stores the index of the **last L or R**
- We use a variable called `span` to compute the **length of the current chain** of still dominoes.
- So we only need to check for **3 cases** here :
**1️⃣ Case 1 → L...L or R...R**

- The case where the **next non still domino** is a **left** and the **last non still domino** is a **left** as well. (same for both being right)
- In this case our current domino will simply move to the left (or right if both are right) as it has no other options.
- So if a domino is placed between two dominoes, both moving in same direction. Then the domino moves in that direction as well.
- Let's take this case for `L...L` :

- So this is what happens to the dominoes in this case -->

- Similarly for `R...R` case all still dominoes fall towards right.
---
**2️⃣ Case 2 → L...R**

- As both **non dot dominoes** at `curr` and `prev` move in **opposite directions** so **no change** will be seen in the current chain of dominoes.
- Let's take the case `R...R` :

- So this is what happens in this case with both the extreme dominoes falling into their respective directions and the chain of dominoes in between staying still.

---
**3️⃣ Case 3 → R...L**

- As both the dominoes in `curr` and `prev` move in the **same direction** we need to check for the distance between the `prev` and `curr` from the domino at **centre** / **middle**.
- If the domino at the centre has **equal distance** from both `curr` and `prev` then it **does not fall** in any direction.
- Else it falls in whatever direction is closest to it (`curr` or `prev`).
- So we can simply consider for this case that :
- For `R...L`,
    - The **left half** of dominoes **fall towards right**
    - The **right half** of dominoes **fall towards left**
    - If the **middle domino** has **same distance** from `prev` and `curr` it **does not fall**.
- For the case `R.....L` this looks like,

- So as you can see what will happen visually looks like :

- Here as we discussed above,
    - The dominoes in the **left half** fall towards the **right** and
    - The dominoes in the **right half** fall towards the **left**.
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(n)$$
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/push-dominoes/solutions/6706297/)_

```java
import java.util.*;

public class Solution0838_PushDominoes_Approach3 {
    public String pushDominoes(String s) {
        s = "L" + s + "R";
        StringBuilder res = new StringBuilder();
        int prev = 0;
        for (int curr = 1; curr < s.length(); ++curr) {
            if (s.charAt(curr) == '.') continue;
            int span = curr - prev - 1;
            if (prev > 0)
                res.append(s.charAt(prev));
            if (s.charAt(prev) == s.charAt(curr)) {
                for (int i = 0; i < span; ++i)
                    res.append(s.charAt(prev));
            } else if (s.charAt(prev) == 'L' && s.charAt(curr) == 'R') {
                for (int i = 0; i < span; ++i)
                    res.append('.');
            } else {
                for (int i = 0; i < span / 2; ++i)
                    res.append('R');
                if (span % 2 == 1)
                    res.append('.');
                for (int i = 0; i < span / 2; ++i)
                    res.append('L');
            }
            prev = curr;
        }
        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0838_PushDominoes_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0838_push_dominoes/java/Solution0838_PushDominoes_Approach1Test.java)
- [`Solution0838_PushDominoes_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0838_push_dominoes/java/Solution0838_PushDominoes_Approach2Test.java)
- [`Solution0838_PushDominoes_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0838_push_dominoes/java/Solution0838_PushDominoes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
