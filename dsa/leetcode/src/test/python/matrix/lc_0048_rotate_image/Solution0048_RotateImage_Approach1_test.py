import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/matrix/lc_0048_rotate_image/python'))

import pytest

from Solution0048_RotateImage_Approach1 import Solution0048_RotateImage_Approach1


def test_example1():
    assert Solution0048_RotateImage_Approach1().rotate([[1, 2, 3], [4, 5, 6], [7, 8, 9]]) == [[7, 4, 1], [8, 5, 2], [9, 6, 3]]


def test_example2():
    assert Solution0048_RotateImage_Approach1().rotate([[5, 1, 9, 11], [2, 4, 8, 10], [13, 3, 6, 7], [15, 14, 12, 16]]) == [[15, 13, 2, 5], [14, 3, 4, 1], [12, 6, 8, 9], [16, 7, 10, 11]]
