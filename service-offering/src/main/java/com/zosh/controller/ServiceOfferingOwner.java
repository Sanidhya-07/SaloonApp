package com.zosh.controller;

import com.zosh.DTO.CategoryDto;
import com.zosh.DTO.SaloonDto;
import com.zosh.DTO.ServiceOfferingDtoRequest;
import com.zosh.DTO.ServiceOfferingDtoResponse;
import com.zosh.service.ServiceOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/service-offering/saloon-owner")
public class ServiceOfferingOwner {

    @Autowired
    private ServiceOfferingService serviceOfferingService;

    @PostMapping("/create")
    public ResponseEntity<ServiceOfferingDtoResponse> createService(@RequestBody ServiceOfferingDtoRequest serviceOfferingDtoRequest){

        SaloonDto saloonDto = new SaloonDto();
        saloonDto.setOwnerId(1L);

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(1L);

        ServiceOfferingDtoResponse service =serviceOfferingService.createNewService(serviceOfferingDtoRequest,saloonDto,categoryDto);
        return ResponseEntity.ok(service);
    }


    @PostMapping("/{id}")
    public ResponseEntity<ServiceOfferingDtoResponse> updateService(@RequestBody ServiceOfferingDtoRequest serviceOfferingDtoRequest,
                                                                    @PathVariable Long id) throws Exception {

        SaloonDto saloonDto = new SaloonDto();
        saloonDto.setOwnerId(1L);

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(1L);

        ServiceOfferingDtoResponse service =serviceOfferingService.updateService(id,serviceOfferingDtoRequest);
        return ResponseEntity.ok(service);
    }
}
