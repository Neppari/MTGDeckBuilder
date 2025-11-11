package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/login")
    public RedirectView sayHelloTo(@RequestParam String redirect, @RequestParam String code, @RequestParam String state) {
        System.out.println(code);
        System.out.println(state);

        RedirectView redirectView = new RedirectView();
        redirectView.setUrl(redirect);
        redirectView.setExposeModelAttributes(false);
        return redirectView;
    }

    // TODO: Use similar to get the user info from the claims
    // @GetMapping("/me")
    //     public ResponseEntity<?> getUser(@AuthenticationPrincipal Jwt jwt) {
    //     String userId = jwt.getSubject(); // e.g. "auth0|64f0c2ad1234567890abcdef"
    //     return ResponseEntity.ok(Map.of("userId", userId));
    // }

    // {
    //   "sub": "auth0|64f0c2ad1234567890abcdef",
    //   "email": "alice@example.com",
    //   "name": "Alice Example",
    //   "iat": 1731223738,
    //   "exp": 1731227338
    // }
}
