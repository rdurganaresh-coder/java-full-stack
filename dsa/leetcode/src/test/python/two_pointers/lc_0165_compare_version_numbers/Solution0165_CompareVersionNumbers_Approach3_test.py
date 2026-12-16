import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/two_pointers/lc_0165_compare_version_numbers/python'))

import pytest

from Solution0165_CompareVersionNumbers_Approach3 import Solution0165_CompareVersionNumbers_Approach3


def test_example1():
    assert Solution0165_CompareVersionNumbers_Approach3().compareVersion('1.2', '1.10') == -1


def test_example2():
    assert Solution0165_CompareVersionNumbers_Approach3().compareVersion('1.01', '1.001') == 0


def test_example3():
    assert Solution0165_CompareVersionNumbers_Approach3().compareVersion('1.0', '1.0.0.0') == 0
