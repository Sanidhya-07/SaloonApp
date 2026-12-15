package com.zosh.DTO;

import lombok.Data;

@Data
public class ServiceOfferingDtoRequest {

    private String name;

    private String description;

    private int price;

    private int Duration;

    private  Long saloonId;

    private  Long categoryId;

    private String image;

}
