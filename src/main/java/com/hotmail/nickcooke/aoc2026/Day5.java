package com.hotmail.nickcooke.aoc2026;

import java.nio.charset.IllegalCharsetNameException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 extends AoCSolution {

    public static void main(String[] args) {
        Day5 day5 = new Day5();
        day5.getInput();
        day5.part1Timed();
        day5.part2Timed();
    }

    @Override
    void part1() {
        String[] buttons = inputLines.get(0).split(" ");
        Set<Integer> uniqueNumbers = new HashSet<>();
        uniqueNumbers.add(0);
        for (int i = 0; i < 3; i++) {
            Set<Integer> newNumbers = new HashSet<>();
            for (Integer number : uniqueNumbers) {
                for (String button : buttons) {
                    newNumbers.add(applyInstruction(button, number));
                }
            }
            uniqueNumbers.addAll(newNumbers);
        }
        System.out.println("Part 1: " + uniqueNumbers.stream().mapToInt(Integer::intValue).sum());
    }

    @Override
    void part2() {
        String[] buttons = inputLines.get(0).split(" ");
        Set<Integer> uniqueNumbers = new HashSet<>();
        uniqueNumbers.add(0);
        int previousUniqueNumbers = 0;
        while (previousUniqueNumbers < uniqueNumbers.size()) {
            previousUniqueNumbers = uniqueNumbers.size();
            Set<Integer> newNumbers = new HashSet<>();
            for (Integer number : uniqueNumbers) {
                for (String button : buttons) {
                    int newNumber = applyInstruction(button, number);
                    if (newNumber <= 9999) {
                        newNumbers.add(newNumber);
                    }
                }
            }
            uniqueNumbers.addAll(newNumbers);
        }
        System.out.println("Part 2: " + uniqueNumbers.stream().mapToInt(Integer::intValue).sum());
    }

    private int applyInstruction(String instruction, int currentValue) {
        if (instruction.equals("[bksp]")) {
            return currentValue / 10;
        } else if (instruction.equals("[oct]")) {
            return Integer.parseInt(Integer.toOctalString(currentValue));
        } else if (instruction.contains("->")) {
            String currentValueString = String.valueOf((currentValue));
            currentValueString = currentValueString.replace(instruction.charAt(1), instruction.charAt(4));
            return Integer.parseInt(currentValueString);
        } else if (instruction.charAt(1) == '/') {
            return currentValue / (instruction.charAt(2) - '0'); //-0 to get numeric value
        } else if (instruction.charAt(1) == '*') {
            return currentValue * (instruction.charAt(2) - '0'); //-0 to get numeric value
        } else {
            return (currentValue * 10) + (instruction.charAt(1) - '0'); //-0 to get numeric value
        }
    }
}

