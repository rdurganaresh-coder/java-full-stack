import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2496_maximum_value_of_a_string_in_an_array/python'))

import pytest

from Solution2496_MaximumValueOfAStringInAnArray import Solution2496_MaximumValueOfAStringInAnArray


def test_example1():
    assert Solution2496_MaximumValueOfAStringInAnArray().maximumValue(['alic3', 'bob', '3', '4', '00000']) == 5


def test_example2():
    assert Solution2496_MaximumValueOfAStringInAnArray().maximumValue(['1', '01', '001', '0001']) == 1
