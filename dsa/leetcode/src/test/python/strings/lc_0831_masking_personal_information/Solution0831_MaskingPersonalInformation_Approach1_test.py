import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0831_masking_personal_information/python'))

import pytest

from Solution0831_MaskingPersonalInformation_Approach1 import Solution0831_MaskingPersonalInformation_Approach1


def test_example1():
    assert Solution0831_MaskingPersonalInformation_Approach1().maskPII('LeetCode@LeetCode.com') == 'l*****e@leetcode.com'


def test_example2():
    assert Solution0831_MaskingPersonalInformation_Approach1().maskPII('AB@qq.com') == 'a*****b@qq.com'


def test_example3():
    assert Solution0831_MaskingPersonalInformation_Approach1().maskPII('1(234)567-890') == '***-***-7890'
