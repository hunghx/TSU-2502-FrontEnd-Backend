package ra.edu.dto.request;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
public class UpdateCourseDto {
    @NotBlank
    private String title;
    private String description;
    @Min(value = 0)
    @NotNull
    private BigDecimal price;
    @Min(value = 0)
    @NotNull
    private Integer duration;
}
