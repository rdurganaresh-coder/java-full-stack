import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2299_strong_password_checker_ii/python'))

import pytest

from Solution2299_StrongPasswordCheckerIi import Solution2299_StrongPasswordCheckerIi


def test_example1():
    assert Solution2299_StrongPasswordCheckerIi().strongPasswordCheckerII('IloveLe3tcode!') == True


def test_example2():
    assert Solution2299_StrongPasswordCheckerIi().strongPasswordCheckerII('Me+You--IsMyDream') == False


def test_example3():
    assert Solution2299_StrongPasswordCheckerIi().strongPasswordCheckerII('1aB!') == False
