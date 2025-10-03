
package ru.itis.healtrecept.Service;

import ru.itis.healtrecept.Entity.SearchHistory;
import ru.itis.healtrecept.Entity.Users;

import java.util.List;

public interface SearchHistoryService {
    List<SearchHistory> getSearchHistoryForUser(Users user);
}
