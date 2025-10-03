package ru.itis.healtrecept.Controller.rest;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.itis.healtrecept.Service.ProfileService;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/profile/avatar")
public class ProfileAvatarRestController {

    private final ProfileService profileService;

    @GetMapping("/{fileName:.+}")
    public void getAvatar(
            @PathVariable String fileName,
            HttpServletResponse response) throws IOException {
        profileService.writeProfileImageToResponse(fileName, response);
    }
}
