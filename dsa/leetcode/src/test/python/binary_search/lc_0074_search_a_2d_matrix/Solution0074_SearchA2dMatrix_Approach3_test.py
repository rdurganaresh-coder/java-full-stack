import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0074_search_a_2d_matrix/python'))

import pytest

from Solution0074_SearchA2dMatrix_Approach3 import Solution0074_SearchA2dMatrix_Approach3


def test_example1():
    assert Solution0074_SearchA2dMatrix_Approach3().searchMatrix([[1, 3, 5, 7], [10, 11, 16, 20], [23, 30, 34, 60]], 3) == True


def test_example2():
    assert Solution0074_SearchA2dMatrix_Approach3().searchMatrix([[1, 3, 5, 7], [10, 11, 16, 20], [23, 30, 34, 60]], 13) == False
