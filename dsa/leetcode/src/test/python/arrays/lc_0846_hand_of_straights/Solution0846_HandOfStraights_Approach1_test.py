import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_0846_hand_of_straights/python'))

import pytest

from Solution0846_HandOfStraights_Approach1 import Solution0846_HandOfStraights_Approach1


def test_example1():
    assert Solution0846_HandOfStraights_Approach1().isNStraightHand([1, 2, 3, 6, 2, 3, 4, 7, 8], 3) == True


def test_example2():
    assert Solution0846_HandOfStraights_Approach1().isNStraightHand([1, 2, 3, 4, 5], 4) == False
