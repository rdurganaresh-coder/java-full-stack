import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0935_knight_dialer/python'))

import pytest

from Solution0935_KnightDialer_Approach3 import Solution0935_KnightDialer_Approach3


def test_example1():
    assert Solution0935_KnightDialer_Approach3().knightDialer(1) == 10


def test_example2():
    assert Solution0935_KnightDialer_Approach3().knightDialer(2) == 20


def test_example3():
    assert Solution0935_KnightDialer_Approach3().knightDialer(3131) == 136006598
