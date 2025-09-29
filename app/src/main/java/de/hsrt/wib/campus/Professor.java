package de.hsrt.wib.campus;

public class Professor {
    private String name;
    private byte age;
    private String researchArea;
    private ProfessorState professorState ;

public Professor(String name) {
    this.name=name;
    this.professorState = ProfessorState.FRIENDLY;

}
public void nextState(){
    int ordinal =this.professorState.ordinal();
    ProfessorState[] professorStates = ProfessorState.values();
    professorState = professorStates[ordinal + 1];
}
        

public byte getAge(){
    return age;
}
public void setAge(byte age){
    this.age=age;
}
public ProfessorState getProfessorState(){
    return professorState;
}
public String getResearchArea() {
    return researchArea;
}
public void setResearchArea(String researchArea) {
    this.researchArea = researchArea;
}
public String getName(){
    return name;
}
@Override
public String toString() {
    return "Professor{" +
            "name='" + name + '\'' +
            ", age=" + age +
            ", researchArea='" + researchArea + '\'' +
            '}';
}

}
