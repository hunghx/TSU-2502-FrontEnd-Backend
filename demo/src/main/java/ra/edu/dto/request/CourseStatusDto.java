package ra.edu.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import ra.edu.entity.CourseStatus;
@Setter
@Getter
public class CourseStatusDto {
    @NotNull
    private CourseStatus status;
}
