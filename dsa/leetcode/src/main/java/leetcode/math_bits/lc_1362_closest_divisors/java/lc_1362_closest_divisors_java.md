<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1362 — Closest Divisors

### *Bit Manipulation & Math · Math, Prime Factorization*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1362** | 🟡 Medium | Math, Prime Factorization | [`Solution1362_ClosestDivisors_Approach1.java`](./Solution1362_ClosestDivisors_Approach1.java) · [`Solution1362_ClosestDivisors_Approach2.java`](./Solution1362_ClosestDivisors_Approach2.java) · [`Solution1362_ClosestDivisors_Approach3.java`](./Solution1362_ClosestDivisors_Approach3.java) | [Open Problem](https://leetcode.com/problems/closest-divisors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `num`, find the closest two integers in absolute difference whose product equals `num + 1` or `num + 2`.

Return the two integers in any order.

**Example 1:**
    
    
    **Input:** num = 8
    **Output:** [3,3]
    **Explanation:** For num + 1 = 9, the closest divisors are 3 & 3, for num + 2 = 10, the closest divisors are 2 & 5, hence 3 & 3 is chosen.
    

**Example 2:**
    
    
    **Input:** num = 123
    **Output:** [5,25]
    

**Example 3:**
    
    
    **Input:** num = 999
    **Output:** [40,25]
    

**Constraints:**

  * `1 <= num <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🧠 **Greedy Math Approach** | 🔥 Efficient | ✅ Java | 🧩 Closest Divisors Problem — [`Solution1362_ClosestDivisors_Approach1.java`](./Solution1362_ClosestDivisors_Approach1.java)

#### 📝 Explanation

**🔍 Problem Understanding**

You're given an integer `num`, and you need to find two integers `a` and `b` such that:
- ✅ `a * b == num + 1` **or** `a * b == num + 2`
- 🎯 The absolute difference `|a - b|` is **minimized**.

🔁 Return the pair `(a, b)` with the **smallest difference**.

---

**💡 Intuition**

Instead of working with `num` directly (which might be a prime or hard to factor),
we try both `num + 1` and `num + 2`.
It's guaranteed that one of them will be **non-prime** and hence have factors close to each other.

🔎 Start from the square root — closest divisors tend to cluster there.

---

**🚀 Approach**

1. For both `num + 1` and `num + 2`, attempt to find a factor pair `(a, b)`.
2. Start from `sqrt(num+1)` or `sqrt(num+2)` and go downward.
3. First divisor `i` such that `num % i == 0` gives the optimal `(i, num/i)`.
4. Compare both pairs and return the one with the **smallest absolute difference**.

---

**📊 Complexity**

- 🕒 **Time complexity**:
  $$O(\sqrt{num})$$ — We iterate down from √num to 1 for two numbers.

- 🧠 **Space complexity**:
  $$O(1)$$ — Constant space used for storing results.

---

**🧪 Example**

📥 Input: `num = 8`

🧮 Try `num + 1 = 9` → divisors: **(3, 3)** → difference = 0
🧮 Try `num + 2 = 10` → divisors: **(2, 5)** → difference = 3

✅ Return: `[3, 3]`

---

**🧾 Code (Java)**

**🏁 Final Thoughts**

✅ Smart use of square root saves time
⚡ Greedy yet clean and optimal
🧮 No need for sorting or complex math — just factorization

---
💬 Let me know if you'd like:

**🧠 A Python/C++ translation**

**📊 A visual diagram explanation**

_Explanation source: [original post](https://leetcode.com/problems/closest-divisors/solutions/7047442/)_

```java
import java.util.*;

public class Solution1362_ClosestDivisors_Approach1 {
    public int[] closestDivisors(int num) {
        int[] result1 = getPair(num + 1);
        int[] result2 = getPair(num + 2);
        
        // Return the pair with smaller absolute difference
        if (Math.abs(result1[1] - result1[0]) <= Math.abs(result2[1] - result2[0])) {
            return result1;
        } else {
            return result2;
        }
    }

    // Helper to find closest divisor pair
    private int[] getPair(int num) {
        int sqrt = (int) Math.sqrt(num);
        for (int i = sqrt; i >= 1; i--) {
            if (num % i == 0) {
                return new int[]{i, num / i};
            }
        }
        return new int[]{1, num}; // fallback
    }
}
```

### 💡 Approach 2: Simple Beginner Friendly Explanation  — [`Solution1362_ClosestDivisors_Approach2.java`](./Solution1362_ClosestDivisors_Approach2.java)

#### 📝 Explanation

**Intuition**

1️⃣ The task is to find two divisors of either (num+1) or (num+2) that are closest to each other.
2️⃣ Why num+1 and num+2? Because one of them must be even, ensuring better divisor pairs.
3️⃣ For each candidate (num+1 and num+2), check divisors up to √(num+1) and √(num+2).
4️⃣ Whenever a divisor pair (i, x/i) is found, compute their difference.
5️⃣ Track the pair with the minimum difference.
6️⃣ Return that pair as the answer.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Initialize minDiff = ∞ and ans = [0,0].
2️⃣ For num+1:
   - Loop i from 1 to √(num+1).
   - If divisible, compute pair (i, (num+1)/i).
   - Update ans if difference smaller.
   - If perfect square, return immediately.
3️⃣ Repeat same for num+2.
4️⃣ Return the best pair found.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(√n) → divisor search for num+1 and num+2

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1) → only variables used

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/closest-divisors/solutions/8433918/)_

```java
import java.util.*;

public class Solution1362_ClosestDivisors_Approach2 {
    public int[] closestDivisors(int num) {
        int[] ans = new int[2];
        int minDiff = Integer.MAX_VALUE;
        
        for (int x : new int[]{num+1, num+2}) {
            for (int i = 1; i * i <= x; i++) {
                if (x % i == 0) {
                    int j = x / i;
                    if (Math.abs(i - j) < minDiff) {
                        minDiff = Math.abs(i - j);
                        ans[0] = i;
                        ans[1] = j;
                    }
                    if (i == j) return new int[]{i, j};
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Easiest Solution using brute force in hinglish in java — [`Solution1362_ClosestDivisors_Approach3.java`](./Solution1362_ClosestDivisors_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Why num+1 and num+2?

The problem guarantees that the answer exists if we check both num+1 and num+2. One of them will have a divisor pair that is close enough.

How to find divisors?

For a given number i, divisors always come in pairs (j, i/j).

Example: if i = 36, divisors are (1,36), (2,18), (3,12), (4,9), (6,6).

The pair (j, i/j) with the smallest difference will be the closest divisors.

Efficient checking:

Instead of looping till i, we only loop till √i.

Because if j divides i, then i/j is the paired divisor.

Final step:

Compare pairs from both (num+1) and (num+2).

Pick the pair with the minimum absolute difference.

**Approach**

Just checking both num +1 and num + 2 using brute force.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(✓n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)

_Explanation source: [original post](https://leetcode.com/problems/closest-divisors/solutions/7160563/)_

```java
import java.util.*;

public class Solution1362_ClosestDivisors_Approach3 {
    public int[] closestDivisors(int num) {
        int ans [] = new int[2]; // jisme apna answer sttore karwayege
        int minDiff = Integer.MAX_VALUE; // To check minimum divisor diffreence

        for(int i = num + 1; i <= num+2; i++){ // two times number bdha kr dekhege jiska diff kam ayega wo hmara answer hoyega
            for(int j =1; j*j <= i; j++){ // jo number aarha usko divide krke uska dic=visor nikalege sbke sath
                if(i % j == 0) { // agar divide horha to --> a , b me store krwa lege
                    int a =j; 
                    int b = i/j;

                    int diff = Math.abs(a -b); // diff dekhege jiska kam hoga usko ans wale array m store krwalege

                    if(diff < minDiff){
                        minDiff = diff;
                        ans[0] =a;
                        ans[1] = b;
                    }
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

- [`Solution1362_ClosestDivisors_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1362_closest_divisors/java/Solution1362_ClosestDivisors_Approach1Test.java)
- [`Solution1362_ClosestDivisors_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1362_closest_divisors/java/Solution1362_ClosestDivisors_Approach2Test.java)
- [`Solution1362_ClosestDivisors_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1362_closest_divisors/java/Solution1362_ClosestDivisors_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
