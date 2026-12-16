import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3334_find_the_maximum_factor_score_of_array/python'))

import pytest

from Solution3334_FindTheMaximumFactorScoreOfArray_Approach1 import Solution3334_FindTheMaximumFactorScoreOfArray_Approach1


def test_example1():
    assert Solution3334_FindTheMaximumFactorScoreOfArray_Approach1().maxScore([2, 4, 8, 16]) == 64


def test_example2():
    assert Solution3334_FindTheMaximumFactorScoreOfArray_Approach1().maxScore([1, 2, 3, 4, 5]) == 60


def test_example3():
    assert Solution3334_FindTheMaximumFactorScoreOfArray_Approach1().maxScore([3]) == 9
