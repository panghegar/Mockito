package org.example;

import java.util.List;

public class LibraryHelper {
    private LibraryServices service;

    public LibraryHelper(LibraryServices service){
        this.service = service;
    }
    // depend ke kelas service

    public int countBooks(){
        List<Book> retrievedBooks = this.service.getAllBooks();
        return retrievedBooks.size();
    }

    public void saveBook(List<Book> books){
        if(books.size() > 0){
            this.service.storeData(books);
        }
    }
}
