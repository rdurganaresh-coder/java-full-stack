<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1169 — Invalid Transactions

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1169** | 🟡 Medium | Array, Hash Table, String, Sorting | [`Solution1169_InvalidTransactions.java`](./Solution1169_InvalidTransactions.java) | [Open Problem](https://leetcode.com/problems/invalid-transactions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A transaction is possibly invalid if:

  * the amount exceeds `$1000`, or;
  * if it occurs within (and including) `60` minutes of another transaction with the **same name** in a **different city**.



You are given an array of strings `transaction` where `transactions[i]` consists of comma-separated values representing the name, time (in minutes), amount, and city of the transaction.

Return a list of `transactions` that are possibly invalid. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** transactions = ["alice,20,800,mtv","alice,50,100,beijing"]
    **Output:** ["alice,20,800,mtv","alice,50,100,beijing"]
    **Explanation:** The first transaction is invalid because the second transaction occurs within a difference of 60 minutes, have the same name and is in a different city. Similarly the second one is invalid too.

**Example 2:**
    
    
    **Input:** transactions = ["alice,20,800,mtv","alice,50,1200,mtv"]
    **Output:** ["alice,50,1200,mtv"]
    

**Example 3:**
    
    
    **Input:** transactions = ["alice,20,800,mtv","bob,50,1200,mtv"]
    **Output:** ["bob,50,1200,mtv"]
    

**Constraints:**

  * `transactions.length <= 1000`
  * Each `transactions[i]` takes the form `"{name},{time},{amount},{city}"`
  * Each `{name}` and `{city}` consist of lowercase English letters, and have lengths between `1` and `10`.
  * Each `{time}` consist of digits, and represent an integer between `0` and `1000`.
  * Each `{amount}` consist of digits, and represent an integer between `0` and `2000`.

---

## ☕ Java Solutions

### 💡 Approach 1: 95% Beats || Easy & Simple JAVA Solution — [`Solution1169_InvalidTransactions.java`](./Solution1169_InvalidTransactions.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/invalid-transactions/solutions/7556047/)_

```java
import java.util.*;

public class Solution1169_InvalidTransactions {
    class Transaction{
        String name;
        int time;
        int amount;
        String place;
        public Transaction(String line){
            String[] arr = line.split(",");
            name = arr[0];
            time = Integer.parseInt(arr[1]);
            amount = Integer.parseInt(arr[2]);
            place = arr[3];
        }
    }
    public List<String> invalidTransactions(String[] transactions) {
        List<String> invalid = new ArrayList<>();
        HashMap<String, List<Transaction>> map = new HashMap<>();
		
        for(String transaction : transactions){
            Transaction t = new Transaction(transaction);
            map.putIfAbsent(t.name, new ArrayList<>());
            map.get(t.name).add(t);
        }
		
        for(String transaction : transactions){
            Transaction t = new Transaction(transaction);
            if(!isValid(t, map.get(t.name))){
                invalid.add(transaction);
            }
        }
        return invalid;
    }
    public boolean isValid(Transaction t, List<Transaction> list){
        if(t.amount > 1000){
			return false;
		}
        for(Transaction ta : list){
            if(Math.abs(ta.time - t.time) <= 60 && !ta.place.equals(t.place)){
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

- [`Solution1169_InvalidTransactionsTest.java`](../../../../../../test/java/leetcode/strings/lc_1169_invalid_transactions/java/Solution1169_InvalidTransactionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
