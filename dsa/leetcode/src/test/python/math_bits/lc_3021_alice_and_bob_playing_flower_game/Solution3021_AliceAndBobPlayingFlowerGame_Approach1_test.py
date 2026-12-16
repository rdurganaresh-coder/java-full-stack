import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_3021_alice_and_bob_playing_flower_game/python'))

import pytest

from Solution3021_AliceAndBobPlayingFlowerGame_Approach1 import Solution3021_AliceAndBobPlayingFlowerGame_Approach1


def test_example1():
    assert Solution3021_AliceAndBobPlayingFlowerGame_Approach1().flowerGame(3, 2) == 3


def test_example2():
    assert Solution3021_AliceAndBobPlayingFlowerGame_Approach1().flowerGame(1, 1) == 0
