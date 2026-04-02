package Projekt1.Exceptions;

public class FileWriteException extends Exception {

    public FileWriteException() {
        super("Failed to write to file");
    }
}
