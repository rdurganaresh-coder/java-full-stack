import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_3340_check_balanced_string/python'))

import pytest

from Solution3340_CheckBalancedString import Solution3340_CheckBalancedString


def test_example1():
    assert Solution3340_CheckBalancedString().isBalanced('1234') == False


def test_example2():
    assert Solution3340_CheckBalancedString().isBalanced('24123') == True
