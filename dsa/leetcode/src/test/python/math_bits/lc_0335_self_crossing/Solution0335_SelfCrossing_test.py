import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0335_self_crossing/python'))

import pytest

from Solution0335_SelfCrossing import Solution0335_SelfCrossing


def test_example1():
    assert Solution0335_SelfCrossing().isSelfCrossing([2, 1, 1, 2]) == True


def test_example2():
    assert Solution0335_SelfCrossing().isSelfCrossing([1, 2, 3, 4]) == False


def test_example3():
    assert Solution0335_SelfCrossing().isSelfCrossing([1, 1, 1, 2, 1]) == True
