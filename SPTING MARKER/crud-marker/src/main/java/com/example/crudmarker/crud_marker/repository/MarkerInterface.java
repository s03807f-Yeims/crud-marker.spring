package com.example.crudmarker.crud_marker.repository;

import java.util.List;

import com.example.crudmarker.crud_marker.models.Marker;

public interface MarkerInterface {
    public List<Marker> findAll();
    public int save(Marker marker);
    public int update(Marker marker);
    public int deleteById(int id);
    public List<Marker> searchByName(String query);
}