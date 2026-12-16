import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0932_beautiful_array/python'))

import pytest

from Solution0932_BeautifulArray_Approach2 import Solution0932_BeautifulArray_Approach2


def test_example1():
    assert Solution0932_BeautifulArray_Approach2().beautifulArray(4) == [2, 1, 4, 3]


def test_example2():
    assert Solution0932_BeautifulArray_Approach2().beautifulArray(5) == [3, 1, 2, 5, 4]
