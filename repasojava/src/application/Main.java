package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    final static int CURRENT_YEAR = 2026;

    public static void main(String[] args) {

        final String GREETING_MESSAGE = "Saludo estudiante de java";

        String[] nameStudents = {"Laura", "Pablo", "Maria", "Juan", "Ana"};
        int[] birthYears = {2000, 2004, 2008, 1991, 1997};
        show_Message(GREETING_MESSAGE);
        listStudents(nameStudents, fillAgesList(birthYears));
    }

    static void show_Message(String message) {
        System.out.println(message);
    }

    static int calculateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }

    static List<Integer> fillAgesList(int[] birthYears) {
    List<Integer> agesStudentList = new ArrayList<>();
        for (int birthYear :birthYears ){
            agesStudentList.add(calculateAge(birthYear));

        }

        return agesStudentList;
    }

    static void listStudents(String[] namesStudents, List<Integer> agesStudents) {
        show_Message("Lista de estudiantes");
        for (int i = 0; i < namesStudents.length; i++) {
            show_Message(namesStudents[i] + "Edad: " + agesStudents.get(i));
        }

    }

}



