
package ru.itis.healtrecept.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.healtrecept.Entity.SearchHistory;
import ru.itis.healtrecept.Entity.Users;

import java.util.List;

public interface SearchHistoryRepository extends JpaRepository<SearchHistory, Long> {
    List<SearchHistory> findAllByUserOrderBySearchedAtDesc(Users user);
}
