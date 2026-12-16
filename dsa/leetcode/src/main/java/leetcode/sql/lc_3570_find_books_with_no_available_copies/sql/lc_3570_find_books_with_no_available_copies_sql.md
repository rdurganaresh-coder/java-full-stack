<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3570 — Find Books with No Available Copies

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3570** | 🟢 Easy | Database | [`Solution3570_FindBooksWithNoAvailableCopies_Approach1.sql`](./Solution3570_FindBooksWithNoAvailableCopies_Approach1.sql) · [`Solution3570_FindBooksWithNoAvailableCopies_Approach2.sql`](./Solution3570_FindBooksWithNoAvailableCopies_Approach2.sql) · [`Solution3570_FindBooksWithNoAvailableCopies_Approach3.sql`](./Solution3570_FindBooksWithNoAvailableCopies_Approach3.sql) | [Open Problem](https://leetcode.com/problems/find-books-with-no-available-copies/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `library_books`
    
    
    +------------------+---------+
    | Column Name      | Type    |
    +------------------+---------+
    | book_id          | int     |
    | title            | varchar |
    | author           | varchar |
    | genre            | varchar |
    | publication_year | int     |
    | total_copies     | int     |
    +------------------+---------+
    book_id is the unique identifier for this table.
    Each row contains information about a book in the library, including the total number of copies owned by the library.
    

Table: `borrowing_records`
    
    
    +---------------+---------+
    | Column Name   | Type    |
    +---------------+---------+
    | record_id     | int     |
    | book_id       | int     |
    | borrower_name | varchar |
    | borrow_date   | date    |
    | return_date   | date    |
    +---------------+---------+
    record_id is the unique identifier for this table.
    Each row represents a borrowing transaction and return_date is NULL if the book is currently borrowed and hasn't been returned yet.
    

Write a solution to find **all books** that are **currently borrowed (not returned)** and have **zero copies available** in the library.

  * A book is considered **currently borrowed** if there exists a**** borrowing record with a **NULL** `return_date`



Return _the result table ordered by current borrowers in**descending** order, then by book title in **ascending** order._

The result format is in the following example.

**Example:**

**Input:**

library_books table:
    
    
    +---------+------------------------+------------------+----------+------------------+--------------+
    | book_id | title                  | author           | genre    | publication_year | total_copies |
    +---------+------------------------+------------------+----------+------------------+--------------+
    | 1       | The Great Gatsby       | F. Scott         | Fiction  | 1925             | 3            |
    | 2       | To Kill a Mockingbird  | Harper Lee       | Fiction  | 1960             | 3            |
    | 3       | 1984                   | George Orwell    | Dystopian| 1949             | 1            |
    | 4       | Pride and Prejudice    | Jane Austen      | Romance  | 1813             | 2            |
    | 5       | The Catcher in the Rye | J.D. Salinger    | Fiction  | 1951             | 1            |
    | 6       | Brave New World        | Aldous Huxley    | Dystopian| 1932             | 4            |
    +---------+------------------------+------------------+----------+------------------+--------------+
    

borrowing_records table:
    
    
    +-----------+---------+---------------+-------------+-------------+
    | record_id | book_id | borrower_name | borrow_date | return_date |
    +-----------+---------+---------------+-------------+-------------+
    | 1         | 1       | Alice Smith   | 2024-01-15  | NULL        |
    | 2         | 1       | Bob Johnson   | 2024-01-20  | NULL        |
    | 3         | 2       | Carol White   | 2024-01-10  | 2024-01-25  |
    | 4         | 3       | David Brown   | 2024-02-01  | NULL        |
    | 5         | 4       | Emma Wilson   | 2024-01-05  | NULL        |
    | 6         | 5       | Frank Davis   | 2024-01-18  | 2024-02-10  |
    | 7         | 1       | Grace Miller  | 2024-02-05  | NULL        |
    | 8         | 6       | Henry Taylor  | 2024-01-12  | NULL        |
    | 9         | 2       | Ivan Clark    | 2024-02-12  | NULL        |
    | 10        | 2       | Jane Adams    | 2024-02-15  | NULL        |
    +-----------+---------+---------------+-------------+-------------+
    

**Output:**
    
    
    +---------+------------------+---------------+-----------+------------------+-------------------+
    | book_id | title            | author        | genre     | publication_year | current_borrowers |
    +---------+------------------+---------------+-----------+------------------+-------------------+
    | 1       | The Great Gatsby | F. Scott      | Fiction   | 1925             | 3                 | 
    | 3       | 1984             | George Orwell | Dystopian | 1949             | 1                 |
    +---------+------------------+---------------+-----------+------------------+-------------------+
    

**Explanation:**

  * **The Great Gatsby (book_id = 1):**
    * Total copies: 3
    * Currently borrowed by Alice Smith, Bob Johnson, and Grace Miller (3 borrowers)
    * Available copies: 3 - 3 = 0
    * Included because available_copies = 0
  * **1984 (book_id = 3):**
    * Total copies: 1
    * Currently borrowed by David Brown (1 borrower)
    * Available copies: 1 - 1 = 0
    * Included because available_copies = 0
  * **Books not included:**
    * To Kill a Mockingbird (book_id = 2): Total copies = 3, current borrowers = 2, available = 1
    * Pride and Prejudice (book_id = 4): Total copies = 2, current borrowers = 1, available = 1
    * The Catcher in the Rye (book_id = 5): Total copies = 1, current borrowers = 0, available = 1
    * Brave New World (book_id = 6): Total copies = 4, current borrowers = 1, available = 3
  * **Result ordering:**
    * The Great Gatsby appears first with 3 current borrowers
    * 1984 appears second with 1 current borrower



Output table is ordered by current_borrowers in descending order, then by book_title in ascending order.

---

## 🗄️ SQL Queries

### 💡 Approach 1: Simple solution ( beats 100% - EZ to understand ):  you don't need to use join 🤘🤘🤘 — [`Solution3570_FindBooksWithNoAvailableCopies_Approach1.sql`](./Solution3570_FindBooksWithNoAvailableCopies_Approach1.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**I just think simply that with this problem of determining the quantity remaining or not, is it necessary to join again? Or is simply "union all" enough?**
**Approach**

<!-- Describe your approach to solving the problem. -->

1. you just think that each time you borrow but have not returned, the number will be -1 (decreased number).

2. merge with the quantity in the library to get a set of the quantity being borrowed and the quantity in the library.

3. finally simply sum => if the sum quantity is 0, it means the quantity has been borrowed in full => too simple, right :)))
Please note: why do I take an additional column total_copies => because I need to display the number of loans as the output of the problem, then you just need to take max().

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-books-with-no-available-copies/solutions/6805430/)_

```sql
-- Write your PostgreSQL query statement below

SELECT book_id, MAX(title) AS title, MAX(author) AS author, MAX(genre) AS genre, MAX(publication_year) AS publication_year, MAX(total_copies) AS current_borrowers FROM
(
    SELECT book_id ,title ,author, genre,publication_year , total_copies,  total_copies AS total_remain FROM library_books
    UNION ALL
    SELECT book_id, '', '', '', 1000, 0, -1 FROM borrowing_records WHERE return_date IS NULL
)sub
GROUP BY book_id
HAVING SUM(total_remain) = 0
ORDER BY current_borrowers DESC, title;
```

### 💡 Approach 2: No Subqueries, No CTE 📚🚫 | Beginner-Friendly SQL Solution ✅ — [`Solution3570_FindBooksWithNoAvailableCopies_Approach2.sql`](./Solution3570_FindBooksWithNoAvailableCopies_Approach2.sql)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine you're working in a library and you need to find out which books are **currently borrowed** and have **no copies left**. To do this:

- **Step 1**: Look at how many copies of each book exist (`total_copies`).

- **Step 2**: Count how many people have borrowed that book and haven’t returned it yet (those with a `NULL` return date).

- **Step 3**: Compare the number of borrowed books to the total number of copies.

    If the number of borrowed books equals the total number of copies, then all copies are borrowed, and there are no copies available in the library.

In mathematical terms, we are looking for books where:

This means no copies are left in the library, and all are currently borrowed.

- **Step 4**: Sort the books by:

    - Most borrowed first (books with the most current borrowers).

    - Then by book title in alphabetical order.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Join the Tables**:

- We need information from two tables: `library_books` (which gives the book details) and `borrowing_records` (which tells us who borrowed the books).

- We use `JOIN` on `book_id` to combine these tables.

2. **Count Borrowed Books**:

    For each book, we count how many times it has been borrowed and not returned yet (i.e., `return_date` is `NULL`). This count tells us how many books are currently out on loan.

3. **Check for Zero Available Copies**:

- Calculate if all copies are borrowed by checking if:

                    total copies - borrowed count = 0

- If true, this book has no available copies left, and we include it in the result. Else `NULL`.

4. **Filter the Results**:

    Use a `HAVING` clause to only include books that meet the condition of having **no available copies**.

5. **Sort the Results**:

- Sort first by number of borrowers (in descending order) so books with the most people borrowing them come first.

- Then, sort by book title in ascending order in case there’s a tie in the number of borrowers.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-books-with-no-available-copies/solutions/7292499/)_

```sql
# Write your MySQL query statement below
SELECT 
    book_id,
    title,
    author,
    genre,
    publication_year,
    IF(
        total_copies - COUNT(CASE WHEN b.return_date IS NULL THEN 1 END) = 0, 
        COUNT(CASE WHEN b.return_date IS NULL THEN 1 END),
        NULL
    ) AS current_borrowers 
FROM   
    library_books 
JOIN  
    borrowing_records b USING(book_id)
GROUP BY 
    book_id 
HAVING 
    current_borrowers IS NOT NULL
ORDER BY 
    current_borrowers DESC,
    title ASC;
```

### 💡 Approach 3: [MySQL] FAST & Easy Solution — [`Solution3570_FindBooksWithNoAvailableCopies_Approach3.sql`](./Solution3570_FindBooksWithNoAvailableCopies_Approach3.sql)

#### 📝 Explanation

**Approach**

1. Count only borrowed copies (means `where return_date is null`) from `borrowing_records` table for each book:

2. JOIN the result with `library_books` table where `total_copies = borrowed_copies`

_Explanation source: [original post](https://leetcode.com/problems/find-books-with-no-available-copies/solutions/7136527/)_

```sql
# Write your MySQL query statement below
select lb.book_id, title, author, genre, publication_year, borrowed_copies as current_borrowers 
from library_books lb INNER JOIN
(select book_id, count(*) as borrowed_copies from borrowing_records 
where return_date is null 
group by book_id) br
ON lb.book_id = br.book_id and lb.total_copies = br.borrowed_copies
order by current_borrowers desc, title;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3570_FindBooksWithNoAvailableCopies_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3570_find_books_with_no_available_copies/Solution3570_FindBooksWithNoAvailableCopies_Approach1Test.sql)
- [`Solution3570_FindBooksWithNoAvailableCopies_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3570_find_books_with_no_available_copies/Solution3570_FindBooksWithNoAvailableCopies_Approach2Test.sql)
- [`Solution3570_FindBooksWithNoAvailableCopies_Approach3Test.sql`](../../../../../../test/sql/sql/lc_3570_find_books_with_no_available_copies/Solution3570_FindBooksWithNoAvailableCopies_Approach3Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
