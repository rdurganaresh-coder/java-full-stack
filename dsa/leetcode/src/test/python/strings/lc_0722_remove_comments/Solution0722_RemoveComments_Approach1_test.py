import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0722_remove_comments/python'))

import pytest

from Solution0722_RemoveComments_Approach1 import Solution0722_RemoveComments_Approach1


def test_example1():
    assert Solution0722_RemoveComments_Approach1().removeComments(['/*Test program */', 'int main()', '{ ', '  // variable declaration ', 'int a, b, c;', '/* This is a test', '   multiline  ', '   comment for ', '   testing */', 'a = b + c;', '}']) == ['int main()', '{ ', '  ', 'int a, b, c;', 'a = b + c;', '}']


def test_example2():
    assert Solution0722_RemoveComments_Approach1().removeComments(['a/*comment', 'line', 'more_comment*/b']) == ['ab']
