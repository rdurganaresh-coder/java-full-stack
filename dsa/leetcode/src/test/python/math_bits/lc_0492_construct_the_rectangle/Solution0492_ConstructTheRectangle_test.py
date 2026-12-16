import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0492_construct_the_rectangle/python'))

import pytest

from Solution0492_ConstructTheRectangle import Solution0492_ConstructTheRectangle


def test_example1():
    assert Solution0492_ConstructTheRectangle().constructRectangle(4) == [2, 2]


def test_example2():
    assert Solution0492_ConstructTheRectangle().constructRectangle(37) == [37, 1]


def test_example3():
    assert Solution0492_ConstructTheRectangle().constructRectangle(122122) == [427, 286]
