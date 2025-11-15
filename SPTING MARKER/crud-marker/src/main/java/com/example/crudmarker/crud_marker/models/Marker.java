package com.example.crudmarker.crud_marker.models;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Marker {
    private int Id;
    private String Name;
    private String Description;
    private String Activities;
    private String Rating;
    private String Schedule;
    private String TypePlace;
    private String Festivities;
    private String Latitude;
    private String Price;
    private String Longitude;
    private boolean State;
    private LocalDateTime CreationDate;
    private int CustomerId;
    private String ImageUrl;
}

