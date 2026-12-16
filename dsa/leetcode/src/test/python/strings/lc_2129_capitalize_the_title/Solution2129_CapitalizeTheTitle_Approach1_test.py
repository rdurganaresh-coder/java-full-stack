import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2129_capitalize_the_title/python'))

import pytest

from Solution2129_CapitalizeTheTitle_Approach1 import Solution2129_CapitalizeTheTitle_Approach1


def test_example1():
    assert Solution2129_CapitalizeTheTitle_Approach1().capitalizeTitle('capiTalIze tHe titLe') == 'Capitalize The Title'


def test_example2():
    assert Solution2129_CapitalizeTheTitle_Approach1().capitalizeTitle('First leTTeR of EACH Word') == 'First Letter of Each Word'


def test_example3():
    assert Solution2129_CapitalizeTheTitle_Approach1().capitalizeTitle('i lOve leetcode') == 'i Love Leetcode'
