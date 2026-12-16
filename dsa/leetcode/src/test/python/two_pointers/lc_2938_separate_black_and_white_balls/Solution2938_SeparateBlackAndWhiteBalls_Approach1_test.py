import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2938_separate_black_and_white_balls/python'))

import pytest

from Solution2938_SeparateBlackAndWhiteBalls_Approach1 import Solution2938_SeparateBlackAndWhiteBalls_Approach1


def test_example1():
    assert Solution2938_SeparateBlackAndWhiteBalls_Approach1().minimumSteps('101') == 1


def test_example2():
    assert Solution2938_SeparateBlackAndWhiteBalls_Approach1().minimumSteps('100') == 2


def test_example3():
    assert Solution2938_SeparateBlackAndWhiteBalls_Approach1().minimumSteps('0111') == 0
