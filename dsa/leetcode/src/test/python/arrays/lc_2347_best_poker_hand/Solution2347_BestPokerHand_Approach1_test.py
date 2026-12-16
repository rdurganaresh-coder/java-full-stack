import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_2347_best_poker_hand/python'))

import pytest

from Solution2347_BestPokerHand_Approach1 import Solution2347_BestPokerHand_Approach1


def test_example1():
    assert Solution2347_BestPokerHand_Approach1().bestHand([13, 2, 3, 1, 9], ['a', 'a', 'a', 'a', 'a']) == 'Flush'


def test_example2():
    assert Solution2347_BestPokerHand_Approach1().bestHand([4, 4, 2, 4, 4], ['d', 'a', 'a', 'b', 'c']) == 'Three of a Kind'


def test_example3():
    assert Solution2347_BestPokerHand_Approach1().bestHand([10, 10, 2, 12, 9], ['a', 'b', 'c', 'a', 'd']) == 'Pair'
