package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ra.edu.entity.Course;
import ra.edu.entity.CourseStatus;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    boolean existsByTitle(String title);
    Page<Course> findAllByStatus(CourseStatus status, Pageable pageable);
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Course c WHERE c.title = :title AND c.id <> :id")
    boolean existByTitleForUpdate(String title , Integer id);

    // cập nhật được trùng tên title không ?
    // giả sử có 1 bản ghi id =1 title = java

    // cập nhật bản ghi id =1 title = java  => được
    // cập nhật bản ghi id =2 title = java  => không được


}
