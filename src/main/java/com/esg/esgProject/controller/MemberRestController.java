package com.esg.esgProject.controller;

import com.esg.esgProject.member.Member;
import com.esg.esgProject.member.MemberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MemberRestController {

    @Autowired
    private MemberService memberService;


    @RequestMapping("/member/select")
    public List<Member> select (
            @RequestParam(value = "memberId", required = false) String memberId,
            @RequestParam(value = "money", required = false) Integer money) throws Throwable{

        Member member = new Member();
        List<Member> members = null;

        if (memberId != null) member.setMemberId(memberId);
        if (money != null) member.setMoney(money);

        members =memberService.selectMember(member);

        return members;

    }

    @RequestMapping("/member/insert")
    public ResponseEntity<?> insert(
            @RequestParam(value = "memberId", required = true) String memberId,
            @RequestParam(value = "money", required = true) Integer money) throws Throwable {

        Member member = new Member();

        member.setMemberId(memberId);
        member.setMoney(money);

        try {
            memberService.insertMember(member);
            return ResponseEntity.ok(member);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to insert member: " + e.getMessage());
        }
    }

}
