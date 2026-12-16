import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/math_bits/lc_1904_the_number_of_full_rounds_you_have_played/python'))

import pytest

from Solution1904_TheNumberOfFullRoundsYouHavePlayed import Solution1904_TheNumberOfFullRoundsYouHavePlayed


def test_example1():
    assert Solution1904_TheNumberOfFullRoundsYouHavePlayed().numberOfRounds('09:31', '10:14') == 1


def test_example2():
    assert Solution1904_TheNumberOfFullRoundsYouHavePlayed().numberOfRounds('21:30', '03:00') == 22
