import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2684_maximum_number_of_moves_in_a_grid/python'))

import pytest

from Solution2684_MaximumNumberOfMovesInAGrid_Approach1 import Solution2684_MaximumNumberOfMovesInAGrid_Approach1


def test_example1():
    assert Solution2684_MaximumNumberOfMovesInAGrid_Approach1().maxMoves([[2, 4, 3, 5], [5, 4, 9, 3], [3, 4, 2, 11], [10, 9, 13, 15]]) == 3


def test_example2():
    assert Solution2684_MaximumNumberOfMovesInAGrid_Approach1().maxMoves([[3, 2, 4], [2, 1, 9], [1, 1, 7]]) == 0
