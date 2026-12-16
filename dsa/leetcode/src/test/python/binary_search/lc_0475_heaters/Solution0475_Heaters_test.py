import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/binary_search/lc_0475_heaters/python'))

import pytest

from Solution0475_Heaters import Solution0475_Heaters


def test_example1():
    assert Solution0475_Heaters().findRadius([1, 2, 3], [2]) == 1


def test_example2():
    assert Solution0475_Heaters().findRadius([1, 2, 3, 4], [1, 4]) == 1


def test_example3():
    assert Solution0475_Heaters().findRadius([1, 5], [2]) == 3
