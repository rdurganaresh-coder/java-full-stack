import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0044_wildcard_matching/python'))

import pytest

from Solution0044_WildcardMatching_Approach1 import Solution0044_WildcardMatching_Approach1


def test_example1():
    assert Solution0044_WildcardMatching_Approach1().isMatch('aa', 'a') == False


def test_example2():
    assert Solution0044_WildcardMatching_Approach1().isMatch('aa', '*') == True


def test_example3():
    assert Solution0044_WildcardMatching_Approach1().isMatch('cb', '?a') == False
