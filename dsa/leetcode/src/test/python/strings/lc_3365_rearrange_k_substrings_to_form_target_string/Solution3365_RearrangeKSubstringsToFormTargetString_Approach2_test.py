import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3365_rearrange_k_substrings_to_form_target_string/python'))

import pytest

from Solution3365_RearrangeKSubstringsToFormTargetString_Approach2 import Solution3365_RearrangeKSubstringsToFormTargetString_Approach2


def test_example1():
    assert Solution3365_RearrangeKSubstringsToFormTargetString_Approach2().isPossibleToRearrange('abcd', 'cdab', 2) == True


def test_example2():
    assert Solution3365_RearrangeKSubstringsToFormTargetString_Approach2().isPossibleToRearrange('aabbcc', 'bbaacc', 3) == True


def test_example3():
    assert Solution3365_RearrangeKSubstringsToFormTargetString_Approach2().isPossibleToRearrange('aabbcc', 'bbaacc', 2) == False
