import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0052_n_queens_ii/python'))

import pytest

from Solution0052_NQueensIi_Approach3 import Solution0052_NQueensIi_Approach3


def test_example1():
    assert Solution0052_NQueensIi_Approach3().totalNQueens(4) == 2


def test_example2():
    assert Solution0052_NQueensIi_Approach3().totalNQueens(1) == 1
