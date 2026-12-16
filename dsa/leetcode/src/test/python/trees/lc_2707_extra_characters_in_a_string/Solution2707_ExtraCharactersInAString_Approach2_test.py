import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/trees/lc_2707_extra_characters_in_a_string/python'))

import pytest

from Solution2707_ExtraCharactersInAString_Approach2 import Solution2707_ExtraCharactersInAString_Approach2


def test_example1():
    assert Solution2707_ExtraCharactersInAString_Approach2().minExtraChar('leetscode', ['leet', 'code', 'leetcode']) == 1


def test_example2():
    assert Solution2707_ExtraCharactersInAString_Approach2().minExtraChar('sayhelloworld', ['hello', 'world']) == 3
