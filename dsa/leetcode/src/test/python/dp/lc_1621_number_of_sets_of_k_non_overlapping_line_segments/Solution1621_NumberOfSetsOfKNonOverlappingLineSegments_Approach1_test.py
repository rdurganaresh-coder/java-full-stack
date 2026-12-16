import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1621_number_of_sets_of_k_non_overlapping_line_segments/python'))

import pytest

from Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1 import Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1


def test_example1():
    assert Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1().numberOfSets(4, 2) == 5


def test_example2():
    assert Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1().numberOfSets(3, 1) == 3


def test_example3():
    assert Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach1().numberOfSets(30, 7) == 796297179
