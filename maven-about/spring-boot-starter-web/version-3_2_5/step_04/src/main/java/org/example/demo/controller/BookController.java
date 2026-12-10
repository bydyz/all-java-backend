package org.example.demo.controller;

import org.example.demo.dto.Book;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/books")
@Tag(name = "图书管理", description = "图书的增删改查与分页接口")
public class BookController {

    // 演示用的内存假数据；实际项目中应注入 BookService
    private static final List<Book> BOOKS = new ArrayList<>(List.of(
            book(1L, "Clean Code", "Robert C. Martin", "978-0132350884",
                    "29.99", LocalDate.of(2008, 8, 1), "A handbook of agile software craftsmanship"),
            book(2L, "Effective Java", "Joshua Bloch", "978-0134685991",
                    "42.50", LocalDate.of(2017, 12, 7), "The Java language and its libraries"),
            book(3L, "Spring Boot in Action", "Craig Walls", "978-1617292545",
                    "34.99", LocalDate.of(2015, 12, 30), "Build web applications with Spring Boot"),
            book(4L, "Java 8 in Action", "Raoul-Gabriel Urma", "978-1617291999",
                    "39.99", LocalDate.of(2014, 8, 27), "Lambdas, streams and functional-style programming"),
            book(5L, "Design Patterns", "Erich Gamma", "978-0201633610",
                    "54.95", LocalDate.of(1994, 10, 21), "Elements of reusable object-oriented software"),
            book(6L, "The Pragmatic Programmer", "Andrew Hunt", "978-0201616224",
                    "49.99", LocalDate.of(1999, 10, 30), "From journeyman to master")
    ));

    private static final AtomicLong NEXT_ID = new AtomicLong(
            BOOKS.stream().mapToLong(Book::getId).max().orElse(0L) + 1);

    private static Book book(Long id, String title, String author, String isbn,
                             String price, LocalDate publicationDate, String description) {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setPrice(new BigDecimal(price));
        book.setPublicationDate(publicationDate);
        book.setDescription(description);
        return book;
    }

    private Book requireBook(Long id) {
        return BOOKS.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "图书不存在: " + id));
    }

    private Page<Book> pageOf(List<Book> source, Pageable pageable) {
        int start = (int) pageable.getOffset();
        List<Book> content = start >= source.size()
                ? List.of()
                : new ArrayList<>(source.subList(start, Math.min(start + pageable.getPageSize(), source.size())));
        return new PageImpl<>(content, pageable, source.size());
    }

    @Operation(summary = "获取全部图书")
    @ApiResponse(responseCode = "200", description = "成功返回图书列表")
    @GetMapping
    public List<Book> getAllBooks() {
        return BOOKS;
    }

    @Operation(summary = "分页查询图书")
    @GetMapping("/paginated")
    public Page<Book> getBooksPaginated(
            @ParameterObject Pageable pageable
    ) {
        return pageOf(BOOKS, pageable);
    }

    @Operation(summary = "根据 ID 获取图书")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "找到图书"),
            @ApiResponse(responseCode = "404", description = "图书不存在")
    })
    @GetMapping("/{id}")
    public Book getBookById(
            @Parameter(description = "图书 ID", required = true, example = "1")
            @PathVariable("id") Long id
    ) {
        return requireBook(id);
    }

    @Operation(summary = "新增图书")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "创建成功"),
            @ApiResponse(responseCode = "400", description = "参数校验失败")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book createBook(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "待创建的图书信息",
                    required = true,
                    content = @Content(schema = @Schema(implementation = Book.class))
            )
            @Valid @RequestBody Book book
    ) {
        book.setId(NEXT_ID.getAndIncrement());
        BOOKS.add(book);
        return book;
    }

    @Operation(summary = "更新图书")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "更新成功"),
            @ApiResponse(responseCode = "404", description = "图书不存在"),
            @ApiResponse(responseCode = "400", description = "参数校验失败")
    })
    @PutMapping("/{id}")
    public Book updateBook(
            @Parameter(description = "图书 ID", required = true, example = "1")
            @PathVariable("id") Long id,
            @Valid @RequestBody Book book
    ) {
        Book existing = requireBook(id);
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setIsbn(book.getIsbn());
        existing.setPrice(book.getPrice());
        existing.setPublicationDate(book.getPublicationDate());
        existing.setDescription(book.getDescription());
        return existing;
    }

    @Operation(summary = "删除图书")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "删除成功"),
            @ApiResponse(responseCode = "404", description = "图书不存在")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(
            @Parameter(description = "图书 ID", required = true, example = "1")
            @PathVariable("id") Long id
    ) {
        BOOKS.remove(requireBook(id));
    }

    @Operation(summary = "按书名搜索（分页）")
    @GetMapping("/search")
    public Page<Book> searchBooks(
            @Parameter(description = "搜索关键词", example = "Clean")
            @RequestParam("query") String query,
            @ParameterObject Pageable pageable
    ) {
        String keyword = query.toLowerCase(Locale.ROOT);
        List<Book> matched = BOOKS.stream()
                .filter(book -> (book.getTitle() != null && book.getTitle().toLowerCase(Locale.ROOT).contains(keyword))
                        || (book.getAuthor() != null && book.getAuthor().toLowerCase(Locale.ROOT).contains(keyword)))
                .toList();
        return pageOf(matched, pageable);
    }
}
