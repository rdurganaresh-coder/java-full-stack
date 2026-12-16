import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2257_count_unguarded_cells_in_the_grid/python'))

import pytest

from Solution2257_CountUnguardedCellsInTheGrid_Approach1 import Solution2257_CountUnguardedCellsInTheGrid_Approach1


def test_example1():
    assert Solution2257_CountUnguardedCellsInTheGrid_Approach1().countUnguarded(4, 6, [[0, 0], [1, 1], [2, 3]], [[0, 1], [2, 2], [1, 4]]) == 7


def test_example2():
    assert Solution2257_CountUnguardedCellsInTheGrid_Approach1().countUnguarded(3, 3, [[1, 1]], [[0, 1], [1, 0], [2, 1], [1, 2]]) == 4
