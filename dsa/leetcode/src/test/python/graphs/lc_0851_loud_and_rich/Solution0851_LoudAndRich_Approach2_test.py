import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/graphs/lc_0851_loud_and_rich/python'))

import pytest

from Solution0851_LoudAndRich_Approach2 import Solution0851_LoudAndRich_Approach2


def test_example1():
    assert Solution0851_LoudAndRich_Approach2().loudAndRich([[1, 0], [2, 1], [3, 1], [3, 7], [4, 3], [5, 3], [6, 3]], [3, 2, 5, 4, 6, 1, 7, 0]) == [5, 5, 2, 5, 4, 5, 6, 7]


def test_example2():
    assert Solution0851_LoudAndRich_Approach2().loudAndRich([], [0]) == [0]
