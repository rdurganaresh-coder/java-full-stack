import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_2558_take_gifts_from_the_richest_pile/python'))

import pytest

from Solution2558_TakeGiftsFromTheRichestPile_Approach1 import Solution2558_TakeGiftsFromTheRichestPile_Approach1


def test_example1():
    assert Solution2558_TakeGiftsFromTheRichestPile_Approach1().pickGifts([25, 64, 9, 4, 100], 4) == 29


def test_example2():
    assert Solution2558_TakeGiftsFromTheRichestPile_Approach1().pickGifts([1, 1, 1, 1], 4) == 4
