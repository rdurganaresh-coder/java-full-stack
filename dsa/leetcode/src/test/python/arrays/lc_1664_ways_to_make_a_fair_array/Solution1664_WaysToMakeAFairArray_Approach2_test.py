import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1664_ways_to_make_a_fair_array/python'))

import pytest

from Solution1664_WaysToMakeAFairArray_Approach2 import Solution1664_WaysToMakeAFairArray_Approach2


def test_example1():
    assert Solution1664_WaysToMakeAFairArray_Approach2().waysToMakeFair([2, 1, 6, 4]) == 1


def test_example2():
    assert Solution1664_WaysToMakeAFairArray_Approach2().waysToMakeFair([1, 1, 1]) == 3


def test_example3():
    assert Solution1664_WaysToMakeAFairArray_Approach2().waysToMakeFair([1, 2, 3]) == 0
