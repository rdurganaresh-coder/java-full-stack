import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0696_count_binary_substrings/python'))

import pytest

from Solution0696_CountBinarySubstrings_Approach1 import Solution0696_CountBinarySubstrings_Approach1


def test_example1():
    assert Solution0696_CountBinarySubstrings_Approach1().countBinarySubstrings('00110011') == 6


def test_example2():
    assert Solution0696_CountBinarySubstrings_Approach1().countBinarySubstrings('10101') == 4
