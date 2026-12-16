# Problem: Check if the Rectangle Corner Is Reachable
# Approach: ✅Passes EVERY test, Very detailed Solution (with images)
# Source: https://leetcode.com/problems/check-if-the-rectangle-corner-is-reachable/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math
from typing import Optional, Tuple

class Circle:
    def __init__(self, x: float, y: float, r: float, x_corner: float, y_corner: float):
        self.x = x
        self.y = y
        self.r = r

        self.neighbors = []

        self.center_inside_rect = 0 <= x <= x_corner and 0 <= y <= y_corner
        self.set_touches(x_corner, y_corner)
        self.n_touching_sides = int(self.top) + int(self.bot) + int(self.left) + int(self.right)

    def set_touches(self, x_corner: float, y_corner: float) -> None:
        # La proj sur le bord bas est (clamp(x, 0, x_corner), 0)
        proj_x = min(max(self.x, 0), x_corner)
        self.bot = (self.x - proj_x) ** 2 + (self.y) ** 2 <= self.r ** 2

        # La proj sur le bord haut est (clamp(x, 0, x_corner), y_corner)
        self.top = (self.x - proj_x) ** 2 + (self.y - y_corner) ** 2 <= self.r ** 2

        # La proj sur le bord gauche est (0, clamp(y, 0, y_corner))
        proj_y = min(max(self.y, 0), y_corner)
        self.left = (self.x) ** 2 + (self.y - proj_y) ** 2 <= self.r ** 2

        # La proj sur le bord droit est (x_corner, clamp(y, 0, y_corner))
        self.right = (self.x - x_corner) ** 2 + (self.y - proj_y) ** 2 <= self.r ** 2

    def touches_problematic_sides(self) -> bool:
        """
        Tests if the circle blocks the start or ending, or blocks the path horizontally or vertically
        """
        return  self.bot and self.top or \
                self.left and self.right or \
                self.left and self.bot or \
                self.top and self.right

    def is_touching(self, other_circle: 'Circle') -> bool:
        return (self.x - other_circle.x) ** 2 + (self.y - other_circle.y) ** 2 <= (self.r + other_circle.r) ** 2

    def get_intersection_with_hor_line(self, y_level: float) -> Tuple[Optional[float]]:
        """
        Returns the X coord of the points of intersection between the circle and the horizontal line y=y_level with ascending order.
        In case of a single point, still returns two coords but indentic.
        In case of no intersection, returns (None, None).
        """
        dy = abs(self.y - y_level)
        if dy > self.r:
            return None, None

        dx = math.sqrt(self.r ** 2 - dy ** 2)
        return self.x-dx, self.x+dx

    def get_intersection_with_vert_line(self, x_level: float) -> Tuple[Optional[float]]:
        """
        Returns the Y coord of the points of intersection between the circle and the vertical line x=x_level with ascending order.
        In case of a single point, still returns two coords but indentic.
        In case of no intersection, returns (None, None).
        """
        dx = abs(self.x - x_level)
        if dx > self.r:
            return None, None

        dy = math.sqrt(self.r ** 2 - dx ** 2)
        return self.y-dy, self.y+dy

    def outside_adjacent_circle_overlap(self, other_circle: 'Circle', x_corner: float, y_corner: float) -> bool:
        """
        Calculates the intersection points between the two circles, and the intersections between the lines passing by theses points and the rect.
        Returns whether the intersection points are well ordered.
        """

        # https://mathworld.wolfram.com/Circle-CircleIntersection.html
        # We assume that both circles are touching and that no circle is containing the other one
        # There is therefore at least one point of intersection

        dx = other_circle.x - self.x
        dy = other_circle.y - self.y

        norm_factor = 1.0 / math.sqrt(dx ** 2 + dy ** 2)
        dx_normed = dx * norm_factor
        dy_normed = dy * norm_factor

        # Let d be the distance between both centers
        d_squared = dx ** 2 + dy ** 2
        d = math.sqrt(d_squared)

        # The line connecting the intersection points is passing by a point P that lies on the line connecting both centers.
        # Let k define P such that P = (self.x + k * dx, self.y + k * dy)
        k = (d_squared - other_circle.r ** 2 + self.r ** 2) / (2.0 * d)

        # Let a be the distance from both intersection points. Each intersection point will be at a distance a/2 of P.
        temp = 4 * d_squared * self.r ** 2 - (d_squared - other_circle.r ** 2 + self.r ** 2) ** 2
        a = math.sqrt(temp) / d

        px = self.x + dx_normed * k
        py = self.y + dy_normed * k
        nx = dy_normed
        ny = -dx_normed
        # We now have the point P and the direction of the line (that is normal to the segment joining both circles)

        if a == 0:
            # There is only one point of intersection.
            # We only need to check whether the point of intersection is inside the rect
            return 0 <= px <= x_corner and 0 <= py <= y_corner

        p1, p2 = -a/2, a/2

        inter_with_rect = self.intersect_line_rect(px, py, nx, ny, x_corner, y_corner)

        if len(inter_with_rect) == 0:
            return False

        if len(inter_with_rect) == 1:
            p3, p4 = inter_with_rect[0], inter_with_rect[0]
        else:
            # Two points of intsection max
            p3, p4 = inter_with_rect

        return self.intersect_point_means_overlap(p1, p2, p3, p4)

    def intersect_point_means_overlap(self, p1: float, p2: float, p3: float, p4: float)-> bool:
        return p1 <= p3 <= p2 or p3 <= p1 <= p4

    def intersect_line_rect(self, px, py, dx, dy, x_corner, y_corner):
        """
        Returns a list of `k` values such that:
        (px + k*dx, py + k*dy) are the intersection points between the line and the rectangle.

        The rectangle is axis-aligned, defined by corners (x1, y1) and (x2, y2).
        """
        ks = []

        # Intersect with vertical rectangle sides (x = xmin and x = xmax)
        if dx != 0:
            for x_edge in [0, x_corner]:
                k = (x_edge - px) / dx
                y = py + k * dy
                if 0 <= y <= y_corner:
                    ks.append(k)

        # Intersect with horizontal rectangle sides (y = ymin and y = ymax)
        if dy != 0:
            for y_edge in [0, y_corner]:
                k = (y_edge - py) / dy
                x = px + k * dx
                if 0 <= x <= x_corner:
                    ks.append(k)

        # Optional: sort ks if you want them ordered
        ks.sort()
        return ks

    def overlap_inside_rect(self, other_circle: 'Circle', x_corner: float, y_corner: float) -> bool:
        if not self.is_touching(other_circle):
            return False

        if  self.center_inside_rect and other_circle.center_inside_rect or \
            self.n_touching_sides == 0 or other_circle.n_touching_sides == 0 or \
            self.n_touching_sides == 2 and other_circle.n_touching_sides == 2 and (self.left and other_circle.left or self.bot and other_circle.bot):
            return True

        # Only cases possible now: 
        # - Both circles are touching 1 side
        # - One circle is touching 1 side and the other one 2
        # - Both circles are touching 2 sides, but they are opposite

        # Common side checks
        if self.bot and other_circle.bot:
            # Calculate intersection points between circles and horizontal line passing by bottom edge
            x1, x2 = self.get_intersection_with_hor_line(0)
            x3, x4 = other_circle.get_intersection_with_hor_line(0)
            return self.intersect_point_means_overlap(x1, x2, x3, x4)

        if self.top and other_circle.top:
            # Calculate intersection points between circles and horizontal line passing by top edge
            x1, x2 = self.get_intersection_with_hor_line(y_corner)
            x3, x4 = other_circle.get_intersection_with_hor_line(y_corner)
            return self.intersect_point_means_overlap(x1, x2, x3, x4)

        if self.left and other_circle.left:
            # Calculate intersection points between circles and vertical line passing by left edge
            y1, y2 = self.get_intersection_with_vert_line(0)
            y3, y4 = other_circle.get_intersection_with_vert_line(0)
            return self.intersect_point_means_overlap(y1, y2, y3, y4)

        if self.right and other_circle.right:
            # Calculate intersection points between circles and vertical line passing by right edge
            y1, y2 = self.get_intersection_with_vert_line(x_corner)
            y3, y4 = other_circle.get_intersection_with_vert_line(x_corner)
            return self.intersect_point_means_overlap(y1, y2, y3, y4)

        # At this point, circles have no common touching side
        # They are either touching adjacent sides, or opposite side

        # If the center of one of them is inside the rect, they are touching inside the rect
        if self.center_inside_rect or other_circle.center_inside_rect:
            return True

        return self.outside_adjacent_circle_overlap(other_circle, x_corner, y_corner)

class Solution3235_CheckIfTheRectangleCornerIsReachable_Approach1(object):
    def canReachCorner(self, xCorner, yCorner, circles):
        """
        :type xCorner: int
        :type yCorner: int
        :type circles: List[List[int]]
        :rtype: bool
        """

        """
        Pour que ca soit impossible,
        il faut qu'il existe un chemin dans les cercles reliant un côté du rectangle à son côté opposé
        OU
        un chemin dans les cercles reliant le côté du bas au côté gauche
        OU
        un chemin dans les cercles reliant le côté du haut au côté droit

        Donc en gros ca se transforme en DFS pour moi

        Pour ca, les tests initiaux (x-r <= 0, x+r >= xCorner, ...) ne sont pas du tout suffisant
        En réalité il faut check la distance de chaque centre de cercle aux 4 bords pour check les intersections

        Pour ca, on passe en SDF

        # CE NOUVEAU CHECK REND L'ETAPE SUIVANTE INUTILE
        # MAIS avant il faut filtrer tous les cercles qui ne sont pas du tout en intersection avec le rectangle
        # Pour ca, petite SDF
        # Important car le check pour toucher un côté est chiant sinon

        Mais en plus ne suffit pas vraiment car un cercle peut toucher le top mais pas le coin de sortie,
        un autre peut toucher le bord droit mais pas le coin de sortie
        et ces deux cercles peuvent s'overlap en dehors du rectangle
        (ex avec xCorner = 15, yCorner = 15, circles = [[1,99,85],[99,1,85]])
        Dans ce cas là il existe bien un chemin dans les cercles qui passe du bord droit au bord haut mais ce chemin passe par en dehors du rectangle.

        Donc en fait pour la recherche de voisin il faut considérer les intersections entre les cercles et le rectangle.
        Dans ce cas là pour savoir si deux cercles sont connectés DANS le rect, 
        on prend rect INTER cercle1, et on regarde la distance du centre du cercle 2 à cette forme
        Si cette distance est <= alors connexion.

        Et pour ca on peut juste prendre le max des deux SDF
        """
        filtered_circles = []
        for x, y, r in circles:
            c = Circle(x, y, r, xCorner, yCorner)

            if not c.center_inside_rect and c.n_touching_sides == 0:
                # A useless circle
                continue

            if c.touches_problematic_sides():
                return False

            filtered_circles.append(c)

        for i, c in enumerate(filtered_circles):
            for j in range(i):
                c2 = filtered_circles[j]

                if c.overlap_inside_rect(c2, xCorner, yCorner):
                    c.neighbors.append(j)
                    c2.neighbors.append(i)


        visited = set()
        for i in range(len(filtered_circles)):
            if i in visited:
                continue

            bot, left, right, top = False, False, False, False

            stack = [i]
            visited.add(i)

            while stack:
                idx = stack.pop()

                c = filtered_circles[idx]

                bot = bot or c.bot
                top = top or c.top
                left = left or c.left
                right = right or c.right

                if bot and top or left and right or bot and left or top and right:
                    return False

                for other in c.neighbors:
                    if other in visited:
                        continue
                    stack.append(other)
                    visited.add(other)

        return True
