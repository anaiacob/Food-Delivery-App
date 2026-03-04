/** Clasa pentru afisarea comenzilor tuturor userilor de tip buyer in interfata destinata adminului
 * @author Iacob Ana-Maria
 * @version 11 Ianuarie 2026
 */
package ro.upb.food_delivery_app.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AdminOrderViewDTO {

    private Long orderId;
    private String username;
    private BigDecimal total;
    private LocalDateTime createdAt;

    public AdminOrderViewDTO(Long orderId, String username, BigDecimal total, LocalDateTime createdAt) {
        this.orderId = orderId;
        this.username = username;
        this.total = total;
        this.createdAt = createdAt;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getUsername() {
        return username;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
