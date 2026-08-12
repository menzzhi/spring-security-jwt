package com.franca.authenticationsystemjwt.repository;

import com.franca.authenticationsystemjwt.models.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
}
