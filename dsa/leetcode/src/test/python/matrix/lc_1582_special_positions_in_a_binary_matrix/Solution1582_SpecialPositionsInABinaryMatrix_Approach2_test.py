import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1582_special_positions_in_a_binary_matrix/python'))

import pytest

from Solution1582_SpecialPositionsInABinaryMatrix_Approach2 import Solution1582_SpecialPositionsInABinaryMatrix_Approach2


def test_example1():
    assert Solution1582_SpecialPositionsInABinaryMatrix_Approach2().numSpecial([[1, 0, 0], [0, 0, 1], [1, 0, 0]]) == 1


def test_example2():
    assert Solution1582_SpecialPositionsInABinaryMatrix_Approach2().numSpecial([[1, 0, 0], [0, 1, 0], [0, 0, 1]]) == 3
