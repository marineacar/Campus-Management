package de.hsrt.wib.campus;

import java.util.ArrayList;

public class Faculty {
    private String name;
    private ArrayList<Professor> professors;

    public Faculty (String name){
        this.name = name;
        this.professors = new ArrayList<>();
    }

  public void addProfessor(Professor professor) throws MultipleProfessorException {
    if (this.professors.contains(professor)) {
        throw new MultipleProfessorException("Professor bereits gespeichert!");
    }
    this.professors.add(professor);
} public int getNumberProfessor(){
        return professors.size();
    }
}
    
   

