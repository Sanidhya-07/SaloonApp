package com.zosh.Mapper;

import com.zosh.DTO.ServiceOfferingDtoRequest;
import com.zosh.DTO.ServiceOfferingDtoResponse;
import com.zosh.model.ServiceOffering;
import org.springframework.stereotype.Component;

@Component
public class Mapper {


    //Actual object to be saved in table
    public ServiceOffering requestDtoToServiceOffering(ServiceOfferingDtoRequest serviceOfferingDtoRequest){

        ServiceOffering serviceOffering = new ServiceOffering();

        serviceOffering.setName(serviceOfferingDtoRequest.getName());
        serviceOffering.setDescription(serviceOfferingDtoRequest.getDescription());
        serviceOffering.setCategoryId(serviceOfferingDtoRequest.getCategoryId());
        serviceOffering.setImage(serviceOfferingDtoRequest.getImage());
        serviceOffering.setPrice(serviceOfferingDtoRequest.getPrice());
        serviceOffering.setDuration(serviceOfferingDtoRequest.getDuration());
        serviceOffering.setSaloonId(serviceOfferingDtoRequest.getSaloonId());

        return serviceOffering;

    }


    //actual object converted to object(Response) which will be send to user
    public ServiceOfferingDtoResponse serviceOfferingToResponseDto(ServiceOffering serviceOffering){
        ServiceOfferingDtoResponse serviceOfferingDtoResponse = new ServiceOfferingDtoResponse();

        serviceOfferingDtoResponse.setName(serviceOffering.getName());
        serviceOfferingDtoResponse.setDescription(serviceOffering.getDescription());
        serviceOfferingDtoResponse.setCategoryId(serviceOffering.getCategoryId());
        serviceOfferingDtoResponse.setImage(serviceOffering.getImage());
        serviceOfferingDtoResponse.setPrice(serviceOffering.getPrice());
        serviceOfferingDtoResponse.setDuration(serviceOffering.getDuration());
        serviceOfferingDtoResponse.setSaloonId(serviceOffering.getSaloonId());

        return serviceOfferingDtoResponse;
    }
}
