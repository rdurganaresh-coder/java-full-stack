import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2029_stone_game_ix/python'))

import pytest

from Solution2029_StoneGameIx_Approach3 import Solution2029_StoneGameIx_Approach3


def test_example1():
    assert Solution2029_StoneGameIx_Approach3().stoneGameIX([2, 1]) == True


def test_example2():
    assert Solution2029_StoneGameIx_Approach3().stoneGameIX([2]) == False


def test_example3():
    assert Solution2029_StoneGameIx_Approach3().stoneGameIX([5, 1, 2, 4, 3]) == False
