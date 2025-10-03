package ru.itis.healtrecept.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.healtrecept.DTO.ProfileForm;
import ru.itis.healtrecept.Entity.Profile;
import ru.itis.healtrecept.Entity.Users;
import ru.itis.healtrecept.Security.details.UserDetailsImpl;
import ru.itis.healtrecept.Service.ProfileService;


import java.io.IOException;

@Controller
@RequiredArgsConstructor
@RequestMapping("/profile")
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public String getProfilePage(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            Model model) {

        Users currentUser = userDetails.getUser();

        Profile profile = profileService.getProfileByUser(currentUser);

        ProfileForm form = new ProfileForm();
        form.setId(profile.getId());
        form.setProfileName(profile.getProfileName());
        form.setBio(profile.getBio());

        model.addAttribute("profileForm", form);
        model.addAttribute("existingImageUrl", profile.getImageUrl());

        return "profile";
    }

    @PostMapping
    public String updateProfile(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @ModelAttribute("profileForm") @Valid ProfileForm profileForm,
            BindingResult bindingResult,
            @RequestParam("avatarFile") MultipartFile avatarFile,
            Model model) throws IOException {

        if (bindingResult.hasErrors()) {
            Users currentUser = userDetails.getUser();
            Profile profile = profileService.getProfileByUser(currentUser);
            model.addAttribute("existingImageUrl", profile.getImageUrl());
            return "profile";
        }

        Users currentUser = userDetails.getUser();
        Profile existingProfile = profileService.getProfileByUser(currentUser);

        existingProfile.setProfileName(profileForm.getProfileName());
        existingProfile.setBio(profileForm.getBio());

        profileService.updateProfile(existingProfile, avatarFile);

        return "redirect:/profile";
    }
}
