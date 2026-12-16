import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0975_odd_even_jump/python'))

import pytest

from Solution0975_OddEvenJump import Solution0975_OddEvenJump


def test_example1():
    assert Solution0975_OddEvenJump().oddEvenJumps([10, 13, 12, 14, 15]) == 2


def test_example2():
    assert Solution0975_OddEvenJump().oddEvenJumps([2, 3, 1, 1, 4]) == 3


def test_example3():
    assert Solution0975_OddEvenJump().oddEvenJumps([5, 1, 3, 4, 2]) == 3
