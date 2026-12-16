import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_2481_minimum_cuts_to_divide_a_circle/python'))

import pytest

from Solution2481_MinimumCutsToDivideACircle_Approach2 import Solution2481_MinimumCutsToDivideACircle_Approach2


def test_example1():
    assert Solution2481_MinimumCutsToDivideACircle_Approach2().numberOfCuts(4) == 2


def test_example2():
    assert Solution2481_MinimumCutsToDivideACircle_Approach2().numberOfCuts(3) == 3
