import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1432_max_difference_you_can_get_from_changing_an_integer/python'))

import pytest

from Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2 import Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2


def test_example1():
    assert Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2().maxDiff(555) == 888


def test_example2():
    assert Solution1432_MaxDifferenceYouCanGetFromChangingAnInteger_Approach2().maxDiff(9) == 8
