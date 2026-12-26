package org.example.javabootcampday25lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday25lab7.ApiResponse.ApiResponse;
import org.example.javabootcampday25lab7.Model.Course;
import org.example.javabootcampday25lab7.Model.Institute;
import org.example.javabootcampday25lab7.Service.CourseService;
import org.example.javabootcampday25lab7.Service.InstituteService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
private final InstituteService instituteService;
    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getCourses() {
        ArrayList<Course> courses = courseService.getCourses();
        if (!courses.isEmpty()) {
            return ResponseEntity.status(200).body(courses);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@Valid @RequestBody Course course, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateInstitute(@PathVariable String id, @Valid @RequestBody Institute institute, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        String status = instituteService.updateInstitute(id, institute);
        if (status.equals("updated")) {
            return ResponseEntity.status(200).body(new ApiResponse("Institute updated successfully"));
        } else if (status.equals("location_not_found")) {
            return ResponseEntity.status(400).body(new ApiResponse("Location ID not found"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Institute not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }
    @GetMapping("/institute/{instituteId}")
    public ResponseEntity<?> getCoursesByInstituteId(@PathVariable String instituteId) {
        ArrayList<Course> result = courseService.getCoursesByInstituteId(instituteId);
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("No courses found for this institute"));
    }
}
