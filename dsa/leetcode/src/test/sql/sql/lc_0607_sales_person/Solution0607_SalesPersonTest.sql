-- Test script (MySQL 8) for: Sales Person
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_607_test;
USE lc_607_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `SalesPerson`;
CREATE TABLE `SalesPerson` (`sales_id` BIGINT, `name` VARCHAR(255), `salary` BIGINT, `commission_rate` BIGINT, `hire_date` VARCHAR(255));
INSERT INTO `SalesPerson` VALUES ('1', 'John', '100000', '6', '4/1/2006');
INSERT INTO `SalesPerson` VALUES ('2', 'Amy', '12000', '5', '5/1/2010');
INSERT INTO `SalesPerson` VALUES ('3', 'Mark', '65000', '12', '12/25/2008');
INSERT INTO `SalesPerson` VALUES ('4', 'Pam', '25000', '25', '1/1/2005');
INSERT INTO `SalesPerson` VALUES ('5', 'Alex', '5000', '10', '2/3/2007');
DROP TABLE IF EXISTS `Company`;
CREATE TABLE `Company` (`com_id` BIGINT, `name` VARCHAR(255), `city` VARCHAR(255));
INSERT INTO `Company` VALUES ('1', 'RED', 'Boston');
INSERT INTO `Company` VALUES ('2', 'ORANGE', 'New York');
INSERT INTO `Company` VALUES ('3', 'YELLOW', 'Boston');
INSERT INTO `Company` VALUES ('4', 'GREEN', 'Austin');
DROP TABLE IF EXISTS `Orders`;
CREATE TABLE `Orders` (`order_id` BIGINT, `order_date` VARCHAR(255), `com_id` BIGINT, `sales_id` BIGINT, `amount` BIGINT);
INSERT INTO `Orders` VALUES ('1', '1/1/2014', '3', '4', '10000');
INSERT INTO `Orders` VALUES ('2', '2/1/2014', '4', '5', '5000');
INSERT INTO `Orders` VALUES ('3', '3/1/2014', '1', '1', '50000');
INSERT INTO `Orders` VALUES ('4', '4/1/2014', '1', '4', '25000');

-- Expected output:
--   name
--   Amy
--   Mark
--   Alex
SELECT name #salespeople whose sales_id is not in that list
FROM salesperson s
where s.sales_id
NOT IN(
    SELECT sales_id    #this part finds all salesperson who sell to comapany Red
    FROM company c
    INNER JOIN orders o
    ON o.com_id=c.com_id
        WHERE c.name='Red'
);
