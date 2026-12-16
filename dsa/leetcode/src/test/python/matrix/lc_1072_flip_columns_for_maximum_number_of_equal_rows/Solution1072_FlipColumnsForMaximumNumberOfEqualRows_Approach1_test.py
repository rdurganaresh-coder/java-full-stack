import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_1072_flip_columns_for_maximum_number_of_equal_rows/python'))

import pytest

from Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1 import Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1


def test_example1():
    assert Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1().maxEqualRowsAfterFlips([[0, 1], [1, 1]]) == 1


def test_example2():
    assert Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1().maxEqualRowsAfterFlips([[0, 1], [1, 0]]) == 2


def test_example3():
    assert Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1().maxEqualRowsAfterFlips([[0, 0, 0], [0, 0, 1], [1, 1, 0]]) == 2
