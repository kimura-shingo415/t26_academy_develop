package jp.co.metateam.library.model;

import java.security.Timestamp;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * 書籍マスタDTO
 */
@Getter
@Setter
public class BookMstDto {
    
    private Long id; 
    
    @NotEmpty(message = "ISBNは必須です")
    @Size(min = 13, max = 13, message="ISBNは半角数字の13文字で入力してください")
    private String isbn;
    
    @NotEmpty(message = "書籍名に入力がありません")
    private String title;
    
    private Timestamp deletedAt;

    private BookMst bookMst;

}