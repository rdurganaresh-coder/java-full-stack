import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1189_maximum_number_of_balloons/python'))

import pytest

from Solution1189_MaximumNumberOfBalloons_Approach1 import Solution1189_MaximumNumberOfBalloons_Approach1


def test_example1():
    assert Solution1189_MaximumNumberOfBalloons_Approach1().maxNumberOfBalloons('nlaebolko') == 1


def test_example2():
    assert Solution1189_MaximumNumberOfBalloons_Approach1().maxNumberOfBalloons('loonbalxballpoon') == 2


def test_example3():
    assert Solution1189_MaximumNumberOfBalloons_Approach1().maxNumberOfBalloons('leetcode') == 0
