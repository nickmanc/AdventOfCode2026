package com.hotmail.nickcooke.aoc2026;

import java.util.ArrayList;
import java.util.List;

public class Day3 extends AoCSolution {

    private char[][] map;

    public static void main(String[] args) {
        Day3 day3 = new Day3();
        day3.getInput();
        day3.part1Timed();
        day3.part2Timed();
    }


    @Override
    void part1() {
        map = createMap();
        printMap(map);
        int squares = 0;
        for (int topLeftCornerRow = 0; topLeftCornerRow < map.length; topLeftCornerRow++) {
            for (int topLeftCornerCol = 0; topLeftCornerCol < map.length; topLeftCornerCol++) {
                if (isTree(topLeftCornerRow,topLeftCornerCol)) {
                    //assume this is potentially top left of a square so test any remaining trees on this axis and see if they make a square
                    for (int topRightCornerCol = topLeftCornerCol+1; topRightCornerCol < map.length; topRightCornerCol++) {
                        int potentialSquareSideLength = topRightCornerCol - topLeftCornerCol;
                        int potentialBottomRow = topLeftCornerRow + potentialSquareSideLength;
                        if (isTree(topLeftCornerRow,topRightCornerCol) && isTree(potentialBottomRow,topLeftCornerCol) && isTree (potentialBottomRow,topRightCornerCol)){
                            squares++;
                        }
                    }
                }
            }
        }
        System.out.println("Part 1 squares: " + squares);
    }

    private boolean isTree (int row, int col) {
        if (row < 0 || row >= map.length || col <0 || col >= map.length) return false;
        return map[row][col] == '#';
    }

    private char[][] createMap() {
        int mapSize = inputLines.size();
        char[][] map = new char[mapSize][];
        for (int row = 0; row < inputLines.size(); row++) {
            map[row] = inputLines.get(row).toCharArray();
        }
        return map;
    }

    private static void printMap(char[][] map) {
        for (int j = 0; j < map.length; j++) {
            for (int i = 0; i < map.length; i++) {
                System.out.print(map[j][i]);
            }
            System.out.println();
        }
    }

    @Override
    void part2() {
        List<int[]> trees = new ArrayList<>();

        map = createMap();
        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map.length; col++) {
                if (isTree(row, col)) trees.add(new int[]{row, col});
            }
        }
        int squares = 0;
        for (int[] firstCornerTree : trees) {
            for (int[] secondCornerTree : trees) {
                if (firstCornerTree == secondCornerTree) continue;
                int rowDiff = secondCornerTree[0] - firstCornerTree[0];
                int colDiff = secondCornerTree[1] - firstCornerTree[1];
                if (isTree(firstCornerTree[0] - colDiff, firstCornerTree[1] + rowDiff) && isTree(secondCornerTree[0] - colDiff, secondCornerTree[1] + rowDiff)) {
                    squares++;
                }
            }

        }
        squares /= 4;
        System.out.println("Part 2 squares: " + squares);
    }
}

