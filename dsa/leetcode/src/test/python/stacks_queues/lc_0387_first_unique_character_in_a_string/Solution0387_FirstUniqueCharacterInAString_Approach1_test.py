import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/stacks_queues/lc_0387_first_unique_character_in_a_string/python'))

import pytest

from Solution0387_FirstUniqueCharacterInAString_Approach1 import Solution0387_FirstUniqueCharacterInAString_Approach1


def test_example1():
    assert Solution0387_FirstUniqueCharacterInAString_Approach1().firstUniqChar('leetcode') == 0


def test_example2():
    assert Solution0387_FirstUniqueCharacterInAString_Approach1().firstUniqChar('loveleetcode') == 2


def test_example3():
    assert Solution0387_FirstUniqueCharacterInAString_Approach1().firstUniqChar('aabb') == -1
