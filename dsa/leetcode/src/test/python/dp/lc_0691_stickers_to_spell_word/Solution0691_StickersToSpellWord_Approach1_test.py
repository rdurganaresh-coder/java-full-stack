import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0691_stickers_to_spell_word/python'))

import pytest

from Solution0691_StickersToSpellWord_Approach1 import Solution0691_StickersToSpellWord_Approach1


def test_example1():
    assert Solution0691_StickersToSpellWord_Approach1().minStickers(['with', 'example', 'science'], 'thehat') == 3


def test_example2():
    assert Solution0691_StickersToSpellWord_Approach1().minStickers(['notice', 'possible'], 'basicbasic') == -1
