import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings/python'))

import pytest

from Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3 import Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3


def test_example1():
    assert Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3().countCells([['a', 'a', 'c', 'c'], ['b', 'b', 'b', 'c'], ['a', 'a', 'b', 'a'], ['c', 'a', 'a', 'c'], ['a', 'a', 'b', 'a']], 'abaca') == 1


def test_example2():
    assert Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3().countCells([['c', 'a', 'a', 'a'], ['a', 'a', 'b', 'a'], ['b', 'b', 'a', 'a'], ['a', 'a', 'b', 'a']], 'aba') == 4


def test_example3():
    assert Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3().countCells([['a']], 'a') == 1
