
package org.example;
import static java.lang.System.out;
import java.util.Scanner;

import de.hsrt.wib.campus.Faculty;
import de.hsrt.wib.campus.MultipleProfessorException;
import de.hsrt.wib.campus.Professor;
import de.hsrt.wib.campus.ProfessorState;;

public class App {
    public String getGreeting(){
        return "hello World!";
    }
    public static void main(String[]args){
       
        
            out.println("Please enter your age");
            try (Scanner scanner = new Scanner(System.in)){
                String ageString= scanner.nextLine();
byte age = Byte.parseByte(ageString);
Professor decker = new Professor("Decker");
decker.setAge(age);
System.out.println("Name" + decker.getName());
System.out.println("Age:"  + decker.getAge());
System.out.println("Zustand:" + decker.getProfessorState().toString());
System.out.println("Ordinal:" + decker.getProfessorState().ordinal());

    Faculty faculty = new Faculty("INF");
    try{
        faculty.addProfessor(decker);
    }catch(MultipleProfessorException e){
        System.out.println(e.getMessage());

    }
        
    System.out.println(faculty.getNumberProfessor());
    }catch(NumberFormatException e){
        System.out.println("Falsche Eingabe");
    }
}
   

}
