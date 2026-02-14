package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    final static int CURRENT_YEAR = 2026;
    public static void main(String[] args) {

        final String GREETING_MESSAGE = "Saludo estudiante de java";

        String[] namesEstudents = {"Laura", "Pablo", "Maria","Juan","Ana"};
        int[] birthYears = {2000,2004,2008,1991,1997};

        List<int[]> agesStudentList = new ArrayList<>();

        show_Message(GREETING_MESSAGE);
    }

    static void show_Message(String message) {
        System.out.println(message);
    }

    static int calculateAge(int birthYear) {
        return CURRENT_YEAR - birthYear;
    }


}



