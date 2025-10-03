package ru.itis.healtrecept.Service.Impl;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.fileupload.IOUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.healtrecept.Entity.Profile;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Repository.ProfileRepository;
import ru.itis.healtrecept.Service.ProfileService;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;

    @Value("${storage.profile-image-path}")
    private String storagePath;

    @Override
    @Transactional
    public Profile getProfileByUser(Users user) {
        return profileRepository.findByUser(user)
                .orElseGet(() -> {
                    Profile newProfile = Profile.builder()
                            .profileName("")
                            .bio("")
                            .imageUrl("")
                            .user(user)
                            .build();
                    return profileRepository.save(newProfile);
                });
    }

    @Override
    @Transactional
    public void updateProfile(Profile profileFromForm, MultipartFile avatarFile) throws IOException {
        Profile profile = profileRepository.findById(profileFromForm.getId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        profile.setProfileName(profileFromForm.getProfileName());
        profile.setBio(profileFromForm.getBio());

        if (avatarFile != null && !avatarFile.isEmpty()) {
            String storageName = UUID.randomUUID() + "_" + avatarFile.getOriginalFilename();
            Files.copy(avatarFile.getInputStream(), Paths.get(storagePath, storageName));
            profile.setImageUrl("/profile/avatar/" + storageName);
        }

        profileRepository.save(profile);
    }

    @Override
    public void writeProfileImageToResponse(String fileName, HttpServletResponse response) throws IOException {
        Profile profile = profileRepository.findAll().stream()
                .filter(p -> p.getImageUrl() != null && p.getImageUrl().endsWith("/" + fileName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Avatar not found"));

        String contentType = Files.probeContentType(Paths.get(storagePath, fileName));
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        response.setContentType(contentType);

        try (FileInputStream fis = new FileInputStream(Paths.get(storagePath, fileName).toFile())) {
            IOUtils.copy(fis, response.getOutputStream());
        }
    }
}
