import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_2617_minimum_number_of_visited_cells_in_a_grid/python'))

import pytest

from Solution2617_MinimumNumberOfVisitedCellsInAGrid import Solution2617_MinimumNumberOfVisitedCellsInAGrid


def test_example1():
    assert Solution2617_MinimumNumberOfVisitedCellsInAGrid().minimumVisitedCells([[3, 4, 2, 1], [4, 2, 3, 1], [2, 1, 0, 0], [2, 4, 0, 0]]) == 4


def test_example2():
    assert Solution2617_MinimumNumberOfVisitedCellsInAGrid().minimumVisitedCells([[3, 4, 2, 1], [4, 2, 1, 1], [2, 1, 1, 0], [3, 4, 1, 0]]) == 3


def test_example3():
    assert Solution2617_MinimumNumberOfVisitedCellsInAGrid().minimumVisitedCells([[2, 1, 0], [1, 0, 0]]) == -1
