package ru.itis.healtrecept.Service;

import org.springframework.web.multipart.MultipartFile;
import ru.itis.healtrecept.DTO.ProfileForm;
import ru.itis.healtrecept.Entity.Profile;
import ru.itis.healtrecept.Entity.Users;

import java.io.IOException;

public interface ProfileService {

    Profile getProfileByUser(Users user);

    void updateProfile(ProfileForm profileFromForm, MultipartFile avatarFile, Users user) throws IOException;

    void writeProfileImageToResponse(String fileName, javax.servlet.http.HttpServletResponse resp) throws IOException;
}
