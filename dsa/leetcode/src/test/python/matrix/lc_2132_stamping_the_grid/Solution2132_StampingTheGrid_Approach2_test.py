import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_2132_stamping_the_grid/python'))

import pytest

from Solution2132_StampingTheGrid_Approach2 import Solution2132_StampingTheGrid_Approach2


def test_example1():
    assert Solution2132_StampingTheGrid_Approach2().possibleToStamp([[1, 0, 0, 0], [1, 0, 0, 0], [1, 0, 0, 0], [1, 0, 0, 0], [1, 0, 0, 0]], 4, 3) == True


def test_example2():
    assert Solution2132_StampingTheGrid_Approach2().possibleToStamp([[1, 0, 0, 0], [0, 1, 0, 0], [0, 0, 1, 0], [0, 0, 0, 1]], 2, 2) == False
