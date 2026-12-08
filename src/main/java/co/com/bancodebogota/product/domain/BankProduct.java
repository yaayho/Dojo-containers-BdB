package co.com.bancodebogota.product.domain;

import co.com.bancodebogota.customer.domain.Customer;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "BANK_PRODUCT")
public class BankProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false, unique = true, length = 30)
    private String productNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductType productType;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status;

    protected BankProduct() {
    }

    public BankProduct(
            Customer customer,
            String productNumber,
            ProductType productType,
            BigDecimal balance) {

        this.customer = customer;
        this.productNumber = productNumber;
        this.productType = productType;
        this.balance = balance;
        this.status = ProductStatus.ACTIVE;
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getProductNumber() {
        return productNumber;
    }

    public ProductType getProductType() {
        return productType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public boolean belongsTo(Long customerId) {
        return customer.getId().equals(customerId);
    }
}
