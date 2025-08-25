/*package com.ambulance.emergencywebsite.controller;

import com.ambulance.emergencywebsite.model.Hospitals;
import com.ambulance.emergencywebsite.repository.HospitalRepository;
import com.ambulance.emergencywebsite.model.HospitalDTO;
import com.ambulance.emergencywebsite.service.HospitalService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;



@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/hospitals") 
public class HospitalController {
    
    private final HospitalRepository hospitalRepository;
    private final HospitalService hospitalService;

    public HospitalController(HospitalRepository hospitalRepository, HospitalService hospitalService){
        this.hospitalRepository=hospitalRepository;
         this.hospitalService = hospitalService;
    }


    @GetMapping
    public List<Hospitals> getHospitals() {
        return hospitalRepository.findAll();
    }
   /*@GetMapping("/hospitals")
   public List<Hospitals> getHospitals(){

     List<Hospitals> list = new ArrayList<>();
    list.add(new Hospitals("City Hospital", "123 Main St", "9876543210"));
    list.add(new Hospitals("General Hospital", "456 Elm St", "9123456780"));
    return list;

   }
@GetMapping("/{id}")
    public ResponseEntity<Hospitals> getHospitalById(@PathVariable Long id) {
        return hospitalRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Hospitals> createHospital(@RequestBody Hospitals hospital) {
        Hospitals saved = hospitalRepository.save(hospital);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

     @PutMapping("/{id}")
    public ResponseEntity<Hospitals> updateHospital(@PathVariable Long id,
                                                    @RequestBody Hospitals hospitalDetails) {
        return hospitalRepository.findById(id)
                .map(existing -> {
                    // update fields that make sense
                    existing.setName(hospitalDetails.getName());
                    existing.setAddress(hospitalDetails.getAddress());
                    existing.setPhone(hospitalDetails.getPhone());
                    // include lat/long if you want to update them too
                    existing.setLatitude(hospitalDetails.getLatitude());
                    existing.setLongitude(hospitalDetails.getLongitude());

                    Hospitals updated = hospitalRepository.save(existing);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteHospital(@PathVariable Long id) {
        return hospitalRepository.findById(id)
                .map(existing -> {
                    hospitalRepository.delete(existing);
                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    

    
       
    
 @GetMapping("/nearest-osm")
    public List<HospitalDTO> getNearbyHospitalsOSM(@RequestParam double lat, @RequestParam double lng) {
        return hospitalService.getNearbyHospitalsFromOSM(lat, lng);
    }
    
}*/

package com.ambulance.emergencywebsite.controller;

import com.ambulance.emergencywebsite.model.HospitalDTO;
import com.ambulance.emergencywebsite.service.HospitalService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/hospitals")
public class HospitalController {

    private final HospitalService hospitalService;

    // Only inject HospitalService for OSM
    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // ===============================
    // OSM endpoint (nearest hospitals)
    // ===============================
    @GetMapping("/nearest-osm")
    public List<HospitalDTO> getNearbyHospitalsOSM(@RequestParam double lat, @RequestParam double lng) {
        return hospitalService.getNearbyHospitalsFromOSM(lat, lng);
    }

    /*
    // ===============================
    // DATABASE ENDPOINTS (commented out temporarily)
    // ===============================

    private final HospitalRepository hospitalRepository;

    public HospitalController(HospitalRepository hospitalRepository, HospitalService hospitalService){
        this.hospitalRepository = hospitalRepository;
        this.hospitalService = hospitalService;
    }

    @GetMapping
    public List<Hospitals> getHospitals() {
        return hospitalRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hospitals> getHospitalById(@PathVariable Long id) {
        return hospitalRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Hospitals> createHospital(@RequestBody Hospitals hospital) {
        Hospitals saved = hospitalRepository.save(hospital);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Hospitals> updateHospital(@PathVariable Long id,
                                                    @RequestBody Hospitals hospitalDetails) {
        return hospitalRepository.findById(id)
                .map(existing -> {
                    existing.setName(hospitalDetails.getName());
                    existing.setAddress(hospitalDetails.getAddress());
                    existing.setPhone(hospitalDetails.getPhone());
                    existing.setLatitude(hospitalDetails.getLatitude());
                    existing.setLongitude(hospitalDetails.getLongitude());
                    Hospitals updated = hospitalRepository.save(existing);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteHospital(@PathVariable Long id) {
        return hospitalRepository.findById(id)
                .map(existing -> {
                    hospitalRepository.delete(existing);
                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    */
}
