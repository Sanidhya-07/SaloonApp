package com.zosh.controller;

import com.zosh.DTO.ServiceOfferingDtoResponse;
import com.zosh.service.ServiceOfferingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api/service-offering")
public class ServiceOfferingController {

    @Autowired
    private ServiceOfferingService serviceOfferingService;


    @GetMapping("/saloon/{saloonId}")
    public ResponseEntity<List<ServiceOfferingDtoResponse>> getServiceBySaloonId(@PathVariable Long saloonId,
                                                                           @RequestParam(required = false) Long CategoryId){
        List<ServiceOfferingDtoResponse> service =serviceOfferingService.getAllServicesBySaloonId(saloonId,CategoryId);
        return ResponseEntity.status(HttpStatus.OK).body(service);
    }


    @GetMapping("/{serviceId}")
    public ResponseEntity<ServiceOfferingDtoResponse> getServiceById(@PathVariable Long serviceId){
        ServiceOfferingDtoResponse service =serviceOfferingService.getServiceById(serviceId);
        return ResponseEntity.status(HttpStatus.OK).body(service);
    }

    @GetMapping("/list/{serviceIds}")
    public ResponseEntity<List<ServiceOfferingDtoResponse>> getServicesByIds(@PathVariable List<Long> serviceIds){
        List<ServiceOfferingDtoResponse> service = serviceOfferingService.getServicesByIds(serviceIds);
        return ResponseEntity.status(HttpStatus.OK).body(service);
    }


}
