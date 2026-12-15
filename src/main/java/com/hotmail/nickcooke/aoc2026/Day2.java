package com.hotmail.nickcooke.aoc2026;

import java.util.*;

public class Day2 extends AoCSolution {

    public static void main(String[] args) {
        Day2 day2 = new Day2();
        day2.getInput();
        day2.part1Timed();
        day2.part2Timed();
    }

    String waypointOrder = "roygbv";

    private int getDistanceBetweenWaypoints(char from, char to) {
        int indexFrom = waypointOrder.indexOf(from);
        int indexTo = waypointOrder.indexOf(to);
        int distance = indexTo - indexFrom;
        if (distance < 1) distance += waypointOrder.length();
        return distance;
    }

    @Override
    void part1() {
        String program = inputLines.get(0).trim();
        System.out.println(getTotalDistance(program));
    }

    int getTotalDistance(String program) {
        char currentWaypoint = 'r';
        int distance = 0;
        for (char nextWaypoint : program.toCharArray()) {
            distance += getDistanceBetweenWaypoints(currentWaypoint, nextWaypoint);
            currentWaypoint = nextWaypoint;
        }
        return distance;
    }

    @Override
    void part2() {
        String currentProgram = inputLines.get(0).trim();
        StringBuilder newProgram = new StringBuilder();
        for (char waypoint : "rvbgyo".toCharArray()) {
            long waypointCount = currentProgram.chars().filter(c -> c == waypoint).count();
            newProgram.append(String.valueOf(waypoint).repeat((int) waypointCount));
        }
        System.out.println(getTotalDistance(newProgram.toString()));
    }
}

