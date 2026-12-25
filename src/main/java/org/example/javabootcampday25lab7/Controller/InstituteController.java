package org.example.javabootcampday25lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday25lab7.ApiResponse.ApiResponse;
import org.example.javabootcampday25lab7.Model.Institute;
import org.example.javabootcampday25lab7.Service.InstituteService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/institute")
@RequiredArgsConstructor
public class InstituteController {

    private final InstituteService instituteService;

    @GetMapping("/get")
    public ResponseEntity<?> getInstitutes() {
        ArrayList<Institute> institutes = instituteService.getInstitutes();
        if (!institutes.isEmpty()) {
            return ResponseEntity.status(200).body(institutes);
        }
        return ResponseEntity.status(400).body(new ApiResponse("institute list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addInstitute(@Valid @RequestBody Institute institute, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        instituteService.addInstitute(institute);
        return ResponseEntity.status(200).body(new ApiResponse("Institute added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateInstitute(@PathVariable String id, @Valid @RequestBody Institute institute, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = instituteService.updateInstitute(id, institute);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Institute updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Institute not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteInstitute(@PathVariable String id) {
        boolean isDeleted = instituteService.deleteInstitute(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Institute deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Institute not found"));
    }


    @GetMapping("/parking")
    public ResponseEntity<?> getInstitutesWithParking() {
        ArrayList<Institute> result = instituteService.getInstitutesWithParking();
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("No institutes with parking found"));
    }

    @GetMapping("/restaurant")
    public ResponseEntity<?> getInstitutesWithRestaurant() {
        ArrayList<Institute> result = instituteService.getInstitutesWithRestaurant();
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("No institutes with restaurant found"));
    }

    @GetMapping("/prayer-room")
    public ResponseEntity<?> getInstitutesWithPrayerRoom() {
        ArrayList<Institute> result = instituteService.getInstitutesWithPrayerRoom();
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("No institutes with prayer room found"));
    }

    @GetMapping("/outdoor-space")
    public ResponseEntity<?> getInstitutesWithOutdoorSpace() {
        ArrayList<Institute> result = instituteService.getInstitutesWithOutdoorSpace();
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("No institutes with outdoor space found"));
    }

    @GetMapping("/details/{id}")
    public ResponseEntity<?> getInstituteDetails(@PathVariable String id) {
        Institute institute = instituteService.getInstituteDetails(id);
        if (institute != null) {
            return ResponseEntity.status(200).body(institute);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Institute not found"));
    }

}
