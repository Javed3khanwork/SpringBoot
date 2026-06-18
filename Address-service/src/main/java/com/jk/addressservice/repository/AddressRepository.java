package com.jk.addressservice.repository;

import com.jk.addressservice.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address,Integer> {

    @Query(value = "select ad.id, ad.city, ad.state from jk.address ad join jk.employee em on ad.employee_id = em.id where\n" +
            "ad.employee_id = :employeeId", nativeQuery = true)
    Optional<Address> findAddressByEmployeeId(@Param("employeeId") int employeeId);


}
