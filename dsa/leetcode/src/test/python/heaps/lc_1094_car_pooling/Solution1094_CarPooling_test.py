import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_1094_car_pooling/python'))

import pytest

from Solution1094_CarPooling import Solution1094_CarPooling


def test_example1():
    assert Solution1094_CarPooling().carPooling([[2, 1, 5], [3, 3, 7]], 4) == False


def test_example2():
    assert Solution1094_CarPooling().carPooling([[2, 1, 5], [3, 3, 7]], 5) == True
