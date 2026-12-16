import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0462_minimum_moves_to_equal_array_elements_ii/python'))

import pytest

from Solution0462_MinimumMovesToEqualArrayElementsIi_Approach3 import Solution0462_MinimumMovesToEqualArrayElementsIi_Approach3


def test_example1():
    assert Solution0462_MinimumMovesToEqualArrayElementsIi_Approach3().minMoves2([1, 2, 3]) == 2


def test_example2():
    assert Solution0462_MinimumMovesToEqualArrayElementsIi_Approach3().minMoves2([1, 10, 2, 9]) == 16
