package co.com.bancodebogota.movement.domain;

import co.com.bancodebogota.product.domain.BankProduct;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "BANK_MOVEMENT")
public class Movement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private BankProduct product;

    @Column(nullable = false)
    private LocalDateTime movementDate;

    @Column(nullable = false, length = 150)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MovementType movementType;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balanceAfter;

    protected Movement() {
    }

    public Movement(
            BankProduct product,
            LocalDateTime movementDate,
            String description,
            MovementType movementType,
            BigDecimal amount,
            BigDecimal balanceAfter) {

        this.product = product;
        this.movementDate = movementDate;
        this.description = description;
        this.movementType = movementType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public Long getId() {
        return id;
    }

    public BankProduct getProduct() {
        return product;
    }

    public LocalDateTime getMovementDate() {
        return movementDate;
    }

    public String getDescription() {
        return description;
    }

    public MovementType getMovementType() {
        return movementType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }
}
