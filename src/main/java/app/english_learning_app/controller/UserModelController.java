package app.english_learning_app.controller;

import app.english_learning_app.dao.entity.VerificationCodeEntity;
import app.english_learning_app.model.dto.request.SetPasswordRequestDto;
import app.english_learning_app.repository.VerificationCodeRepository;
import app.english_learning_app.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/redirect")
public class UserModelController {

    @Autowired
    private  IUserService iUserService;

    @Autowired
    private VerificationCodeRepository verificationCodeRepository;


    @GetMapping("/resetPassword")
    public String resetPasswordForm(@RequestParam String email,@RequestParam String token , Model model) {
        VerificationCodeEntity verificationCodeEntity = verificationCodeRepository.findByEmailAndCode(email ,token).get();
        if (verificationCodeEntity != null &&
                token != null){
            String tokenStatus = iUserService.getVerificationToken(email, token);
            if (tokenStatus.equals("Valid")) {
                model.addAttribute("email", verificationCodeEntity.getEmail());
                return "resetPassword";
            }
        }
        return "redirect:/forgotPassword?error";
    }

    @PostMapping("/resetPassword")
    public ResponseEntity passwordResetProcess(@ModelAttribute SetPasswordRequestDto model) {
        return iUserService.setPassword(model);
    }
}
