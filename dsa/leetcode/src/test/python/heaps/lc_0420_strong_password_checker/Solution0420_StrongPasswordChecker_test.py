import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/heaps/lc_0420_strong_password_checker/python'))

import pytest

from Solution0420_StrongPasswordChecker import Solution0420_StrongPasswordChecker


def test_example1():
    assert Solution0420_StrongPasswordChecker().strongPasswordChecker('a') == 5


def test_example2():
    assert Solution0420_StrongPasswordChecker().strongPasswordChecker('aA1') == 3


def test_example3():
    assert Solution0420_StrongPasswordChecker().strongPasswordChecker('1337C0d3') == 0
