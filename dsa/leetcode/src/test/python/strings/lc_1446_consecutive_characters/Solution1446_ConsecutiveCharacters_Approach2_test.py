import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1446_consecutive_characters/python'))

import pytest

from Solution1446_ConsecutiveCharacters_Approach2 import Solution1446_ConsecutiveCharacters_Approach2


def test_example1():
    assert Solution1446_ConsecutiveCharacters_Approach2().maxPower('leetcode') == 2


def test_example2():
    assert Solution1446_ConsecutiveCharacters_Approach2().maxPower('abbcccddddeeeeedcba') == 5
