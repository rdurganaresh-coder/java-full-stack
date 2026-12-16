import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2661_first_completely_painted_row_or_column/python'))

import pytest

from Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2 import Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2


def test_example1():
    assert Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2().firstCompleteIndex([1, 3, 4, 2], [[1, 4], [2, 3]]) == 2


def test_example2():
    assert Solution2661_FirstCompletelyPaintedRowOrColumn_Approach2().firstCompleteIndex([2, 8, 7, 4, 1, 3, 5, 6, 9], [[3, 2, 5], [1, 4, 6], [8, 7, 9]]) == 3
