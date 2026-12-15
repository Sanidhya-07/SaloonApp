package com.zosh.DTO;

import lombok.Data;

@Data
public class ServiceOfferingDtoResponse {


    private String name;

    private String description;

    private int price;

    private int Duration;

    private  long saloonId;

    private  long categoryId;

    private String image;
}
