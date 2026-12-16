<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #262 — Trips and Users

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#262** | 🔴 Hard | Database | [`Solution0262_TripsAndUsers.sql`](./Solution0262_TripsAndUsers.sql) | [Open Problem](https://leetcode.com/problems/trips-and-users/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

Table: `Trips`
    
    
    +-------------+----------+
    | Column Name | Type     |
    +-------------+----------+
    | id          | int      |
    | client_id   | int      |
    | driver_id   | int      |
    | city_id     | int      |
    | status      | enum     |
    | request_at  | varchar  |     
    +-------------+----------+
    id is the primary key (column with unique values) for this table.
    The table holds all taxi trips. Each trip has a unique id, while client_id and driver_id are foreign keys to the users_id at the Users table.
    Status is an ENUM (category) type of ('completed', 'cancelled_by_driver', 'cancelled_by_client').
    

Table: `Users`
    
    
    +-------------+----------+
    | Column Name | Type     |
    +-------------+----------+
    | users_id    | int      |
    | banned      | enum     |
    | role        | enum     |
    +-------------+----------+
    users_id is the primary key (column with unique values) for this table.
    The table holds all users. Each user has a unique users_id, and role is an ENUM type of ('client', 'driver', 'partner').
    banned is an ENUM (category) type of ('Yes', 'No').
    

The **cancellation rate** is computed by dividing the number of canceled (by client or driver) requests with unbanned users by the total number of requests with unbanned users on that day.

Write a solution to find the **cancellation rate** of requests with unbanned users (**both client and driver must not be banned**) each day between `"2013-10-01"` and `"2013-10-03"` with **at least** one trip. Round `Cancellation Rate` to **two decimal** points.

Return the result table in **any order**.

The result format is in the following example.

**Example 1:**
    
    
    **Input:** 
    Trips table:
    +----+-----------+-----------+---------+---------------------+------------+
    | id | client_id | driver_id | city_id | status              | request_at |
    +----+-----------+-----------+---------+---------------------+------------+
    | 1  | 1         | 10        | 1       | completed           | 2013-10-01 |
    | 2  | 2         | 11        | 1       | cancelled_by_driver | 2013-10-01 |
    | 3  | 3         | 12        | 6       | completed           | 2013-10-01 |
    | 4  | 4         | 13        | 6       | cancelled_by_client | 2013-10-01 |
    | 5  | 1         | 10        | 1       | completed           | 2013-10-02 |
    | 6  | 2         | 11        | 6       | completed           | 2013-10-02 |
    | 7  | 3         | 12        | 6       | completed           | 2013-10-02 |
    | 8  | 2         | 12        | 12      | completed           | 2013-10-03 |
    | 9  | 3         | 10        | 12      | completed           | 2013-10-03 |
    | 10 | 4         | 13        | 12      | cancelled_by_driver | 2013-10-03 |
    +----+-----------+-----------+---------+---------------------+------------+
    Users table:
    +----------+--------+--------+
    | users_id | banned | role   |
    +----------+--------+--------+
    | 1        | No     | client |
    | 2        | Yes    | client |
    | 3        | No     | client |
    | 4        | No     | client |
    | 10       | No     | driver |
    | 11       | No     | driver |
    | 12       | No     | driver |
    | 13       | No     | driver |
    +----------+--------+--------+
    **Output:** 
    +------------+-------------------+
    | Day        | Cancellation Rate |
    +------------+-------------------+
    | 2013-10-01 | 0.33              |
    | 2013-10-02 | 0.00              |
    | 2013-10-03 | 0.50              |
    +------------+-------------------+
    **Explanation:** 
    On 2013-10-01:
      - There were 4 requests in total, 2 of which were canceled.
      - However, the request with Id=2 was made by a banned client (User_Id=2), so it is ignored in the calculation.
      - Hence there are 3 unbanned requests in total, 1 of which was canceled.
      - The Cancellation Rate is (1 / 3) = 0.33
    On 2013-10-02:
      - There were 3 requests in total, 0 of which were canceled.
      - The request with Id=6 was made by a banned client, so it is ignored.
      - Hence there are 2 unbanned requests in total, 0 of which were canceled.
      - The Cancellation Rate is (0 / 2) = 0.00
    On 2013-10-03:
      - There were 3 requests in total, 1 of which was canceled.
      - The request with Id=8 was made by a banned client, so it is ignored.
      - Hence there are 2 unbanned request in total, 1 of which were canceled.
      - The Cancellation Rate is (1 / 2) = 0.50

---

## 🗄️ SQL Queries

### 💡 Approach 1: Starter Template — [`Solution0262_TripsAndUsers.sql`](./Solution0262_TripsAndUsers.sql)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem requires calculating daily cancellation rates for taxi trips while ensuring both clients and drivers are not banned. We need to filter out any trips involving banned users before computing the rates.

**Approach**

1. **Filter unbanned users**: Join the Trips table with Users table twice - once for clients and once for drivers - to ensure both are not banned
3. **Calculate cancellation rate**: Use conditional aggregation to count cancelled trips and divide by total trips for each day

**Logic**

**Step 1 - User Validation**:
- Join Trips with Users on `client_id` to verify client is not banned
- Join Trips with Users on `driver_id` to verify driver is not banned

**Step 2 - Cancellation Detection**:
- Use CASE statement to identify cancelled trips
- A trip is cancelled if status is either 'cancelled_by_driver' or 'cancelled_by_client'
- Assign 1 for cancelled trips, 0 for completed trips

**Step 3 - Rate Calculation**:
*Cancellation Rate = (Number of Cancelled Trips with Unbanned Users) / (Total Trips with Unbanned Users)**

**Step 4 - Grouping and Ordering**:
- Group by request_at to get daily rates
**Complexity**

- Time complexity: O(n + m) where n is the number of trips and m is the number of users (due to joins and grouping)
- Space complexity: O(k) where k is the number of distinct dates in the result set

_Explanation source: [original post](https://leetcode.com/problems/trips-and-users/solutions/7266432/)_

```sql
# Write your MySQL query statement below;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
