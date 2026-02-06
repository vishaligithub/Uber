package LibraryManagement;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Data
@ToString
@AllArgsConstructor
public class Book {
    private String isbn;
    private String title;
    private List<String> authors;
}
