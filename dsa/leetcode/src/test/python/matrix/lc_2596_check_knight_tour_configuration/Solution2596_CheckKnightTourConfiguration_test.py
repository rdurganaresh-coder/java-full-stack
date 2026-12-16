import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2596_check_knight_tour_configuration/python'))

import pytest

from Solution2596_CheckKnightTourConfiguration import Solution2596_CheckKnightTourConfiguration


def test_example1():
    assert Solution2596_CheckKnightTourConfiguration().checkValidGrid([[0, 11, 16, 5, 20], [17, 4, 19, 10, 15], [12, 1, 8, 21, 6], [3, 18, 23, 14, 9], [24, 13, 2, 7, 22]]) == True


def test_example2():
    assert Solution2596_CheckKnightTourConfiguration().checkValidGrid([[0, 3, 6], [5, 8, 1], [2, 7, 4]]) == False
