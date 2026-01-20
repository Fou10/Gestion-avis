package tech.fou.sa.dto;

public class ErrorEntity {
    public String code;
    public String message;

    public ErrorEntity(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
