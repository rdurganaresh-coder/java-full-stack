import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / '../../../../main/java/leetcode/dp/lc_0920_number_of_music_playlists/python'))

import pytest

from Solution0920_NumberOfMusicPlaylists_Approach3 import Solution0920_NumberOfMusicPlaylists_Approach3


def test_example1():
    assert Solution0920_NumberOfMusicPlaylists_Approach3().numMusicPlaylists(3, 3, 1) == 6


def test_example2():
    assert Solution0920_NumberOfMusicPlaylists_Approach3().numMusicPlaylists(2, 3, 0) == 6


def test_example3():
    assert Solution0920_NumberOfMusicPlaylists_Approach3().numMusicPlaylists(2, 3, 1) == 2
