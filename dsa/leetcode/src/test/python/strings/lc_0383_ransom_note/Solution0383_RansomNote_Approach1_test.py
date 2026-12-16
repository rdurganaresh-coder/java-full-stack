import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_0383_ransom_note/python'))

import pytest

from Solution0383_RansomNote_Approach1 import Solution0383_RansomNote_Approach1


def test_example1():
    assert Solution0383_RansomNote_Approach1().canConstruct('a', 'b') == False


def test_example2():
    assert Solution0383_RansomNote_Approach1().canConstruct('aa', 'ab') == False


def test_example3():
    assert Solution0383_RansomNote_Approach1().canConstruct('aa', 'aab') == True
