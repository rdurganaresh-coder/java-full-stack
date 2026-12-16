import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2710_remove_trailing_zeros_from_a_string/python'))

import pytest

from Solution2710_RemoveTrailingZerosFromAString_Approach2 import Solution2710_RemoveTrailingZerosFromAString_Approach2


def test_example1():
    assert Solution2710_RemoveTrailingZerosFromAString_Approach2().removeTrailingZeros('51230100') == '512301'


def test_example2():
    assert Solution2710_RemoveTrailingZerosFromAString_Approach2().removeTrailingZeros('123') == '123'
