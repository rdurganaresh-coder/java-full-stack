import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_1316_distinct_echo_substrings/python'))

import pytest

from Solution1316_DistinctEchoSubstrings_Approach2 import Solution1316_DistinctEchoSubstrings_Approach2


def test_example1():
    assert Solution1316_DistinctEchoSubstrings_Approach2().distinctEchoSubstrings('abcabcabc') == 3


def test_example2():
    assert Solution1316_DistinctEchoSubstrings_Approach2().distinctEchoSubstrings('leetcodeleetcode') == 2
