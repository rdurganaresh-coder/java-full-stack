-- Test script (MySQL 8) for: Bank Account Summary II
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1587_test;
USE lc_1587_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Users`;
CREATE TABLE `Users` (`account` BIGINT, `name` VARCHAR(255));
INSERT INTO `Users` VALUES ('900001', 'Alice');
INSERT INTO `Users` VALUES ('900002', 'Bob');
INSERT INTO `Users` VALUES ('900003', 'Charlie');
DROP TABLE IF EXISTS `Transactions`;
CREATE TABLE `Transactions` (`trans_id` BIGINT, `account` BIGINT, `amount` BIGINT, `transacted_on` DATE);
INSERT INTO `Transactions` VALUES ('1', '900001', '7000', '2020-08-01');
INSERT INTO `Transactions` VALUES ('2', '900001', '7000', '2020-09-01');
INSERT INTO `Transactions` VALUES ('3', '900001', '-3000', '2020-09-02');
INSERT INTO `Transactions` VALUES ('4', '900002', '1000', '2020-09-12');
INSERT INTO `Transactions` VALUES ('5', '900003', '6000', '2020-08-07');
INSERT INTO `Transactions` VALUES ('6', '900003', '6000', '2020-09-07');
INSERT INTO `Transactions` VALUES ('7', '900003', '-4000', '2020-09-11');

-- Expected output:
--   name | balance
--   Alice | 11000
SELECT u.name, SUM(t.amount) AS balance
FROM users u
LEFT JOIN transactions t
    ON u.account=t.account
GROUP BY u.name
HAVING SUM(t.amount)>10000;
