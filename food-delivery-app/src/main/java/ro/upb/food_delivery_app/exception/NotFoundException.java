/** Clasa pentru exceptii
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.exception;

public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}

