import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0748_shortest_completing_word/python'))

import pytest

from Solution0748_ShortestCompletingWord import Solution0748_ShortestCompletingWord


def test_example1():
    assert Solution0748_ShortestCompletingWord().shortestCompletingWord('1s3 PSt', ['step', 'steps', 'stripe', 'stepple']) == 'steps'


def test_example2():
    assert Solution0748_ShortestCompletingWord().shortestCompletingWord('1s3 456', ['looks', 'pest', 'stew', 'show']) == 'pest'
