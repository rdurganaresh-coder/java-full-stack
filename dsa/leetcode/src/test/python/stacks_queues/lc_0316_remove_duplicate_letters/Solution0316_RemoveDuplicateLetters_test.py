import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0316_remove_duplicate_letters/python'))

import pytest

from Solution0316_RemoveDuplicateLetters import Solution0316_RemoveDuplicateLetters


def test_example1():
    assert Solution0316_RemoveDuplicateLetters().removeDuplicateLetters('bcabc') == 'abc'


def test_example2():
    assert Solution0316_RemoveDuplicateLetters().removeDuplicateLetters('cbacdcbc') == 'acdb'
