package com.hieu.book_store.constant;

public final class BookStoreConstants {

    public static final String CATEGORY_NAME_HIGHLIGHT_BOOK =
        "highlight-book";
    public static final String CATEGORY_NAME_NEW_BOOK = "new-book";
    public static final String CATEGORY_NAME_BESTSELLING_BOOK =
        "bestselling-book";

    public static final String ROLE_AUTHOR_NAME = "book_author";
    public static final String ROLE_AUTHOR_DISPLAY_NAME = "Book Author";

    public static final String SETTING_NAME_BOOK_AUTHOR_ROLE_ID =
        "book_store_book_author_role_id";

    // --- THÊM DÒNG NÀY VÀO ĐỂ HẾT LỖI ---
    public static final int DEFAULT_BOOKS_LIMIT = 8;
    // (Bạn có thể đổi số 8 thành 4, 12 tùy ý muốn hiển thị bao nhiêu sách)

    private BookStoreConstants() {}
}