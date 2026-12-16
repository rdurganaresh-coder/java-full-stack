import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0016_3sum_closest/python'))

import pytest

from Solution0016_Problem3sumClosest_Approach3 import Solution0016_Problem3sumClosest_Approach3


def test_example1():
    assert Solution0016_Problem3sumClosest_Approach3().threeSumClosest([-1, 2, 1, -4], 1) == 2


def test_example2():
    assert Solution0016_Problem3sumClosest_Approach3().threeSumClosest([0, 0, 0], 1) == 0
