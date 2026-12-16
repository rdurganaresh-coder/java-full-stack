import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3110_score_of_a_string/python'))

import pytest

from Solution3110_ScoreOfAString_Approach2 import Solution3110_ScoreOfAString_Approach2


def test_example1():
    assert Solution3110_ScoreOfAString_Approach2().scoreOfString('hello') == 13


def test_example2():
    assert Solution3110_ScoreOfAString_Approach2().scoreOfString('zaz') == 50
