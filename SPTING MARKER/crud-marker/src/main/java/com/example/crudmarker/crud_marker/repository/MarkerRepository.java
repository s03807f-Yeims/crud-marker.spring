package com.example.crudmarker.crud_marker.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.crudmarker.crud_marker.models.Marker;

@Repository
public class MarkerRepository implements MarkerInterface {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Override
    public List<Marker> findAll() {
        String SQL = "SELECT * FROM Marker.marker WHERE state = 1";
        return jdbcTemplate.query(SQL, BeanPropertyRowMapper.newInstance(Marker.class));
    }

    @Override
    public int save(Marker marker) {
        String SQL = "INSERT INTO Marker.marker (CustomerId, Name, Description, Activities, Rating, Schedule, TypePlace, Festivities, Latitude, Longitude, Price, ImageUrl, State, CreationDate) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        Object creation = null;
        if (marker.getCreationDate() != null) {
            creation = java.sql.Timestamp.valueOf(marker.getCreationDate());
        }
        return jdbcTemplate.update(SQL, new Object[]{
            marker.getCustomerId(),
            marker.getName(),
            marker.getDescription(),
            marker.getActivities(),
            marker.getRating(),
            marker.getSchedule(),
            marker.getTypePlace(),
            marker.getFestivities(),
            marker.getLatitude(),
            marker.getLongitude(),
            marker.getPrice(),
            marker.getImageUrl(),
            1,
            creation
        });
    }

    @Override
    public int update(Marker marker) {
        String SQL = "UPDATE Marker.marker SET CustomerId =?, Name =?, Description =?, Activities =?, Rating =?, Schedule =?, TypePlace =?, Festivities =?, Latitude =?, Longitude =?, Price =?, ImageUrl =?, CreationDate =? WHERE Id =?";
        Object creation = null;
        if (marker.getCreationDate() != null) {
            creation = java.sql.Timestamp.valueOf(marker.getCreationDate());
        }
        return jdbcTemplate.update(SQL, new Object[]{
            marker.getCustomerId(),
            marker.getName(),
            marker.getDescription(),
            marker.getActivities(),
            marker.getRating(),
            marker.getSchedule(),
            marker.getTypePlace(),
            marker.getFestivities(),
            marker.getLatitude(),
            marker.getLongitude(),
            marker.getPrice(),
            marker.getImageUrl(),
            creation,
            marker.getId()
        });
    }

    @Override
    public int deleteById(int id) {
        String SQL = "UPDATE Marker.marker SET state = 0 WHERE Id =?";
            return jdbcTemplate.update(SQL, new Object[]{id});
    }

    @Override
    public List<Marker> searchByName(String query) {
        String SQL = "SELECT * FROM Marker.marker WHERE state = 1 AND Name LIKE ?";
        String searchTerm = "%" + query + "%";
        return jdbcTemplate.query(SQL, new Object[]{searchTerm}, BeanPropertyRowMapper.newInstance(Marker.class));
    }

    
}