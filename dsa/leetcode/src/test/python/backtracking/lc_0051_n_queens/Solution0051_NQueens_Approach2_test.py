import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_0051_n_queens/python'))

import pytest

from Solution0051_NQueens_Approach2 import Solution0051_NQueens_Approach2


def test_example1():
    assert sorted(map(repr, Solution0051_NQueens_Approach2().solveNQueens(4))) == sorted(map(repr, [['.Q..', '...Q', 'Q...', '..Q.'], ['..Q.', 'Q...', '...Q', '.Q..']]))


def test_example2():
    assert sorted(map(repr, Solution0051_NQueens_Approach2().solveNQueens(1))) == sorted(map(repr, [['Q']]))
