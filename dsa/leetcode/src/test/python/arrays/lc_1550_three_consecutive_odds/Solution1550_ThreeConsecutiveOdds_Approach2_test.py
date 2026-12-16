import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_1550_three_consecutive_odds/python'))

import pytest

from Solution1550_ThreeConsecutiveOdds_Approach2 import Solution1550_ThreeConsecutiveOdds_Approach2


def test_example1():
    assert Solution1550_ThreeConsecutiveOdds_Approach2().threeConsecutiveOdds([2, 6, 4, 1]) == False


def test_example2():
    assert Solution1550_ThreeConsecutiveOdds_Approach2().threeConsecutiveOdds([1, 2, 34, 3, 4, 5, 7, 23, 12]) == True
