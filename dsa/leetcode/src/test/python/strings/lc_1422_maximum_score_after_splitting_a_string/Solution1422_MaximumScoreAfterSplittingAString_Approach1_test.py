import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1422_maximum_score_after_splitting_a_string/python'))

import pytest

from Solution1422_MaximumScoreAfterSplittingAString_Approach1 import Solution1422_MaximumScoreAfterSplittingAString_Approach1


def test_example1():
    assert Solution1422_MaximumScoreAfterSplittingAString_Approach1().maxScore('011101') == 5


def test_example2():
    assert Solution1422_MaximumScoreAfterSplittingAString_Approach1().maxScore('00111') == 5


def test_example3():
    assert Solution1422_MaximumScoreAfterSplittingAString_Approach1().maxScore('1111') == 3
