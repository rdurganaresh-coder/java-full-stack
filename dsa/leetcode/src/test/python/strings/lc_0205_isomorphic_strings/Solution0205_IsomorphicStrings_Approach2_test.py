import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0205_isomorphic_strings/python'))

import pytest

from Solution0205_IsomorphicStrings_Approach2 import Solution0205_IsomorphicStrings_Approach2


def test_example1():
    assert Solution0205_IsomorphicStrings_Approach2().isIsomorphic('egg', 'add') == True


def test_example2():
    assert Solution0205_IsomorphicStrings_Approach2().isIsomorphic('f11', 'b23') == False


def test_example3():
    assert Solution0205_IsomorphicStrings_Approach2().isIsomorphic('paper', 'title') == True
