import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_0648_replace_words/python'))

import pytest

from Solution0648_ReplaceWords_Approach2 import Solution0648_ReplaceWords_Approach2


def test_example1():
    assert Solution0648_ReplaceWords_Approach2().replaceWords(['cat', 'bat', 'rat'], 'the cattle was rattled by the battery') == 'the cat was rat by the bat'


def test_example2():
    assert Solution0648_ReplaceWords_Approach2().replaceWords(['a', 'b', 'c'], 'aadsfasf absbs bbab cadsfafs') == 'a a b c'
