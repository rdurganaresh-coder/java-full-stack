import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/arrays/lc_3074_apple_redistribution_into_boxes/python'))

import pytest

from Solution3074_AppleRedistributionIntoBoxes_Approach1 import Solution3074_AppleRedistributionIntoBoxes_Approach1


def test_example1():
    assert Solution3074_AppleRedistributionIntoBoxes_Approach1().minimumBoxes([1, 3, 2], [4, 3, 1, 5, 2]) == 2


def test_example2():
    assert Solution3074_AppleRedistributionIntoBoxes_Approach1().minimumBoxes([5, 5, 5], [2, 4, 2, 7]) == 4
