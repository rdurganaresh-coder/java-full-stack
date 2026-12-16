import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0950_reveal_cards_in_increasing_order/python'))

import pytest

from Solution0950_RevealCardsInIncreasingOrder_Approach2 import Solution0950_RevealCardsInIncreasingOrder_Approach2


def test_example1():
    assert sorted(map(repr, Solution0950_RevealCardsInIncreasingOrder_Approach2().deckRevealedIncreasing([17, 13, 11, 2, 3, 5, 7]))) == sorted(map(repr, [2, 13, 3, 11, 5, 17, 7]))


def test_example2():
    assert sorted(map(repr, Solution0950_RevealCardsInIncreasingOrder_Approach2().deckRevealedIncreasing([1, 1000]))) == sorted(map(repr, [1, 1000]))
