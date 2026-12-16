import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2451_odd_string_difference/python'))

import pytest

from Solution2451_OddStringDifference_Approach1 import Solution2451_OddStringDifference_Approach1


def test_example1():
    assert Solution2451_OddStringDifference_Approach1().oddString(['adc', 'wzy', 'abc']) == 'abc'


def test_example2():
    assert Solution2451_OddStringDifference_Approach1().oddString(['aaa', 'bob', 'ccc', 'ddd']) == 'bob'
