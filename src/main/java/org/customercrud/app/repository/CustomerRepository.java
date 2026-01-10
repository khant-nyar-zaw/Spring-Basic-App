package org.customercrud.app.repository;

import org.customercrud.app.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    List<Customer> findAllByOrderByNameAsc();

    List<Customer> findByName(String name);

    List<Customer> findByMobile(String mobile);

    @Query(value = " SELECT * FROM customertest WHERE created_at >= :start AND created_at < DATE_ADD(:end, INTERVAL 1 DAY) ", nativeQuery = true)
    List<Customer> findByDate(@Param("start") LocalDate start, @Param("end") LocalDate end);


}