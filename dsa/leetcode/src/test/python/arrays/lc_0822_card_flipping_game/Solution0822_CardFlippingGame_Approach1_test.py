import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0822_card_flipping_game/python'))

import pytest

from Solution0822_CardFlippingGame_Approach1 import Solution0822_CardFlippingGame_Approach1


def test_example1():
    assert Solution0822_CardFlippingGame_Approach1().flipgame([1, 2, 4, 4, 7], [1, 3, 4, 1, 3]) == 2


def test_example2():
    assert Solution0822_CardFlippingGame_Approach1().flipgame([1], [1]) == 0
