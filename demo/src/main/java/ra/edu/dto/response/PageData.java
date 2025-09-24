package ra.edu.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Setter
@Getter
public class PageData <T>{
    private List<T> items;
    private Pagination pagination;

}
