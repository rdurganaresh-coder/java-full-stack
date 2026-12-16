import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2639_find_the_width_of_columns_of_a_grid/python'))

import pytest

from Solution2639_FindTheWidthOfColumnsOfAGrid import Solution2639_FindTheWidthOfColumnsOfAGrid


def test_example1():
    assert Solution2639_FindTheWidthOfColumnsOfAGrid().findColumnWidth([[1], [22], [333]]) == [3]


def test_example2():
    assert Solution2639_FindTheWidthOfColumnsOfAGrid().findColumnWidth([[-15, 1, 3], [15, 7, 12], [5, 6, -2]]) == [3, 1, 2]
