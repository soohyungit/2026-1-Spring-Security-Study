package com.gdghongik.springsecurity.domain.member.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

//@Getter
//@RequiredArgsConstructor
//@Builder
//public class MemberCreateRequest {

    //  private final String username;

//    private final String password;}


@Builder

public record MemberCreateRequest(String username,String password) {

}