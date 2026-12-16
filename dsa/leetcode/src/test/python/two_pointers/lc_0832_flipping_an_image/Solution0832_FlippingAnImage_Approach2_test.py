import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0832_flipping_an_image/python'))

import pytest

from Solution0832_FlippingAnImage_Approach2 import Solution0832_FlippingAnImage_Approach2


def test_example1():
    assert Solution0832_FlippingAnImage_Approach2().flipAndInvertImage([[1, 1, 0], [1, 0, 1], [0, 0, 0]]) == [[1, 0, 0], [0, 1, 0], [1, 1, 1]]


def test_example2():
    assert Solution0832_FlippingAnImage_Approach2().flipAndInvertImage([[1, 1, 0, 0], [1, 0, 0, 1], [0, 1, 1, 1], [1, 0, 1, 0]]) == [[1, 1, 0, 0], [0, 1, 1, 0], [0, 0, 0, 1], [1, 0, 1, 0]]
