package be.howest.adria.domain.exceptions;

public class IssuerCannotClaimOwnBountyException extends RuntimeException {
    public IssuerCannotClaimOwnBountyException(String message) {
        super(message);
    }
}
