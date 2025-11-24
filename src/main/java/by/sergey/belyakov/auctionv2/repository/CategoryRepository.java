package by.sergey.belyakov.auctionv2.repository;

import by.sergey.belyakov.auctionv2.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
