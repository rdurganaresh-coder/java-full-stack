import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_1385_find_the_distance_value_between_two_arrays/python'))

import pytest

from Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2 import Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2


def test_example1():
    assert Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2().findTheDistanceValue([4, 5, 8], [10, 9, 1, 8], 2) == 2


def test_example2():
    assert Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2().findTheDistanceValue([1, 4, 2, 3], [-4, -3, 6, 10, 20, 30], 3) == 2


def test_example3():
    assert Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach2().findTheDistanceValue([2, 1, 100, 3], [-5, -2, 10, -3, 7], 6) == 1
