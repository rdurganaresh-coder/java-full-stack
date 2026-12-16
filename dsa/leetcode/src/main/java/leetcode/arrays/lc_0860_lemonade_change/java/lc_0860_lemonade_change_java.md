<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #860 — Lemonade Change

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#860** | 🟢 Easy | Array, Greedy | [`Solution0860_LemonadeChange_Approach1.java`](./Solution0860_LemonadeChange_Approach1.java) · [`Solution0860_LemonadeChange_Approach2.java`](./Solution0860_LemonadeChange_Approach2.java) | [Open Problem](https://leetcode.com/problems/lemonade-change/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

At a lemonade stand, each lemonade costs `$5`. Customers are standing in a queue to buy from you and order one at a time (in the order specified by bills). Each customer will only buy one lemonade and pay with either a `$5`, `$10`, or `$20` bill. You must provide the correct change to each customer so that the net transaction is that the customer pays `$5`.

Note that you do not have any change in hand at first.

Given an integer array `bills` where `bills[i]` is the bill the `i^th` customer pays, return `true` _if you can provide every customer with the correct change, or_ `false` _otherwise_.

**Example 1:**
    
    
    **Input:** bills = [5,5,5,10,20]
    **Output:** true
    **Explanation:** 
    From the first 3 customers, we collect three $5 bills in order.
    From the fourth customer, we collect a $10 bill and give back a $5.
    From the fifth customer, we give a $10 bill and a $5 bill.
    Since all customers got correct change, we output true.
    

**Example 2:**
    
    
    **Input:** bills = [5,5,10,10,20]
    **Output:** false
    **Explanation:** 
    From the first two customers in order, we collect two $5 bills.
    For the next two customers in order, we collect a $10 bill and give back a $5 bill.
    For the last customer, we can not give the change of $15 back because we only have two $10 bills.
    Since not every customer received the correct change, the answer is false.
    

**Constraints:**

  * `1 <= bills.length <= 10^5`
  * `bills[i]` is either `5`, `10`, or `20`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0860_LemonadeChange_Approach1.java`](./Solution0860_LemonadeChange_Approach1.java)

```java
import java.util.*;

public class Solution0860_LemonadeChange_Approach1 {

    public boolean lemonadeChange(int[] bills) {
        // Count of $5 and $10 bills in hand
        int fiveDollarBills = 0;
        int tenDollarBills = 0;

        // Iterate through each customer's bill
        for (int customerBill : bills) {
            if (customerBill == 5) {
                // Just add it to our count
                fiveDollarBills++;
            } else if (customerBill == 10) {
                // We need to give $5 change
                if (fiveDollarBills > 0) {
                    fiveDollarBills--;
                    tenDollarBills++;
                } else {
                    // Can't provide change, return false
                    return false;
                }
            } else { // customerBill == 20
                // We need to give $15 change
                if (tenDollarBills > 0 && fiveDollarBills > 0) {
                    // Give change as one $10 and one $5
                    fiveDollarBills--;
                    tenDollarBills--;
                } else if (fiveDollarBills >= 3) {
                    // Give change as three $5
                    fiveDollarBills -= 3;
                } else {
                    // Can't provide change, return false
                    return false;
                }
            }
        }
        // If we've made it through all customers, return true
        return true;
    }
}
```

### 💡 Approach 2: 💢☠💫Easiest 🎯 C++✅Python3🐍✅Java✅C✅Python🐍✅C#✅💥🔥💫Explained☠💥🔥 Beats 💯 — [`Solution0860_LemonadeChange_Approach2.java`](./Solution0860_LemonadeChange_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
     O(n)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
     O(1)

_Explanation source: [original post](https://leetcode.com/problems/lemonade-change/solutions/5639858/)_

```java
import java.util.*;

//Java Code
public class Solution0860_LemonadeChange_Approach2 {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int bill : bills) {
            if( bill == 5)
                five++;
            
            else if( bill == 10) {
                if( five >= 1) {
                    five--;
                    ten++;
                }
                else
                    return false;
            }
            else {
                if(five >= 1 && ten >= 1) {
                    ten--;
                    five--;
                }
                else if( five >= 3)
                    five -= 3;
                else
                    return false;
            }
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0860_LemonadeChange_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0860_lemonade_change/java/Solution0860_LemonadeChange_Approach1Test.java)
- [`Solution0860_LemonadeChange_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0860_lemonade_change/java/Solution0860_LemonadeChange_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
