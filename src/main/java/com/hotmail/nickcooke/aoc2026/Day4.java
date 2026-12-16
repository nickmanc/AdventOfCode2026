package com.hotmail.nickcooke.aoc2026;

public class Day4 extends AoCSolution {

    public static void main(String[] args) {
        Day4 day4 = new Day4();
        day4.getInput();
        day4.part1Timed();
        day4.part2Timed();
    }


    @Override
    void part1() {
        int instructionCount = 0;
        for (String barcode : inputLines) {
            instructionCount += minimumInstructions(barcode.trim());
        }
        System.out.println("Part 1: " + instructionCount);
    }

    @Override
    void part2() {
        StringBuilder bigBarcode = new StringBuilder();
        for (String barcode : inputLines) {
            bigBarcode.append(barcode.trim());
        }
        System.out.println("Part 2: " + minimumInstructions(bigBarcode.toString()));
    }

    private int minimumInstructions(String barcode) {
        char[] barcodeColours = barcode.toCharArray();
        patternSize:
        for (int patternSize = 1; patternSize <= barcodeColours.length; patternSize++) {
            for (int patternIndex = 0; patternIndex < patternSize; patternIndex++) {
                char requiredColour = barcodeColours[patternIndex];
                for (int barcodeIndex = patternIndex + patternSize; barcodeIndex < barcodeColours.length; barcodeIndex += patternSize) {
                    char colour = barcodeColours[barcodeIndex];
                    if (requiredColour == '?') {
                        requiredColour = colour;
                    }
                    if (colour != requiredColour && colour != '?') {
                        continue patternSize;
                    }
                }
            }
            return patternSize;
        }
        throw new RuntimeException();
    }
}

