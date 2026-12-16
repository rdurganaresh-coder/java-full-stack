<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #1843 — Suspicious Bank Accounts

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1843** | 🟡 Medium | Database | [`Solution1843_SuspiciousBankAccounts.sql`](./Solution1843_SuspiciousBankAccounts.sql) | [Open Problem](https://leetcode.com/problems/suspicious-bank-accounts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/suspicious-bank-accounts/)._

---

## 🗄️ SQL Queries

### 💡 Approach 1: Official Editorial #1 — [`Solution1843_SuspiciousBankAccounts.sql`](./Solution1843_SuspiciousBankAccounts.sql)

```sql
-- Common Table Expression (CTE) to calculate monthly income and compare with max_income
WITH MonthlyIncome AS (
  SELECT 
    t.account_id, 
    DATE_FORMAT(t.day, '%Y%m') AS income_month, 
    -- Format transaction date to 'YYYYMM'
    SUM(t.amount) AS monthly_income, 
    -- Calculate total income for the month
    a.max_income -- Include max_income from Accounts table
  FROM 
    Transactions t 
    LEFT JOIN Accounts a ON a.account_id = t.account_id -- Join with Accounts table
  WHERE 
    t.type = 'Creditor' -- Consider only 'Creditor' transactions
  GROUP BY 
    t.account_id, 
    income_month 
  HAVING 
    SUM(t.amount) > a.max_income -- Filter months where income exceeds max_income
    ) -- Final query to find accounts with excessive income for two consecutive months
SELECT 
  Income1.account_id 
FROM 
  MonthlyIncome Income1, 
  MonthlyIncome Income2 
WHERE 
  Income1.account_id = Income2.account_id -- Compare the same account
  AND PERIOD_DIFF(
    Income1.income_month, Income2.income_month
  ) = 1 -- Check for consecutive months
GROUP BY 
  Income1.account_id 
ORDER BY 
  Income1.account_id;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
