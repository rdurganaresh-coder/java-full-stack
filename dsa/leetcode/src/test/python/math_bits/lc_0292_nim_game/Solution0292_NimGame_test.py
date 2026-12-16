import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0292_nim_game/python'))

import pytest

from Solution0292_NimGame import Solution0292_NimGame


def test_example1():
    assert Solution0292_NimGame().canWinNim(4) == False


def test_example2():
    assert Solution0292_NimGame().canWinNim(1) == True


def test_example3():
    assert Solution0292_NimGame().canWinNim(2) == True
