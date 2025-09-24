package ra.edu.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.edu.config.exception.ConflictDataException;
import ra.edu.config.exception.NotFoundException;
import ra.edu.dto.request.CourseAddDto;
import ra.edu.dto.request.CourseStatusDto;
import ra.edu.dto.request.UpdateCourseDto;
import ra.edu.dto.response.APIResponse;
import ra.edu.dto.response.PageData;
import ra.edu.dto.response.Pagination;
import ra.edu.entity.Course;
import ra.edu.entity.CourseStatus;
import ra.edu.mapper.CourseMapper;
import ra.edu.repository.CourseRepository;
import ra.edu.service.ICourseService;
import java.util.List;

@Service
public class CourseServiceImpl implements ICourseService {
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private CourseMapper courseMapper;
    @Override
    public APIResponse<PageData<Course>, Object> getAllCourses(int page, int size) {
        // taoj Pageable
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> pageJpa  = courseRepository.findAllByStatus(CourseStatus.DRAFT,pageable);

        Pagination pagination = new Pagination();
        pagination.setCurrentPage(page);
        pagination.setPageSize(size);
        pagination.setTotalPages(pageJpa.getTotalPages());
        pagination.setTotalItems(pageJpa.getTotalElements());

        PageData<Course> pageData = new PageData<>();
        pageData.setItems(pageJpa.getContent());
        pageData.setPagination(pagination);

        APIResponse<PageData<Course>, Object> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Get data success");
        response.setData(pageData);
        return response;
    }

    @Override
    public APIResponse<Course, Object> getCourseById(Integer id) throws NotFoundException {
        APIResponse<Course, Object> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Get data success");
        response.setData(courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Curse with id : "+id +" not found")));
        return response;
    }

    @Override
    public APIResponse<Course, Object> addCourse(CourseAddDto request) throws ConflictDataException {
        if (courseRepository.existsByTitle(request.getTitle())) {
            throw new ConflictDataException("trung title");
        }
        Course entity = courseRepository.save(courseMapper.mapToEntity(request));

        APIResponse<Course, Object> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Post data success");
        response.setData(entity);
        return response;
    }
    @Override
    public APIResponse<Course, Object> updateCourse(UpdateCourseDto request, Integer id) throws ConflictDataException, NotFoundException {
        if (courseRepository.existByTitleForUpdate(request.getTitle(), id)) {
            // nếu trùng dữ liệu cũ thì vẫn chấp nhận
            throw new ConflictDataException("trung title");
        }
        // lấy ra thông tin cũ
        Course old = courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Curse with id : " + id + " not found"));

        Course newCourse = courseMapper.mapToEntity(request, old);
        // set id để cập nhật
        newCourse.setId(id);
        Course entity = courseRepository.save(newCourse);

        APIResponse<Course, Object> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Update data success");
        response.setData(entity);
        return response;
    }

    @Override
    public APIResponse<Course, Object> changeStatus(Integer id, CourseStatusDto request) throws NotFoundException {
        Course course = courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Curse with id : " + id + " not found"));
        course.setStatus(request.getStatus());
        Course entity = courseRepository.save(course);
        APIResponse<Course, Object> response = new APIResponse<>();
        response.setSuccess(true);
        response.setMessage("Update status success");
        response.setData(entity);
        return response;
    }

    @Override
    public void deleteById(Integer id) throws NotFoundException {
        if (!courseRepository.existsById(id)){
            throw new NotFoundException("Curse with id : " + id + " not found");
        }

        courseRepository.deleteById(id);
    }
}
