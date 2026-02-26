package interfaces;

import exceptions.InvalidGradeException;

public interface Gradable {

    void addGrade(double grade) throws InvalidGradeException;

    double getAverageGrade();
}