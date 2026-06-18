package com.jk.addressservice.service;

import com.jk.addressservice.entity.Address;
import com.jk.addressservice.repository.AddressRepository;
import com.jk.addressservice.response.AddressResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private ModelMapper mapper;

    public AddressResponse findAddressByEmployeeId(int employeeId) {

        Optional<Address> addressByEmployeeId = addressRepository.findAddressByEmployeeId(employeeId);

        AddressResponse addressResponse = mapper.map(addressByEmployeeId, AddressResponse.class);

        return addressResponse;
    }


}
