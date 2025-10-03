
package ru.itis.healtrecept.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/testfav")
public class TestFavController {

    @GetMapping
    @ResponseBody
    public String getPage() {

        return "<html><body>"
                + "<form action=\"/testfav/42/favorite\" method=\"post\">"
                + "  <button type=\"submit\">Добавить в избранное (тест)</button>"
                + "</form>"
                + "</body></html>";
    }

    @PostMapping("/{apiId}/favorite")
    @ResponseBody
    public String addToFavorite(@PathVariable("apiId") Long apiId) {
        return "Вы добавили в избранное рецепт с apiId = " + apiId;
    }
}
