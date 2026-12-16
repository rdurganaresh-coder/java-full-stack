import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2260_minimum_consecutive_cards_to_pick_up/python'))

import pytest

from Solution2260_MinimumConsecutiveCardsToPickUp import Solution2260_MinimumConsecutiveCardsToPickUp


def test_example1():
    assert Solution2260_MinimumConsecutiveCardsToPickUp().minimumCardPickup([3, 4, 2, 3, 4, 7]) == 4


def test_example2():
    assert Solution2260_MinimumConsecutiveCardsToPickUp().minimumCardPickup([1, 0, 5, 3]) == -1
