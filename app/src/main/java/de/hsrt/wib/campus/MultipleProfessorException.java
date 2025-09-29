package de.hsrt.wib.campus;

public class MultipleProfessorException extends Exception{

    public MultipleProfessorException() {
    }

    public MultipleProfessorException(String message) {
        super(message);
    }

    public MultipleProfessorException(Throwable cause) {
        super(cause);
    }

    public MultipleProfessorException(String message, Throwable cause) {
        super(message, cause);
    }

}