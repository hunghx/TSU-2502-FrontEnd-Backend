package ra.edu.mapper;

import org.springframework.stereotype.Component;
import ra.edu.dto.request.CourseAddDto;
import ra.edu.dto.request.UpdateCourseDto;
import ra.edu.entity.Course;

import java.time.LocalDateTime;

@Component
public class CourseMapper {
    public Course mapToEntity(CourseAddDto request){
        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setPrice(request.getPrice());
        course.setDuration(request.getDuration());
        return course;
    }
    public Course mapToEntity(UpdateCourseDto request, Course old){
        old.setTitle(request.getTitle());
        old.setDescription(request.getDescription());
        old.setPrice(request.getPrice());
        old.setDuration(request.getDuration());
//        old.setUpdateAt(LocalDateTime.now()); // ko cần thiết vì đã có PreUpdate rồi
        return old;
    }
}
