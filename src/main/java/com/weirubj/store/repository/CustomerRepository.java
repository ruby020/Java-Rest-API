package com.weirubj.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.weirubj.store.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
