import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_1863_sum_of_all_subset_xor_totals/python'))

import pytest

from Solution1863_SumOfAllSubsetXorTotals_Approach2 import Solution1863_SumOfAllSubsetXorTotals_Approach2


def test_example1():
    assert Solution1863_SumOfAllSubsetXorTotals_Approach2().subsetXORSum([1, 3]) == 6


def test_example2():
    assert Solution1863_SumOfAllSubsetXorTotals_Approach2().subsetXORSum([5, 1, 6]) == 28


def test_example3():
    assert Solution1863_SumOfAllSubsetXorTotals_Approach2().subsetXORSum([3, 4, 5, 6, 7, 8]) == 480
