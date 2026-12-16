import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_2111_minimum_operations_to_make_the_array_k_increasing/python'))

import pytest

from Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3 import Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3


def test_example1():
    assert Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3().kIncreasing([5, 4, 3, 2, 1], 1) == 4


def test_example2():
    assert Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3().kIncreasing([4, 1, 5, 2, 6, 2], 2) == 0


def test_example3():
    assert Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach3().kIncreasing([4, 1, 5, 2, 6, 2], 3) == 2
