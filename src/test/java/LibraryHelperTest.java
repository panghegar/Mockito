import org.example.Book;
import org.example.LibraryHelper;
import org.example.LibraryServices;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;

@ExtendWith(MockitoExtension.class)
public class LibraryHelperTest {

    @Mock
    public LibraryServices service;

    @InjectMocks
    public LibraryHelper helper;

    @Test
    public void testCountBooks(){
        List<Book> books = new ArrayList<>();
        books.add(new Book("1", "OOP", "Affriza"));
        books.add(new Book("2", "java", "Gopan"));
        Mockito.when(service.getAllBooks()).thenReturn(books);
        Assertions.assertEquals(2, helper.countBooks());
    }

    @Test
    public void testSaveEmptyBook(){
        List<Book> books = new ArrayList<>();
        helper.saveBook(books);
        Mockito.verify(service, Mockito.never()).storeData(any());
    }

    @Test
    public void testSaveNotEmptyBook(){
        List<Book> books = new ArrayList<>();
        books.add(new Book("1", "OOP", "Affriza"));
        books.add(new Book("2", "java", "Gopan"));
        helper.saveBook(books);
        Mockito.verify(service).storeData(books);
    }

    @Test
    public void testCountBooks_ExceptionHandling() {
        Mockito.when(service.getAllBooks()).thenThrow(new RuntimeException("Database error"));

        Assertions.assertThrows(RuntimeException.class, () -> {
            helper.countBooks();
        });
        Mockito.verify(service).getAllBooks();
    }

    @Test
    public void testSaveBook_WithThenAnswer() {
        Mockito.doAnswer(invocation -> {
            List<Book> books = invocation.getArgument(0);
            System.out.println("Stored " + books.size() + " books.");
            return null;
        }).when(service).storeData(anyList());
        List<Book> books = List.of(new Book("1", "OOP", "Affriza"),
                                    new Book("2", "Java", "Gopan"));
        helper.saveBook(books);
        Mockito.verify(service).storeData(anyList());
    }

    @Test
    public void testSaveBook_DoNothing() {
        Mockito.doNothing().when(service).storeData(anyList());

        List<Book> books = List.of(new Book("1", "OOP", "Affriza"));
        helper.saveBook(books);

        Mockito.verify(service).storeData(anyList());
    }

    @Test
    public void testSpyLibraryService() {
        LibraryServices realService = new LibraryServices();
        LibraryServices spyService = Mockito.spy(realService);
        Mockito.when(spyService.getAllBooks()).thenReturn(List.of(new Book("1", "OOP", "Affriza")));
        Assertions.assertEquals(1, spyService.getAllBooks().size());
        spyService.storeData(List.of(new Book("1", "OOP", "Affriza")));
    }

    @Test
    public void testStoreData_WithTimeout() {
        List<Book> books = List.of(new Book("1", "OOP", "Affriza"));
        helper.saveBook(books);
        Mockito.verify(service, Mockito.timeout(1000)).storeData(anyList());
    }
}
