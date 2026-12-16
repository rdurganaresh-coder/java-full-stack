import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_2953_count_complete_substrings/python'))

import pytest

from Solution2953_CountCompleteSubstrings import Solution2953_CountCompleteSubstrings


def test_example1():
    assert Solution2953_CountCompleteSubstrings().countCompleteSubstrings('igigee', 2) == 3


def test_example2():
    assert Solution2953_CountCompleteSubstrings().countCompleteSubstrings('aaabbbccc', 3) == 6
