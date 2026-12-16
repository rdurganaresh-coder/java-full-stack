import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0403_frog_jump/python'))

import pytest

from Solution0403_FrogJump import Solution0403_FrogJump


def test_example1():
    assert Solution0403_FrogJump().canCross([0, 1, 3, 5, 6, 8, 12, 17]) == True


def test_example2():
    assert Solution0403_FrogJump().canCross([0, 1, 2, 3, 4, 8, 9, 11]) == False
