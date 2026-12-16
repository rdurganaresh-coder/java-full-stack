import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0453_minimum_moves_to_equal_array_elements/python'))

import pytest

from Solution0453_MinimumMovesToEqualArrayElements_Approach3 import Solution0453_MinimumMovesToEqualArrayElements_Approach3


def test_example1():
    assert Solution0453_MinimumMovesToEqualArrayElements_Approach3().minMoves([1, 2, 3]) == 3


def test_example2():
    assert Solution0453_MinimumMovesToEqualArrayElements_Approach3().minMoves([1, 1, 1]) == 0
