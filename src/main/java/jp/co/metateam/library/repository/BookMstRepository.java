package jp.co.metateam.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jp.co.metateam.library.model.BookMst;
import java.util.List;
import java.util.Optional;

public interface BookMstRepository extends JpaRepository<BookMst, Long> {
//どのテーブル（Entity）を操作するかという意味→今回はbookmstというテーブルを操作、long は主キーの型

	@Query(value = "SELECT * FROM book_mst LIMIT 1000", nativeQuery = true)
	List<BookMst> findLimitedBook();

	@Query(value = "SELECT * FROM book_mst WHERE id = ?1", nativeQuery = true)
	Optional<BookMst> selectById(Long id);

	 @Query(value = "SELECT * FROM book_mst WHERE isbn = ?1", nativeQuery = true)
    BookMst findByIsbn(String isbn);
//@queryはこのSQLを実行してくださいという意味
//SQL内はbook_mst テーブルからisbn が一致するデータを探すという意味
//メソッドの1番目の引数=次の行のString isbn
}
