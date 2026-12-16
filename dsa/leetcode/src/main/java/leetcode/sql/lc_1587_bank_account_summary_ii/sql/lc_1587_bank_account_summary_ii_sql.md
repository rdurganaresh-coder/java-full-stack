<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1587 — Bank Account Summary II

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1587** | 🟢 Easy | Database | [`Solution1587_BankAccountSummaryIi.sql`](./Solution1587_BankAccountSummaryIi.sql) | [Open Problem](https://leetcode.com/problems/bank-account-summary-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Users`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | account      | int     |
    | name         | varchar |
    +--------------+---------+
    account is the primary key (column with unique values) for this table.
    Each row of this table contains the account number of each user in the bank.
    There will be no two users having the same name in the table.
    

Table: `Transactions`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | trans_id      | int     |
    | account       | int     |
    | amount        | int     |
    | transacted_on | date    |
    +---------------+---------+
    trans_id is the primary key (column with unique values) for this table.
    Each row of this table contains all changes made to all accounts.
    amount is positive if the user received money and negative if they transferred money.
    All accounts start with a balance of 0.
    

Write a solution to report the name and balance of users with a balance higher than `10000`. The balance of an account is equal to the sum of the amounts of all transactions involving that account.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Users table:
    +------------+--------------+
    | account    | name         |
    +------------+--------------+
    | 900001     | Alice        |
    | 900002     | Bob          |
    | 900003     | Charlie      |
    +------------+--------------+
    Transactions table:
    +------------+------------+------------+---------------+
    | trans_id   | account    | amount     | transacted_on |
    +------------+------------+------------+---------------+
    | 1          | 900001     | 7000       |  2020-08-01   |
    | 2          | 900001     | 7000       |  2020-09-01   |
    | 3          | 900001     | -3000      |  2020-09-02   |
    | 4          | 900002     | 1000       |  2020-09-12   |
    | 5          | 900003     | 6000       |  2020-08-07   |
    | 6          | 900003     | 6000       |  2020-09-07   |
    | 7          | 900003     | -4000      |  2020-09-11   |
    +------------+------------+------------+---------------+
    **Output:** 
    +------------+------------+
    | name       | balance    |
    +------------+------------+
    | Alice      | 11000      |
    +------------+------------+
    **Explanation:** 
    Alice's balance is (7000 + 7000 - 3000) = 11000.
    Bob's balance is 1000.
    Charlie's balance is (6000 + 6000 - 4000) = 8000.

---

## 🗄️ SQL Queries

### 💡 Approach 1: 💯Simple sol wit ✅Logic explaination — [`Solution1587_BankAccountSummaryIi.sql`](./Solution1587_BankAccountSummaryIi.sql)

#### 📝 Explanation

**Intuition**

- We need to calculate the total balance for each account by summing all their transactions,
 then filter for accounts with balance greater than 10000

**Approach**

 1. LEFT JOIN Users and Transactions to get all transactions for each account
 2. Group by account (and name) to calculate total balance per user
 3. Use HAVING to filter users with balance > 10000

**Logic**

 - LEFT JOIN ensures we include all users, even those with no transactions (balance = 0)
 - SUM(t.amount) calculates the net balance (positive for deposits, negative for withdrawals)
 - GROUP BY u.account, u.name ensures correct aggregation per user
 - HAVING filters the aggregated results after grouping

**Complexity**

 Time: O(n + m) - where n is users, m is transactions (join + grouping)
 Space: O(k) - where k is number of users

_Explanation source: [original post](https://leetcode.com/problems/bank-account-summary-ii/solutions/7349825/)_

```sql
# Write your MySQL query statement below

SELECT u.name, SUM(t.amount) AS balance
FROM users u
LEFT JOIN transactions t
    ON u.account=t.account
GROUP BY u.name
HAVING SUM(t.amount)>10000;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution1587_BankAccountSummaryIiTest.sql`](../../../../../../test/sql/sql/lc_1587_bank_account_summary_ii/Solution1587_BankAccountSummaryIiTest.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
