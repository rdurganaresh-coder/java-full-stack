import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2643_row_with_maximum_ones/python'))

import pytest

from Solution2643_RowWithMaximumOnes_Approach2 import Solution2643_RowWithMaximumOnes_Approach2


def test_example1():
    assert Solution2643_RowWithMaximumOnes_Approach2().rowAndMaximumOnes([[0, 1], [1, 0]]) == [0, 1]


def test_example2():
    assert Solution2643_RowWithMaximumOnes_Approach2().rowAndMaximumOnes([[0, 0, 0], [0, 1, 1]]) == [1, 2]


def test_example3():
    assert Solution2643_RowWithMaximumOnes_Approach2().rowAndMaximumOnes([[0, 0], [1, 1], [0, 0]]) == [1, 2]
