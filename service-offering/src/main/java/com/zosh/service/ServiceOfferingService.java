package com.zosh.service;

import com.zosh.DTO.CategoryDto;
import com.zosh.DTO.SaloonDto;
import com.zosh.DTO.ServiceOfferingDtoRequest;
import com.zosh.DTO.ServiceOfferingDtoResponse;
import com.zosh.Mapper.Mapper;
import com.zosh.model.ServiceOffering;
import com.zosh.repository.ServiceOfferingRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class ServiceOfferingService {


    @Autowired
    private ServiceOfferingRepository serviceOfferingRepository;

    @Autowired
    private Mapper mapper;

    public ServiceOfferingDtoResponse createNewService(ServiceOfferingDtoRequest serviceOfferingDtoRequest,
                                                        SaloonDto saloonDto,
                                                        CategoryDto categoryDto){

        ServiceOffering serviceOffering = mapper.requestDtoToServiceOffering(serviceOfferingDtoRequest);
        serviceOfferingRepository.save(serviceOffering);

        return mapper.serviceOfferingToResponseDto(serviceOffering);
    }


    public ServiceOfferingDtoResponse updateService(Long id,
                                                     ServiceOfferingDtoRequest serviceOfferingDtoRequest) throws Exception {

        ServiceOffering serviceOffering =serviceOfferingRepository.findById(id).
                orElseThrow(()->new Exception("Service with Id " + id + " not exists."));

        ServiceOffering newObj = mapper.requestDtoToServiceOffering(serviceOfferingDtoRequest);

        serviceOfferingRepository.save(newObj);

        return mapper.serviceOfferingToResponseDto(newObj);

    }


    public List<ServiceOfferingDtoResponse> getAllServicesBySaloonId(Long saloonId,
                                                                     Long categoryId) {
        List<ServiceOffering> offerings = serviceOfferingRepository.findBySaloonId(saloonId);

        if (categoryId != null) {
            offerings = offerings.stream()
                    .filter(service -> service.getCategoryId() != null && service.getCategoryId().equals(categoryId))
                    .toList();
        }

        return offerings.stream()
                .map(mapper::serviceOfferingToResponseDto)
                .toList();
    }

    public List<ServiceOfferingDtoResponse> getServicesByIds(List<Long> ids) {
        return  serviceOfferingRepository.findAllById(ids)
                .stream()
                .map(mapper::serviceOfferingToResponseDto)
                .toList();
    }


    public ServiceOfferingDtoResponse getServiceById(Long id) {
        ServiceOffering service =  serviceOfferingRepository.findById(id).orElseThrow(()->new RuntimeException("Service with Id " + id + " not exists."));
        return  mapper.serviceOfferingToResponseDto(service);

    }



}
