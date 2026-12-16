import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1304_find_n_unique_integers_sum_up_to_zero/python'))

import pytest

from Solution1304_FindNUniqueIntegersSumUpToZero_Approach2 import Solution1304_FindNUniqueIntegersSumUpToZero_Approach2


def test_example1():
    assert Solution1304_FindNUniqueIntegersSumUpToZero_Approach2().sumZero(5) == [-7, -1, 1, 3, 4]


def test_example2():
    assert Solution1304_FindNUniqueIntegersSumUpToZero_Approach2().sumZero(3) == [-1, 0, 1]


def test_example3():
    assert Solution1304_FindNUniqueIntegersSumUpToZero_Approach2().sumZero(1) == [0]
