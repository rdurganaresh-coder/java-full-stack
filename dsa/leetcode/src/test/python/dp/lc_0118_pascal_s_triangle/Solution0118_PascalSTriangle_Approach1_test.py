import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0118_pascal_s_triangle/python'))

import pytest

from Solution0118_PascalSTriangle_Approach1 import Solution0118_PascalSTriangle_Approach1


def test_example1():
    assert Solution0118_PascalSTriangle_Approach1().generate(5) == [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]


def test_example2():
    assert Solution0118_PascalSTriangle_Approach1().generate(1) == [[1]]
