package com.project_dsa_duel.dsa_duel.service;

import com.project_dsa_duel.dsa_duel.dto.ForgotPasswordRequestDTO;
import com.project_dsa_duel.dsa_duel.dto.LoginRequestDTO;
import com.project_dsa_duel.dsa_duel.dto.RegisterRequestDTO;
import com.project_dsa_duel.dsa_duel.dto.ResetPasswordRequestDTO;
import com.project_dsa_duel.dsa_duel.models.UserModel;
import com.project_dsa_duel.dsa_duel.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public AuthService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    public String register(RegisterRequestDTO requestDTO) {

        String email = requestDTO.getEmail().trim();

        // check email exists
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("User already exists");
        }

        // check password match
        if (!requestDTO.getPassword().equals(requestDTO.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        // convert DTO → Entity
        UserModel user = new UserModel();
        user.setFullName(requestDTO.getFullName());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));

        userRepository.save(user);

        return "User registered successfully";
    }

    public String login(LoginRequestDTO loginRequestDTO) {
        String email = loginRequestDTO.getEmail().trim();

        UserModel user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return "Login successful";
    }

    public String forgotPassword(ForgotPasswordRequestDTO requestDTO) {
        String email = requestDTO.getEmail().trim();

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User with this email does not exist"));

        // Generate a 6-digit OTP
        Random random = new Random();
        int otpValue = 100000 + random.nextInt(900000);
        String otp = String.valueOf(otpValue);
        
        user.setPassword(passwordEncoder.encode(otp));
        userRepository.save(user);

        // Send professional email
        String emailBody = "Hello " + user.getFullName() + ",\n\n"
                + "We received a request to reset the password associated with this email address. "
                + "If you made this request, please use the following One-Time Password (OTP) to complete the process:\n\n"
                + "OTP: " + otp + "\n\n"
                + "Please note that this OTP is temporary and will act as your current password until you reset it. "
                + "If you did not request a password reset, please ignore this email or contact support if you have concerns.\n\n"
                + "Best regards,\n"
                + "The DSA Duel Team";
                
        emailService.sendEmail(email, "Password Reset Request - DSA Duel", emailBody);

        return "A 6-digit OTP has been successfully sent to your registered email address.";
    }

    public String resetPassword(ResetPasswordRequestDTO requestDTO) {
        String email = requestDTO.getEmail().trim();

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User with this email does not exist"));

        // Verify the temporary password (OTP)
        if (!passwordEncoder.matches(requestDTO.getTempPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid OTP provided.");
        }

        // Set the new password
        user.setPassword(passwordEncoder.encode(requestDTO.getNewPassword()));
        userRepository.save(user);

        return "Your password has been reset successfully. You may now log in with your new password.";
    }
}
