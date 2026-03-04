/** Clasa pentru afisarea in interfata a tuturor comenzilor
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class OrderViewDTO {

    private Long orderId;
    private String username;
    private BigDecimal total;
    private LocalDateTime createdAt;
}
