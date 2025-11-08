package be.howest.adria.domain.exceptions;

public class BountyNotFoundException extends RuntimeException{
    public BountyNotFoundException(String message) {
        super(message);
    }
}
