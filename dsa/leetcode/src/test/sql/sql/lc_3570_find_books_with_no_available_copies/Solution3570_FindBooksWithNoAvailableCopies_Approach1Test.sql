-- Test script (MySQL 8) for: Find Books with No Available Copies
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3570_test;
USE lc_3570_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `library_books`;
CREATE TABLE `library_books` (`book_id` BIGINT, `title` VARCHAR(255), `author` VARCHAR(255), `genre` VARCHAR(255), `publication_year` BIGINT, `total_copies` BIGINT);
INSERT INTO `library_books` VALUES ('1', 'The Great Gatsby', 'F. Scott', 'Fiction', '1925', '3');
INSERT INTO `library_books` VALUES ('2', 'To Kill a Mockingbird', 'Harper Lee', 'Fiction', '1960', '3');
INSERT INTO `library_books` VALUES ('3', '1984', 'George Orwell', 'Dystopian', '1949', '1');
INSERT INTO `library_books` VALUES ('4', 'Pride and Prejudice', 'Jane Austen', 'Romance', '1813', '2');
INSERT INTO `library_books` VALUES ('5', 'The Catcher in the Rye', 'J.D. Salinger', 'Fiction', '1951', '1');
INSERT INTO `library_books` VALUES ('6', 'Brave New World', 'Aldous Huxley', 'Dystopian', '1932', '4');
DROP TABLE IF EXISTS `borrowing_records`;
CREATE TABLE `borrowing_records` (`record_id` BIGINT, `book_id` BIGINT, `borrower_name` VARCHAR(255), `borrow_date` DATE, `return_date` DATE);
INSERT INTO `borrowing_records` VALUES ('1', '1', 'Alice Smith', '2024-01-15', NULL);
INSERT INTO `borrowing_records` VALUES ('2', '1', 'Bob Johnson', '2024-01-20', NULL);
INSERT INTO `borrowing_records` VALUES ('3', '2', 'Carol White', '2024-01-10', '2024-01-25');
INSERT INTO `borrowing_records` VALUES ('4', '3', 'David Brown', '2024-02-01', NULL);
INSERT INTO `borrowing_records` VALUES ('5', '4', 'Emma Wilson', '2024-01-05', NULL);
INSERT INTO `borrowing_records` VALUES ('6', '5', 'Frank Davis', '2024-01-18', '2024-02-10');
INSERT INTO `borrowing_records` VALUES ('7', '1', 'Grace Miller', '2024-02-05', NULL);
INSERT INTO `borrowing_records` VALUES ('8', '6', 'Henry Taylor', '2024-01-12', NULL);
INSERT INTO `borrowing_records` VALUES ('9', '2', 'Ivan Clark', '2024-02-12', NULL);
INSERT INTO `borrowing_records` VALUES ('10', '2', 'Jane Adams', '2024-02-15', NULL);

-- Expected output:
--   book_id | title | author | genre | publication_year | current_borrowers
--   1 | The Great Gatsby | F. Scott | Fiction | 1925 | 3
--   3 | 1984 | George Orwell | Dystopian | 1949 | 1
SELECT book_id, MAX(title) AS title, MAX(author) AS author, MAX(genre) AS genre, MAX(publication_year) AS publication_year, MAX(total_copies) AS current_borrowers FROM
(
    SELECT book_id ,title ,author, genre,publication_year , total_copies,  total_copies AS total_remain FROM library_books
    UNION ALL
    SELECT book_id, '', '', '', 1000, 0, -1 FROM borrowing_records WHERE return_date IS NULL
)sub
GROUP BY book_id
HAVING SUM(total_remain) = 0
ORDER BY current_borrowers DESC, title;
