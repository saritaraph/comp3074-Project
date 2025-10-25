package com.example.noveltea

object FakeRepository {

    // List of sample books
    private val books = listOf(
        Book(
            1,
            "The Hate U Give",
            "Angie Thomas",
            4.3,
            "Sixteen-year-old Starr Carter witnesses the fatal shooting of her friend Khalil by a police officer, forcing her to speak out for justice.",
            "https://covers.openlibrary.org/b/id/14859361-L.jpg"
        ),
        Book(
            2,
            "Harry Potter and the Sorcerer’s Stone",
            "J.K. Rowling",
            4.7,
            "Harry discovers he is a wizard and attends Hogwarts School of Witchcraft and Wizardry, where he learns about friendship, courage, and magic.",
            "https://covers.openlibrary.org/b/id/14656853-L.jpg"
        ),
        Book(
            3,
            "To Kill a Mockingbird",
            "Harper Lee",
            4.8,
            "A young girl named Scout grows up in the racially divided American South, where her father defends an innocent Black man accused of a crime.",
            "https://covers.openlibrary.org/b/id/14351077-L.jpg"
        ),
        Book(
            4,
            "The Great Gatsby",
            "F. Scott Fitzgerald",
            4.0,
            "A tragic story of love, wealth, and the pursuit of the American Dream through the mysterious millionaire Jay Gatsby.",
            "https://ia600100.us.archive.org/view_archive.php?archive=/5/items/l_covers_0012/l_covers_0012_36.zip&file=0012364437-L.jpg"
        ),
        Book(
            5, "Harry Potter and the Sorcerer’s Stone", "J.K. Rowling", 4.7,
            "Harry discovers he is a wizard and attends Hogwarts School of Witchcraft and Wizardry, where he uncovers the truth about his past.",
            "https://covers.openlibrary.org/b/id/14656853-L.jpg"
        ),
        Book(
            6, "To Kill a Mockingbird", "Harper Lee", 4.8,
            "A coming-of-age story set in the racially charged American South, seen through the eyes of young Scout Finch as her father defends an innocent man.",
            "https://covers.openlibrary.org/b/id/14351077-L.jpg"
        )

    )

    fun getAllBooks(): List<Book> = books

    fun getBookById(id: Int): Book? = books.find { it.id == id }
}
