import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0120_triangle/python'))

import pytest

from Solution0120_Triangle_Approach2 import Solution0120_Triangle_Approach2


def test_example1():
    assert Solution0120_Triangle_Approach2().minimumTotal([[2], [3, 4], [6, 5, 7], [4, 1, 8, 3]]) == 11


def test_example2():
    assert Solution0120_Triangle_Approach2().minimumTotal([[-10]]) == -10
