package tnsif.ShoppingMall.OrderingService;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

public class order {

    @Entity
    @Table(name = "orders")
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long orderId;

        private Long customerId;

        private String productList;

        private Double totalAmount;
        private LocalDate orderDate;

        private String status;

        private String paymentMode;




        public Long getOrderId() {
            return orderId;
        }

        public void setOrderId(Long orderId) {
            this.orderId = orderId;
        }

        public Long getCustomerId() {
            return customerId;
        }

        public void setCustomerId(Long customerId) {
            this.customerId = customerId;
        }

        public String getProductList() {
            return productList;
        }

        public void setProductList(String productList) {
            this.productList = productList;
        }

        public Double getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(Double totalAmount) {
            this.totalAmount = totalAmount;
        }

        public LocalDate getOrderDate() {
            return orderDate;
        }

        public void setOrderDate(LocalDate orderDate) {
            this.orderDate = orderDate;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getPaymentMode() {
            return paymentMode;
        }

        public void setPaymentMode(String paymentMode) {
            this.paymentMode = paymentMode;
        }

        @Override
        public String toString() {
            return "Order [orderId=" + orderId + ", customerId=" + customerId + ", productList=" + productList
                    + ", totalAmount=" + totalAmount + ", orderDate=" + orderDate + ", status=" + status + ", paymentMode="
                    + paymentMode+"]";
        }


    }
