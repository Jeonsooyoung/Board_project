package com.practice.board.controller;

import com.practice.board.entity.MemberEntity;
import com.practice.board.repository.MemberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MemberPageController {

    private final MemberRepository memberRepository;

    public MemberPageController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @GetMapping("/members-page")
    public String showMemberList(Model model) {
        List<MemberEntity> members = memberRepository.findAll();
        model.addAttribute("members", members);
        return "members";
    }
}