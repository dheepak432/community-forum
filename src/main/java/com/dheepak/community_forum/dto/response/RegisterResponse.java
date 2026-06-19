package com.dheepak.community_forum.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class RegisterResponse
{
    private Long id;
    private String username;
    private String email;
    private String role;
}
