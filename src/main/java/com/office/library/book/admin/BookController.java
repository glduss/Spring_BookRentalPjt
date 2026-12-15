package com.office.library.book.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/book/admin")
public class BookController {

	final private BookService bookService;
	
	public BookController(BookService bookService) {
		this.bookService = bookService;
	}
	
	/*
	 * 도서 등록 양식
	 */
	
	/*
	 * 도서 등록 확인
	 */
	
	
}
