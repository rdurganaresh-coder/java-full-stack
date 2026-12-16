import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2975_maximum_square_area_by_removing_fences_from_a_field/python'))

import pytest

from Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1 import Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1


def test_example1():
    assert Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1().maximizeSquareArea(4, 3, [2, 3], [2]) == 4


def test_example2():
    assert Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach1().maximizeSquareArea(6, 7, [2], [4]) == -1
