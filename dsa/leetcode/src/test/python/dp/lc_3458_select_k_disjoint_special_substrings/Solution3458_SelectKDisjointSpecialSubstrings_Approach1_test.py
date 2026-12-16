import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_3458_select_k_disjoint_special_substrings/python'))

import pytest

from Solution3458_SelectKDisjointSpecialSubstrings_Approach1 import Solution3458_SelectKDisjointSpecialSubstrings_Approach1


def test_example1():
    assert Solution3458_SelectKDisjointSpecialSubstrings_Approach1().maxSubstringLength('abcdbaefab', 2) == True


def test_example2():
    assert Solution3458_SelectKDisjointSpecialSubstrings_Approach1().maxSubstringLength('cdefdc', 3) == False


def test_example3():
    assert Solution3458_SelectKDisjointSpecialSubstrings_Approach1().maxSubstringLength('abeabe', 0) == True
