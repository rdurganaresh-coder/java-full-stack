import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2579_count_total_number_of_colored_cells/python'))

import pytest

from Solution2579_CountTotalNumberOfColoredCells_Approach3 import Solution2579_CountTotalNumberOfColoredCells_Approach3


def test_example1():
    assert Solution2579_CountTotalNumberOfColoredCells_Approach3().coloredCells(1) == 1


def test_example2():
    assert Solution2579_CountTotalNumberOfColoredCells_Approach3().coloredCells(2) == 5
