import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0085_maximal_rectangle/python'))

import pytest

from Solution0085_MaximalRectangle_Approach3 import Solution0085_MaximalRectangle_Approach3


def test_example1():
    assert Solution0085_MaximalRectangle_Approach3().maximalRectangle([['1', '0', '1', '0', '0'], ['1', '0', '1', '1', '1'], ['1', '1', '1', '1', '1'], ['1', '0', '0', '1', '0']]) == 6


def test_example2():
    assert Solution0085_MaximalRectangle_Approach3().maximalRectangle([['0']]) == 0


def test_example3():
    assert Solution0085_MaximalRectangle_Approach3().maximalRectangle([['1']]) == 1
