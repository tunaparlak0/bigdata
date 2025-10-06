package com.example.pro1.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("data")
public class DataPoint {
    @Id private String id;
    private Integer x;   // 0..99
    private Double y;    // seçtiğin kolon

    public String getId(){return id;}     public void setId(String id){this.id=id;}
    public Integer getX(){return x;}      public void setX(Integer x){this.x=x;}
    public Double getY(){return y;}       public void setY(Double y){this.y=y;}
}