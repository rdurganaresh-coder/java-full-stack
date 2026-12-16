import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1895_largest_magic_square/python'))

import pytest

from Solution1895_LargestMagicSquare_Approach1 import Solution1895_LargestMagicSquare_Approach1


def test_example1():
    assert Solution1895_LargestMagicSquare_Approach1().largestMagicSquare([[7, 1, 4, 5, 6], [2, 5, 1, 6, 4], [1, 5, 4, 3, 2], [1, 2, 7, 3, 4]]) == 3


def test_example2():
    assert Solution1895_LargestMagicSquare_Approach1().largestMagicSquare([[5, 1, 3, 1], [9, 3, 3, 1], [1, 3, 3, 8]]) == 2
