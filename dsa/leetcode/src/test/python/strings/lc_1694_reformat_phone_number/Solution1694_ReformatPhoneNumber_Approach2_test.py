import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1694_reformat_phone_number/python'))

import pytest

from Solution1694_ReformatPhoneNumber_Approach2 import Solution1694_ReformatPhoneNumber_Approach2


def test_example1():
    assert Solution1694_ReformatPhoneNumber_Approach2().reformatNumber('1-23-45 6') == '123-456'


def test_example2():
    assert Solution1694_ReformatPhoneNumber_Approach2().reformatNumber('123 4-567') == '123-45-67'


def test_example3():
    assert Solution1694_ReformatPhoneNumber_Approach2().reformatNumber('123 4-5678') == '123-456-78'
