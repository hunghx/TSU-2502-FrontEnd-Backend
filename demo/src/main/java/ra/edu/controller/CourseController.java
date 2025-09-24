package ra.edu.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.config.exception.ConflictDataException;
import ra.edu.config.exception.NotFoundException;
import ra.edu.dto.request.CourseAddDto;
import ra.edu.dto.request.CourseStatusDto;
import ra.edu.dto.request.UpdateCourseDto;
import ra.edu.dto.response.APIResponse;
import ra.edu.dto.response.PageData;
import ra.edu.entity.Course;
import ra.edu.service.ICourseService;


@RestController
@RequestMapping("/api/courses")
@CrossOrigin("*")
public class CourseController {
    @Autowired
    private ICourseService courseService;
    @GetMapping
    public ResponseEntity<APIResponse<PageData<Course>,Object>> getAllCourses(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "5") int size
    ){
        return new ResponseEntity<>(courseService.getAllCourses(page, size), HttpStatus.OK); // 200 Ok
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Course,Object>> getCourseById(@PathVariable Integer id)throws NotFoundException {
        return new ResponseEntity<>(courseService.getCourseById(id), HttpStatus.OK); // 200 Ok
    }

    @PostMapping
    public ResponseEntity<APIResponse<Course,Object>> addCourse(@Valid @RequestBody CourseAddDto request) throws ConflictDataException {
        return  new ResponseEntity<>(courseService.addCourse(request), HttpStatus.CREATED); // 201
    }

    // Cập nhật thông tin
    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<Course,Object>> updateCourse(@Valid @RequestBody UpdateCourseDto request, @PathVariable Integer id) throws ConflictDataException, NotFoundException {
        return   new ResponseEntity<>(courseService.updateCourse(request, id), HttpStatus.OK); // 200
    }


    @PutMapping("/{id}/status")
    public ResponseEntity<APIResponse<Course,Object>> changeStatus(@PathVariable Integer id, @RequestBody CourseStatusDto request) throws NotFoundException, ConflictDataException {
        return   new ResponseEntity<>(courseService.changeStatus(id, request), HttpStatus.OK); // 200
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Integer id) throws NotFoundException {courseService.deleteById(id);
         return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content
    }

}
