import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/strings/lc_2287_rearrange_characters_to_make_target_string/python'))

import pytest

from Solution2287_RearrangeCharactersToMakeTargetString import Solution2287_RearrangeCharactersToMakeTargetString


def test_example1():
    assert Solution2287_RearrangeCharactersToMakeTargetString().rearrangeCharacters('ilovecodingonleetcode', 'code') == 2


def test_example2():
    assert Solution2287_RearrangeCharactersToMakeTargetString().rearrangeCharacters('abcba', 'abc') == 1


def test_example3():
    assert Solution2287_RearrangeCharactersToMakeTargetString().rearrangeCharacters('abbaccaddaeea', 'aaaaa') == 1
