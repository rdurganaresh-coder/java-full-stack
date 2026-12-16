import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/backtracking/lc_2056_number_of_valid_move_combinations_on_chessboard/python'))

import pytest

from Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2 import Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2


def test_example1():
    assert Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2().countCombinations(['rook'], [[1, 1]]) == 15


def test_example2():
    assert Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2().countCombinations(['queen'], [[1, 1]]) == 22


def test_example3():
    assert Solution2056_NumberOfValidMoveCombinationsOnChessboard_Approach2().countCombinations(['bishop'], [[4, 3]]) == 12
