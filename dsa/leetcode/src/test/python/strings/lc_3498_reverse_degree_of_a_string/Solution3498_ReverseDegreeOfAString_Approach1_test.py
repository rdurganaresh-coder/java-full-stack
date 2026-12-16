import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3498_reverse_degree_of_a_string/python'))

import pytest

from Solution3498_ReverseDegreeOfAString_Approach1 import Solution3498_ReverseDegreeOfAString_Approach1


def test_example1():
    assert Solution3498_ReverseDegreeOfAString_Approach1().reverseDegree('abc') == 148


def test_example2():
    assert Solution3498_ReverseDegreeOfAString_Approach1().reverseDegree('zaza') == 160
