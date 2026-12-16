import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0709_to_lower_case/python'))

import pytest

from Solution0709_ToLowerCase import Solution0709_ToLowerCase


def test_example1():
    assert Solution0709_ToLowerCase().toLowerCase('Hello') == 'hello'


def test_example2():
    assert Solution0709_ToLowerCase().toLowerCase('here') == 'here'


def test_example3():
    assert Solution0709_ToLowerCase().toLowerCase('LOVELY') == 'lovely'
