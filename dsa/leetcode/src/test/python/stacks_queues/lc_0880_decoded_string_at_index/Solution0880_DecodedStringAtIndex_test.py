import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0880_decoded_string_at_index/python'))

import pytest

from Solution0880_DecodedStringAtIndex import Solution0880_DecodedStringAtIndex


def test_example1():
    assert Solution0880_DecodedStringAtIndex().decodeAtIndex('leet2code3', 10) == 'o'


def test_example2():
    assert Solution0880_DecodedStringAtIndex().decodeAtIndex('ha22', 5) == 'h'


def test_example3():
    assert Solution0880_DecodedStringAtIndex().decodeAtIndex('a2345678999999999999999', 1) == 'a'
