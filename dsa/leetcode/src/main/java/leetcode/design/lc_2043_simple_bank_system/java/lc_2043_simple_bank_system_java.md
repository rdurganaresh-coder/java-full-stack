<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #2043 — Simple Bank System

### *Design & Data Structures · Array, Hash Table, Design, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2043** | 🟡 Medium | Array, Hash Table, Design, Simulation | [`Solution2043_SimpleBankSystem_Approach1.java`](./Solution2043_SimpleBankSystem_Approach1.java) · [`Solution2043_SimpleBankSystem_Approach2.java`](./Solution2043_SimpleBankSystem_Approach2.java) · [`Solution2043_SimpleBankSystem_Approach3.java`](./Solution2043_SimpleBankSystem_Approach3.java) | [Open Problem](https://leetcode.com/problems/simple-bank-system/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have been tasked with writing a program for a popular bank that will automate all its incoming transactions (transfer, deposit, and withdraw). The bank has `n` accounts numbered from `1` to `n`. The initial balance of each account is stored in a **0-indexed** integer array `balance`, with the `(i + 1)^th` account having an initial balance of `balance[i]`.

Execute all the **valid** transactions. A transaction is **valid** if:

  * The given account number(s) are between `1` and `n`, and
  * The amount of money withdrawn or transferred from is **less than or equal** to the balance of the account.



Implement the `Bank` class:

  * `Bank(long[] balance)` Initializes the object with the **0-indexed** integer array `balance`.
  * `boolean transfer(int account1, int account2, long money)` Transfers `money` dollars from the account numbered `account1` to the account numbered `account2`. Return `true` if the transaction was successful, `false` otherwise.
  * `boolean deposit(int account, long money)` Deposit `money` dollars into the account numbered `account`. Return `true` if the transaction was successful, `false` otherwise.
  * `boolean withdraw(int account, long money)` Withdraw `money` dollars from the account numbered `account`. Return `true` if the transaction was successful, `false` otherwise.



**Example 1:**
    
    
    **Input**
    ["Bank", "withdraw", "transfer", "deposit", "transfer", "withdraw"]
    [[[10, 100, 20, 50, 30]], [3, 10], [5, 1, 20], [5, 20], [3, 4, 15], [10, 50]]
    **Output**
    [null, true, true, true, false, false]
    
    **Explanation**
    Bank bank = new Bank([10, 100, 20, 50, 30]);
    bank.withdraw(3, 10);    // return true, account 3 has a balance of $20, so it is valid to withdraw $10.
                             // Account 3 has $20 - $10 = $10.
    bank.transfer(5, 1, 20); // return true, account 5 has a balance of $30, so it is valid to transfer $20.
                             // Account 5 has $30 - $20 = $10, and account 1 has $10 + $20 = $30.
    bank.deposit(5, 20);     // return true, it is valid to deposit $20 to account 5.
                             // Account 5 has $10 + $20 = $30.
    bank.transfer(3, 4, 15); // return false, the current balance of account 3 is $10,
                             // so it is invalid to transfer $15 from it.
    bank.withdraw(10, 50);   // return false, it is invalid because account 10 does not exist.
    

**Constraints:**

  * `n == balance.length`
  * `1 <= n, account, account1, account2 <= 10^5`
  * `0 <= balance[i], money <= 10^12`
  * At most `10^4` calls will be made to **each** function `transfer`, `deposit`, `withdraw`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2043_SimpleBankSystem_Approach1.java`](./Solution2043_SimpleBankSystem_Approach1.java)

```java
import java.util.*;

public class Solution2043_SimpleBankSystem_Approach1 {
    class Bank {
    
        long[] balance;
    
        public Bank(long[] balance) {
            this.balance = balance;
        }
    
        public boolean transfer(int account1, int account2, long money) {
            if (
                account1 > balance.length ||
                account2 > balance.length ||
                balance[account1 - 1] < money
            ) {
                return false;
            }
            balance[account1 - 1] -= money;
            balance[account2 - 1] += money;
            return true;
        }
    
        public boolean deposit(int account, long money) {
            if (account > balance.length) {
                return false;
            }
            balance[account - 1] += money;
            return true;
        }
    
        public boolean withdraw(int account, long money) {
            if (account > balance.length || balance[account - 1] < money) {
                return false;
            }
            balance[account - 1] -= money;
            return true;
        }
    }
}
```

### 💡 Approach 2: Simple Bank System | Most Efficient | Java | C++ | Python3 | JS | TS | Go | C | C# — [`Solution2043_SimpleBankSystem_Approach2.java`](./Solution2043_SimpleBankSystem_Approach2.java)

#### 📝 Explanation

**Intuition**

- The problem involves simulating a simple banking system with three types of transactions: deposit, withdraw, and transfer. Each operation must validate the account numbers and ensure that sufficient balance exists for withdrawals and transfers. The first thought is to store the account balances in an array and update them directly while checking validity for each transaction.

**Approach**

1. Store the initial balances in an array and track the number of accounts.
2. Implement a helper method `valid(int acc)` to check if an account number is within bounds.
3. For each operation:
   - **Deposit:** Check if the account is valid, then add the money to the balance.
   - **Withdraw:** Check if the account is valid and has enough balance, then subtract the money.
   - **Transfer:** Check both accounts are valid and the source account has sufficient balance, then subtract from the source and add to the target account.
4. Return `true` if the transaction succeeds and `false` otherwise.
5. All operations are O(1) because they involve simple array access and arithmetic.

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/simple-bank-system/solutions/7298119/)_

```java
import java.util.*;

public class Solution2043_SimpleBankSystem_Approach2 {
    class Bank {
        private final long[] bal;
        private final int n;
    
        public Bank(long[] bal) {
            this.bal = bal;
            this.n = bal.length;
        }
    
        public boolean transfer(int from, int to, long amt) {
            if (!valid(from) || !valid(to) || bal[from - 1] < amt) return false;
            bal[from - 1] -= amt;
            bal[to - 1] += amt;
            return true;
        }
    
        public boolean deposit(int acc, long amt) {
            if (!valid(acc)) return false;
            bal[acc - 1] += amt;
            return true;
        }
    
        public boolean withdraw(int acc, long amt) {
            if (!valid(acc) || bal[acc - 1] < amt) return false;
            bal[acc - 1] -= amt;
            return true;
        }
    
        private boolean valid(int acc) {
            return acc > 0 && acc <= n;
        }
    }
}
```

### 💡 Approach 3: Simple Design — [`Solution2043_SimpleBankSystem_Approach3.java`](./Solution2043_SimpleBankSystem_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A simple design, just do checking, additions & subtractions.
C++, C ,Java, Python.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. declare member variables; it takes $O(n)$ of space

2. Use initial list for the constructor, it takes $O(n)$ of time

3. define the method `bool deposit(int account, long long money)`; it takes $O(1)$ of time

4. define `bool withdraw(int account, long long money)`; it takes  $O(1)$ of time:

5. Add a Java code.
6. Add a C++ variant which uses a global C-array POOL
7. Add a C code.
8. Add a Py3 code

_Explanation source: [original post](https://leetcode.com/problems/simple-bank-system/solutions/7301294/)_

```java
import java.util.*;

public class Solution2043_SimpleBankSystem_Approach3 {
    class Bank {
        long [] balance;
        int n;
        public Bank(long[] balance) {
            this.balance=balance;
            this.n=balance.length;
        }
        
        public boolean transfer(int account1, int account2, long money) {
            if (account1>n||account2>n||balance[account1-1]<money) 
                return false;
            balance[account1-1]-=money;
            balance[account2-1]+=money;
            return true;
        }
        
        public boolean deposit(int account, long money) {
            if (account>n) return false;
            balance[account-1]+=money;
            return true;
        }
        
        public boolean withdraw(int account, long money) {
            if (account>n||balance[account-1]<money) 
                return false;
            balance[account-1]-=money;
            return true;
        }
    }
    
    /**
     * Your Bank object will be instantiated and called as such:
     * Bank obj = new Bank(balance);
     * boolean param_1 = obj.transfer(account1,account2,money);
     * boolean param_2 = obj.deposit(account,money);
     * boolean param_3 = obj.withdraw(account,money);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2043_SimpleBankSystem_Approach1Test.java`](../../../../../../test/java/leetcode/design/lc_2043_simple_bank_system/java/Solution2043_SimpleBankSystem_Approach1Test.java)
- [`Solution2043_SimpleBankSystem_Approach2Test.java`](../../../../../../test/java/leetcode/design/lc_2043_simple_bank_system/java/Solution2043_SimpleBankSystem_Approach2Test.java)
- [`Solution2043_SimpleBankSystem_Approach3Test.java`](../../../../../../test/java/leetcode/design/lc_2043_simple_bank_system/java/Solution2043_SimpleBankSystem_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
