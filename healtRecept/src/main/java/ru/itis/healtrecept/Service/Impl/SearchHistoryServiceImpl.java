
package ru.itis.healtrecept.Service.Impl;

import org.springframework.stereotype.Service;
import ru.itis.healtrecept.Entity.SearchHistory;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Service.SearchHistoryService;

import java.util.Collections;
import java.util.List;

@Service
public class SearchHistoryServiceImpl implements SearchHistoryService {

    @Override
    public List<SearchHistory> getSearchHistoryForUser(Users user) {
        return Collections.emptyList();
    }
}
