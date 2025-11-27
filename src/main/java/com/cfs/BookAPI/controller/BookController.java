package com.cfs.BookAPI.controller;

import com.cfs.BookAPI.entity.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**      ----- DOCUMENTATION FOR OWN UNDERSTANDING
 * ResponseEntity
 * It is a class which Always return response iby wrapping it in ResponseEntity
 * It is not compulsory but just return String or List not a good practise
 * Reponse Entity is just a class in which response can get wrapped
 * we pass desired status code into this for passing response like 201 CREATED
 */
/**   @RequestMapping("/Books")
 * this  will make a top URL for this class
 * eg. codeforsuccess.in/courses/live   , codeforsuccess.in/courses/recorded,  codeforsuccess.in/cources/cart
 * here courses is base url will remain common in all application
 *
/**
 * this @RequestBody annotation will capture the data sent from PostMan using POST API  in JSON format of body tag
 * It'll directly make object of the Book application
 * Book (Book is  the name of the Class) and book (is the Reference variable of Book
 * Example  {
 *   "id": 1,
 *   "title": "Angle and Devil",
 *   "author": "Sandesh Walke",
 *   "price": 499.99
 *       }
 *       It uses jackson Library to cast Json into object of book
 */


// @RestController Marks the class as a controller whose methods return data (JSON) directly.
// It’s a combination of @Controller + @ResponseBody.
@RestController
@RequestMapping("/books")
 public class BookController
{
    private Map<Long, Book> bookDB = new HashMap<>();

// #1 for Display all books
    @GetMapping // using GET Method
    public ResponseEntity<List<Book>> getAllBooks()   // creating ResponseEntity
    {
        return ResponseEntity.ok(new ArrayList<>(bookDB.values()));
    }


    // #2 For create new books
    @PostMapping //  using POST Method
    public ResponseEntity<Book> createBook(@RequestBody Book book)
    {
        bookDB.put(book.getId(), book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }


// #3 for Display book by ID
    @GetMapping("/{id}")    // using GET Method
    public ResponseEntity<Book> getBookById (@PathVariable Long id )// using path variable name "id" should also be same in @GetMapping
    {
        Book book = bookDB.get(id);
        if (book==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(null);
        }
        return ResponseEntity.ok(book);
    }


    // #4 For updating an entire book
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateBook(@PathVariable Long id,@RequestBody Book book )
    {
        Book existing = bookDB.get(id);
        if(existing==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        bookDB.put(id, book);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    // #5 For updating a book partially
    @PatchMapping("/{id}/price")
    public ResponseEntity<Book> updatePrice(@PathVariable Long id,@RequestBody double newPrice)
    {
        Book existing = bookDB.get(id);
        if(existing==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // code status
        }
        existing.setPrice(newPrice);
        bookDB.put(id,existing);
        return ResponseEntity.ok(existing );
    }


    //#6 For Deletion of Book
    @DeleteMapping("/{id}")
    public ResponseEntity<Book> deleteBook (@PathVariable Long id)
    {
        Book existing = bookDB.remove(id);
        if(existing==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();
    }
}
