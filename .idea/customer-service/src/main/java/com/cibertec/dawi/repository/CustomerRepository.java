package com.cibertec.dawi.repository;


import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.cibertec.dawi.model.Customer;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Customer c SET c.status = false WHERE c.id = :id")
    void setStatusFalse(@Param("id") Long id);

    Customer findByUser_Id(Long id);

    @Query(value = "SELECT * FROM tb_customers WHERE status = 1", nativeQuery = true)
    List<Customer> findAllActive();



}
