import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_2577_minimum_time_to_visit_a_cell_in_a_grid/python'))

import pytest

from Solution2577_MinimumTimeToVisitACellInAGrid_Approach2 import Solution2577_MinimumTimeToVisitACellInAGrid_Approach2


def test_example1():
    assert Solution2577_MinimumTimeToVisitACellInAGrid_Approach2().minimumTime([[0, 1, 3, 2], [5, 1, 2, 5], [4, 3, 8, 6]]) == 7


def test_example2():
    assert Solution2577_MinimumTimeToVisitACellInAGrid_Approach2().minimumTime([[0, 2, 4], [3, 2, 1], [1, 0, 4]]) == -1
