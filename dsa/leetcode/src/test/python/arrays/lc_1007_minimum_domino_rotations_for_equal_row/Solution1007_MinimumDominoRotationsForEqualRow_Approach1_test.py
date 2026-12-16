import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1007_minimum_domino_rotations_for_equal_row/python'))

import pytest

from Solution1007_MinimumDominoRotationsForEqualRow_Approach1 import Solution1007_MinimumDominoRotationsForEqualRow_Approach1


def test_example1():
    assert Solution1007_MinimumDominoRotationsForEqualRow_Approach1().minDominoRotations([2, 1, 2, 4, 2, 2], [5, 2, 6, 2, 3, 2]) == 2


def test_example2():
    assert Solution1007_MinimumDominoRotationsForEqualRow_Approach1().minDominoRotations([3, 5, 1, 2, 3], [3, 6, 3, 3, 4]) == -1
