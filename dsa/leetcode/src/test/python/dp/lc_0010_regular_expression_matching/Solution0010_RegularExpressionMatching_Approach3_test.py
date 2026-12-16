import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0010_regular_expression_matching/python'))

import pytest

from Solution0010_RegularExpressionMatching_Approach3 import Solution0010_RegularExpressionMatching_Approach3


def test_example1():
    assert Solution0010_RegularExpressionMatching_Approach3().isMatch('aa', 'a') == False


def test_example2():
    assert Solution0010_RegularExpressionMatching_Approach3().isMatch('aa', 'a*') == True


def test_example3():
    assert Solution0010_RegularExpressionMatching_Approach3().isMatch('ab', '.*') == True
