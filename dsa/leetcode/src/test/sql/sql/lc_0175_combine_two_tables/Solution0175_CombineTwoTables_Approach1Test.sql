-- Test script (MySQL 8) for: Combine Two Tables
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_175_test;
USE lc_175_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Person`;
CREATE TABLE `Person` (`personId` BIGINT, `lastName` VARCHAR(255), `firstName` VARCHAR(255));
INSERT INTO `Person` VALUES ('1', 'Wang', 'Allen');
INSERT INTO `Person` VALUES ('2', 'Alice', 'Bob');
DROP TABLE IF EXISTS `Address`;
CREATE TABLE `Address` (`addressId` BIGINT, `personId` BIGINT, `city` VARCHAR(255), `state` VARCHAR(255));
INSERT INTO `Address` VALUES ('1', '2', 'New York City', 'New York');
INSERT INTO `Address` VALUES ('2', '3', 'Leetcode', 'California');

-- Expected output:
--   firstName | lastName | city | state
--   Allen | Wang | Null | Null
--   Bob | Alice | New York City | New York
select Person.firstName, Person.lastName, Address.city ,Address.state 
FROM Person
LEFT JOIN Address
ON Person.personId = Address.personId;
