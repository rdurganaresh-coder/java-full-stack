import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0464_can_i_win/python'))

import pytest

from Solution0464_CanIWin import Solution0464_CanIWin


def test_example1():
    assert Solution0464_CanIWin().canIWin(10, 11) == False


def test_example2():
    assert Solution0464_CanIWin().canIWin(10, 0) == True


def test_example3():
    assert Solution0464_CanIWin().canIWin(10, 1) == True
