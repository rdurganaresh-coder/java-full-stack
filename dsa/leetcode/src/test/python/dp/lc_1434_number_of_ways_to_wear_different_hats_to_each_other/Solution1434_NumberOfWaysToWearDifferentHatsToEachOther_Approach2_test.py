import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_1434_number_of_ways_to_wear_different_hats_to_each_other/python'))

import pytest

from Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2 import Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2


def test_example1():
    assert Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2().numberWays([[3, 4], [4, 5], [5]]) == 1


def test_example2():
    assert Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2().numberWays([[3, 5, 1], [3, 5]]) == 4


def test_example3():
    assert Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2().numberWays([[1, 2, 3, 4], [1, 2, 3, 4], [1, 2, 3, 4], [1, 2, 3, 4]]) == 24
