import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_1576_replace_all_s_to_avoid_consecutive_repeating_characters/python'))

import pytest

from Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2 import Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2


def test_example1():
    assert Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2().modifyString('?zs') == 'azs'


def test_example2():
    assert Solution1576_ReplaceAllSToAvoidConsecutiveRepeatingCharacters_Approach2().modifyString('ubv?w') == 'ubvaw'
