package com.restaurent.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class CategoryDto {


    private long id;
    private String name;
    private String description;

  private MultipartFile img;
    private byte[] returnedImg;
}
