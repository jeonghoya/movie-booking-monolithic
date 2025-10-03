package com.example.demo.controller;

import com.example.demo.dto.LoginRequestDto;
import com.example.demo.dto.UserInfoResponseDto;
import com.example.demo.dto.UserSignUpRequestDto;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody UserSignUpRequestDto requestDto) {
        userService.signUp(requestDto);
        return ResponseEntity.ok("회원가입이 성공적으로 완료되었습니다.");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto requestDto) {
        String token = userService.login(requestDto);
        // 생성된 토큰을 클라이언트에게 반환
        return ResponseEntity.ok(token);
    }

//    @GetMapping("/me")
//    public ResponseEntity<String> getMyInfo() {
//        // SecurityContextHolder에서 현재 인증된 사용자의 이메일을 가져옴
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        String userEmail = authentication.getName();
//
//        return ResponseEntity.ok("당신의 이메일은 " + userEmail + " 입니다.");
//    }

    // ✨ 기존 getMyInfo 메소드를 아래 코드로 수정합니다.
    @GetMapping("/me")
    public ResponseEntity<UserInfoResponseDto> getMyInfo(@AuthenticationPrincipal UserDetails userDetails) {
        UserInfoResponseDto userInfo = userService.getUserInfo(userDetails.getUsername());
        return ResponseEntity.ok(userInfo);
    }

    // --- 아래 로그아웃 메소드를 새로 추가합니다. ---
    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        // 실제로는 클라이언트 측에서 토큰을 삭제하는 것이 핵심입니다.
        // 서버에서는 특별히 할 일이 없으므로, 성공 응답만 반환합니다.
        return ResponseEntity.ok("로그아웃 되었습니다.");
    }
}
