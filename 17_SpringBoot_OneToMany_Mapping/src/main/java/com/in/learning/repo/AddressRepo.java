package com.in.learning.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.in.learning.entity.Address;

public interface AddressRepo extends JpaRepository<Address , Integer>{

}
