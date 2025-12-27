package com.example.demo.dto.request;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateRolesRequestDto {
    private List<String> roles;
}
