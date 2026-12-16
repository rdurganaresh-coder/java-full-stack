import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0810_chalkboard_xor_game/python'))

import pytest

from Solution0810_ChalkboardXorGame_Approach2 import Solution0810_ChalkboardXorGame_Approach2


def test_example1():
    assert Solution0810_ChalkboardXorGame_Approach2().xorGame([1, 1, 2]) == False


def test_example2():
    assert Solution0810_ChalkboardXorGame_Approach2().xorGame([0, 1]) == True


def test_example3():
    assert Solution0810_ChalkboardXorGame_Approach2().xorGame([1, 2, 3]) == True
