package com.example.crudmarker.crud_marker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.crudmarker.crud_marker.models.Marker;
import com.example.crudmarker.crud_marker.repository.MarkerInterface;

@Service
public class MarkerSERVICES implements MarkerServiceInterface{

    @Autowired
    private MarkerInterface markerInterface; 

    @Override
    public List<Marker> findAll() {
        List<Marker> list;
        try {
            list = markerInterface.findAll();
        } catch (Exception ex) {
            throw ex;
        }
        return list;
    }

    @Override
    public int save(Marker marker) {
        int row;
        try {
            row = markerInterface.save(marker);
        } catch (Exception ex) {
            throw ex;
        }
        return row;
    }

    @Override
    public int update(Marker marker) {
        int row;
        try {
            row = markerInterface.update(marker);
        } catch (Exception ex) {
            throw ex;
        }
        return row;
    }

    @Override
    public int deleteById(int id) {
        int row;
        try {
            row = markerInterface.deleteById(id);
        } catch (Exception ex) {
            throw ex;
        }
        return row;
    }

    @Override
    public List<Marker> searchByName(String query) {
        List<Marker> list;
        try {
            list = markerInterface.searchByName(query);
        } catch (Exception ex) {
            throw ex;
        }
        return list;
    }


}
