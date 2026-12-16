import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3394_check_if_grid_can_be_cut_into_sections/python'))

import pytest

from Solution3394_CheckIfGridCanBeCutIntoSections_Approach3 import Solution3394_CheckIfGridCanBeCutIntoSections_Approach3


def test_example1():
    assert Solution3394_CheckIfGridCanBeCutIntoSections_Approach3().checkValidCuts(5, [[1, 0, 5, 2], [0, 2, 2, 4], [3, 2, 5, 3], [0, 4, 4, 5]]) == True


def test_example2():
    assert Solution3394_CheckIfGridCanBeCutIntoSections_Approach3().checkValidCuts(4, [[0, 0, 1, 1], [2, 0, 3, 4], [0, 2, 2, 3], [3, 0, 4, 3]]) == True


def test_example3():
    assert Solution3394_CheckIfGridCanBeCutIntoSections_Approach3().checkValidCuts(4, [[0, 2, 2, 4], [1, 0, 3, 2], [2, 2, 3, 4], [3, 0, 4, 2], [3, 2, 4, 4]]) == False
