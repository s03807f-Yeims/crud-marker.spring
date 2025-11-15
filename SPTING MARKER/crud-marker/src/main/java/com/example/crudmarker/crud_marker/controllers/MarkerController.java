
package com.example.crudmarker.crud_marker.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.crudmarker.crud_marker.models.Marker;
import com.example.crudmarker.crud_marker.models.ServiceResponse;
import com.example.crudmarker.crud_marker.service.CloudinaryService;
import com.example.crudmarker.crud_marker.service.MarkerServiceInterface;

@RestController
@RequestMapping("/api/marker")
public class MarkerController {
    @Autowired
    private MarkerServiceInterface markerServiceInterface;
    
    @Autowired
    private CloudinaryService cloudinaryService;
    
    @GetMapping("/list")
    public ResponseEntity<List<Marker>> list(){
        var result = markerServiceInterface.findAll();
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
    
    @GetMapping({"/search", "/search/{query}"})
    public ResponseEntity<List<Marker>> search(@PathVariable(required = false) String query){
        List<Marker> result;
        if (query == null || query.trim().isEmpty()){
            result = markerServiceInterface.findAll();
            return new ResponseEntity<List<Marker>>(result, HttpStatus.OK);
        }
        result = markerServiceInterface.searchByName(query);
        return new ResponseEntity<List<Marker>>(result, HttpStatus.OK);
    }
    
    @PostMapping("/save")
        public ResponseEntity<ServiceResponse> save(
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            @RequestParam("activities") String activities,
            @RequestParam("rating") String rating,
            @RequestParam(value = "schedule", required = false) String schedule,
            @RequestParam(value = "typePlace", required = false) String typePlace,
            @RequestParam(value = "festivities", required = false) String festivities,
            @RequestParam("latitude") String latitude,
            @RequestParam(value = "price", required = false) String price,
            @RequestParam("longitude") String longitude,
            @RequestParam("customerId") int customerId,
            @RequestParam("creationDate") String creationDate,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        
        ServiceResponse serviceResponse = new ServiceResponse();
        
        try {
            // Crear objeto Marker con los datos básicos
            Marker marker = new Marker();
            marker.setName(name);
            marker.setDescription(description);
            marker.setActivities(activities);
            marker.setSchedule(schedule);
            marker.setTypePlace(typePlace);
            marker.setFestivities(festivities);
            marker.setPrice(price);
            marker.setRating(rating);
            marker.setLatitude(latitude);
            marker.setLongitude(longitude);
            marker.setCustomerId(customerId);
            marker.setCreationDate(java.time.LocalDateTime.parse(creationDate));
            
            //Si se proporciona una imagen, subirla a Cloudinary
            if (image != null && !image.isEmpty()) {
                String imageUrl = cloudinaryService.uploadImage(image);
                marker.setImageUrl(imageUrl);
            }
            
            //Guardar el marker en la BD
            int result = markerServiceInterface.save(marker);
            if (result == 1) {
                serviceResponse.setMessage("Item saved with succes");
            }
            
            return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
        } catch (Exception e) {
            serviceResponse.setMessage("Error al guardar: " + e.getMessage());
            return new ResponseEntity<>(serviceResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<ServiceResponse> update(@RequestBody Marker marker){ 
        ServiceResponse serviceResponse = new ServiceResponse();
        int result = markerServiceInterface.update(marker);
        if(result == 1){
            serviceResponse.setMessage("Item update with succes");
        }
        return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<ServiceResponse> delete(@PathVariable int id){ 
        ServiceResponse serviceResponse = new ServiceResponse();
        int result = markerServiceInterface.deleteById(id);
        if(result == 1){
            serviceResponse.setMessage("Item removed with succes");
        }
        return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
    }
}
