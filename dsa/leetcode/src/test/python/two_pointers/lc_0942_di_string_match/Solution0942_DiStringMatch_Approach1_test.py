import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0942_di_string_match/python'))

import pytest

from Solution0942_DiStringMatch_Approach1 import Solution0942_DiStringMatch_Approach1


def test_example1():
    assert Solution0942_DiStringMatch_Approach1().diStringMatch('IDID') == [0, 4, 1, 3, 2]


def test_example2():
    assert Solution0942_DiStringMatch_Approach1().diStringMatch('III') == [0, 1, 2, 3]


def test_example3():
    assert Solution0942_DiStringMatch_Approach1().diStringMatch('DDI') == [3, 2, 0, 1]
