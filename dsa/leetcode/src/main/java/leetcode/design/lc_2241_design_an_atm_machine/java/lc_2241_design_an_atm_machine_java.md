<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2241 — Design an ATM Machine

### *Design & Data Structures · Array, Greedy, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2241** | 🟡 Medium | Array, Greedy, Design | [`Solution2241_DesignAnAtmMachine.java`](./Solution2241_DesignAnAtmMachine.java) | [Open Problem](https://leetcode.com/problems/design-an-atm-machine/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an ATM machine that stores banknotes of `5` denominations: `20`, `50`, `100`, `200`, and `500` dollars. Initially the ATM is empty. The user can use the machine to deposit or withdraw any amount of money.

When withdrawing, the machine prioritizes using banknotes of **larger** values.

  * For example, if you want to withdraw `$300` and there are `2` `$50` banknotes, `1` `$100` banknote, and `1` `$200` banknote, then the machine will use the `$100` and `$200` banknotes.
  * However, if you try to withdraw `$600` and there are `3` `$200` banknotes and `1` `$500` banknote, then the withdraw request will be rejected because the machine will first try to use the `$500` banknote and then be unable to use banknotes to complete the remaining `$100`. Note that the machine is **not** allowed to use the `$200` banknotes instead of the `$500` banknote.



Implement the ATM class:

  * `ATM()` Initializes the ATM object.
  * `void deposit(int[] banknotesCount)` Deposits new banknotes in the order `$20`, `$50`, `$100`, `$200`, and `$500`.
  * `int[] withdraw(int amount)` Returns an array of length `5` of the number of banknotes that will be handed to the user in the order `$20`, `$50`, `$100`, `$200`, and `$500`, and update the number of banknotes in the ATM after withdrawing. Returns `[-1]` if it is not possible (do **not** withdraw any banknotes in this case).



**Example 1:**
    
    
    **Input**
    ["ATM", "deposit", "withdraw", "deposit", "withdraw", "withdraw"]
    [[], [[0,0,1,2,1]], [600], [[0,1,0,1,1]], [600], [550]]
    **Output**
    [null, null, [0,0,1,0,1], null, [-1], [0,1,0,0,1]]
    
    **Explanation**
    ATM atm = new ATM();
    atm.deposit([0,0,1,2,1]); // Deposits 1 $100 banknote, 2 $200 banknotes,
                              // and 1 $500 banknote.
    atm.withdraw(600);        // Returns [0,0,1,0,1]. The machine uses 1 $100 banknote
                              // and 1 $500 banknote. The banknotes left over in the
                              // machine are [0,0,0,2,0].
    atm.deposit([0,1,0,1,1]); // Deposits 1 $50, $200, and $500 banknote.
                              // The banknotes in the machine are now [0,1,0,3,1].
    atm.withdraw(600);        // Returns [-1]. The machine will try to use a $500 banknote
                              // and then be unable to complete the remaining $100,
                              // so the withdraw request will be rejected.
                              // Since the request is rejected, the number of banknotes
                              // in the machine is not modified.
    atm.withdraw(550);        // Returns [0,1,0,0,1]. The machine uses 1 $50 banknote
                              // and 1 $500 banknote.

**Constraints:**

  * `banknotesCount.length == 5`
  * `0 <= banknotesCount[i] <= 10^9`
  * `1 <= amount <= 10^9`
  * At most `5000` calls **in total** will be made to `withdraw` and `deposit`.
  * At least **one** call will be made to each function `withdraw` and `deposit`.
  * Sum of `banknotesCount[i]` in all deposits doesn't exceed `10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2241_DesignAnAtmMachine.java`](./Solution2241_DesignAnAtmMachine.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

```

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class ATM {

    long[] denoms = {20, 50, 100, 200, 500};
    long[] stores;

    public ATM() {
        stores = new long[5];
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < 5; i++) {
            stores[i] += banknotesCount[i];
        }
    }

    public int[] withdraw(int amount) {
        long[] ans = new long[5];
        int index = 4;
        while (amount > 0 && index >= 0) {
            long takethismany = Math.min(amount / denoms[index], stores[index]);
            ans[index] = takethismany;
            amount -= takethismany * denoms[index];
            index--;
        }

        if (amount != 0) {
            return new int[]{-1};
        } else {
            for (int i = 0; i < 5; i++) {
                stores[i] -= ans[i];
            }
            return Arrays.stream(ans).mapToInt(i -> (int) i).toArray();
        }
    }

}

_Explanation source: [original post](https://leetcode.com/problems/design-an-atm-machine/solutions/1953723/)_

```java
import java.util.*;

public class Solution2241_DesignAnAtmMachine {
    class ATM {
    
        public ATM() {
            
        }
        
        public void deposit(int[] banknotesCount) {
            
        }
        
        public int[] withdraw(int amount) {
            
        }
    }
    
    /**
     * Your ATM object will be instantiated and called as such:
     * ATM obj = new ATM();
     * obj.deposit(banknotesCount);
     * int[] param_2 = obj.withdraw(amount);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2241_DesignAnAtmMachineTest.java`](../../../../../../test/java/leetcode/design/lc_2241_design_an_atm_machine/java/Solution2241_DesignAnAtmMachineTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
