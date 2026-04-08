package kg.akahagroup.dnshop.repository;

import kg.akahagroup.dnshop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}