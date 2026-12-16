<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #2153 — The Number of Passengers in Each Bus II

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2153** | 🔴 Hard | Database | [`Solution2153_TheNumberOfPassengersInEachBusIi.sql`](./Solution2153_TheNumberOfPassengersInEachBusIi.sql) | [Open Problem](https://leetcode.com/problems/the-number-of-passengers-in-each-bus-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/the-number-of-passengers-in-each-bus-ii/)._

---

## 🗄️ SQL Queries

### 💡 Approach 1: Official Editorial #1 — [`Solution2153_TheNumberOfPassengersInEachBusIi.sql`](./Solution2153_TheNumberOfPassengersInEachBusIi.sql)

```sql
WITH RECURSIVE

    -- Adding a column to track the arrival time of the previous bus
    UpdatedBuses AS (
        SELECT
            B.bus_id,
            B.arrival_time,
            B.capacity,
            -- Use LAG to find the arrival time of the previous bus
            COALESCE(LAG(B.arrival_time) OVER (ORDER BY B.arrival_time), 0) AS previous_bus_arrival
        FROM Buses B
    ),

    -- Counting new passengers arriving between the current and previous bus
    PassengerArrivalCounts AS (
        SELECT
            B.bus_id,
            B.arrival_time,
            B.capacity,
            B.previous_bus_arrival,
            -- Counting passengers arriving after the previous bus and before this bus
            COUNT(P.passenger_id) AS new_passengers,
            ROW_NUMBER() OVER (ORDER BY B.arrival_time) AS bus_sequence_number
        FROM UpdatedBuses B
        LEFT JOIN Passengers P
            ON P.arrival_time <= B.arrival_time AND P.arrival_time > B.previous_bus_arrival
        GROUP BY B.bus_id, B.arrival_time, B.capacity
    ),

    -- Recursive CTE to calculate passengers boarded and remaining for each bus
    BusBoardingDetails AS (
        -- Base case: Processing the first bus
        SELECT
            bus_sequence_number,
            bus_id,
            -- Boarding passengers limited by bus capacity
            LEAST(capacity, new_passengers) AS passengers_boarded,
            -- Remaining passengers who couldn't board the bus
            (new_passengers - LEAST(capacity, new_passengers)) AS passengers_remaining
        FROM PassengerArrivalCounts
        WHERE bus_sequence_number = 1

        UNION ALL

        -- Recursive case: Processing subsequent buses
        SELECT
            PAC.bus_sequence_number,
            PAC.bus_id,
            -- Boarding passengers, considering remaining passengers from previous buses
            LEAST(PAC.capacity, PAC.new_passengers + REC.passengers_remaining) AS passengers_boarded,
            -- Calculating remaining passengers
            (PAC.new_passengers + REC.passengers_remaining) - LEAST(PAC.capacity, PAC.new_passengers + REC.passengers_remaining) AS passengers_remaining
        FROM
            BusBoardingDetails REC,
            PassengerArrivalCounts PAC
        WHERE
            PAC.bus_sequence_number = REC.bus_sequence_number + 1
    )

-- Selecting the final bus boarding details
SELECT
    bus_id,
    passengers_boarded AS passengers_cnt
FROM BusBoardingDetails
ORDER BY bus_id;
```

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
