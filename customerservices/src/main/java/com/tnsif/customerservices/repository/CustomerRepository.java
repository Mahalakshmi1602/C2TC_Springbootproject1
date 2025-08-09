package com.tnsif.customerservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tnsif.customerservices.entity.Customer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

}
