import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_0914_x_of_a_kind_in_a_deck_of_cards/python'))

import pytest

from Solution0914_XOfAKindInADeckOfCards_Approach2 import Solution0914_XOfAKindInADeckOfCards_Approach2


def test_example1():
    assert Solution0914_XOfAKindInADeckOfCards_Approach2().hasGroupsSizeX([1, 2, 3, 4, 4, 3, 2, 1]) == True


def test_example2():
    assert Solution0914_XOfAKindInADeckOfCards_Approach2().hasGroupsSizeX([1, 1, 1, 2, 2, 2, 3, 3]) == False
