package ra.edu.service;

import ra.edu.config.exception.ConflictDataException;
import ra.edu.config.exception.NotFoundException;
import ra.edu.dto.request.CourseAddDto;
import ra.edu.dto.request.CourseStatusDto;
import ra.edu.dto.request.UpdateCourseDto;
import ra.edu.dto.response.APIResponse;
import ra.edu.dto.response.PageData;
import ra.edu.entity.Course;


public interface ICourseService {
    APIResponse<PageData<Course>,Object> getAllCourses(int page, int size);
    APIResponse<Course, Object> getCourseById(Integer id) throws NotFoundException;
    APIResponse<Course, Object> addCourse(CourseAddDto request) throws ConflictDataException;
    APIResponse<Course, Object> updateCourse(UpdateCourseDto request, Integer id) throws ConflictDataException, NotFoundException;
    APIResponse<Course, Object> changeStatus(Integer id, CourseStatusDto request) throws  NotFoundException;
    void deleteById(Integer id) throws  NotFoundException;
}
