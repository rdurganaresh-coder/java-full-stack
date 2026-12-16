import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_3072_distribute_elements_into_two_arrays_ii/python'))

import pytest

from Solution3072_DistributeElementsIntoTwoArraysIi_Approach2 import Solution3072_DistributeElementsIntoTwoArraysIi_Approach2


def test_example1():
    assert Solution3072_DistributeElementsIntoTwoArraysIi_Approach2().resultArray([2, 1, 3, 3]) == [2, 3, 1, 3]


def test_example2():
    assert Solution3072_DistributeElementsIntoTwoArraysIi_Approach2().resultArray([5, 14, 3, 1, 2]) == [5, 3, 1, 2, 14]


def test_example3():
    assert Solution3072_DistributeElementsIntoTwoArraysIi_Approach2().resultArray([3, 3, 3, 3]) == [3, 3, 3, 3]
