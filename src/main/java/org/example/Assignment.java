package org.example;

import lombok.*;

import java.util.List;
import java.util.Random;

@EqualsAndHashCode
@Getter
/**
 * Class of Assignment
 * @author Vasilios Haralabopoulos
 */
public class Assignment {
    private String assignmentId;
    @Setter private String assignmentName;
    @Setter private double weight;
    @Setter private List<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight, List<Integer> scores) {
        this.assignmentId = String.format("%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = scores;
    }

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = null;
    }

    /**
     * Calculates the average grade of an assignment
     * @return The average grade
     */
    public double calcAssignmentAvg() {
        double sum = 0;

        for (int i = 0; i < scores.size(); i++) {
            sum += i;
        }

        return sum / scores.size();
    }

    /**
     * Generates a random score for every student on an assignment
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int score = 0;
            int range = random.nextInt(0, 11);

            if (range == 0) {
                score = random.nextInt(0, 60);
            } else if (range == 1 || range == 2) {
                score = random.nextInt(60, 70);
            } else if (range == 3 || range == 4) {
                score = random.nextInt(70, 80);
            } else if (range == 5 || range == 6 || range == 7 || range == 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }
            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}
