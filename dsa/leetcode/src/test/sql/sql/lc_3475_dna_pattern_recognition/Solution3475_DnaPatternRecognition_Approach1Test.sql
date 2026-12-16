-- Test script (MySQL 8) for: DNA Pattern Recognition
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3475_test;
USE lc_3475_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Samples`;
CREATE TABLE `Samples` (`sample_id` BIGINT, `dna_sequence` VARCHAR(255), `species` VARCHAR(255));
INSERT INTO `Samples` VALUES ('1', 'ATGCTAGCTAGCTAA', 'Human');
INSERT INTO `Samples` VALUES ('2', 'GGGTCAATCATC', 'Human');
INSERT INTO `Samples` VALUES ('3', 'ATATATCGTAGCTA', 'Human');
INSERT INTO `Samples` VALUES ('4', 'ATGGGGTCATCATAA', 'Mouse');
INSERT INTO `Samples` VALUES ('5', 'TCAGTCAGTCAG', 'Mouse');
INSERT INTO `Samples` VALUES ('6', 'ATATCGCGCTAG', 'Zebrafish');
INSERT INTO `Samples` VALUES ('7', 'CGTATGCGTCGTA', 'Zebrafish');

-- Expected output:
--   sample_id | dna_sequence | species | has_start | has_stop | has_atat | has_ggg
--   1 | ATGCTAGCTAGCTAA | Human | 1 | 1 | 0 | 0
--   2 | GGGTCAATCATC | Human | 0 | 0 | 0 | 1
--   3 | ATATATCGTAGCTA | Human | 0 | 0 | 1 | 0
--   4 | ATGGGGTCATCATAA | Mouse | 1 | 1 | 0 | 1
--   5 | TCAGTCAGTCAG | Mouse | 0 | 0 | 0 | 0
--   6 | ATATCGCGCTAG | Zebrafish | 0 | 1 | 1 | 0
--   7 | CGTATGCGTCGTA | Zebrafish | 0 | 0 | 0 | 0
select  sample_id, dna_sequence, species, 
   (case when dna_sequence like "ATG%" then 1  else 0 end) as has_start,
   (case when regexp_like (dna_sequence,"TAA$|TAG$|TGA$") then 1 else 0 end) as has_stop,
   (case when dna_sequence like "%ATAT%" then 1 else 0 end) as has_atat,
   (case when dna_sequence like "%GGG%" then 1 else 0 end) as has_ggg
from Samples
group by sample_id;
