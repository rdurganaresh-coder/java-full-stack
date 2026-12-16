import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0687_longest_univalue_path/python'))

import pytest

from Solution0687_LongestUnivaluePath import Solution0687_LongestUnivaluePath


def test_example1():
    assert Solution0687_LongestUnivaluePath().longestUnivaluePath([5, 4, 5, 1, 1, None, 5]) == 2


def test_example2():
    assert Solution0687_LongestUnivaluePath().longestUnivaluePath([1, 4, 5, 4, 4, None, 5]) == 2
