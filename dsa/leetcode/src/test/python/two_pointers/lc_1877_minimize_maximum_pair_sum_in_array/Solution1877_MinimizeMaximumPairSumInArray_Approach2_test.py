import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_1877_minimize_maximum_pair_sum_in_array/python'))

import pytest

from Solution1877_MinimizeMaximumPairSumInArray_Approach2 import Solution1877_MinimizeMaximumPairSumInArray_Approach2


def test_example1():
    assert Solution1877_MinimizeMaximumPairSumInArray_Approach2().minPairSum([3, 5, 2, 3]) == 7


def test_example2():
    assert Solution1877_MinimizeMaximumPairSumInArray_Approach2().minPairSum([3, 5, 4, 2, 4, 6]) == 8
