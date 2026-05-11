package jp.co.metateam.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jp.co.metateam.library.repository.BookMstRepository;
//これでbookmstrepositoryが使える

import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import jp.co.metateam.library.model.AccountDto;
import jp.co.metateam.library.model.BookMst;
import jp.co.metateam.library.model.BookMstDto;
import jp.co.metateam.library.service.BookMstService;
import lombok.extern.log4j.Log4j2;


/**
 * 書籍関連クラス
 */
@Log4j2
@Controller
public class BookController {
    
    private final BookMstService bookMstService;
    private final BookMstRepository bookMstRepository;
    //bookmstrepositoryのフィールドを追加



    @Autowired
    public BookController(
        BookMstService bookMstService,
        BookMstRepository bookMstRepository){
        this.bookMstService = bookMstService;
        this.bookMstRepository = bookMstRepository;
    }
    //Controller で Repository を使えるようにする←Spring が自動で Repository を渡してくれる

    @GetMapping("/book/index")
    public String index(Model model) {
        // 書籍を全件取得
        List<BookMstDto> bookMstList = this.bookMstService.findAvailableWithStockCount();
        
        model.addAttribute("bookMstList", bookMstList);

        return "book/index";
    }

    @GetMapping("/book/add")
    public String add(Model model) {
        if (!model.containsAttribute("bookMstDto")) {
            model.addAttribute("bookMstDto", new BookMstDto());
        }

        return "book/add";
    }  

@PostMapping("/book/add")
public String bookPost(
        @Valid @ModelAttribute BookMstDto bookMstDto,
        BindingResult result,
        Model model) {

    if (bookMstRepository.findByIsbn(bookMstDto.getIsbn()) != null) {
        //getIsbn→画面で入力されたISBNを取得して、そのISBNをDBで検索　　!=null→既に同じISBNが存在している
        result.rejectValue(
            "isbn",
        //isbn項目にエラーを付ける
            "duplicate",
            "ISBNが重複しています"
        );
    }


    // バリデーションエラー
    if (result.hasErrors()) {
        return "book/add";
    }

bookMstService.insert(bookMstDto);
// DB保存
return "redirect:/book/index";
// 書籍登録一覧の画面へ戻る
}
        
}

